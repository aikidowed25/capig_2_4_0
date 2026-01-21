/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 */
package com.facebook.business.cloudbridge.datamodels.tenant;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;

@Table(name="TENANT_INGRESS_DOMAIN")
@Entity
@JsonIgnoreProperties(ignoreUnknown=true)
public class TenantIngressDomain
implements Serializable {
    private static final long serialVersionUID = 6683111533452065735L;
    @Column(name="CERTIFICATE_IDENTIFIER")
    @JsonProperty(value="certificateIdentifier")
    private String certificateIdentifier;
    @Column(name="DOMAIN_MANAGE_STATUS")
    @JsonProperty(value="domainManageStatus")
    private String domainManageStatus;
    @Column(name="INGRESS_DOMAIN", nullable=false)
    @JsonProperty(value="ingressDomain")
    private String ingressDomain;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="TENANT_ID", referencedColumnName="ID", nullable=false)
    @JsonProperty(value="tenant")
    private Tenant tenant;
    @Id
    @Column(name="ID")
    @GeneratedValue(strategy=GenerationType.AUTO)
    @JsonProperty(value="id")
    private int id;

    public TenantIngressDomain(String ingressDomain, Tenant tenant) {
        this.ingressDomain = ingressDomain;
        this.tenant = tenant;
    }

    public TenantIngressDomain(String ingressDomain, Tenant tenant, String certificateIdentifier, String domainManageStatus) {
        this.ingressDomain = ingressDomain;
        this.tenant = tenant;
        this.certificateIdentifier = certificateIdentifier;
        this.domainManageStatus = domainManageStatus;
    }

    TenantIngressDomain() {
    }

    public String getIngressDomain() {
        return this.ingressDomain;
    }

    public void setIngressDomain(String ingressDomain) {
        this.ingressDomain = ingressDomain;
    }

    public Tenant getTenant() {
        return this.tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCertificateIdentifier() {
        return this.certificateIdentifier;
    }

    public void setCertificateIdentifier(String certificateIdentifier) {
        this.certificateIdentifier = certificateIdentifier;
    }

    public String getDomainManageStatus() {
        return this.domainManageStatus;
    }

    public void setDomainManageStatus(String domainManageStatus) {
        this.domainManageStatus = domainManageStatus;
    }
}

