package com.tina.logic;

import com.tina.Exception.*;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

import static com.tina.logic.DB_Connect.conn;

public class DB_Ops {
    static Connection connection = conn;

    // --- USER AUTHENTICATION ---
    public void loginAndFetchDetails(String username, String password) throws UserNotFoundException, DataAccessException {
        try(CallableStatement call = connection.prepareCall("{call LoginAndGetUserDetails(?, ?)}")){
            call.setString(1, username);
            call.setString(2, password);
            try (ResultSet rs = call.executeQuery()) {
                if (rs.next()) {
                    // If a row is returned, login is successful. Populate the session.
                    Session.startSession(username, password,
                            rs.getString("userID"),
                            rs.getString("firstName"),
                            rs.getString("lastName"),
                            rs.getString("email")
                    );
                } else {
                    // No row returned means login failed.
                    throw new UserNotFoundException("Invalid username or password.");
                }
            }
        } catch(SQLException e){
            throw new DataAccessException("Failed to process login.", e);
        }
    }

    public void registerUser(String firstName, String lastName, String username, String password, String email) throws DataAccessException {
        try (CallableStatement call = conn.prepareCall("{call InsertUser(?, ?, ?, ?, ?, ?)}")) {
            String userID = generateUserID();
            call.setString(1, userID);
            call.setString(2, username);
            call.setString(3, firstName);
            call.setString(4, lastName);
            call.setString(5, email);
            call.setString(6, password);
            call.execute();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to register the new user in the database.", e);
        }
    }

    public void checkValidity(String firstName, String lastName, String username, String password, String confirmPassword, String email)
            throws EmptyFieldException, InvalidEmailFormatException, PasswordMismatchException,
            WeakPasswordException, UsernameAlreadyExistsException, DataAccessException {

        if (firstName.isBlank() || lastName.isBlank() || username.isBlank() ||
                password.isBlank() || confirmPassword.isBlank() || email.isBlank()) {
            throw new EmptyFieldException("Please fill out all required fields.");
        }

        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        if (!Pattern.matches(emailRegex, email)) {
            throw new InvalidEmailFormatException("Please enter a valid email address.");
        }

        if (!password.equals(confirmPassword)) {
            throw new PasswordMismatchException("The passwords you entered do not match.");
        }

        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$";
        if (!Pattern.matches(passwordRegex, password)) {
            throw new WeakPasswordException("Password must be at least 8 characters, with an uppercase, lowercase, number, and special character.");
        }

        try (CallableStatement call = connection.prepareCall("{? = call CheckUsernameExists(?)}")) {
            call.registerOutParameter(1, Types.BOOLEAN);
            call.setString(2, username);
            call.execute();
            boolean exists = call.getBoolean(1);
            if (exists) {
                throw new UsernameAlreadyExistsException("This username is already taken. Please choose another one.");
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to check username validity in the database.", e);
        }
    }

    // --- JOURNAL & PAGE METHODS (Using procedures) ---

    public void loadJournals(String userId, Map<String, Journal_Logic.Journal> journalsMap, List<String> journalOrderList) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call GetJournalsForUser(?)}")) {
            call.setString(1, userId);
            try (ResultSet rs = call.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String title = rs.getString("title");
                    String description = rs.getString("description");
                    LocalDateTime createdAt = LocalDateTime.parse(rs.getString("created_at"));
                    LocalDateTime lastModified = LocalDateTime.parse(rs.getString("last_modified"));

                    Journal_Logic.Journal journal = new Journal_Logic.Journal(id, userId, title, description, createdAt, lastModified);
                    journalsMap.put(id, journal);
                    journalOrderList.add(id);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to load journals from the database.", e);
        }
    }

    public void loadPages(String userId, Map<String, Journal_Logic.Journal> journalsMap) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call GetPagesForUser(?)}")) {
            call.setString(1, userId);
            try (ResultSet rs = call.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String journalId = rs.getString("journal_id");
                    Journal_Logic.Journal parentJournal = journalsMap.get(journalId);

                    if (parentJournal != null) {
                        String title = rs.getString("title");
                        String content = rs.getString("content");
                        byte[] fileContent = rs.getBytes("file_content");
                        LocalDateTime createdAt = LocalDateTime.parse(rs.getString("created_at"));
                        LocalDateTime lastModified = LocalDateTime.parse(rs.getString("last_modified"));

                        Journal_Logic.Page page = new Journal_Logic.Page(id, title, content, journalId, createdAt, lastModified);
                        page.setFileContent(fileContent);
                        parentJournal.addPage(page);
                    }
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to load pages from the database.", e);
        }
    }

    public void saveJournal(Journal_Logic.Journal journal, int order) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call InsertJournal(?, ?, ?, ?, ?, ?, ?)}")) {
            call.setString(1, journal.getId());
            call.setString(2, journal.getUserId());
            call.setString(3, journal.getTitle());
            call.setString(4, journal.getDescription());
            call.setString(5, journal.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            call.setString(6, journal.getLastModified().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            call.setInt(7, order);
            call.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to save new journal to the database.", e);
        }
    }

    public void updateJournal(Journal_Logic.Journal journal) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call UpdateJournal(?, ?, ?, ?)}")) {
            call.setString(1, journal.getId());
            call.setString(2, journal.getTitle());
            call.setString(3, journal.getDescription());
            call.setString(4, journal.getLastModified().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            call.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to update journal in the database.", e);
        }
    }

    public void deleteJournal(String journalId) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call DeleteJournal(?)}")) {
            call.setString(1, journalId);
            call.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to delete journal.", e);
        }
    }

    public void savePage(Journal_Logic.Page page, int order) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call InsertPage(?, ?, ?, ?, ?, ?, ?, ?)}")) {
            call.setString(1, page.getId());
            call.setString(2, page.getTitle());
            call.setString(3, page.getContent());
            call.setBytes(4, page.getFileContent());
            call.setString(5, page.getJournalId());
            call.setString(6, page.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            call.setString(7, page.getLastModified().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            call.setInt(8, order);
            call.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to save new page to the database.", e);
        }
    }

    public void updatePage(Journal_Logic.Page page) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call UpdatePage(?, ?, ?, ?, ?)}")) {
            call.setString(1, page.getId());
            call.setString(2, page.getTitle());
            call.setString(3, page.getContent());
            call.setBytes(4, page.getFileContent());
            call.setString(5, page.getLastModified().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            call.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to update page in the database.", e);
        }
    }

    public void deletePage(String pageId) throws DataAccessException {
        try (CallableStatement call = connection.prepareCall("{call DeletePage(?)}")) {
            call.setString(1, pageId);
            call.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to delete page from the database.", e);
        }
    }

    // --- HELPER METHODS ---
    private String generateUserID() {
        long lowerBound = 10000000000000L;
        long upperBound = 100000000000000L;
        long number = ThreadLocalRandom.current().nextLong(lowerBound, upperBound);
        return String.valueOf(number);
    }
}