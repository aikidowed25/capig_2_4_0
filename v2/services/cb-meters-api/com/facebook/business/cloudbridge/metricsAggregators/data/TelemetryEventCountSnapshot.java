/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0003H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0003H\u00c6\u0003J\u0095\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010B\u001a\u00020CH\u00d6\u0001J\u0006\u0010D\u001a\u00020EJ\b\u0010F\u001a\u00020GH\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u0015\u00a8\u0006H"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventCountSnapshot;", "", "eventsReceived", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventsDropped", "eventsSent", "successPublish", "attemptPublish", "errorPublish", "successKinesisPublish", "errorKinesisPublish", "successHttpPublish", "errorHttpPublish", "publishFailedEvents", "eventsReceivedByProducer", "eventsPublishToQueueFailed", "eventsRetriedInQueue", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getAttemptPublish", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setAttemptPublish", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getErrorHttpPublish", "setErrorHttpPublish", "getErrorKinesisPublish", "setErrorKinesisPublish", "getErrorPublish", "setErrorPublish", "getEventsDropped", "setEventsDropped", "getEventsPublishToQueueFailed", "setEventsPublishToQueueFailed", "getEventsReceived", "setEventsReceived", "getEventsReceivedByProducer", "setEventsReceivedByProducer", "getEventsRetriedInQueue", "setEventsRetriedInQueue", "getEventsSent", "setEventsSent", "getPublishFailedEvents", "setPublishFailedEvents", "getSuccessHttpPublish", "setSuccessHttpPublish", "getSuccessKinesisPublish", "setSuccessKinesisPublish", "getSuccessPublish", "setSuccessPublish", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class TelemetryEventCountSnapshot {
    @NotNull
    private EventCounter eventsReceived;
    @NotNull
    private EventCounter eventsDropped;
    @NotNull
    private EventCounter eventsSent;
    @NotNull
    private EventCounter successPublish;
    @NotNull
    private EventCounter attemptPublish;
    @NotNull
    private EventCounter errorPublish;
    @NotNull
    private EventCounter successKinesisPublish;
    @NotNull
    private EventCounter errorKinesisPublish;
    @NotNull
    private EventCounter successHttpPublish;
    @NotNull
    private EventCounter errorHttpPublish;
    @NotNull
    private EventCounter publishFailedEvents;
    @NotNull
    private EventCounter eventsReceivedByProducer;
    @NotNull
    private EventCounter eventsPublishToQueueFailed;
    @NotNull
    private EventCounter eventsRetriedInQueue;

    public TelemetryEventCountSnapshot(@NotNull EventCounter eventsReceived, @NotNull EventCounter eventsDropped, @NotNull EventCounter eventsSent, @NotNull EventCounter successPublish, @NotNull EventCounter attemptPublish, @NotNull EventCounter errorPublish, @NotNull EventCounter successKinesisPublish, @NotNull EventCounter errorKinesisPublish, @NotNull EventCounter successHttpPublish, @NotNull EventCounter errorHttpPublish, @NotNull EventCounter publishFailedEvents, @NotNull EventCounter eventsReceivedByProducer, @NotNull EventCounter eventsPublishToQueueFailed, @NotNull EventCounter eventsRetriedInQueue) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter((Object)eventsDropped, (String)"eventsDropped");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter((Object)successPublish, (String)"successPublish");
        Intrinsics.checkNotNullParameter((Object)attemptPublish, (String)"attemptPublish");
        Intrinsics.checkNotNullParameter((Object)errorPublish, (String)"errorPublish");
        Intrinsics.checkNotNullParameter((Object)successKinesisPublish, (String)"successKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)errorKinesisPublish, (String)"errorKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)successHttpPublish, (String)"successHttpPublish");
        Intrinsics.checkNotNullParameter((Object)errorHttpPublish, (String)"errorHttpPublish");
        Intrinsics.checkNotNullParameter((Object)publishFailedEvents, (String)"publishFailedEvents");
        Intrinsics.checkNotNullParameter((Object)eventsReceivedByProducer, (String)"eventsReceivedByProducer");
        Intrinsics.checkNotNullParameter((Object)eventsPublishToQueueFailed, (String)"eventsPublishToQueueFailed");
        Intrinsics.checkNotNullParameter((Object)eventsRetriedInQueue, (String)"eventsRetriedInQueue");
        this.eventsReceived = eventsReceived;
        this.eventsDropped = eventsDropped;
        this.eventsSent = eventsSent;
        this.successPublish = successPublish;
        this.attemptPublish = attemptPublish;
        this.errorPublish = errorPublish;
        this.successKinesisPublish = successKinesisPublish;
        this.errorKinesisPublish = errorKinesisPublish;
        this.successHttpPublish = successHttpPublish;
        this.errorHttpPublish = errorHttpPublish;
        this.publishFailedEvents = publishFailedEvents;
        this.eventsReceivedByProducer = eventsReceivedByProducer;
        this.eventsPublishToQueueFailed = eventsPublishToQueueFailed;
        this.eventsRetriedInQueue = eventsRetriedInQueue;
    }

    public /* synthetic */ TelemetryEventCountSnapshot(EventCounter eventCounter, EventCounter eventCounter2, EventCounter eventCounter3, EventCounter eventCounter4, EventCounter eventCounter5, EventCounter eventCounter6, EventCounter eventCounter7, EventCounter eventCounter8, EventCounter eventCounter9, EventCounter eventCounter10, EventCounter eventCounter11, EventCounter eventCounter12, EventCounter eventCounter13, EventCounter eventCounter14, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            eventCounter = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 2) != 0) {
            eventCounter2 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 4) != 0) {
            eventCounter3 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 8) != 0) {
            eventCounter4 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x10) != 0) {
            eventCounter5 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x20) != 0) {
            eventCounter6 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x40) != 0) {
            eventCounter7 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x80) != 0) {
            eventCounter8 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x100) != 0) {
            eventCounter9 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x200) != 0) {
            eventCounter10 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x400) != 0) {
            eventCounter11 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x800) != 0) {
            eventCounter12 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x1000) != 0) {
            eventCounter13 = new EventCounter(0L, 0L, 2, null);
        }
        if ((n & 0x2000) != 0) {
            eventCounter14 = new EventCounter(0L, 0L, 2, null);
        }
        this(eventCounter, eventCounter2, eventCounter3, eventCounter4, eventCounter5, eventCounter6, eventCounter7, eventCounter8, eventCounter9, eventCounter10, eventCounter11, eventCounter12, eventCounter13, eventCounter14);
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
    public final EventCounter getEventsDropped() {
        return this.eventsDropped;
    }

    public final void setEventsDropped(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsDropped = eventCounter;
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
    public final EventCounter getPublishFailedEvents() {
        return this.publishFailedEvents;
    }

    public final void setPublishFailedEvents(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.publishFailedEvents = eventCounter;
    }

    @NotNull
    public final EventCounter getEventsReceivedByProducer() {
        return this.eventsReceivedByProducer;
    }

    public final void setEventsReceivedByProducer(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsReceivedByProducer = eventCounter;
    }

    @NotNull
    public final EventCounter getEventsPublishToQueueFailed() {
        return this.eventsPublishToQueueFailed;
    }

    public final void setEventsPublishToQueueFailed(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsPublishToQueueFailed = eventCounter;
    }

    @NotNull
    public final EventCounter getEventsRetriedInQueue() {
        return this.eventsRetriedInQueue;
    }

    public final void setEventsRetriedInQueue(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.eventsRetriedInQueue = eventCounter;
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
        return this.eventsDropped;
    }

    @NotNull
    public final EventCounter component3() {
        return this.eventsSent;
    }

    @NotNull
    public final EventCounter component4() {
        return this.successPublish;
    }

    @NotNull
    public final EventCounter component5() {
        return this.attemptPublish;
    }

    @NotNull
    public final EventCounter component6() {
        return this.errorPublish;
    }

    @NotNull
    public final EventCounter component7() {
        return this.successKinesisPublish;
    }

    @NotNull
    public final EventCounter component8() {
        return this.errorKinesisPublish;
    }

    @NotNull
    public final EventCounter component9() {
        return this.successHttpPublish;
    }

    @NotNull
    public final EventCounter component10() {
        return this.errorHttpPublish;
    }

    @NotNull
    public final EventCounter component11() {
        return this.publishFailedEvents;
    }

    @NotNull
    public final EventCounter component12() {
        return this.eventsReceivedByProducer;
    }

    @NotNull
    public final EventCounter component13() {
        return this.eventsPublishToQueueFailed;
    }

    @NotNull
    public final EventCounter component14() {
        return this.eventsRetriedInQueue;
    }

    @NotNull
    public final TelemetryEventCountSnapshot copy(@NotNull EventCounter eventsReceived, @NotNull EventCounter eventsDropped, @NotNull EventCounter eventsSent, @NotNull EventCounter successPublish, @NotNull EventCounter attemptPublish, @NotNull EventCounter errorPublish, @NotNull EventCounter successKinesisPublish, @NotNull EventCounter errorKinesisPublish, @NotNull EventCounter successHttpPublish, @NotNull EventCounter errorHttpPublish, @NotNull EventCounter publishFailedEvents, @NotNull EventCounter eventsReceivedByProducer, @NotNull EventCounter eventsPublishToQueueFailed, @NotNull EventCounter eventsRetriedInQueue) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter((Object)eventsDropped, (String)"eventsDropped");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter((Object)successPublish, (String)"successPublish");
        Intrinsics.checkNotNullParameter((Object)attemptPublish, (String)"attemptPublish");
        Intrinsics.checkNotNullParameter((Object)errorPublish, (String)"errorPublish");
        Intrinsics.checkNotNullParameter((Object)successKinesisPublish, (String)"successKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)errorKinesisPublish, (String)"errorKinesisPublish");
        Intrinsics.checkNotNullParameter((Object)successHttpPublish, (String)"successHttpPublish");
        Intrinsics.checkNotNullParameter((Object)errorHttpPublish, (String)"errorHttpPublish");
        Intrinsics.checkNotNullParameter((Object)publishFailedEvents, (String)"publishFailedEvents");
        Intrinsics.checkNotNullParameter((Object)eventsReceivedByProducer, (String)"eventsReceivedByProducer");
        Intrinsics.checkNotNullParameter((Object)eventsPublishToQueueFailed, (String)"eventsPublishToQueueFailed");
        Intrinsics.checkNotNullParameter((Object)eventsRetriedInQueue, (String)"eventsRetriedInQueue");
        return new TelemetryEventCountSnapshot(eventsReceived, eventsDropped, eventsSent, successPublish, attemptPublish, errorPublish, successKinesisPublish, errorKinesisPublish, successHttpPublish, errorHttpPublish, publishFailedEvents, eventsReceivedByProducer, eventsPublishToQueueFailed, eventsRetriedInQueue);
    }

    public static /* synthetic */ TelemetryEventCountSnapshot copy$default(TelemetryEventCountSnapshot telemetryEventCountSnapshot, EventCounter eventCounter, EventCounter eventCounter2, EventCounter eventCounter3, EventCounter eventCounter4, EventCounter eventCounter5, EventCounter eventCounter6, EventCounter eventCounter7, EventCounter eventCounter8, EventCounter eventCounter9, EventCounter eventCounter10, EventCounter eventCounter11, EventCounter eventCounter12, EventCounter eventCounter13, EventCounter eventCounter14, int n, Object object) {
        if ((n & 1) != 0) {
            eventCounter = telemetryEventCountSnapshot.eventsReceived;
        }
        if ((n & 2) != 0) {
            eventCounter2 = telemetryEventCountSnapshot.eventsDropped;
        }
        if ((n & 4) != 0) {
            eventCounter3 = telemetryEventCountSnapshot.eventsSent;
        }
        if ((n & 8) != 0) {
            eventCounter4 = telemetryEventCountSnapshot.successPublish;
        }
        if ((n & 0x10) != 0) {
            eventCounter5 = telemetryEventCountSnapshot.attemptPublish;
        }
        if ((n & 0x20) != 0) {
            eventCounter6 = telemetryEventCountSnapshot.errorPublish;
        }
        if ((n & 0x40) != 0) {
            eventCounter7 = telemetryEventCountSnapshot.successKinesisPublish;
        }
        if ((n & 0x80) != 0) {
            eventCounter8 = telemetryEventCountSnapshot.errorKinesisPublish;
        }
        if ((n & 0x100) != 0) {
            eventCounter9 = telemetryEventCountSnapshot.successHttpPublish;
        }
        if ((n & 0x200) != 0) {
            eventCounter10 = telemetryEventCountSnapshot.errorHttpPublish;
        }
        if ((n & 0x400) != 0) {
            eventCounter11 = telemetryEventCountSnapshot.publishFailedEvents;
        }
        if ((n & 0x800) != 0) {
            eventCounter12 = telemetryEventCountSnapshot.eventsReceivedByProducer;
        }
        if ((n & 0x1000) != 0) {
            eventCounter13 = telemetryEventCountSnapshot.eventsPublishToQueueFailed;
        }
        if ((n & 0x2000) != 0) {
            eventCounter14 = telemetryEventCountSnapshot.eventsRetriedInQueue;
        }
        return telemetryEventCountSnapshot.copy(eventCounter, eventCounter2, eventCounter3, eventCounter4, eventCounter5, eventCounter6, eventCounter7, eventCounter8, eventCounter9, eventCounter10, eventCounter11, eventCounter12, eventCounter13, eventCounter14);
    }

    public int hashCode() {
        int result = this.eventsReceived.hashCode();
        result = result * 31 + this.eventsDropped.hashCode();
        result = result * 31 + this.eventsSent.hashCode();
        result = result * 31 + this.successPublish.hashCode();
        result = result * 31 + this.attemptPublish.hashCode();
        result = result * 31 + this.errorPublish.hashCode();
        result = result * 31 + this.successKinesisPublish.hashCode();
        result = result * 31 + this.errorKinesisPublish.hashCode();
        result = result * 31 + this.successHttpPublish.hashCode();
        result = result * 31 + this.errorHttpPublish.hashCode();
        result = result * 31 + this.publishFailedEvents.hashCode();
        result = result * 31 + this.eventsReceivedByProducer.hashCode();
        result = result * 31 + this.eventsPublishToQueueFailed.hashCode();
        result = result * 31 + this.eventsRetriedInQueue.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEventCountSnapshot)) {
            return false;
        }
        TelemetryEventCountSnapshot telemetryEventCountSnapshot = (TelemetryEventCountSnapshot)other;
        if (!Intrinsics.areEqual((Object)this.eventsReceived, (Object)telemetryEventCountSnapshot.eventsReceived)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsDropped, (Object)telemetryEventCountSnapshot.eventsDropped)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsSent, (Object)telemetryEventCountSnapshot.eventsSent)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successPublish, (Object)telemetryEventCountSnapshot.successPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.attemptPublish, (Object)telemetryEventCountSnapshot.attemptPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.errorPublish, (Object)telemetryEventCountSnapshot.errorPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successKinesisPublish, (Object)telemetryEventCountSnapshot.successKinesisPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.errorKinesisPublish, (Object)telemetryEventCountSnapshot.errorKinesisPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successHttpPublish, (Object)telemetryEventCountSnapshot.successHttpPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.errorHttpPublish, (Object)telemetryEventCountSnapshot.errorHttpPublish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.publishFailedEvents, (Object)telemetryEventCountSnapshot.publishFailedEvents)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsReceivedByProducer, (Object)telemetryEventCountSnapshot.eventsReceivedByProducer)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsPublishToQueueFailed, (Object)telemetryEventCountSnapshot.eventsPublishToQueueFailed)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.eventsRetriedInQueue, (Object)telemetryEventCountSnapshot.eventsRetriedInQueue);
    }

    public TelemetryEventCountSnapshot() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }
}

