package com.koaung.buildtalk.model;

public class Channel {
    private String channelId;
    private String channelName;
    private String ownerId;
    private String description;
    private long createdAt;
    private int memberCount;
    private String status;

    public Channel() {}

    public Channel(String channelId, String channelName, String ownerId, String description) {
        this.channelId = channelId;
        this.channelName = channelName;
        this.ownerId = ownerId;
        this.description = description;
        this.createdAt = System.currentTimeMillis();
        this.memberCount = 1;
        this.status = "ACTIVE";
    }

    public String getChannelId() { return channelId; }
    public void setChannelId(String channelId) { this.channelId = channelId; }

    public String getChannelName() { return channelName; }
    public void setChannelName(String channelName) { this.channelName = channelName; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public int getMemberCount() { return memberCount; }
    public void setMemberCount(int memberCount) { this.memberCount = memberCount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
