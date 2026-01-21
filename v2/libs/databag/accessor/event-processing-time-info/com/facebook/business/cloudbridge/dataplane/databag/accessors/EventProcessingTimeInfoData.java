/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoData;", "", "cloudbridgeMetricsTime", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "source", "", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;Ljava/lang/String;)V", "getCloudbridgeMetricsTime", "()Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "getSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.event-processing-time-info.jar-java17"})
public final class EventProcessingTimeInfoData {
    @NotNull
    private final CloudbridgeMetricsTime cloudbridgeMetricsTime;
    @NotNull
    private final String source;

    public EventProcessingTimeInfoData(@JsonProperty(value="cloudbridge_metrics_time") @NotNull CloudbridgeMetricsTime cloudbridgeMetricsTime, @JsonProperty(value="source") @NotNull String source) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeMetricsTime, (String)"cloudbridgeMetricsTime");
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        this.cloudbridgeMetricsTime = cloudbridgeMetricsTime;
        this.source = source;
    }

    @NotNull
    public final CloudbridgeMetricsTime getCloudbridgeMetricsTime() {
        return this.cloudbridgeMetricsTime;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final CloudbridgeMetricsTime component1() {
        return this.cloudbridgeMetricsTime;
    }

    @NotNull
    public final String component2() {
        return this.source;
    }

    @NotNull
    public final EventProcessingTimeInfoData copy(@JsonProperty(value="cloudbridge_metrics_time") @NotNull CloudbridgeMetricsTime cloudbridgeMetricsTime, @JsonProperty(value="source") @NotNull String source) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeMetricsTime, (String)"cloudbridgeMetricsTime");
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        return new EventProcessingTimeInfoData(cloudbridgeMetricsTime, source);
    }

    public static /* synthetic */ EventProcessingTimeInfoData copy$default(EventProcessingTimeInfoData eventProcessingTimeInfoData, CloudbridgeMetricsTime cloudbridgeMetricsTime, String string, int n, Object object) {
        if ((n & 1) != 0) {
            cloudbridgeMetricsTime = eventProcessingTimeInfoData.cloudbridgeMetricsTime;
        }
        if ((n & 2) != 0) {
            string = eventProcessingTimeInfoData.source;
        }
        return eventProcessingTimeInfoData.copy(cloudbridgeMetricsTime, string);
    }

    @NotNull
    public String toString() {
        return "EventProcessingTimeInfoData(cloudbridgeMetricsTime=" + this.cloudbridgeMetricsTime + ", source=" + this.source + ")";
    }

    public int hashCode() {
        int result = this.cloudbridgeMetricsTime.hashCode();
        result = result * 31 + this.source.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventProcessingTimeInfoData)) {
            return false;
        }
        EventProcessingTimeInfoData eventProcessingTimeInfoData = (EventProcessingTimeInfoData)other;
        if (!Intrinsics.areEqual((Object)this.cloudbridgeMetricsTime, (Object)eventProcessingTimeInfoData.cloudbridgeMetricsTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.source, (Object)eventProcessingTimeInfoData.source);
    }
}

