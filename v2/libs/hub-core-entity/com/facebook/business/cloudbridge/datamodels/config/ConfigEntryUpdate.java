/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Cacheable
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Table
 *  jakarta.persistence.Temporal
 *  jakarta.persistence.TemporalType
 */
package com.facebook.business.cloudbridge.datamodels.config;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

@Table(name="CONFIG_ENTRY_UPDATE")
@Entity
@Cacheable(value=false)
public class ConfigEntryUpdate
implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ID", nullable=false)
    private long id;
    @Column(name="CONFIG_KEY", nullable=false)
    private String key;
    @Column(name="TIMESTAMP", nullable=false)
    @Temporal(value=TemporalType.TIMESTAMP)
    private Date timestamp;

    public ConfigEntryUpdate(String key, Date timestamp) {
        this.key = key;
        this.timestamp = timestamp;
    }

    public ConfigEntryUpdate() {
    }

    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}

