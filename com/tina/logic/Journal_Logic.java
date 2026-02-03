package com.tina.logic;

import com.tina.Exception.DataAccessException;
import java.time.LocalDateTime;
import java.util.*;

 public class Journal_Logic {

    // --- SINGLETON IMPLEMENTATION ---
    private static Journal_Logic instance;

    private final Map<String, Journal> journals;
    private final List<String> journalOrder;
    private final DB_Ops dbOps;
    private String currentUserId; // Made non-final to allow re-initialization

    // Private constructor to prevent direct instantiation
    private Journal_Logic() {
        this.journals = new LinkedHashMap<>();
        this.journalOrder = new ArrayList<>();
        this.dbOps = new DB_Ops();
        // Load data on creation
        loadDataForCurrentUser();
    }

    // Public method to get the single instance of the class
    public static Journal_Logic getInstance() {
        if (instance == null) {
            instance = new Journal_Logic();
        }
        return instance;
    }

    // Corrected: Method to destroy the singleton instance on logout
    public static void logout() {
        instance = null;
    }

    // --- NESTED MODEL CLASSES (Unchanged) ---
    public static class Journal {
        private String id;
        private String userId;
        private String title;
        private String description;
        private LocalDateTime createdAt;
        private LocalDateTime lastModified;
        private final Map<String, Page> pages;
        private final List<String> pageOrder;

        public Journal(String id, String userId, String title, String description) {
            this.id = id;
            this.userId = userId;
            this.title = title;
            this.description = description;
            this.createdAt = LocalDateTime.now();
            this.lastModified = LocalDateTime.now();
            this.pages = new LinkedHashMap<>();
            this.pageOrder = new ArrayList<>();
        }

        public Journal(String id, String userId, String title, String description, LocalDateTime createdAt, LocalDateTime lastModified) {
            this.id = id;
            this.userId = userId;
            this.title = title;
            this.description = description;
            this.createdAt = createdAt;
            this.lastModified = lastModified;
            this.pages = new LinkedHashMap<>();
            this.pageOrder = new ArrayList<>();
        }

        public String getId() { return id; }
        public String getUserId() { return userId; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; this.lastModified = LocalDateTime.now(); }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; this.lastModified = LocalDateTime.now(); }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public LocalDateTime getLastModified() { return lastModified; }
        public Map<String, Page> getPages() { return Collections.unmodifiableMap(pages); }
        public List<String> getPageOrder() { return Collections.unmodifiableList(pageOrder); }
        public void addPage(Page page) { pages.put(page.getId(), page); if (!pageOrder.contains(page.getId())) { pageOrder.add(page.getId()); } this.lastModified = LocalDateTime.now(); }
        public void removePage(String pageId) { pages.remove(pageId); pageOrder.remove(pageId); this.lastModified = LocalDateTime.now(); }
        public Page getPage(String pageId) { return pages.get(pageId); }
        @Override public String toString() { return title; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Journal journal = (Journal) o;
            return Objects.equals(id, journal.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    public static class Page {
        private String id;
        private String title;
        private String content;
        private byte[] fileContent;
        private String journalId;
        private LocalDateTime createdAt;
        private LocalDateTime lastModified;

        public Page(String id, String title, String content, String journalId) {
            this.id = id;
            this.title = title;
            this.content = content;
            this.journalId = journalId;
            this.createdAt = LocalDateTime.now();
            this.lastModified = LocalDateTime.now();
        }

        public Page(String id, String title, String content, String journalId, LocalDateTime createdAt, LocalDateTime lastModified) {
            this.id = id;
            this.title = title;
            this.content = content;
            this.journalId = journalId;
            this.createdAt = createdAt;
            this.lastModified = lastModified;
        }

        public String getId() { return id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; this.lastModified = LocalDateTime.now(); }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; this.lastModified = LocalDateTime.now(); }
        public byte[] getFileContent() { return fileContent; }
        public void setFileContent(byte[] fileContent) { this.fileContent = fileContent; this.lastModified = LocalDateTime.now(); }
        public String getJournalId() { return journalId; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public LocalDateTime getLastModified() { return lastModified; }
        @Override public String toString() { return title; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Page page = (Page) o;
            return Objects.equals(id, page.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    // ===================== JOURNAL MANAGEMENT METHODS (Unchanged) =====================

    public Journal createJournal(String title, String description) throws DataAccessException {
        String journalId = generateId("JNL");
        Journal journal = new Journal(journalId, this.currentUserId, title, description);
        journals.put(journalId, journal);
        journalOrder.add(journalId);
        dbOps.saveJournal(journal, journalOrder.size() - 1);
        return journal;
    }

    public void updateJournal(String journalId, String newTitle, String newDescription) throws DataAccessException {
        Journal journal = journals.get(journalId);
        if (journal != null) {
            journal.setTitle(newTitle);
            journal.setDescription(newDescription);
            dbOps.updateJournal(journal);
        }
    }

    public void deleteJournal(String journalId) throws DataAccessException {
        if (journals.containsKey(journalId)) {
            journals.remove(journalId);
            journalOrder.remove(journalId);
            dbOps.deleteJournal(journalId);
        }
    }

    public Journal getJournal(String journalId) {
        return journals.get(journalId);
    }

    public List<Journal> getAllJournals() {
        List<Journal> result = new ArrayList<>();
        for (String journalId : journalOrder) {
            result.add(journals.get(journalId));
        }
        return result;
    }

    // ===================== PAGE MANAGEMENT METHODS (Unchanged) =====================

    public Page createPage(String journalId, String title, String content) throws DataAccessException {
        Journal journal = journals.get(journalId);
        if (journal == null) return null;
        String pageId = generateId("PG");
        Page page = new Page(pageId, title, content, journalId);
        journal.addPage(page);
        dbOps.savePage(page, journal.getPageOrder().size() - 1);
        return page;
    }

    public void updatePage(String journalId, String pageId, String newTitle, String newContent, byte[] fileContent) throws DataAccessException {
        Journal journal = journals.get(journalId);
        if (journal != null) {
            Page page = journal.getPage(pageId);
            if (page != null) {
                page.setTitle(newTitle);
                page.setContent(newContent);
                page.setFileContent(fileContent);
                journal.lastModified = LocalDateTime.now();
                dbOps.updatePage(page);
                dbOps.updateJournal(journal);
            }
        }
    }

    public void deletePage(String journalId, String pageId) throws DataAccessException {
        Journal journal = journals.get(journalId);
        if (journal != null) {
            journal.removePage(pageId);
            dbOps.deletePage(pageId);
        }
    }

    // ===================== DATA LOADING & UTILITIES =====================

    public final void loadDataForCurrentUser() {
        this.currentUserId = Session.getCurrUID();
        if (this.currentUserId == null) return; // Don't load if no user is logged in

        journals.clear();
        journalOrder.clear();
        try {
            dbOps.loadJournals(this.currentUserId, this.journals, this.journalOrder);
            dbOps.loadPages(this.currentUserId, this.journals);
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
    }

    private String generateId(String prefix) {
        return prefix + "_" + System.currentTimeMillis() + "_" +
                UUID.randomUUID().toString().substring(0, 8);
    }
}