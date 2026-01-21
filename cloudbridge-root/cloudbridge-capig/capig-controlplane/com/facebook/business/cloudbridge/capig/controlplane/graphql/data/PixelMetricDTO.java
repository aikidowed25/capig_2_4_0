/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\r\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PixelMetricDTO;", "", "apiErrorCode", "", "totalEventsPublished", "", "lastPublished", "totalEventsReceived", "lastReceived", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getApiErrorCode", "()Ljava/lang/String;", "getLastPublished", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastReceived", "getTotalEventsPublished", "getTotalEventsReceived", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PixelMetricDTO;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PixelMetricDTO {
    @Nullable
    private final String apiErrorCode;
    @Nullable
    private final Long totalEventsPublished;
    @Nullable
    private final Long lastPublished;
    @Nullable
    private final Long totalEventsReceived;
    @Nullable
    private final Long lastReceived;

    public PixelMetricDTO(@Nullable String apiErrorCode, @Nullable Long totalEventsPublished, @Nullable Long lastPublished, @Nullable Long totalEventsReceived, @Nullable Long lastReceived) {
        this.apiErrorCode = apiErrorCode;
        this.totalEventsPublished = totalEventsPublished;
        this.lastPublished = lastPublished;
        this.totalEventsReceived = totalEventsReceived;
        this.lastReceived = lastReceived;
    }

    @Nullable
    public final String getApiErrorCode() {
        return this.apiErrorCode;
    }

    @Nullable
    public final Long getTotalEventsPublished() {
        return this.totalEventsPublished;
    }

    @Nullable
    public final Long getLastPublished() {
        return this.lastPublished;
    }

    @Nullable
    public final Long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    @Nullable
    public final Long getLastReceived() {
        return this.lastReceived;
    }

    @Nullable
    public final String component1() {
        return this.apiErrorCode;
    }

    @Nullable
    public final Long component2() {
        return this.totalEventsPublished;
    }

    @Nullable
    public final Long component3() {
        return this.lastPublished;
    }

    @Nullable
    public final Long component4() {
        return this.totalEventsReceived;
    }

    @Nullable
    public final Long component5() {
        return this.lastReceived;
    }

    @NotNull
    public final PixelMetricDTO copy(@Nullable String apiErrorCode, @Nullable Long totalEventsPublished, @Nullable Long lastPublished, @Nullable Long totalEventsReceived, @Nullable Long lastReceived) {
        return new PixelMetricDTO(apiErrorCode, totalEventsPublished, lastPublished, totalEventsReceived, lastReceived);
    }

    public static /* synthetic */ PixelMetricDTO copy$default(PixelMetricDTO pixelMetricDTO, String string, Long l, Long l2, Long l3, Long l4, int n, Object object) {
        if ((n & 1) != 0) {
            string = pixelMetricDTO.apiErrorCode;
        }
        if ((n & 2) != 0) {
            l = pixelMetricDTO.totalEventsPublished;
        }
        if ((n & 4) != 0) {
            l2 = pixelMetricDTO.lastPublished;
        }
        if ((n & 8) != 0) {
            l3 = pixelMetricDTO.totalEventsReceived;
        }
        if ((n & 0x10) != 0) {
            l4 = pixelMetricDTO.lastReceived;
        }
        return pixelMetricDTO.copy(string, l, l2, l3, l4);
    }

    @NotNull
    public String toString() {
        return "PixelMetricDTO(apiErrorCode=" + this.apiErrorCode + ", totalEventsPublished=" + this.totalEventsPublished + ", lastPublished=" + this.lastPublished + ", totalEventsReceived=" + this.totalEventsReceived + ", lastReceived=" + this.lastReceived + ")";
    }

    public int hashCode() {
        int result = this.apiErrorCode == null ? 0 : this.apiErrorCode.hashCode();
        result = result * 31 + (this.totalEventsPublished == null ? 0 : ((Object)this.totalEventsPublished).hashCode());
        result = result * 31 + (this.lastPublished == null ? 0 : ((Object)this.lastPublished).hashCode());
        result = result * 31 + (this.totalEventsReceived == null ? 0 : ((Object)this.totalEventsReceived).hashCode());
        result = result * 31 + (this.lastReceived == null ? 0 : ((Object)this.lastReceived).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelMetricDTO)) {
            return false;
        }
        PixelMetricDTO pixelMetricDTO = (PixelMetricDTO)other;
        if (!Intrinsics.areEqual((Object)this.apiErrorCode, (Object)pixelMetricDTO.apiErrorCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalEventsPublished, (Object)pixelMetricDTO.totalEventsPublished)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPublished, (Object)pixelMetricDTO.lastPublished)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalEventsReceived, (Object)pixelMetricDTO.totalEventsReceived)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastReceived, (Object)pixelMetricDTO.lastReceived);
    }
}

