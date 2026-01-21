/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineTotalMetricsDTO;", "", "totalEventsReceived", "", "totalEventsPublished", "(JJ)V", "getTotalEventsPublished", "()J", "getTotalEventsReceived", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineTotalMetricsDTO {
    private final long totalEventsReceived;
    private final long totalEventsPublished;

    public PipelineTotalMetricsDTO(long totalEventsReceived, long totalEventsPublished) {
        this.totalEventsReceived = totalEventsReceived;
        this.totalEventsPublished = totalEventsPublished;
    }

    public /* synthetic */ PipelineTotalMetricsDTO(long l, long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = 0L;
        }
        if ((n & 2) != 0) {
            l2 = 0L;
        }
        this(l, l2);
    }

    public final long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    public final long getTotalEventsPublished() {
        return this.totalEventsPublished;
    }

    public final long component1() {
        return this.totalEventsReceived;
    }

    public final long component2() {
        return this.totalEventsPublished;
    }

    @NotNull
    public final PipelineTotalMetricsDTO copy(long totalEventsReceived, long totalEventsPublished) {
        return new PipelineTotalMetricsDTO(totalEventsReceived, totalEventsPublished);
    }

    public static /* synthetic */ PipelineTotalMetricsDTO copy$default(PipelineTotalMetricsDTO pipelineTotalMetricsDTO, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            l = pipelineTotalMetricsDTO.totalEventsReceived;
        }
        if ((n & 2) != 0) {
            l2 = pipelineTotalMetricsDTO.totalEventsPublished;
        }
        return pipelineTotalMetricsDTO.copy(l, l2);
    }

    @NotNull
    public String toString() {
        return "PipelineTotalMetricsDTO(totalEventsReceived=" + this.totalEventsReceived + ", totalEventsPublished=" + this.totalEventsPublished + ")";
    }

    public int hashCode() {
        int result = Long.hashCode(this.totalEventsReceived);
        result = result * 31 + Long.hashCode(this.totalEventsPublished);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineTotalMetricsDTO)) {
            return false;
        }
        PipelineTotalMetricsDTO pipelineTotalMetricsDTO = (PipelineTotalMetricsDTO)other;
        if (this.totalEventsReceived != pipelineTotalMetricsDTO.totalEventsReceived) {
            return false;
        }
        return this.totalEventsPublished == pipelineTotalMetricsDTO.totalEventsPublished;
    }

    public PipelineTotalMetricsDTO() {
        this(0L, 0L, 3, null);
    }
}

