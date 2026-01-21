/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EmbeddableType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ChangelogEntityKey;
import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntityKey;
import jakarta.persistence.metamodel.EmbeddableType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=ChangelogEntityKey.class)
public abstract class ChangelogEntityKey_ {
    public static final String CHANGING_KEY = "changingKey";
    public static final String TIMESTAMP = "timestamp";
    public static volatile SingularAttribute<ChangelogEntityKey, ConfigEntityKey> changingKey;
    public static volatile EmbeddableType<ChangelogEntityKey> class_;
    public static volatile SingularAttribute<ChangelogEntityKey, Long> timestamp;
}

