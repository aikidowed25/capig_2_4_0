/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Cacheable
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.Id
 *  jakarta.persistence.Lob
 *  jakarta.persistence.Table
 */
package com.facebook.business.cloudbridge.datamodels.config;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.io.Serializable;

@Table(name="CONFIG_ENTRY")
@Entity
@Cacheable(value=false)
public class ConfigEntry
implements Serializable {
    @Id
    @Column(name="CONFIG_KEY")
    private String key;
    @Lob
    @Column(name="CONFIG_VALUE", columnDefinition="LONGTEXT")
    private String value;

    public ConfigEntry(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public ConfigEntry() {
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

