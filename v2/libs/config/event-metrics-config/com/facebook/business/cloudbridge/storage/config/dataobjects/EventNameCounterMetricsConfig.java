/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0007J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J5\u0010\r\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "receivedEventNameCounter", "", "", "", "sentEventNameCounter", "(Ljava/util/Map;Ljava/util/Map;)V", "getReceivedEventNameCounter", "()Ljava/util/Map;", "getSentEventNameCounter", "component1", "component2", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.event-metrics-config.jar-java17"})
public final class EventNameCounterMetricsConfig
extends BaseConfigObject {
    @NotNull
    private final Map<String, Long> receivedEventNameCounter;
    @NotNull
    private final Map<String, Long> sentEventNameCounter;

    public EventNameCounterMetricsConfig(@JsonProperty(value="RECEIVED_EVENT_NAME_COUNTER") @NotNull Map<String, Long> receivedEventNameCounter, @JsonProperty(value="SENT_EVENT_NAMES_COUNTER") @NotNull Map<String, Long> sentEventNameCounter) {
        Intrinsics.checkNotNullParameter(receivedEventNameCounter, (String)"receivedEventNameCounter");
        Intrinsics.checkNotNullParameter(sentEventNameCounter, (String)"sentEventNameCounter");
        this.receivedEventNameCounter = receivedEventNameCounter;
        this.sentEventNameCounter = sentEventNameCounter;
    }

    public /* synthetic */ EventNameCounterMetricsConfig(Map map, Map map2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 2) != 0) {
            map2 = MapsKt.emptyMap();
        }
        this(map, map2);
    }

    @NotNull
    public final Map<String, Long> getReceivedEventNameCounter() {
        return this.receivedEventNameCounter;
    }

    @NotNull
    public final Map<String, Long> getSentEventNameCounter() {
        return this.sentEventNameCounter;
    }

    @NotNull
    public String getKey() {
        return "EVENT_NAME_COUNTER_METRICS_CONFIG";
    }

    @NotNull
    public final Map<String, Long> component1() {
        return this.receivedEventNameCounter;
    }

    @NotNull
    public final Map<String, Long> component2() {
        return this.sentEventNameCounter;
    }

    @NotNull
    public final EventNameCounterMetricsConfig copy(@JsonProperty(value="RECEIVED_EVENT_NAME_COUNTER") @NotNull Map<String, Long> receivedEventNameCounter, @JsonProperty(value="SENT_EVENT_NAMES_COUNTER") @NotNull Map<String, Long> sentEventNameCounter) {
        Intrinsics.checkNotNullParameter(receivedEventNameCounter, (String)"receivedEventNameCounter");
        Intrinsics.checkNotNullParameter(sentEventNameCounter, (String)"sentEventNameCounter");
        return new EventNameCounterMetricsConfig(receivedEventNameCounter, sentEventNameCounter);
    }

    public static /* synthetic */ EventNameCounterMetricsConfig copy$default(EventNameCounterMetricsConfig eventNameCounterMetricsConfig, Map map, Map map2, int n, Object object) {
        if ((n & 1) != 0) {
            map = eventNameCounterMetricsConfig.receivedEventNameCounter;
        }
        if ((n & 2) != 0) {
            map2 = eventNameCounterMetricsConfig.sentEventNameCounter;
        }
        return eventNameCounterMetricsConfig.copy(map, map2);
    }

    @NotNull
    public String toString() {
        return "EventNameCounterMetricsConfig(receivedEventNameCounter=" + this.receivedEventNameCounter + ", sentEventNameCounter=" + this.sentEventNameCounter + ")";
    }

    public int hashCode() {
        int result = ((Object)this.receivedEventNameCounter).hashCode();
        result = result * 31 + ((Object)this.sentEventNameCounter).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventNameCounterMetricsConfig)) {
            return false;
        }
        EventNameCounterMetricsConfig eventNameCounterMetricsConfig = (EventNameCounterMetricsConfig)((Object)other);
        if (!Intrinsics.areEqual(this.receivedEventNameCounter, eventNameCounterMetricsConfig.receivedEventNameCounter)) {
            return false;
        }
        return Intrinsics.areEqual(this.sentEventNameCounter, eventNameCounterMetricsConfig.sentEventNameCounter);
    }

    public EventNameCounterMetricsConfig() {
        this(null, null, 3, null);
    }
}

