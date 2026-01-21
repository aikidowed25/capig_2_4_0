/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  jakarta.persistence.Cacheable
 *  jakarta.persistence.CascadeType
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Index
 *  jakarta.persistence.OneToMany
 *  jakarta.persistence.Table
 *  org.hibernate.annotations.Cache
 *  org.hibernate.annotations.CacheConcurrencyStrategy
 *  org.hibernate.annotations.Filter
 *  org.hibernate.annotations.FilterDef
 *  org.hibernate.annotations.ParamDef
 */
package com.facebook.business.cloudbridge.datamodels.tenant;

import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Cacheable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@FilterDef(name="allPartnerAllowedTenants", parameters={@ParamDef(name="canPartnerManage", type=Boolean.class)})
@Filter(name="allPartnerAllowedTenants", condition="CAN_PARTNER_MANAGE = :canPartnerManage")
@Table(name="TENANT", indexes={@Index(columnList="ID"), @Index(columnList="NAME"), @Index(columnList="STATUS")})
@Entity
@Cacheable
@Cache(usage=CacheConcurrencyStrategy.NONSTRICT_READ_WRITE)
@JsonIgnoreProperties(ignoreUnknown=true)
public class Tenant
implements Serializable {
    public static final String ALL_PARTNER_ALLOWED_FILTER = "allPartnerAllowedTenants";
    public static final String ALL_PARTNER_ALLOWED_PARAMETER = "canPartnerManage";
    private static final long serialVersionUID = -6797209729822571049L;
    @Id
    @Column(name="ID", nullable=false)
    @JsonProperty(value="id")
    private String id;
    @Column(name="NAME", nullable=false)
    @JsonProperty(value="name")
    private String name;
    @Column(name="STATUS", nullable=false)
    @JsonProperty(value="status")
    private int status;
    @Column(name="CAN_PARTNER_MANAGE")
    @JsonProperty(value="canPartnerManage")
    private boolean canPartnerManage;
    @Column(name="IS_SGW_TERMS_ACCEPTED")
    @JsonProperty(value="isSGWTermsAccepted")
    private Boolean isSGWTermsAccepted = false;
    @OneToMany(fetch=FetchType.EAGER, mappedBy="tenant", cascade={CascadeType.ALL})
    @JsonProperty(value="dataSets")
    private List<DataSet> dataSets = new ArrayList<DataSet>();
    @OneToMany(fetch=FetchType.EAGER, mappedBy="tenant", cascade={CascadeType.ALL})
    @JsonProperty(value="ingressDomains")
    private List<TenantIngressDomain> ingressDomains = new ArrayList<TenantIngressDomain>();

    public Tenant(String id, String name, int status, boolean canPartnerManage, boolean isSGWTermsAccepted) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.canPartnerManage = canPartnerManage;
        this.isSGWTermsAccepted = isSGWTermsAccepted;
    }

    Tenant() {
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

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public boolean getCanPartnerManage() {
        return this.canPartnerManage;
    }

    public void setCanPartnerManage(boolean canPartnerManage) {
        this.canPartnerManage = canPartnerManage;
    }

    public boolean getIsSGWTermsAccepted() {
        return this.isSGWTermsAccepted != null && this.isSGWTermsAccepted != false;
    }

    public void setIsSGWTermsAccepted(boolean isSGWTermsAccepted) {
        this.isSGWTermsAccepted = isSGWTermsAccepted;
    }

    public List<DataSet> getDataSets() {
        return this.dataSets;
    }

    public void setDataSets(List<DataSet> dataSets) {
        this.dataSets = new ArrayList<DataSet>(dataSets);
    }

    public List<TenantIngressDomain> getIngressDomains() {
        return this.ingressDomains;
    }

    public void setIngressDomains(List<TenantIngressDomain> ingressDomains) {
        this.ingressDomains = ingressDomains;
    }
}

