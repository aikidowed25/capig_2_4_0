/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0007J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J5\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0004H\u0016R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventBreakdownSnapshot;", "", "eventsReceivedBreakdown", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventsSentBreakdown", "(Ljava/util/Map;Ljava/util/Map;)V", "getEventsReceivedBreakdown", "()Ljava/util/Map;", "setEventsReceivedBreakdown", "(Ljava/util/Map;)V", "getEventsSentBreakdown", "setEventsSentBreakdown", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class TelemetryEventBreakdownSnapshot {
    @NotNull
    private Map<String, EventCounter> eventsReceivedBreakdown;
    @NotNull
    private Map<String, EventCounter> eventsSentBreakdown;

    public TelemetryEventBreakdownSnapshot(@NotNull Map<String, EventCounter> eventsReceivedBreakdown, @NotNull Map<String, EventCounter> eventsSentBreakdown) {
        Intrinsics.checkNotNullParameter(eventsReceivedBreakdown, (String)"eventsReceivedBreakdown");
        Intrinsics.checkNotNullParameter(eventsSentBreakdown, (String)"eventsSentBreakdown");
        this.eventsReceivedBreakdown = eventsReceivedBreakdown;
        this.eventsSentBreakdown = eventsSentBreakdown;
    }

    public /* synthetic */ TelemetryEventBreakdownSnapshot(Map map, Map map2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 2) != 0) {
            map2 = MapsKt.emptyMap();
        }
        this(map, map2);
    }

    @NotNull
    public final Map<String, EventCounter> getEventsReceivedBreakdown() {
        return this.eventsReceivedBreakdown;
    }

    public final void setEventsReceivedBreakdown(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.eventsReceivedBreakdown = map;
    }

    @NotNull
    public final Map<String, EventCounter> getEventsSentBreakdown() {
        return this.eventsSentBreakdown;
    }

    public final void setEventsSentBreakdown(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.eventsSentBreakdown = map;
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

    @NotNull
    public final Map<String, EventCounter> component1() {
        return this.eventsReceivedBreakdown;
    }

    @NotNull
    public final Map<String, EventCounter> component2() {
        return this.eventsSentBreakdown;
    }

    @NotNull
    public final TelemetryEventBreakdownSnapshot copy(@NotNull Map<String, EventCounter> eventsReceivedBreakdown, @NotNull Map<String, EventCounter> eventsSentBreakdown) {
        Intrinsics.checkNotNullParameter(eventsReceivedBreakdown, (String)"eventsReceivedBreakdown");
        Intrinsics.checkNotNullParameter(eventsSentBreakdown, (String)"eventsSentBreakdown");
        return new TelemetryEventBreakdownSnapshot(eventsReceivedBreakdown, eventsSentBreakdown);
    }

    public static /* synthetic */ TelemetryEventBreakdownSnapshot copy$default(TelemetryEventBreakdownSnapshot telemetryEventBreakdownSnapshot, Map map, Map map2, int n, Object object) {
        if ((n & 1) != 0) {
            map = telemetryEventBreakdownSnapshot.eventsReceivedBreakdown;
        }
        if ((n & 2) != 0) {
            map2 = telemetryEventBreakdownSnapshot.eventsSentBreakdown;
        }
        return telemetryEventBreakdownSnapshot.copy(map, map2);
    }

    public int hashCode() {
        int result = ((Object)this.eventsReceivedBreakdown).hashCode();
        result = result * 31 + ((Object)this.eventsSentBreakdown).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEventBreakdownSnapshot)) {
            return false;
        }
        TelemetryEventBreakdownSnapshot telemetryEventBreakdownSnapshot = (TelemetryEventBreakdownSnapshot)other;
        if (!Intrinsics.areEqual(this.eventsReceivedBreakdown, telemetryEventBreakdownSnapshot.eventsReceivedBreakdown)) {
            return false;
        }
        return Intrinsics.areEqual(this.eventsSentBreakdown, telemetryEventBreakdownSnapshot.eventsSentBreakdown);
    }

    public TelemetryEventBreakdownSnapshot() {
        this(null, null, 3, null);
    }
}

