/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineHealthMetricsConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "pipelineId", "", "timestamp", "", "eventsSent", "eventsReceived", "eventsError", "(Ljava/lang/String;JJJJ)V", "getEventsError", "()J", "getEventsReceived", "getEventsSent", "getPipelineId", "()Ljava/lang/String;", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PipelineHealthMetricsConfig
extends ConfigObject {
    @NotNull
    private final String pipelineId;
    private final long timestamp;
    private final long eventsSent;
    private final long eventsReceived;
    private final long eventsError;

    public PipelineHealthMetricsConfig(@JsonProperty(value="PIPELINE_ID") @NotNull String pipelineId, @JsonProperty(value="TIMESTAMP") long timestamp, @JsonProperty(value="EVENTS_SENT") long eventsSent, @JsonProperty(value="EVENTS_RECEIVED") long eventsReceived, @JsonProperty(value="EVENTS_ERROR") long eventsError) {
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        this.pipelineId = pipelineId;
        this.timestamp = timestamp;
        this.eventsSent = eventsSent;
        this.eventsReceived = eventsReceived;
        this.eventsError = eventsError;
    }

    @NotNull
    public final String getPipelineId() {
        return this.pipelineId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long getEventsSent() {
        return this.eventsSent;
    }

    public final long getEventsReceived() {
        return this.eventsReceived;
    }

    public final long getEventsError() {
        return this.eventsError;
    }

    @NotNull
    public String getKey() {
        return "PIPELINE_HEALTH_METRICS";
    }

    @NotNull
    public final String component1() {
        return this.pipelineId;
    }

    public final long component2() {
        return this.timestamp;
    }

    public final long component3() {
        return this.eventsSent;
    }

    public final long component4() {
        return this.eventsReceived;
    }

    public final long component5() {
        return this.eventsError;
    }

    @NotNull
    public final PipelineHealthMetricsConfig copy(@JsonProperty(value="PIPELINE_ID") @NotNull String pipelineId, @JsonProperty(value="TIMESTAMP") long timestamp, @JsonProperty(value="EVENTS_SENT") long eventsSent, @JsonProperty(value="EVENTS_RECEIVED") long eventsReceived, @JsonProperty(value="EVENTS_ERROR") long eventsError) {
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        return new PipelineHealthMetricsConfig(pipelineId, timestamp, eventsSent, eventsReceived, eventsError);
    }

    public static /* synthetic */ PipelineHealthMetricsConfig copy$default(PipelineHealthMetricsConfig pipelineHealthMetricsConfig, String string, long l, long l2, long l3, long l4, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineHealthMetricsConfig.pipelineId;
        }
        if ((n & 2) != 0) {
            l = pipelineHealthMetricsConfig.timestamp;
        }
        if ((n & 4) != 0) {
            l2 = pipelineHealthMetricsConfig.eventsSent;
        }
        if ((n & 8) != 0) {
            l3 = pipelineHealthMetricsConfig.eventsReceived;
        }
        if ((n & 0x10) != 0) {
            l4 = pipelineHealthMetricsConfig.eventsError;
        }
        return pipelineHealthMetricsConfig.copy(string, l, l2, l3, l4);
    }

    @NotNull
    public String toString() {
        return "PipelineHealthMetricsConfig(pipelineId=" + this.pipelineId + ", timestamp=" + this.timestamp + ", eventsSent=" + this.eventsSent + ", eventsReceived=" + this.eventsReceived + ", eventsError=" + this.eventsError + ")";
    }

    public int hashCode() {
        int result = this.pipelineId.hashCode();
        result = result * 31 + Long.hashCode(this.timestamp);
        result = result * 31 + Long.hashCode(this.eventsSent);
        result = result * 31 + Long.hashCode(this.eventsReceived);
        result = result * 31 + Long.hashCode(this.eventsError);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineHealthMetricsConfig)) {
            return false;
        }
        PipelineHealthMetricsConfig pipelineHealthMetricsConfig = (PipelineHealthMetricsConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.pipelineId, (Object)pipelineHealthMetricsConfig.pipelineId)) {
            return false;
        }
        if (this.timestamp != pipelineHealthMetricsConfig.timestamp) {
            return false;
        }
        if (this.eventsSent != pipelineHealthMetricsConfig.eventsSent) {
            return false;
        }
        if (this.eventsReceived != pipelineHealthMetricsConfig.eventsReceived) {
            return false;
        }
        return this.eventsError == pipelineHealthMetricsConfig.eventsError;
    }
}

