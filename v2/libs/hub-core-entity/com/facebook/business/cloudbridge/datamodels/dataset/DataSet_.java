/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.dataset;

import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=DataSet.class)
public abstract class DataSet_ {
    public static final String NAME = "name";
    public static final String BUSINESS_ID = "businessId";
    public static final String ID = "id";
    public static final String TYPE = "type";
    public static final String TENANT = "tenant";
    public static volatile SingularAttribute<DataSet, String> name;
    public static volatile SingularAttribute<DataSet, String> businessId;
    public static volatile SingularAttribute<DataSet, String> id;
    public static volatile SingularAttribute<DataSet, String> type;
    public static volatile EntityType<DataSet> class_;
    public static volatile SingularAttribute<DataSet, Tenant> tenant;
}

