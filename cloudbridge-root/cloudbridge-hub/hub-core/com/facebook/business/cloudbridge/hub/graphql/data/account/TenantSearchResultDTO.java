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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantSearchResultDTO;", "", "id", "", "tenants", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "(Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTenants", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantSearchResultDTO {
    @NotNull
    private final String id;
    @NotNull
    private final List<TenantDTO> tenants;

    public TenantSearchResultDTO(@NotNull String id, @NotNull List<TenantDTO> tenants) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        this.id = id;
        this.tenants = tenants;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<TenantDTO> getTenants() {
        return this.tenants;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final List<TenantDTO> component2() {
        return this.tenants;
    }

    @NotNull
    public final TenantSearchResultDTO copy(@NotNull String id, @NotNull List<TenantDTO> tenants) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(tenants, (String)"tenants");
        return new TenantSearchResultDTO(id, tenants);
    }

    public static /* synthetic */ TenantSearchResultDTO copy$default(TenantSearchResultDTO tenantSearchResultDTO, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenantSearchResultDTO.id;
        }
        if ((n & 2) != 0) {
            list = tenantSearchResultDTO.tenants;
        }
        return tenantSearchResultDTO.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "TenantSearchResultDTO(id=" + this.id + ", tenants=" + this.tenants + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + ((Object)this.tenants).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantSearchResultDTO)) {
            return false;
        }
        TenantSearchResultDTO tenantSearchResultDTO = (TenantSearchResultDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)tenantSearchResultDTO.id)) {
            return false;
        }
        return Intrinsics.areEqual(this.tenants, tenantSearchResultDTO.tenants);
    }
}

