/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantPaginationDTO;", "", "id", "", "tenants", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "totalCount", "", "(Ljava/lang/String;Ljava/util/List;I)V", "getId", "()Ljava/lang/String;", "getTenants", "()Ljava/util/List;", "getTotalCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantPaginationDTO {
    @NotNull
    private final String id;
    @NotNull
    private final List<TenantDTO> tenants;
    private final int totalCount;

    public TenantPaginationDTO(@NotNull String id, @NotNull List<TenantDTO> tenants, int totalCount) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        this.id = id;
        this.tenants = tenants;
        this.totalCount = totalCount;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<TenantDTO> getTenants() {
        return this.tenants;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final List<TenantDTO> component2() {
        return this.tenants;
    }

    public final int component3() {
        return this.totalCount;
    }

    @NotNull
    public final TenantPaginationDTO copy(@NotNull String id, @NotNull List<TenantDTO> tenants, int totalCount) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        return new TenantPaginationDTO(id, tenants, totalCount);
    }

    public static /* synthetic */ TenantPaginationDTO copy$default(TenantPaginationDTO tenantPaginationDTO, String string, List list, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = tenantPaginationDTO.id;
        }
        if ((n2 & 2) != 0) {
            list = tenantPaginationDTO.tenants;
        }
        if ((n2 & 4) != 0) {
            n = tenantPaginationDTO.totalCount;
        }
        return tenantPaginationDTO.copy(string, list, n);
    }

    @NotNull
    public String toString() {
        return "TenantPaginationDTO(id=" + this.id + ", tenants=" + this.tenants + ", totalCount=" + this.totalCount + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + ((Object)this.tenants).hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.totalCount);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantPaginationDTO)) {
            return false;
        }
        TenantPaginationDTO tenantPaginationDTO = (TenantPaginationDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)tenantPaginationDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tenants, tenantPaginationDTO.tenants)) {
            return false;
        }
        return this.totalCount == tenantPaginationDTO.totalCount;
    }
}

