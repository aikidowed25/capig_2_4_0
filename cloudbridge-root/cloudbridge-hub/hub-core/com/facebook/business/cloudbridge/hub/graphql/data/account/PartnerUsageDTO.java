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

import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerUsageByTrafficDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageDTO;", "", "partnerUsageByTraffic", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageByTrafficDTO;", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageByTrafficDTO;)V", "getPartnerUsageByTraffic", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageByTrafficDTO;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerUsageDTO {
    @Nullable
    private final PartnerUsageByTrafficDTO partnerUsageByTraffic;

    public PartnerUsageDTO(@Nullable PartnerUsageByTrafficDTO partnerUsageByTraffic) {
        this.partnerUsageByTraffic = partnerUsageByTraffic;
    }

    public /* synthetic */ PartnerUsageDTO(PartnerUsageByTrafficDTO partnerUsageByTrafficDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            partnerUsageByTrafficDTO = null;
        }
        this(partnerUsageByTrafficDTO);
    }

    @Nullable
    public final PartnerUsageByTrafficDTO getPartnerUsageByTraffic() {
        return this.partnerUsageByTraffic;
    }

    @Nullable
    public final PartnerUsageByTrafficDTO component1() {
        return this.partnerUsageByTraffic;
    }

    @NotNull
    public final PartnerUsageDTO copy(@Nullable PartnerUsageByTrafficDTO partnerUsageByTraffic) {
        return new PartnerUsageDTO(partnerUsageByTraffic);
    }

    public static /* synthetic */ PartnerUsageDTO copy$default(PartnerUsageDTO partnerUsageDTO, PartnerUsageByTrafficDTO partnerUsageByTrafficDTO, int n, Object object) {
        if ((n & 1) != 0) {
            partnerUsageByTrafficDTO = partnerUsageDTO.partnerUsageByTraffic;
        }
        return partnerUsageDTO.copy(partnerUsageByTrafficDTO);
    }

    @NotNull
    public String toString() {
        return "PartnerUsageDTO(partnerUsageByTraffic=" + this.partnerUsageByTraffic + ")";
    }

    public int hashCode() {
        return this.partnerUsageByTraffic == null ? 0 : this.partnerUsageByTraffic.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerUsageDTO)) {
            return false;
        }
        PartnerUsageDTO partnerUsageDTO = (PartnerUsageDTO)other;
        return Intrinsics.areEqual((Object)this.partnerUsageByTraffic, (Object)partnerUsageDTO.partnerUsageByTraffic);
    }

    public PartnerUsageDTO() {
        this(null, 1, null);
    }
}

