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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantMutationResponse;", "", "tenant", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;)V", "getTenant", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantMutationResponse {
    @NotNull
    private final TenantDTO tenant;

    public TenantMutationResponse(@NotNull TenantDTO tenant) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        this.tenant = tenant;
    }

    @NotNull
    public final TenantDTO getTenant() {
        return this.tenant;
    }

    @NotNull
    public final TenantDTO component1() {
        return this.tenant;
    }

    @NotNull
    public final TenantMutationResponse copy(@NotNull TenantDTO tenant) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        return new TenantMutationResponse(tenant);
    }

    public static /* synthetic */ TenantMutationResponse copy$default(TenantMutationResponse tenantMutationResponse, TenantDTO tenantDTO, int n, Object object) {
        if ((n & 1) != 0) {
            tenantDTO = tenantMutationResponse.tenant;
        }
        return tenantMutationResponse.copy(tenantDTO);
    }

    @NotNull
    public String toString() {
        return "TenantMutationResponse(tenant=" + this.tenant + ")";
    }

    public int hashCode() {
        return this.tenant.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantMutationResponse)) {
            return false;
        }
        TenantMutationResponse tenantMutationResponse = (TenantMutationResponse)other;
        return Intrinsics.areEqual((Object)this.tenant, (Object)tenantMutationResponse.tenant);
    }
}

