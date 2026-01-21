/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Cacheable
 *  jakarta.persistence.Column
 *  jakarta.persistence.EmbeddedId
 *  jakarta.persistence.Entity
 *  jakarta.persistence.Lob
 *  jakarta.persistence.Table
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntityKey;
import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

@Table(name="CONFIG_ENTITY")
@Entity
@Cacheable(value=false)
public class ConfigEntity
implements Serializable {
    @EmbeddedId
    private ConfigEntityKey key;
    @Lob
    @Column(name="CONFIG_VALUE", columnDefinition="LONGTEXT")
    private String value;
    @Column(name="TTL")
    @Nullable
    private Long ttl;

    public ConfigEntity(ConfigEntityKey key, String value, @Nullable Long ttl) {
        this.key = key;
        this.value = value;
        this.ttl = ttl;
    }

    public ConfigEntity() {
    }

    public ConfigEntityKey getKey() {
        return this.key;
    }

    public void setKey(ConfigEntityKey key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Nullable
    public Long getTTL() {
        return this.ttl;
    }

    public void setTTL(@Nullable Long ttl) {
        this.ttl = ttl;
    }
}

