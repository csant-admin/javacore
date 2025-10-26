package com.javacore.model.sequences;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "core_central_sequence")
public class CentralSequence {
    @Id
    @Column(name = "series_id", nullable = false)
    private int seriesId;
    private String userId;
    private String recentUserId;
    private int id;

    public CentralSequence() {}

     /**
     * Add Getters and Setters for SeriesId
     * @return int return the seriesId
     */
    public int getSeriesId() { return seriesId; }
    /**
     * @param seriesId the seriesId to set
     */
    public void setSeriesId(int seriesId) { this.seriesId = seriesId; }

    /**
     * Add Getters and Setters for UserId
     * @return String return the userId
     */
    public String getUserId() { return userId; }
    /**
     * @param userId the userId to set
     */
    public void setUserId(String userId) { this.userId = userId; }
    /**
     * Add Getters and Setters for RecentUserId
     * @return String return the recentUserId
     */
    public String getRecentUserId() { return recentUserId; }
    /**
     * @param recentUserId the recentUserId to set
     */
    public void setRecentUserId(String recentUserId) { this.recentUserId = recentUserId; }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    
}
