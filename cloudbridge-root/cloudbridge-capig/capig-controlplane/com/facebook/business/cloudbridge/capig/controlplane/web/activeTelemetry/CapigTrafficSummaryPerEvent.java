/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/activeTelemetry/CapigTrafficSummaryPerEvent;", "", "eventName", "", "receivedCount", "", "eventsSent", "(Ljava/lang/String;JJ)V", "getEventName", "()Ljava/lang/String;", "getEventsSent", "()J", "getReceivedCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapigTrafficSummaryPerEvent {
    @NotNull
    private final String eventName;
    private final long receivedCount;
    private final long eventsSent;

    public CapigTrafficSummaryPerEvent(@JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="received_count") long receivedCount, @JsonProperty(value="events_sent") long eventsSent) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.eventName = eventName;
        this.receivedCount = receivedCount;
        this.eventsSent = eventsSent;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final long getReceivedCount() {
        return this.receivedCount;
    }

    public final long getEventsSent() {
        return this.eventsSent;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    public final long component2() {
        return this.receivedCount;
    }

    public final long component3() {
        return this.eventsSent;
    }

    @NotNull
    public final CapigTrafficSummaryPerEvent copy(@JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="received_count") long receivedCount, @JsonProperty(value="events_sent") long eventsSent) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        return new CapigTrafficSummaryPerEvent(eventName, receivedCount, eventsSent);
    }

    public static /* synthetic */ CapigTrafficSummaryPerEvent copy$default(CapigTrafficSummaryPerEvent capigTrafficSummaryPerEvent, String string, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            string = capigTrafficSummaryPerEvent.eventName;
        }
        if ((n & 2) != 0) {
            l = capigTrafficSummaryPerEvent.receivedCount;
        }
        if ((n & 4) != 0) {
            l2 = capigTrafficSummaryPerEvent.eventsSent;
        }
        return capigTrafficSummaryPerEvent.copy(string, l, l2);
    }

    @NotNull
    public String toString() {
        return "CapigTrafficSummaryPerEvent(eventName=" + this.eventName + ", receivedCount=" + this.receivedCount + ", eventsSent=" + this.eventsSent + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + Long.hashCode(this.receivedCount);
        result = result * 31 + Long.hashCode(this.eventsSent);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapigTrafficSummaryPerEvent)) {
            return false;
        }
        CapigTrafficSummaryPerEvent capigTrafficSummaryPerEvent = (CapigTrafficSummaryPerEvent)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)capigTrafficSummaryPerEvent.eventName)) {
            return false;
        }
        if (this.receivedCount != capigTrafficSummaryPerEvent.receivedCount) {
            return false;
        }
        return this.eventsSent == capigTrafficSummaryPerEvent.eventsSent;
    }
}

