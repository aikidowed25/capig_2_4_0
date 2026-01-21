/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;", "", "userData", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;", "tenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;)V", "getTenant", "()Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "getUserData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class HubTenantData {
    @NotNull
    private final List<UserData> userData;
    @NotNull
    private final Tenant tenant;

    public HubTenantData(@JsonProperty(value="USER_DATA") @NotNull List<UserData> userData, @JsonProperty(value="TENANT") @NotNull Tenant tenant) {
        Intrinsics.checkNotNullParameter(userData, (String)"userData");
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        this.userData = userData;
        this.tenant = tenant;
    }

    public /* synthetic */ HubTenantData(List list, Tenant tenant, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(list, tenant);
    }

    @NotNull
    public final List<UserData> getUserData() {
        return this.userData;
    }

    @NotNull
    public final Tenant getTenant() {
        return this.tenant;
    }

    @NotNull
    public final List<UserData> component1() {
        return this.userData;
    }

    @NotNull
    public final Tenant component2() {
        return this.tenant;
    }

    @NotNull
    public final HubTenantData copy(@JsonProperty(value="USER_DATA") @NotNull List<UserData> userData, @JsonProperty(value="TENANT") @NotNull Tenant tenant) {
        Intrinsics.checkNotNullParameter(userData, (String)"userData");
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        return new HubTenantData(userData, tenant);
    }

    public static /* synthetic */ HubTenantData copy$default(HubTenantData hubTenantData, List list, Tenant tenant, int n, Object object) {
        if ((n & 1) != 0) {
            list = hubTenantData.userData;
        }
        if ((n & 2) != 0) {
            tenant = hubTenantData.tenant;
        }
        return hubTenantData.copy(list, tenant);
    }

    @NotNull
    public String toString() {
        return "HubTenantData(userData=" + this.userData + ", tenant=" + this.tenant + ")";
    }

    public int hashCode() {
        int result = ((Object)this.userData).hashCode();
        result = result * 31 + this.tenant.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubTenantData)) {
            return false;
        }
        HubTenantData hubTenantData = (HubTenantData)other;
        if (!Intrinsics.areEqual(this.userData, hubTenantData.userData)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenant, (Object)hubTenantData.tenant);
    }
}

