/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package com.facebook.business.cloudbridge.datamodels.dataset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Date;

@JsonIgnoreProperties(ignoreUnknown=true)
public class DataSetUsage
implements Serializable {
    private static final long serialVersionUID = 3839088407395155862L;
    @JsonProperty(value="datasetId")
    private String datasetId;
    @JsonProperty(value="tenantId")
    private String tenantId;
    @JsonProperty(value="eventReceivedCount")
    private Long eventReceivedCount;
    @JsonProperty(value="eventPublishedSuccessCount")
    private Long eventPublishedSuccessCount;
    @JsonProperty(value="eventPublishErrorCount")
    private Long eventPublishErrorCount;
    @JsonProperty(value="eventPublishErrorCurrent")
    private Boolean eventPublishErrorCurrent;
    @JsonProperty(value="lastUpdatedAt")
    private Date lastUpdatedAt;

    public DataSetUsage() {
    }

    public DataSetUsage(String datasetId, String tenantId, Long eventReceivedCount, Long eventPublishedSuccessCount, Long eventPublishErrorCount, Boolean eventPublishErrorCurrent, Date lastUpdatedAt) {
        this.datasetId = datasetId;
        this.tenantId = tenantId;
        this.eventReceivedCount = eventReceivedCount;
        this.eventPublishedSuccessCount = eventPublishedSuccessCount;
        this.eventPublishErrorCount = eventPublishErrorCount;
        this.eventPublishErrorCurrent = eventPublishErrorCurrent;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public String getDatasetId() {
        return this.datasetId;
    }

    public void setDatasetId(String datasetId) {
        this.datasetId = datasetId;
    }

    public String getTenantId() {
        return this.tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public Long getEventReceivedCount() {
        return this.eventReceivedCount;
    }

    public void setEventReceivedCount(Long eventReceivedCount) {
        this.eventReceivedCount = eventReceivedCount;
    }

    public Long getEventPublishedSuccessCount() {
        return this.eventPublishedSuccessCount;
    }

    public void setEventPublishedSuccessCount(Long eventPublishedSuccessCount) {
        this.eventPublishedSuccessCount = eventPublishedSuccessCount;
    }

    public Long getEventPublishErrorCount() {
        return this.eventPublishErrorCount;
    }

    public void setEventPublishErrorCount(Long eventPublishErrorCount) {
        this.eventPublishErrorCount = eventPublishErrorCount;
    }

    public Boolean getEventPublishErrorCurrent() {
        return this.eventPublishErrorCurrent;
    }

    public void setEventPublishErrorCurrent(Boolean eventPublishErrorCurrent) {
        this.eventPublishErrorCurrent = eventPublishErrorCurrent;
    }

    public Date getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public void setLastUpdatedAt(Date lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }
}

