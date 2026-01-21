/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.config;

import com.facebook.business.cloudbridge.datamodels.config.ConfigEntryUpdate;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.util.Date;

@StaticMetamodel(value=ConfigEntryUpdate.class)
public abstract class ConfigEntryUpdate_ {
    public static final String ID = "id";
    public static final String KEY = "key";
    public static final String TIMESTAMP = "timestamp";
    public static volatile SingularAttribute<ConfigEntryUpdate, Long> id;
    public static volatile EntityType<ConfigEntryUpdate> class_;
    public static volatile SingularAttribute<ConfigEntryUpdate, String> key;
    public static volatile SingularAttribute<ConfigEntryUpdate, Date> timestamp;
}

