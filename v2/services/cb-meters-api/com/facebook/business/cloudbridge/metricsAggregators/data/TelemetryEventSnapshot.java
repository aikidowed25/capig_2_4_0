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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b4\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00a1\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\u0015\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\u0015\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\u00a5\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020?H\u00d6\u0001J\u0006\u0010@\u001a\u00020AJ\b\u0010B\u001a\u00020\u0007H\u0016R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015\u00a8\u0006C"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventSnapshot;", "", "eventsReceived", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventsSent", "eventsReceivedBreakdown", "", "", "eventsSentBreakdown", "successPublish", "attemptPublish", "errorPublish", "capiPublishErrorBreakdown", "successKinesisPublish", "errorKinesisPublish", "successHttpPublish", "errorHttpPublish", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Ljava/util/Map;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getAttemptPublish", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setAttemptPublish", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getCapiPublishErrorBreakdown", "()Ljava/util/Map;", "setCapiPublishErrorBreakdown", "(Ljava/util/Map;)V", "getErrorHttpPublish", "setErrorHttpPublish", "getErrorKinesisPublish", "setErrorKinesisPublish", "getErrorPublish", "setErrorPublish", "getEventsReceived", "setEventsReceived", "getEventsReceivedBreakdown", "setEventsReceivedBreakdown", "getEventsSent", "setEventsSent", "getEventsSentBreakdown", "setEventsSentBreakdown", "getSuccessHttpPublish", "setSuccessHttpPublish", "getSuccessKinesisPublish", "setSuccessKinesisPublish", "getSuccessPublish", "setSuccessPublish", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class TelemetryEventSnapshot {
    @NotNull
    private EventCounter eventsReceived;
    @NotNull
    private EventCounter eventsSent;
    @NotNull
    private Map<String, EventCounter> eventsReceivedBreakdown;
    @NotNull
    private Map<String, EventCounter> eventsSentBreakdown;
    @NotNull
    private EventCounter successPublish;
    @NotNull
    private EventCounter attemptPublish;
    @NotNull
    private EventCounter errorPublish;
    @NotNull
    private Map<String, EventCounter> capiPublishErrorBreakdown;
    @NotNull
    private EventCounter successKinesisPublish;
    @NotNull
    private EventCounter errorKinesisPublish;
    @NotNull
    private EventCounter successHttpPublish;
    @NotNull
    private EventCounter errorHttpPublish;

    public TelemetryEventSnapshot(@NotNull EventCounter eventsReceived, @NotNull EventCounter eventsSent, @NotNull Map<String, EventCounter> eventsReceivedBreakdown, @NotNull Map<String, EventCounter> eventsSentBreakdown, @NotNull EventCounter successPublish, @NotNull EventCounter attemptPublish, @NotNull EventCounter errorPublish, @NotNull Map<String, EventCounter> capiPublishErrorBreakdown, @NotNull EventCounter successKinesisPublish, @NotNull EventCounter errorKinesisPublish, @NotNull EventCounter successHttpPublish, @NotNull EventCounter errorHttpPublish) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter(eventsReceivedBreakdown, (String)"eventsReceivedBreakdown");
        Intrinsics.checkNotNullParameter(eventsSentBreakdown, (String)"eventsSentBreakdown");
        Intrinsics.checkNotNullParameter((Object)successPublish, (String)"successPublish");
        Intrinsics.checkNotNullParameter((Object)attemptPublish, (String)"attemptPublish");
        Intrinsics.checkNotNullParameter((Object)errorPublish, (String)"errorPublish");
        Intrinsics.checkNotNullParameter(capiPublishErrorBreakdown, (String)"capiPublishErrorBreakdown");
        Intrinsics.checkNotNullParameter((Object)successKinesisPublish, (String)"successKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)errorKinesisPublish, (String)"errorKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)successHttpPublish, (String)"successHttpPublish");
        Intrinsics.checkNotNullParameter((Object)errorHttpPublish, (String)"errorHttpPublish");
        this.eventsReceived = eventsReceived;
        this.eventsSent = eventsSent;
        this.eventsReceivedBreakdown = eventsReceivedBreakdown;
        this.eventsSentBreakdown = eventsSentBreakdown;
        this.successPublish = successPublish;
        this.attemptPublish = attemptPublish;
        this.errorPublish = errorPublish;
        this.capiPublishErrorBreakdown = capiPublishErrorBreakdown;
        this.successKinesisPublish = successKinesisPublish;
        this.errorKinesisPublish = errorKinesisPublish;
        this.successHttpPublish = successHttpPublish;
        this.errorHttpPublish = errorHttpPublish;
    }

    public /* synthetic */ TelemetryEventSnapshot(EventCounter eventCounter, EventCounter eventCounter2, Map map, Map map2, EventCounter eventCounter3, EventCounter eventCounter4, EventCounter eventCounter5, Map map3, EventCounter eventCounter6, EventCounter eventCounter7, EventCounter eventCounter8, EventCounter eventCounter9, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            eventCounter = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 2) != 0) {
            eventCounter2 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((n & 0x10) != 0) {
            eventCounter3 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x20) != 0) {
            eventCounter4 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x40) != 0) {
            eventCounter5 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x80) != 0) {
            map3 = MapsKt.emptyMap();
        }
        if ((n & 0x100) != 0) {
            eventCounter6 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x200) != 0) {
            eventCounter7 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x400) != 0) {
            eventCounter8 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x800) != 0) {
            eventCounter9 = new EventCounter(0L, 0L, 2, null);
        }
        this(eventCounter, eventCounter2, map, map2, eventCounter3, eventCounter4, eventCounter5, map3, eventCounter6, eventCounter7, eventCounter8, eventCounter9);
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
    public final EventCounter getSuccessPublish() {
        return this.successPublish;
    }

    public final void setSuccessPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.successPublish = eventCounter;
    }

    @NotNull
    public final EventCounter getAttemptPublish() {
        return this.attemptPublish;
    }

    public final void setAttemptPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.attemptPublish = eventCounter;
    }

    @NotNull
    public final EventCounter getErrorPublish() {
        return this.errorPublish;
    }

    public final void setErrorPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.errorPublish = eventCounter;
    }

    @NotNull
    public final Map<String, EventCounter> getCapiPublishErrorBreakdown() {
        return this.capiPublishErrorBreakdown;
    }

    public final void setCapiPublishErrorBreakdown(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.capiPublishErrorBreakdown = map;
    }

    @NotNull
    public final EventCounter getSuccessKinesisPublish() {
        return this.successKinesisPublish;
    }

    public final void setSuccessKinesisPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.successKinesisPublish = eventCounter;
    }

    @NotNull
    public final EventCounter getErrorKinesisPublish() {
        return this.errorKinesisPublish;
    }

    public final void setErrorKinesisPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.errorKinesisPublish = eventCounter;
    }

    @NotNull
    public final EventCounter getSuccessHttpPublish() {
        return this.successHttpPublish;
    }

    public final void setSuccessHttpPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.successHttpPublish = eventCounter;
    }

    @NotNull
    public final EventCounter getErrorHttpPublish() {
        return this.errorHttpPublish;
    }

    public final void setErrorHttpPublish(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.errorHttpPublish = eventCounter;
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
    public final Map<String, EventCounter> component3() {
        return this.eventsReceivedBreakdown;
    }

    @NotNull
    public final Map<String, EventCounter> component4() {
        return this.eventsSentBreakdown;
    }

    @NotNull
    public final EventCounter component5() {
        return this.successPublish;
    }

    @NotNull
    public final EventCounter component6() {
        return this.attemptPublish;
    }

    @NotNull
    public final EventCounter component7() {
        return this.errorPublish;
    }

    @NotNull
    public final Map<String, EventCounter> component8() {
        return this.capiPublishErrorBreakdown;
    }

    @NotNull
    public final EventCounter component9() {
        return this.successKinesisPublish;
    }

    @NotNull
    public final EventCounter component10() {
        return this.errorKinesisPublish;
    }

    @NotNull
    public final EventCounter component11() {
        return this.successHttpPublish;
    }

    @NotNull
    public final EventCounter component12() {
        return this.errorHttpPublish;
    }

    @NotNull
    public final TelemetryEventSnapshot copy(@NotNull EventCounter eventsReceived, @NotNull EventCounter eventsSent, @NotNull Map<String, EventCounter> eventsReceivedBreakdown, @NotNull Map<String, EventCounter> eventsSentBreakdown, @NotNull EventCounter successPublish, @NotNull EventCounter attemptPublish, @NotNull EventCounter errorPublish, @NotNull Map<String, EventCounter> capiPublishErrorBreakdown, @NotNull EventCounter successKinesisPublish, @NotNull EventCounter errorKinesisPublish, @NotNull EventCounter successHttpPublish, @NotNull EventCounter errorHttpPublish) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter(eventsReceivedBreakdown, (String)"eventsReceivedBreakdown");
        Intrinsics.checkNotNullParameter(eventsSentBreakdown, (String)"eventsSentBreakdown");
        Intrinsics.checkNotNullParameter((Object)successPublish, (String)"successPublish");
        Intrinsics.checkNotNullParameter((Object)attemptPublish, (String)"attemptPublish");
        Intrinsics.checkNotNullParameter((Object)errorPublish, (String)"errorPublish");
        Intrinsics.checkNotNullParameter(capiPublishErrorBreakdown, (String)"capiPublishErrorBreakdown");
        Intrinsics.checkNotNullParameter((Object)successKinesisPublish, (String)"successKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)errorKinesisPublish, (String)"errorKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)successHttpPublish, (String)"successHttpPublish");
        Intrinsics.checkNotNullParameter((Object)errorHttpPublish, (String)"errorHttpPublish");
        return new TelemetryEventSnapshot(eventsReceived, eventsSent, eventsReceivedBreakdown, eventsSentBreakdown, successPublish, attemptPublish, errorPublish, capiPublishErrorBreakdown, successKinesisPublish, errorKinesisPublish, successHttpPublish, errorHttpPublish);
    }

    public static /* synthetic */ TelemetryEventSnapshot copy$default(TelemetryEventSnapshot telemetryEventSnapshot, EventCounter eventCounter, EventCounter eventCounter2, Map map, Map map2, EventCounter eventCounter3, EventCounter eventCounter4, EventCounter eventCounter5, Map map3, EventCounter eventCounter6, EventCounter eventCounter7, EventCounter eventCounter8, EventCounter eventCounter9, int n, Object object) {
        if ((n & 1) != 0) {
            eventCounter = telemetryEventSnapshot.eventsReceived;
        }
        if ((n & 2) != 0) {
            eventCounter2 = telemetryEventSnapshot.eventsSent;
        }
        if ((n & 4) != 0) {
            map = telemetryEventSnapshot.eventsReceivedBreakdown;
        }
        if ((n & 8) != 0) {
            map2 = telemetryEventSnapshot.eventsSentBreakdown;
        }
        if ((n & 0x10) != 0) {
            eventCounter3 = telemetryEventSnapshot.successPublish;
        }
        if ((n & 0x20) != 0) {
            eventCounter4 = telemetryEventSnapshot.attemptPublish;
        }
        if ((n & 0x40) != 0) {
            eventCounter5 = telemetryEventSnapshot.errorPublish;
        }
        if ((n & 0x80) != 0) {
            map3 = telemetryEventSnapshot.capiPublishErrorBreakdown;
        }
        if ((n & 0x100) != 0) {
            eventCounter6 = telemetryEventSnapshot.successKinesisPublish;
        }
        if ((n & 0x200) != 0) {
            eventCounter7 = telemetryEventSnapshot.errorKinesisPublish;
        }
        if ((n & 0x400) != 0) {
            eventCounter8 = telemetryEventSnapshot.successHttpPublish;
        }
        if ((n & 0x800) != 0) {
            eventCounter9 = telemetryEventSnapshot.errorHttpPublish;
        }
        return telemetryEventSnapshot.copy(eventCounter, eventCounter2, map, map2, eventCounter3, eventCounter4, eventCounter5, map3, eventCounter6, eventCounter7, eventCounter8, eventCounter9);
    }

    public int hashCode() {
        int result = this.eventsReceived.hashCode();
        result = result * 31 + this.eventsSent.hashCode();
        result = result * 31 + ((Object)this.eventsReceivedBreakdown).hashCode();
        result = result * 31 + ((Object)this.eventsSentBreakdown).hashCode();
        result = result * 31 + this.successPublish.hashCode();
        result = result * 31 + this.attemptPublish.hashCode();
        result = result * 31 + this.errorPublish.hashCode();
        result = result * 31 + ((Object)this.capiPublishErrorBreakdown).hashCode();
        result = result * 31 + this.successKinesisPublish.hashCode();
        result = result * 31 + this.errorKinesisPublish.hashCode();
        result = result * 31 + this.successHttpPublish.hashCode();
        result = result * 31 + this.errorHttpPublish.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEventSnapshot)) {
            return false;
        }
        TelemetryEventSnapshot telemetryEventSnapshot = (TelemetryEventSnapshot)other;
        if (!Intrinsics.areEqual((Object)this.eventsReceived, (Object)telemetryEventSnapshot.eventsReceived)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsSent, (Object)telemetryEventSnapshot.eventsSent)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventsReceivedBreakdown, telemetryEventSnapshot.eventsReceivedBreakdown)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventsSentBreakdown, telemetryEventSnapshot.eventsSentBreakdown)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successPublish, (Object)telemetryEventSnapshot.successPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.attemptPublish, (Object)telemetryEventSnapshot.attemptPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.errorPublish, (Object)telemetryEventSnapshot.errorPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.capiPublishErrorBreakdown, telemetryEventSnapshot.capiPublishErrorBreakdown)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successKinesisPublish, (Object)telemetryEventSnapshot.successKinesisPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.errorKinesisPublish, (Object)telemetryEventSnapshot.errorKinesisPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successHttpPublish, (Object)telemetryEventSnapshot.successHttpPublish)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.errorHttpPublish, (Object)telemetryEventSnapshot.errorHttpPublish);
    }

    public TelemetryEventSnapshot() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }
}

