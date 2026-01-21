/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.config;

import com.facebook.business.cloudbridge.datamodels.config.ConfigEntry;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=ConfigEntry.class)
public abstract class ConfigEntry_ {
    public static final String VALUE = "value";
    public static final String KEY = "key";
    public static volatile EntityType<ConfigEntry> class_;
    public static volatile SingularAttribute<ConfigEntry, String> value;
    public static volatile SingularAttribute<ConfigEntry, String> key;
}

