package com.koaung.buildtalk.model;

public class User {
    private String userId;
    private String username;
    private String email;
    private String profilePhotoUrl;
    private boolean isOnline;
    private long lastSeen;

    public User() {}

    public User(String userId, String username, String email, String profilePhotoUrl) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.profilePhotoUrl = profilePhotoUrl;
        this.isOnline = true;
        this.lastSeen = System.currentTimeMillis();
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProfilePhotoUrl() { return profilePhotoUrl; }
    public void setProfilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; }

    public boolean isOnline() { return isOnline; }
    public void setOnline(boolean online) { isOnline = online; }

    public long getLastSeen() { return lastSeen; }
    public void setLastSeen(long lastSeen) { this.lastSeen = lastSeen; }
}
