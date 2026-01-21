/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "", "eventsReceived", "", "eventsSent", "eventsError", "(JJJ)V", "getEventsError", "()J", "setEventsError", "(J)V", "getEventsReceived", "setEventsReceived", "getEventsSent", "setEventsSent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class EventMetricsSummary {
    private long eventsReceived;
    private long eventsSent;
    private long eventsError;

    public EventMetricsSummary(long eventsReceived, long eventsSent, long eventsError) {
        this.eventsReceived = eventsReceived;
        this.eventsSent = eventsSent;
        this.eventsError = eventsError;
    }

    public final long getEventsReceived() {
        return this.eventsReceived;
    }

    public final void setEventsReceived(long l) {
        this.eventsReceived = l;
    }

    public final long getEventsSent() {
        return this.eventsSent;
    }

    public final void setEventsSent(long l) {
        this.eventsSent = l;
    }

    public final long getEventsError() {
        return this.eventsError;
    }

    public final void setEventsError(long l) {
        this.eventsError = l;
    }

    @NotNull
    public final JsonObject toJson() {
        JsonObject jsonObject = JsonObject.mapFrom((Object)this);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"mapFrom(...)");
        return jsonObject;
    }

    @NotNull
    public String toString() {
        String string = this.toJson().encode();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
        return string;
    }

    public final long component1() {
        return this.eventsReceived;
    }

    public final long component2() {
        return this.eventsSent;
    }

    public final long component3() {
        return this.eventsError;
    }

    @NotNull
    public final EventMetricsSummary copy(long eventsReceived, long eventsSent, long eventsError) {
        return new EventMetricsSummary(eventsReceived, eventsSent, eventsError);
    }

    public static /* synthetic */ EventMetricsSummary copy$default(EventMetricsSummary eventMetricsSummary, long l, long l2, long l3, int n, Object object) {
        if ((n & 1) != 0) {
            l = eventMetricsSummary.eventsReceived;
        }
        if ((n & 2) != 0) {
            l2 = eventMetricsSummary.eventsSent;
        }
        if ((n & 4) != 0) {
            l3 = eventMetricsSummary.eventsError;
        }
        return eventMetricsSummary.copy(l, l2, l3);
    }

    public int hashCode() {
        int result = Long.hashCode(this.eventsReceived);
        result = result * 31 + Long.hashCode(this.eventsSent);
        result = result * 31 + Long.hashCode(this.eventsError);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventMetricsSummary)) {
            return false;
        }
        EventMetricsSummary eventMetricsSummary = (EventMetricsSummary)other;
        if (this.eventsReceived != eventMetricsSummary.eventsReceived) {
            return false;
        }
        if (this.eventsSent != eventMetricsSummary.eventsSent) {
            return false;
        }
        return this.eventsError == eventMetricsSummary.eventsError;
    }
}

