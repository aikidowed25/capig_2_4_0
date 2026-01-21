/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsAccountStatusByPixelDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountStatusDTO;", "", "totalAccountsNotOn1pDomain", "", "tenantsAccountStatusByPixel", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountStatusByPixelDTO;", "(ILcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountStatusByPixelDTO;)V", "getTenantsAccountStatusByPixel", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountStatusByPixelDTO;", "getTotalAccountsNotOn1pDomain", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantsAccountStatusDTO {
    private final int totalAccountsNotOn1pDomain;
    @Nullable
    private final TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixel;

    public TenantsAccountStatusDTO(int totalAccountsNotOn1pDomain, @Nullable TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixel) {
        this.totalAccountsNotOn1pDomain = totalAccountsNotOn1pDomain;
        this.tenantsAccountStatusByPixel = tenantsAccountStatusByPixel;
    }

    public /* synthetic */ TenantsAccountStatusDTO(int n, TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixelDTO, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            n = 0;
        }
        if ((n2 & 2) != 0) {
            tenantsAccountStatusByPixelDTO = null;
        }
        this(n, tenantsAccountStatusByPixelDTO);
    }

    public final int getTotalAccountsNotOn1pDomain() {
        return this.totalAccountsNotOn1pDomain;
    }

    @Nullable
    public final TenantsAccountStatusByPixelDTO getTenantsAccountStatusByPixel() {
        return this.tenantsAccountStatusByPixel;
    }

    public final int component1() {
        return this.totalAccountsNotOn1pDomain;
    }

    @Nullable
    public final TenantsAccountStatusByPixelDTO component2() {
        return this.tenantsAccountStatusByPixel;
    }

    @NotNull
    public final TenantsAccountStatusDTO copy(int totalAccountsNotOn1pDomain, @Nullable TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixel) {
        return new TenantsAccountStatusDTO(totalAccountsNotOn1pDomain, tenantsAccountStatusByPixel);
    }

    public static /* synthetic */ TenantsAccountStatusDTO copy$default(TenantsAccountStatusDTO tenantsAccountStatusDTO, int n, TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixelDTO, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = tenantsAccountStatusDTO.totalAccountsNotOn1pDomain;
        }
        if ((n2 & 2) != 0) {
            tenantsAccountStatusByPixelDTO = tenantsAccountStatusDTO.tenantsAccountStatusByPixel;
        }
        return tenantsAccountStatusDTO.copy(n, tenantsAccountStatusByPixelDTO);
    }

    @NotNull
    public String toString() {
        return "TenantsAccountStatusDTO(totalAccountsNotOn1pDomain=" + this.totalAccountsNotOn1pDomain + ", tenantsAccountStatusByPixel=" + this.tenantsAccountStatusByPixel + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.totalAccountsNotOn1pDomain);
        result2 = result2 * 31 + (this.tenantsAccountStatusByPixel == null ? 0 : this.tenantsAccountStatusByPixel.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantsAccountStatusDTO)) {
            return false;
        }
        TenantsAccountStatusDTO tenantsAccountStatusDTO = (TenantsAccountStatusDTO)other;
        if (this.totalAccountsNotOn1pDomain != tenantsAccountStatusDTO.totalAccountsNotOn1pDomain) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenantsAccountStatusByPixel, (Object)tenantsAccountStatusDTO.tenantsAccountStatusByPixel);
    }

    public TenantsAccountStatusDTO() {
        this(0, null, 3, null);
    }
}

