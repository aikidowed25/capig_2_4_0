/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.tenant;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=TenantIngressDomain.class)
public abstract class TenantIngressDomain_ {
    public static final String DOMAIN_MANAGE_STATUS = "domainManageStatus";
    public static final String CERTIFICATE_IDENTIFIER = "certificateIdentifier";
    public static final String ID = "id";
    public static final String INGRESS_DOMAIN = "ingressDomain";
    public static final String TENANT = "tenant";
    public static volatile SingularAttribute<TenantIngressDomain, String> domainManageStatus;
    public static volatile SingularAttribute<TenantIngressDomain, String> certificateIdentifier;
    public static volatile SingularAttribute<TenantIngressDomain, Integer> id;
    public static volatile EntityType<TenantIngressDomain> class_;
    public static volatile SingularAttribute<TenantIngressDomain, String> ingressDomain;
    public static volatile SingularAttribute<TenantIngressDomain, Tenant> tenant;
}

