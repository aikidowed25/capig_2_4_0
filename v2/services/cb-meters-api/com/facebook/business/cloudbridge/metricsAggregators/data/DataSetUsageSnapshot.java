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

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/DataSetUsageSnapshot;", "", "eventsReceived", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventsSent", "capiPublishError", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getCapiPublishError", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setCapiPublishError", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getEventsReceived", "setEventsReceived", "getEventsSent", "setEventsSent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class DataSetUsageSnapshot {
    @NotNull
    private EventCounter eventsReceived;
    @NotNull
    private EventCounter eventsSent;
    @NotNull
    private EventCounter capiPublishError;

    public DataSetUsageSnapshot(@NotNull EventCounter eventsReceived, @NotNull EventCounter eventsSent, @NotNull EventCounter capiPublishError) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter((Object)capiPublishError, (String)"capiPublishError");
        this.eventsReceived = eventsReceived;
        this.eventsSent = eventsSent;
        this.capiPublishError = capiPublishError;
    }

    @NotNull
    public final EventCounter getEventsReceived() {
        return this.eventsReceived;
    }

    public final void setEventsReceived(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsReceived = eventCounter;
    }

    @NotNull
    public final EventCounter getEventsSent() {
        return this.eventsSent;
    }

    public final void setEventsSent(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsSent = eventCounter;
    }

    @NotNull
    public final EventCounter getCapiPublishError() {
        return this.capiPublishError;
    }

    public final void setCapiPublishError(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.capiPublishError = eventCounter;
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
    public final EventCounter component1() {
        return this.eventsReceived;
    }

    @NotNull
    public final EventCounter component2() {
        return this.eventsSent;
    }

    @NotNull
    public final EventCounter component3() {
        return this.capiPublishError;
    }

    @NotNull
    public final DataSetUsageSnapshot copy(@NotNull EventCounter eventsReceived, @NotNull EventCounter eventsSent, @NotNull EventCounter capiPublishError) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter((Object)capiPublishError, (String)"capiPublishError");
        return new DataSetUsageSnapshot(eventsReceived, eventsSent, capiPublishError);
    }

    public static /* synthetic */ DataSetUsageSnapshot copy$default(DataSetUsageSnapshot dataSetUsageSnapshot, EventCounter eventCounter, EventCounter eventCounter2, EventCounter eventCounter3, int n, Object object) {
        if ((n & 1) != 0) {
            eventCounter = dataSetUsageSnapshot.eventsReceived;
        }
        if ((n & 2) != 0) {
            eventCounter2 = dataSetUsageSnapshot.eventsSent;
        }
        if ((n & 4) != 0) {
            eventCounter3 = dataSetUsageSnapshot.capiPublishError;
        }
        return dataSetUsageSnapshot.copy(eventCounter, eventCounter2, eventCounter3);
    }

    public int hashCode() {
        int result = this.eventsReceived.hashCode();
        result = result * 31 + this.eventsSent.hashCode();
        result = result * 31 + this.capiPublishError.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSetUsageSnapshot)) {
            return false;
        }
        DataSetUsageSnapshot dataSetUsageSnapshot = (DataSetUsageSnapshot)other;
        if (!Intrinsics.areEqual((Object)this.eventsReceived, (Object)dataSetUsageSnapshot.eventsReceived)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsSent, (Object)dataSetUsageSnapshot.eventsSent)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.capiPublishError, (Object)dataSetUsageSnapshot.capiPublishError);
    }
}

