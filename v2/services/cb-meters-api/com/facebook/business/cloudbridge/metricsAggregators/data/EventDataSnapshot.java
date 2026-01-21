/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0006H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventDataSnapshot;", "", "eventsCount", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventsCountBreakdown", "", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Ljava/util/Map;)V", "getEventsCount", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setEventsCount", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getEventsCountBreakdown", "()Ljava/util/Map;", "setEventsCountBreakdown", "(Ljava/util/Map;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class EventDataSnapshot {
    @NotNull
    private EventCounter eventsCount;
    @NotNull
    private Map<String, EventCounter> eventsCountBreakdown;

    public EventDataSnapshot(@NotNull EventCounter eventsCount, @NotNull Map<String, EventCounter> eventsCountBreakdown) {
        Intrinsics.checkNotNullParameter((Object)eventsCount, (String)"eventsCount");
        Intrinsics.checkNotNullParameter(eventsCountBreakdown, (String)"eventsCountBreakdown");
        this.eventsCount = eventsCount;
        this.eventsCountBreakdown = eventsCountBreakdown;
    }

    @NotNull
    public final EventCounter getEventsCount() {
        return this.eventsCount;
    }

    public final void setEventsCount(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsCount = eventCounter;
    }

    @NotNull
    public final Map<String, EventCounter> getEventsCountBreakdown() {
        return this.eventsCountBreakdown;
    }

    public final void setEventsCountBreakdown(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.eventsCountBreakdown = map;
    }

    @NotNull
    public final EventCounter component1() {
        return this.eventsCount;
    }

    @NotNull
    public final Map<String, EventCounter> component2() {
        return this.eventsCountBreakdown;
    }

    @NotNull
    public final EventDataSnapshot copy(@NotNull EventCounter eventsCount, @NotNull Map<String, EventCounter> eventsCountBreakdown) {
        Intrinsics.checkNotNullParameter((Object)eventsCount, (String)"eventsCount");
        Intrinsics.checkNotNullParameter(eventsCountBreakdown, (String)"eventsCountBreakdown");
        return new EventDataSnapshot(eventsCount, eventsCountBreakdown);
    }

    public static /* synthetic */ EventDataSnapshot copy$default(EventDataSnapshot eventDataSnapshot, EventCounter eventCounter, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            eventCounter = eventDataSnapshot.eventsCount;
        }
        if ((n & 2) != 0) {
            map = eventDataSnapshot.eventsCountBreakdown;
        }
        return eventDataSnapshot.copy(eventCounter, map);
    }

    @NotNull
    public String toString() {
        return "EventDataSnapshot(eventsCount=" + this.eventsCount + ", eventsCountBreakdown=" + this.eventsCountBreakdown + ")";
    }

    public int hashCode() {
        int result = this.eventsCount.hashCode();
        result = result * 31 + ((Object)this.eventsCountBreakdown).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventDataSnapshot)) {
            return false;
        }
        EventDataSnapshot eventDataSnapshot = (EventDataSnapshot)other;
        if (!Intrinsics.areEqual((Object)this.eventsCount, (Object)eventDataSnapshot.eventsCount)) {
            return false;
        }
        return Intrinsics.areEqual(this.eventsCountBreakdown, eventDataSnapshot.eventsCountBreakdown);
    }
}

