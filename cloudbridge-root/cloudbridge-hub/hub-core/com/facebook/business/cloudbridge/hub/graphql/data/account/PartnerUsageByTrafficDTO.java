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

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageByTrafficDTO;", "", "totalEventsCount", "", "durationInHours", "", "lastUpdatedAt", "", "(JILjava/lang/String;)V", "getDurationInHours", "()I", "getLastUpdatedAt", "()Ljava/lang/String;", "getTotalEventsCount", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerUsageByTrafficDTO {
    private final long totalEventsCount;
    private final int durationInHours;
    @Nullable
    private final String lastUpdatedAt;

    public PartnerUsageByTrafficDTO(long totalEventsCount, int durationInHours, @Nullable String lastUpdatedAt) {
        this.totalEventsCount = totalEventsCount;
        this.durationInHours = durationInHours;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public /* synthetic */ PartnerUsageByTrafficDTO(long l, int n, String string, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            l = 0L;
        }
        if ((n2 & 2) != 0) {
            n = 0;
        }
        if ((n2 & 4) != 0) {
            string = null;
        }
        this(l, n, string);
    }

    public final long getTotalEventsCount() {
        return this.totalEventsCount;
    }

    public final int getDurationInHours() {
        return this.durationInHours;
    }

    @Nullable
    public final String getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final long component1() {
        return this.totalEventsCount;
    }

    public final int component2() {
        return this.durationInHours;
    }

    @Nullable
    public final String component3() {
        return this.lastUpdatedAt;
    }

    @NotNull
    public final PartnerUsageByTrafficDTO copy(long totalEventsCount, int durationInHours, @Nullable String lastUpdatedAt) {
        return new PartnerUsageByTrafficDTO(totalEventsCount, durationInHours, lastUpdatedAt);
    }

    public static /* synthetic */ PartnerUsageByTrafficDTO copy$default(PartnerUsageByTrafficDTO partnerUsageByTrafficDTO, long l, int n, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = partnerUsageByTrafficDTO.totalEventsCount;
        }
        if ((n2 & 2) != 0) {
            n = partnerUsageByTrafficDTO.durationInHours;
        }
        if ((n2 & 4) != 0) {
            string = partnerUsageByTrafficDTO.lastUpdatedAt;
        }
        return partnerUsageByTrafficDTO.copy(l, n, string);
    }

    @NotNull
    public String toString() {
        return "PartnerUsageByTrafficDTO(totalEventsCount=" + this.totalEventsCount + ", durationInHours=" + this.durationInHours + ", lastUpdatedAt=" + this.lastUpdatedAt + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.totalEventsCount);
        result2 = result2 * 31 + Integer.hashCode(this.durationInHours);
        result2 = result2 * 31 + (this.lastUpdatedAt == null ? 0 : this.lastUpdatedAt.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerUsageByTrafficDTO)) {
            return false;
        }
        PartnerUsageByTrafficDTO partnerUsageByTrafficDTO = (PartnerUsageByTrafficDTO)other;
        if (this.totalEventsCount != partnerUsageByTrafficDTO.totalEventsCount) {
            return false;
        }
        if (this.durationInHours != partnerUsageByTrafficDTO.durationInHours) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastUpdatedAt, (Object)partnerUsageByTrafficDTO.lastUpdatedAt);
    }

    public PartnerUsageByTrafficDTO() {
        this(0L, 0, null, 7, null);
    }
}

