/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EntityType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ChangelogEntity;
import com.facebook.business.cloudbridge.datamodels.configrepository.ChangelogEntityKey;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=ChangelogEntity.class)
public abstract class ChangelogEntity_ {
    public static final String VALUE = "value";
    public static final String TTL = "ttl";
    public static final String KEY = "key";
    public static volatile EntityType<ChangelogEntity> class_;
    public static volatile SingularAttribute<ChangelogEntity, String> value;
    public static volatile SingularAttribute<ChangelogEntity, Long> ttl;
    public static volatile SingularAttribute<ChangelogEntity, ChangelogEntityKey> key;
}

