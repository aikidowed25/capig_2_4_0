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
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ChangelogEntityKey;
import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.io.Serializable;

@Table(name="CHANGELOG_ENTITY")
@Entity
@Cacheable(value=false)
public class ChangelogEntity
implements Serializable {
    @EmbeddedId
    private ChangelogEntityKey key;
    @Lob
    @Column(name="CONFIG_VALUE", columnDefinition="LONGTEXT")
    private String value;
    @Column(name="TTL")
    private long ttl;

    public ChangelogEntity(ChangelogEntityKey key, String value, long ttl) {
        this.key = key;
        this.value = value;
        this.ttl = ttl;
    }

    public ChangelogEntity() {
    }

    public ChangelogEntityKey getKey() {
        return this.key;
    }

    public void setKey(ChangelogEntityKey key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public long getTtl() {
        return this.ttl;
    }

    public void setTtl(long ttl) {
        this.ttl = ttl;
    }
}

