package com.example.project;

public class MessageModel {

    private String title;      // Sender / Merchant / Title
    private String body;       // Message text
    private long timestamp;    // Time in millis

    // 🔥 REQUIRED empty constructor for Firestore
    public MessageModel() {}

    public MessageModel(String title, String body, long timestamp) {
        this.title = title;
        this.body = body;
        this.timestamp = timestamp;
    }

    public MessageModel(String merchant, String s, long time, int i) {
    }

    // ================= GETTERS =================

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
