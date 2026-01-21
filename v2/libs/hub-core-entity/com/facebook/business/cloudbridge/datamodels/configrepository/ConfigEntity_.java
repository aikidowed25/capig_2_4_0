/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntity;
import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntityKey;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=ConfigEntity.class)
public abstract class ConfigEntity_ {
    public static final String VALUE = "value";
    public static final String TTL = "ttl";
    public static final String KEY = "key";
    public static volatile EntityType<ConfigEntity> class_;
    public static volatile SingularAttribute<ConfigEntity, String> value;
    public static volatile SingularAttribute<ConfigEntity, Long> ttl;
    public static volatile SingularAttribute<ConfigEntity, ConfigEntityKey> key;
}

