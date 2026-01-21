/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Embeddable
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import com.facebook.business.cloudbridge.datamodels.configrepository.ConfigEntityKey;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class ChangelogEntityKey {
    private ConfigEntityKey changingKey;
    @Column(name="TIMESTAMP")
    private long timestamp;

    public ChangelogEntityKey() {
    }

    public ChangelogEntityKey(ConfigEntityKey changingKey, long timestamp) {
        this.changingKey = changingKey;
        this.timestamp = timestamp;
    }

    public ConfigEntityKey getChangingKey() {
        return this.changingKey;
    }

    public void setChangingKey(ConfigEntityKey changingKey) {
        this.changingKey = changingKey;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean equals(Object o) {
        if (!(o instanceof ChangelogEntityKey)) {
            return false;
        }
        ChangelogEntityKey that = (ChangelogEntityKey)o;
        return this.timestamp == that.timestamp && Objects.equals(this.changingKey, that.changingKey);
    }

    public int hashCode() {
        return Objects.hash(this.changingKey, this.timestamp);
    }
}

