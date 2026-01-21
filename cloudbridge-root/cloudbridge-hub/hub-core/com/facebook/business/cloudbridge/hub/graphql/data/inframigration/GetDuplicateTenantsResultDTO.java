/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.inframigration;

import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/GetDuplicateTenantsResultDTO;", "", "tenants", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "(Ljava/util/List;)V", "getTenants", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GetDuplicateTenantsResultDTO {
    @NotNull
    private final List<TenantDTO> tenants;

    public GetDuplicateTenantsResultDTO(@NotNull List<TenantDTO> tenants) {
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        this.tenants = tenants;
    }

    @NotNull
    public final List<TenantDTO> getTenants() {
        return this.tenants;
    }

    @NotNull
    public final List<TenantDTO> component1() {
        return this.tenants;
    }

    @NotNull
    public final GetDuplicateTenantsResultDTO copy(@NotNull List<TenantDTO> tenants) {
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        return new GetDuplicateTenantsResultDTO(tenants);
    }

    public static /* synthetic */ GetDuplicateTenantsResultDTO copy$default(GetDuplicateTenantsResultDTO getDuplicateTenantsResultDTO, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = getDuplicateTenantsResultDTO.tenants;
        }
        return getDuplicateTenantsResultDTO.copy(list);
    }

    @NotNull
    public String toString() {
        return "GetDuplicateTenantsResultDTO(tenants=" + this.tenants + ")";
    }

    public int hashCode() {
        return ((Object)this.tenants).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetDuplicateTenantsResultDTO)) {
            return false;
        }
        GetDuplicateTenantsResultDTO getDuplicateTenantsResultDTO = (GetDuplicateTenantsResultDTO)other;
        return Intrinsics.areEqual(this.tenants, getDuplicateTenantsResultDTO.tenants);
    }
}

