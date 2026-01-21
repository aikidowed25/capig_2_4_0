/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package com.facebook.business.cloudbridge.datamodels.healthcheck;

import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Date;

@JsonIgnoreProperties(ignoreUnknown=true)
public class DataSetHealthCheck
implements Serializable {
    private static final long serialVersionUID = 3839088407395155968L;
    @JsonProperty(value="dataSetId")
    private String dataSetId;
    @JsonProperty(value="tenantId")
    private String tenantId;
    @JsonProperty(value="ruleName")
    private HealthCheckRuleName ruleName;
    @JsonProperty(value="status")
    private HealthCheckStatus status;
    @JsonProperty(value="details")
    private String details;
    @JsonProperty(value="lastUpdatedAt")
    private Date lastUpdatedAt;

    public DataSetHealthCheck() {
    }

    public DataSetHealthCheck(String dataSetId, String tenantId, HealthCheckRuleName ruleName, HealthCheckStatus status, String details, Date lastUpdatedAt) {
        this.dataSetId = dataSetId;
        this.tenantId = tenantId;
        this.ruleName = ruleName;
        this.status = status;
        this.details = details;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public String getDataSetId() {
        return this.dataSetId;
    }

    public void setDataSetId(String dataSetId) {
        this.dataSetId = dataSetId;
    }

    public String getTenantId() {
        return this.tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public HealthCheckRuleName getRuleName() {
        return this.ruleName;
    }

    public void setRuleName(HealthCheckRuleName ruleName) {
        this.ruleName = ruleName;
    }

    public HealthCheckStatus getStatus() {
        return this.status;
    }

    public void setStatus(HealthCheckStatus status) {
        this.status = status;
    }

    public String getDetails() {
        return this.details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Date getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public void setLastUpdatedAt(Date lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }
}

