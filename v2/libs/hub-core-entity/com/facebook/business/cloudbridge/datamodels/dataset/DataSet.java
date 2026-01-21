/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  jakarta.persistence.Cacheable
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  org.hibernate.annotations.Cache
 *  org.hibernate.annotations.CacheConcurrencyStrategy
 */
package com.facebook.business.cloudbridge.datamodels.dataset;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Table(name="DATASET")
@Entity
@Cacheable
@Cache(usage=CacheConcurrencyStrategy.NONSTRICT_READ_WRITE)
@JsonIgnoreProperties(ignoreUnknown=true)
public class DataSet
implements Serializable {
    private static final long serialVersionUID = 1743808069242183578L;
    @Id
    @Column(name="ID", nullable=false)
    @JsonProperty(value="id")
    private String id;
    @Column(name="NAME", nullable=false)
    @JsonProperty(value="name")
    private String name;
    @Column(name="BUSINESS_ID", nullable=false)
    @JsonProperty(value="businessId")
    private String businessId;
    @Column(name="TYPE", nullable=false)
    @JsonProperty(value="type")
    private String type;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="TENANT_ID", referencedColumnName="ID", nullable=false)
    @JsonProperty(value="tenant")
    private Tenant tenant;

    public DataSet(String id, String name, String businessId, String type, Tenant tenant) {
        this.id = id;
        this.name = name;
        this.businessId = businessId;
        this.type = type;
        this.tenant = tenant;
    }

    DataSet() {
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBusinessId() {
        return this.businessId;
    }

    public void setBusinessId(String businessId) {
        this.businessId = businessId;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Tenant getTenant() {
        return this.tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }
}

