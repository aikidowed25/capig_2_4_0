/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantData;", "", "hubTenantData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;", "capigTenantData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;)V", "getCapigTenantData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "getHubTenantData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class TenantData {
    @NotNull
    private final HubTenantData hubTenantData;
    @NotNull
    private final CapigTenantData capigTenantData;

    public TenantData(@JsonProperty(value="HUB_TENANT_DATA") @NotNull HubTenantData hubTenantData, @JsonProperty(value="CAPIG_TENANT_DATA") @NotNull CapigTenantData capigTenantData) {
        Intrinsics.checkNotNullParameter((Object)hubTenantData, (String)"hubTenantData");
        Intrinsics.checkNotNullParameter((Object)capigTenantData, (String)"capigTenantData");
        this.hubTenantData = hubTenantData;
        this.capigTenantData = capigTenantData;
    }

    @NotNull
    public final HubTenantData getHubTenantData() {
        return this.hubTenantData;
    }

    @NotNull
    public final CapigTenantData getCapigTenantData() {
        return this.capigTenantData;
    }

    @NotNull
    public final HubTenantData component1() {
        return this.hubTenantData;
    }

    @NotNull
    public final CapigTenantData component2() {
        return this.capigTenantData;
    }

    @NotNull
    public final TenantData copy(@JsonProperty(value="HUB_TENANT_DATA") @NotNull HubTenantData hubTenantData, @JsonProperty(value="CAPIG_TENANT_DATA") @NotNull CapigTenantData capigTenantData) {
        Intrinsics.checkNotNullParameter((Object)hubTenantData, (String)"hubTenantData");
        Intrinsics.checkNotNullParameter((Object)capigTenantData, (String)"capigTenantData");
        return new TenantData(hubTenantData, capigTenantData);
    }

    public static /* synthetic */ TenantData copy$default(TenantData tenantData, HubTenantData hubTenantData, CapigTenantData capigTenantData, int n, Object object) {
        if ((n & 1) != 0) {
            hubTenantData = tenantData.hubTenantData;
        }
        if ((n & 2) != 0) {
            capigTenantData = tenantData.capigTenantData;
        }
        return tenantData.copy(hubTenantData, capigTenantData);
    }

    @NotNull
    public String toString() {
        return "TenantData(hubTenantData=" + this.hubTenantData + ", capigTenantData=" + this.capigTenantData + ")";
    }

    public int hashCode() {
        int result = this.hubTenantData.hashCode();
        result = result * 31 + this.capigTenantData.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantData)) {
            return false;
        }
        TenantData tenantData = (TenantData)other;
        if (!Intrinsics.areEqual((Object)this.hubTenantData, (Object)tenantData.hubTenantData)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.capigTenantData, (Object)tenantData.capigTenantData);
    }
}

