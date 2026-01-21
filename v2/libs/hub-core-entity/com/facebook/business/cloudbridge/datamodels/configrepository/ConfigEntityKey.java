/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Embeddable
 */
package com.facebook.business.cloudbridge.datamodels.configrepository;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class ConfigEntityKey {
    @Column(name="PK")
    private String pk;
    @Column(name="SK")
    private String sk;

    public ConfigEntityKey() {
    }

    public ConfigEntityKey(String pk, String sk) {
        this.pk = pk;
        this.sk = sk;
    }

    public String getPk() {
        return this.pk;
    }

    public void setPk(String pk) {
        this.pk = pk;
    }

    public String getSk() {
        return this.sk;
    }

    public void setSk(String sk) {
        this.sk = sk;
    }

    public boolean equals(Object o) {
        if (!(o instanceof ConfigEntityKey)) {
            return false;
        }
        ConfigEntityKey that = (ConfigEntityKey)o;
        return Objects.equals(this.pk, that.pk) && Objects.equals(this.sk, that.sk);
    }

    public int hashCode() {
        return Objects.hash(this.pk, this.sk);
    }
}

