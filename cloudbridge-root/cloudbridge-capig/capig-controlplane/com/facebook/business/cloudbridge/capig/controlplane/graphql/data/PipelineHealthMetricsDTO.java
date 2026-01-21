/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig;
import com.fasterxml.jackson.annotation.JsonIgnore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\b\u0010\u0018\u001a\u00020\u0019H\u0007J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthMetricsDTO;", "", "pipelineId", "", "timestamp", "", "metrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "(Ljava/lang/String;JLcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;)V", "getMetrics", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "getPipelineId", "()Ljava/lang/String;", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineHealthMetricsConfig;", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineHealthMetricsDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String pipelineId;
    private final long timestamp;
    @NotNull
    private final EventMetricsSummary metrics;

    public PipelineHealthMetricsDTO(@NotNull String pipelineId, long timestamp, @NotNull EventMetricsSummary metrics2) {
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        this.pipelineId = pipelineId;
        this.timestamp = timestamp;
        this.metrics = metrics2;
    }

    @NotNull
    public final String getPipelineId() {
        return this.pipelineId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final EventMetricsSummary getMetrics() {
        return this.metrics;
    }

    @JsonIgnore
    @NotNull
    public final PipelineHealthMetricsConfig toConfig() {
        String string = this.pipelineId;
        long l = this.timestamp;
        long l2 = this.metrics.getEventsReceived();
        long l3 = this.metrics.getEventsSent();
        long l4 = this.metrics.getEventsError();
        return new PipelineHealthMetricsConfig(string, l, l3, l2, l4);
    }

    @NotNull
    public final String component1() {
        return this.pipelineId;
    }

    public final long component2() {
        return this.timestamp;
    }

    @NotNull
    public final EventMetricsSummary component3() {
        return this.metrics;
    }

    @NotNull
    public final PipelineHealthMetricsDTO copy(@NotNull String pipelineId, long timestamp, @NotNull EventMetricsSummary metrics2) {
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        return new PipelineHealthMetricsDTO(pipelineId, timestamp, metrics2);
    }

    public static /* synthetic */ PipelineHealthMetricsDTO copy$default(PipelineHealthMetricsDTO pipelineHealthMetricsDTO, String string, long l, EventMetricsSummary eventMetricsSummary, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineHealthMetricsDTO.pipelineId;
        }
        if ((n & 2) != 0) {
            l = pipelineHealthMetricsDTO.timestamp;
        }
        if ((n & 4) != 0) {
            eventMetricsSummary = pipelineHealthMetricsDTO.metrics;
        }
        return pipelineHealthMetricsDTO.copy(string, l, eventMetricsSummary);
    }

    @NotNull
    public String toString() {
        return "PipelineHealthMetricsDTO(pipelineId=" + this.pipelineId + ", timestamp=" + this.timestamp + ", metrics=" + this.metrics + ")";
    }

    public int hashCode() {
        int result = this.pipelineId.hashCode();
        result = result * 31 + Long.hashCode(this.timestamp);
        result = result * 31 + this.metrics.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineHealthMetricsDTO)) {
            return false;
        }
        PipelineHealthMetricsDTO pipelineHealthMetricsDTO = (PipelineHealthMetricsDTO)other;
        if (!Intrinsics.areEqual((Object)this.pipelineId, (Object)pipelineHealthMetricsDTO.pipelineId)) {
            return false;
        }
        if (this.timestamp != pipelineHealthMetricsDTO.timestamp) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metrics, (Object)pipelineHealthMetricsDTO.metrics);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthMetricsDTO$Companion;", "", "()V", "fromConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthMetricsDTO;", "metricsConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineHealthMetricsConfig;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PipelineHealthMetricsDTO fromConfig(@NotNull PipelineHealthMetricsConfig metricsConfig) {
            Intrinsics.checkNotNullParameter((Object)metricsConfig, (String)"metricsConfig");
            return new PipelineHealthMetricsDTO(metricsConfig.getPipelineId(), metricsConfig.getTimestamp(), new EventMetricsSummary(metricsConfig.getEventsReceived(), metricsConfig.getEventsSent(), metricsConfig.getEventsError()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

