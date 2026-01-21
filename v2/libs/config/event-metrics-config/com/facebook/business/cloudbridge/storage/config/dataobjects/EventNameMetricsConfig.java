/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameMetricsConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "receivedEventNames", "", "", "sentEventNames", "(Ljava/util/List;Ljava/util/List;)V", "getReceivedEventNames", "()Ljava/util/List;", "getSentEventNames", "component1", "component2", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.event-metrics-config.jar-java17"})
public final class EventNameMetricsConfig
extends BaseConfigObject {
    @NotNull
    private final List<String> receivedEventNames;
    @NotNull
    private final List<String> sentEventNames;

    public EventNameMetricsConfig(@JsonProperty(value="RECEIVED_EVENT_NAMES") @NotNull List<String> receivedEventNames, @JsonProperty(value="SENT_EVENT_NAMES") @NotNull List<String> sentEventNames) {
        Intrinsics.checkNotNullParameter(receivedEventNames, (String)"receivedEventNames");
        Intrinsics.checkNotNullParameter(sentEventNames, (String)"sentEventNames");
        this.receivedEventNames = receivedEventNames;
        this.sentEventNames = sentEventNames;
    }

    @NotNull
    public final List<String> getReceivedEventNames() {
        return this.receivedEventNames;
    }

    @NotNull
    public final List<String> getSentEventNames() {
        return this.sentEventNames;
    }

    @NotNull
    public String getKey() {
        return "EVENT_NAME_METRICS_CONFIG";
    }

    @NotNull
    public final List<String> component1() {
        return this.receivedEventNames;
    }

    @NotNull
    public final List<String> component2() {
        return this.sentEventNames;
    }

    @NotNull
    public final EventNameMetricsConfig copy(@JsonProperty(value="RECEIVED_EVENT_NAMES") @NotNull List<String> receivedEventNames, @JsonProperty(value="SENT_EVENT_NAMES") @NotNull List<String> sentEventNames) {
        Intrinsics.checkNotNullParameter(receivedEventNames, (String)"receivedEventNames");
        Intrinsics.checkNotNullParameter(sentEventNames, (String)"sentEventNames");
        return new EventNameMetricsConfig(receivedEventNames, sentEventNames);
    }

    public static /* synthetic */ EventNameMetricsConfig copy$default(EventNameMetricsConfig eventNameMetricsConfig, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            list = eventNameMetricsConfig.receivedEventNames;
        }
        if ((n & 2) != 0) {
            list2 = eventNameMetricsConfig.sentEventNames;
        }
        return eventNameMetricsConfig.copy(list, list2);
    }

    @NotNull
    public String toString() {
        return "EventNameMetricsConfig(receivedEventNames=" + this.receivedEventNames + ", sentEventNames=" + this.sentEventNames + ")";
    }

    public int hashCode() {
        int result = ((Object)this.receivedEventNames).hashCode();
        result = result * 31 + ((Object)this.sentEventNames).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventNameMetricsConfig)) {
            return false;
        }
        EventNameMetricsConfig eventNameMetricsConfig = (EventNameMetricsConfig)((Object)other);
        if (!Intrinsics.areEqual(this.receivedEventNames, eventNameMetricsConfig.receivedEventNames)) {
            return false;
        }
        return Intrinsics.areEqual(this.sentEventNames, eventNameMetricsConfig.sentEventNames);
    }
}

