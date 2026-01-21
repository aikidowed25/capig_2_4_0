/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.config;

import com.facebook.business.cloudbridge.hub.graphql.data.config.TenantCacheItemDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/config/TenantCacheResultDTO;", "", "tenants", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/config/TenantCacheItemDTO;", "totalCount", "", "(Ljava/util/List;I)V", "getTenants", "()Ljava/util/List;", "getTotalCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantCacheResultDTO {
    @NotNull
    private final List<TenantCacheItemDTO> tenants;
    private final int totalCount;

    public TenantCacheResultDTO(@NotNull List<TenantCacheItemDTO> tenants, int totalCount) {
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        this.tenants = tenants;
        this.totalCount = totalCount;
    }

    @NotNull
    public final List<TenantCacheItemDTO> getTenants() {
        return this.tenants;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final List<TenantCacheItemDTO> component1() {
        return this.tenants;
    }

    public final int component2() {
        return this.totalCount;
    }

    @NotNull
    public final TenantCacheResultDTO copy(@NotNull List<TenantCacheItemDTO> tenants, int totalCount) {
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        return new TenantCacheResultDTO(tenants, totalCount);
    }

    public static /* synthetic */ TenantCacheResultDTO copy$default(TenantCacheResultDTO tenantCacheResultDTO, List list, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            list = tenantCacheResultDTO.tenants;
        }
        if ((n2 & 2) != 0) {
            n = tenantCacheResultDTO.totalCount;
        }
        return tenantCacheResultDTO.copy(list, n);
    }

    @NotNull
    public String toString() {
        return "TenantCacheResultDTO(tenants=" + this.tenants + ", totalCount=" + this.totalCount + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.tenants).hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.totalCount);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantCacheResultDTO)) {
            return false;
        }
        TenantCacheResultDTO tenantCacheResultDTO = (TenantCacheResultDTO)other;
        if (!Intrinsics.areEqual(this.tenants, tenantCacheResultDTO.tenants)) {
            return false;
        }
        return this.totalCount == tenantCacheResultDTO.totalCount;
    }
}

