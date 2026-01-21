/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.metamodel.EmbeddableType
 *  jakarta.persistence.metamodel.SingularAttribute
 *  jakarta.persistence.metamodel.StaticMetamodel
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntityKey;
import jakarta.persistence.metamodel.EmbeddableType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(value=ConfigEntityKey.class)
public abstract class ConfigEntityKey_ {
    public static final String SK = "sk";
    public static final String PK = "pk";
    public static volatile SingularAttribute<ConfigEntityKey, String> sk;
    public static volatile SingularAttribute<ConfigEntityKey, String> pk;
    public static volatile EmbeddableType<ConfigEntityKey> class_;
}

