/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.ListAttribute
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.tenant;

import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=Tenant.class)
public abstract class Tenant_ {
    public static final String CAN_PARTNER_MANAGE = "canPartnerManage";
    public static final String IS_SG_WTERMS_ACCEPTED = "isSGWTermsAccepted";
    public static final String NAME = "name";
    public static final String FILTER_ALL_PARTNER_ALLOWED_TENANTS = "allPartnerAllowedTenants";
    public static final String DATA_SETS = "dataSets";
    public static final String INGRESS_DOMAINS = "ingressDomains";
    public static final String ID = "id";
    public static final String STATUS = "status";
    public static volatile SingularAttribute<Tenant, Boolean> canPartnerManage;
    public static volatile SingularAttribute<Tenant, Boolean> isSGWTermsAccepted;
    public static volatile SingularAttribute<Tenant, String> name;
    public static volatile ListAttribute<Tenant, DataSet> dataSets;
    public static volatile ListAttribute<Tenant, TenantIngressDomain> ingressDomains;
    public static volatile SingularAttribute<Tenant, String> id;
    public static volatile EntityType<Tenant> class_;
    public static volatile SingularAttribute<Tenant, Integer> status;
}

