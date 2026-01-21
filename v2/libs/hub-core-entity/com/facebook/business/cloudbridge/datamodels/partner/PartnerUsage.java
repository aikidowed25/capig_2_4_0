/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package com.facebook.business.cloudbridge.datamodels.partner;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Date;

@JsonIgnoreProperties(ignoreUnknown=true)
public class PartnerUsage
implements Serializable {
    private static final long serialVersionUID = 23438032498324578L;
    @JsonProperty(value="partnerId")
    private String partnerId;
    @JsonProperty(value="totalReceivedCount")
    private Long totalReceivedCount;
    @JsonProperty(value="lastUpdatedAt")
    private Date lastUpdatedAt;
    @JsonProperty(value="dataSetsNotPublishingToMeta")
    private Integer dataSetsNotPublishingToMeta;
    @JsonProperty(value="dataSetsNotPublishingToCloudBridge")
    private Integer dataSetsNotPublishingToCloudBridge;
    @JsonProperty(value="totalPipelineCount")
    private Integer totalPipelineCount;

    public PartnerUsage() {
    }

    public PartnerUsage(String partnerId, Long totalReceivedCount, Date lastUpdatedAt) {
        this.partnerId = partnerId;
        this.totalReceivedCount = totalReceivedCount;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public String getPartnerId() {
        return this.partnerId;
    }

    public void setPartnerId(String partnerId) {
        this.partnerId = partnerId;
    }

    public Long getTotalReceivedCount() {
        return this.totalReceivedCount;
    }

    public void setTotalReceivedCount(Long totalReceivedCount) {
        this.totalReceivedCount = totalReceivedCount;
    }

    public Date getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public void setLastUpdatedAt(Date lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public Integer getDataSetsNotPublishingToMeta() {
        return this.dataSetsNotPublishingToMeta;
    }

    public void setDataSetsNotPublishingToMeta(Integer dataSetsNotPublishingToMeta) {
        this.dataSetsNotPublishingToMeta = dataSetsNotPublishingToMeta;
    }

    public Integer getDataSetsNotPublishingToCloudBridge() {
        return this.dataSetsNotPublishingToCloudBridge;
    }

    public void setDataSetsNotPublishingToCloudBridge(Integer dataSetsNotPublishingToCloudBridge) {
        this.dataSetsNotPublishingToCloudBridge = dataSetsNotPublishingToCloudBridge;
    }

    public Integer getTotalPipelineCount() {
        return this.totalPipelineCount;
    }

    public void setTotalPipelineCount(Integer totalPipelineCount) {
        this.totalPipelineCount = totalPipelineCount;
    }
}

