/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\b\u0010\r\u001a\u00020\u000eH\u0017J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u000eH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerMigrationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "partnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;)V", "getPartnerData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "component1", "copy", "equals", "", "other", "", "getKey", "", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class PartnerMigrationConfig
extends BaseConfigObject {
    @Nullable
    private final PartnerData partnerData;

    public PartnerMigrationConfig(@JsonProperty(value="PARTNER_DATA") @Nullable PartnerData partnerData) {
        this.partnerData = partnerData;
    }

    @Nullable
    public final PartnerData getPartnerData() {
        return this.partnerData;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "PARTNER_MIGRATION_CONFIG";
    }

    @Nullable
    public final PartnerData component1() {
        return this.partnerData;
    }

    @NotNull
    public final PartnerMigrationConfig copy(@JsonProperty(value="PARTNER_DATA") @Nullable PartnerData partnerData) {
        return new PartnerMigrationConfig(partnerData);
    }

    public static /* synthetic */ PartnerMigrationConfig copy$default(PartnerMigrationConfig partnerMigrationConfig, PartnerData partnerData, int n, Object object) {
        if ((n & 1) != 0) {
            partnerData = partnerMigrationConfig.partnerData;
        }
        return partnerMigrationConfig.copy(partnerData);
    }

    @NotNull
    public String toString() {
        return "PartnerMigrationConfig(partnerData=" + this.partnerData + ")";
    }

    public int hashCode() {
        return this.partnerData == null ? 0 : this.partnerData.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerMigrationConfig)) {
            return false;
        }
        PartnerMigrationConfig partnerMigrationConfig = (PartnerMigrationConfig)((Object)other);
        return Intrinsics.areEqual((Object)this.partnerData, (Object)partnerMigrationConfig.partnerData);
    }
}

