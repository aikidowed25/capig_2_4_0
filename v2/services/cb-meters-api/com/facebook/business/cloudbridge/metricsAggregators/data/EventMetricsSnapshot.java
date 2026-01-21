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
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00b1\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005\u00a2\u0006\u0002\u0010\u0014J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u0015\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005H\u00c6\u0003J\u0015\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005H\u00c6\u0003J\u0015\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010>\u001a\u00020\u0003H\u00c6\u0003J\t\u0010?\u001a\u00020\u0003H\u00c6\u0003J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u0003H\u00c6\u0003J\t\u0010B\u001a\u00020\u0003H\u00c6\u0003J\u00d1\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00052\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005H\u00c6\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010G\u001a\u00020HH\u00d6\u0001J\u0006\u0010I\u001a\u00020JJ\b\u0010K\u001a\u00020\u0006H\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018\u00a8\u0006L"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "", "eventsReceived", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "eventsReceivedBreakdown", "", "", "eventsSent", "eventsSentBreakdown", "capiPublishAttempts", "capiPublishSuccess", "capiPublishError", "kinesisPublishSuccess", "kinesisPublishError", "httpPublishSuccess", "httpPublishError", "capiPublishErrorBreakdown", "domainsReceivedBreakdown", "", "domainsSentBreakdown", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Ljava/util/Map;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Ljava/util/Map;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getCapiPublishAttempts", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setCapiPublishAttempts", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getCapiPublishError", "setCapiPublishError", "getCapiPublishErrorBreakdown", "()Ljava/util/Map;", "setCapiPublishErrorBreakdown", "(Ljava/util/Map;)V", "getCapiPublishSuccess", "setCapiPublishSuccess", "getDomainsReceivedBreakdown", "setDomainsReceivedBreakdown", "getDomainsSentBreakdown", "setDomainsSentBreakdown", "getEventsReceived", "setEventsReceived", "getEventsReceivedBreakdown", "setEventsReceivedBreakdown", "getEventsSent", "setEventsSent", "getEventsSentBreakdown", "setEventsSentBreakdown", "getHttpPublishError", "setHttpPublishError", "getHttpPublishSuccess", "setHttpPublishSuccess", "getKinesisPublishError", "setKinesisPublishError", "getKinesisPublishSuccess", "setKinesisPublishSuccess", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class EventMetricsSnapshot {
    @NotNull
    private EventCounter eventsReceived;
    @NotNull
    private Map<String, EventCounter> eventsReceivedBreakdown;
    @NotNull
    private EventCounter eventsSent;
    @NotNull
    private Map<String, EventCounter> eventsSentBreakdown;
    @NotNull
    private EventCounter capiPublishAttempts;
    @NotNull
    private EventCounter capiPublishSuccess;
    @NotNull
    private EventCounter capiPublishError;
    @NotNull
    private EventCounter kinesisPublishSuccess;
    @NotNull
    private EventCounter kinesisPublishError;
    @NotNull
    private EventCounter httpPublishSuccess;
    @NotNull
    private EventCounter httpPublishError;
    @NotNull
    private Map<String, EventCounter> capiPublishErrorBreakdown;
    @NotNull
    private Map<String, Long> domainsReceivedBreakdown;
    @NotNull
    private Map<String, Long> domainsSentBreakdown;

    public EventMetricsSnapshot(@NotNull EventCounter eventsReceived, @NotNull Map<String, EventCounter> eventsReceivedBreakdown, @NotNull EventCounter eventsSent, @NotNull Map<String, EventCounter> eventsSentBreakdown, @NotNull EventCounter capiPublishAttempts, @NotNull EventCounter capiPublishSuccess, @NotNull EventCounter capiPublishError, @NotNull EventCounter kinesisPublishSuccess, @NotNull EventCounter kinesisPublishError, @NotNull EventCounter httpPublishSuccess, @NotNull EventCounter httpPublishError, @NotNull Map<String, EventCounter> capiPublishErrorBreakdown, @NotNull Map<String, Long> domainsReceivedBreakdown, @NotNull Map<String, Long> domainsSentBreakdown) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter(eventsReceivedBreakdown, (String)"eventsReceivedBreakdown");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter(eventsSentBreakdown, (String)"eventsSentBreakdown");
        Intrinsics.checkNotNullParameter((Object)capiPublishAttempts, (String)"capiPublishAttempts");
        Intrinsics.checkNotNullParameter((Object)capiPublishSuccess, (String)"capiPublishSuccess");
        Intrinsics.checkNotNullParameter((Object)capiPublishError, (String)"capiPublishError");
        Intrinsics.checkNotNullParameter((Object)kinesisPublishSuccess, (String)"kinesisPublishSuccess");
        Intrinsics.checkNotNullParameter((Object)kinesisPublishError, (String)"kinesisPublishError");
        Intrinsics.checkNotNullParameter((Object)httpPublishSuccess, (String)"httpPublishSuccess");
        Intrinsics.checkNotNullParameter((Object)httpPublishError, (String)"httpPublishError");
        Intrinsics.checkNotNullParameter(capiPublishErrorBreakdown, (String)"capiPublishErrorBreakdown");
        Intrinsics.checkNotNullParameter(domainsReceivedBreakdown, (String)"domainsReceivedBreakdown");
        Intrinsics.checkNotNullParameter(domainsSentBreakdown, (String)"domainsSentBreakdown");
        this.eventsReceived = eventsReceived;
        this.eventsReceivedBreakdown = eventsReceivedBreakdown;
        this.eventsSent = eventsSent;
        this.eventsSentBreakdown = eventsSentBreakdown;
        this.capiPublishAttempts = capiPublishAttempts;
        this.capiPublishSuccess = capiPublishSuccess;
        this.capiPublishError = capiPublishError;
        this.kinesisPublishSuccess = kinesisPublishSuccess;
        this.kinesisPublishError = kinesisPublishError;
        this.httpPublishSuccess = httpPublishSuccess;
        this.httpPublishError = httpPublishError;
        this.capiPublishErrorBreakdown = capiPublishErrorBreakdown;
        this.domainsReceivedBreakdown = domainsReceivedBreakdown;
        this.domainsSentBreakdown = domainsSentBreakdown;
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
    public final Map<String, EventCounter> getEventsReceivedBreakdown() {
        return this.eventsReceivedBreakdown;
    }

    public final void setEventsReceivedBreakdown(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.eventsReceivedBreakdown = map;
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
    public final Map<String, EventCounter> getEventsSentBreakdown() {
        return this.eventsSentBreakdown;
    }

    public final void setEventsSentBreakdown(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.eventsSentBreakdown = map;
    }

    @NotNull
    public final EventCounter getCapiPublishAttempts() {
        return this.capiPublishAttempts;
    }

    public final void setCapiPublishAttempts(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.capiPublishAttempts = eventCounter;
    }

    @NotNull
    public final EventCounter getCapiPublishSuccess() {
        return this.capiPublishSuccess;
    }

    public final void setCapiPublishSuccess(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.capiPublishSuccess = eventCounter;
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
    public final EventCounter getKinesisPublishSuccess() {
        return this.kinesisPublishSuccess;
    }

    public final void setKinesisPublishSuccess(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.kinesisPublishSuccess = eventCounter;
    }

    @NotNull
    public final EventCounter getKinesisPublishError() {
        return this.kinesisPublishError;
    }

    public final void setKinesisPublishError(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.kinesisPublishError = eventCounter;
    }

    @NotNull
    public final EventCounter getHttpPublishSuccess() {
        return this.httpPublishSuccess;
    }

    public final void setHttpPublishSuccess(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.httpPublishSuccess = eventCounter;
    }

    @NotNull
    public final EventCounter getHttpPublishError() {
        return this.httpPublishError;
    }

    public final void setHttpPublishError(@NotNull EventCounter eventCounter) {
        Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
        this.httpPublishError = eventCounter;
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
    public final Map<String, Long> getDomainsReceivedBreakdown() {
        return this.domainsReceivedBreakdown;
    }

    public final void setDomainsReceivedBreakdown(@NotNull Map<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.domainsReceivedBreakdown = map;
    }

    @NotNull
    public final Map<String, Long> getDomainsSentBreakdown() {
        return this.domainsSentBreakdown;
    }

    public final void setDomainsSentBreakdown(@NotNull Map<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.domainsSentBreakdown = map;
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
    public final Map<String, EventCounter> component2() {
        return this.eventsReceivedBreakdown;
    }

    @NotNull
    public final EventCounter component3() {
        return this.eventsSent;
    }

    @NotNull
    public final Map<String, EventCounter> component4() {
        return this.eventsSentBreakdown;
    }

    @NotNull
    public final EventCounter component5() {
        return this.capiPublishAttempts;
    }

    @NotNull
    public final EventCounter component6() {
        return this.capiPublishSuccess;
    }

    @NotNull
    public final EventCounter component7() {
        return this.capiPublishError;
    }

    @NotNull
    public final EventCounter component8() {
        return this.kinesisPublishSuccess;
    }

    @NotNull
    public final EventCounter component9() {
        return this.kinesisPublishError;
    }

    @NotNull
    public final EventCounter component10() {
        return this.httpPublishSuccess;
    }

    @NotNull
    public final EventCounter component11() {
        return this.httpPublishError;
    }

    @NotNull
    public final Map<String, EventCounter> component12() {
        return this.capiPublishErrorBreakdown;
    }

    @NotNull
    public final Map<String, Long> component13() {
        return this.domainsReceivedBreakdown;
    }

    @NotNull
    public final Map<String, Long> component14() {
        return this.domainsSentBreakdown;
    }

    @NotNull
    public final EventMetricsSnapshot copy(@NotNull EventCounter eventsReceived, @NotNull Map<String, EventCounter> eventsReceivedBreakdown, @NotNull EventCounter eventsSent, @NotNull Map<String, EventCounter> eventsSentBreakdown, @NotNull EventCounter capiPublishAttempts, @NotNull EventCounter capiPublishSuccess, @NotNull EventCounter capiPublishError, @NotNull EventCounter kinesisPublishSuccess, @NotNull EventCounter kinesisPublishError, @NotNull EventCounter httpPublishSuccess, @NotNull EventCounter httpPublishError, @NotNull Map<String, EventCounter> capiPublishErrorBreakdown, @NotNull Map<String, Long> domainsReceivedBreakdown, @NotNull Map<String, Long> domainsSentBreakdown) {
        Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
        Intrinsics.checkNotNullParameter(eventsReceivedBreakdown, (String)"eventsReceivedBreakdown");
        Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
        Intrinsics.checkNotNullParameter(eventsSentBreakdown, (String)"eventsSentBreakdown");
        Intrinsics.checkNotNullParameter((Object)capiPublishAttempts, (String)"capiPublishAttempts");
        Intrinsics.checkNotNullParameter((Object)capiPublishSuccess, (String)"capiPublishSuccess");
        Intrinsics.checkNotNullParameter((Object)capiPublishError, (String)"capiPublishError");
        Intrinsics.checkNotNullParameter((Object)kinesisPublishSuccess, (String)"kinesisPublishSuccess");
        Intrinsics.checkNotNullParameter((Object)kinesisPublishError, (String)"kinesisPublishError");
        Intrinsics.checkNotNullParameter((Object)httpPublishSuccess, (String)"httpPublishSuccess");
        Intrinsics.checkNotNullParameter((Object)httpPublishError, (String)"httpPublishError");
        Intrinsics.checkNotNullParameter(capiPublishErrorBreakdown, (String)"capiPublishErrorBreakdown");
        Intrinsics.checkNotNullParameter(domainsReceivedBreakdown, (String)"domainsReceivedBreakdown");
        Intrinsics.checkNotNullParameter(domainsSentBreakdown, (String)"domainsSentBreakdown");
        return new EventMetricsSnapshot(eventsReceived, eventsReceivedBreakdown, eventsSent, eventsSentBreakdown, capiPublishAttempts, capiPublishSuccess, capiPublishError, kinesisPublishSuccess, kinesisPublishError, httpPublishSuccess, httpPublishError, capiPublishErrorBreakdown, domainsReceivedBreakdown, domainsSentBreakdown);
    }

    public static /* synthetic */ EventMetricsSnapshot copy$default(EventMetricsSnapshot eventMetricsSnapshot, EventCounter eventCounter, Map map, EventCounter eventCounter2, Map map2, EventCounter eventCounter3, EventCounter eventCounter4, EventCounter eventCounter5, EventCounter eventCounter6, EventCounter eventCounter7, EventCounter eventCounter8, EventCounter eventCounter9, Map map3, Map map4, Map map5, int n, Object object) {
        if ((n & 1) != 0) {
            eventCounter = eventMetricsSnapshot.eventsReceived;
        }
        if ((n & 2) != 0) {
            map = eventMetricsSnapshot.eventsReceivedBreakdown;
        }
        if ((n & 4) != 0) {
            eventCounter2 = eventMetricsSnapshot.eventsSent;
        }
        if ((n & 8) != 0) {
            map2 = eventMetricsSnapshot.eventsSentBreakdown;
        }
        if ((n & 0x10) != 0) {
            eventCounter3 = eventMetricsSnapshot.capiPublishAttempts;
        }
        if ((n & 0x20) != 0) {
            eventCounter4 = eventMetricsSnapshot.capiPublishSuccess;
        }
        if ((n & 0x40) != 0) {
            eventCounter5 = eventMetricsSnapshot.capiPublishError;
        }
        if ((n & 0x80) != 0) {
            eventCounter6 = eventMetricsSnapshot.kinesisPublishSuccess;
        }
        if ((n & 0x100) != 0) {
            eventCounter7 = eventMetricsSnapshot.kinesisPublishError;
        }
        if ((n & 0x200) != 0) {
            eventCounter8 = eventMetricsSnapshot.httpPublishSuccess;
        }
        if ((n & 0x400) != 0) {
            eventCounter9 = eventMetricsSnapshot.httpPublishError;
        }
        if ((n & 0x800) != 0) {
            map3 = eventMetricsSnapshot.capiPublishErrorBreakdown;
        }
        if ((n & 0x1000) != 0) {
            map4 = eventMetricsSnapshot.domainsReceivedBreakdown;
        }
        if ((n & 0x2000) != 0) {
            map5 = eventMetricsSnapshot.domainsSentBreakdown;
        }
        return eventMetricsSnapshot.copy(eventCounter, map, eventCounter2, map2, eventCounter3, eventCounter4, eventCounter5, eventCounter6, eventCounter7, eventCounter8, eventCounter9, map3, map4, map5);
    }

    public int hashCode() {
        int result = this.eventsReceived.hashCode();
        result = result * 31 + ((Object)this.eventsReceivedBreakdown).hashCode();
        result = result * 31 + this.eventsSent.hashCode();
        result = result * 31 + ((Object)this.eventsSentBreakdown).hashCode();
        result = result * 31 + this.capiPublishAttempts.hashCode();
        result = result * 31 + this.capiPublishSuccess.hashCode();
        result = result * 31 + this.capiPublishError.hashCode();
        result = result * 31 + this.kinesisPublishSuccess.hashCode();
        result = result * 31 + this.kinesisPublishError.hashCode();
        result = result * 31 + this.httpPublishSuccess.hashCode();
        result = result * 31 + this.httpPublishError.hashCode();
        result = result * 31 + ((Object)this.capiPublishErrorBreakdown).hashCode();
        result = result * 31 + ((Object)this.domainsReceivedBreakdown).hashCode();
        result = result * 31 + ((Object)this.domainsSentBreakdown).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventMetricsSnapshot)) {
            return false;
        }
        EventMetricsSnapshot eventMetricsSnapshot = (EventMetricsSnapshot)other;
        if (!Intrinsics.areEqual((Object)this.eventsReceived, (Object)eventMetricsSnapshot.eventsReceived)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventsReceivedBreakdown, eventMetricsSnapshot.eventsReceivedBreakdown)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventsSent, (Object)eventMetricsSnapshot.eventsSent)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventsSentBreakdown, eventMetricsSnapshot.eventsSentBreakdown)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.capiPublishAttempts, (Object)eventMetricsSnapshot.capiPublishAttempts)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.capiPublishSuccess, (Object)eventMetricsSnapshot.capiPublishSuccess)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.capiPublishError, (Object)eventMetricsSnapshot.capiPublishError)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.kinesisPublishSuccess, (Object)eventMetricsSnapshot.kinesisPublishSuccess)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.kinesisPublishError, (Object)eventMetricsSnapshot.kinesisPublishError)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.httpPublishSuccess, (Object)eventMetricsSnapshot.httpPublishSuccess)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.httpPublishError, (Object)eventMetricsSnapshot.httpPublishError)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.capiPublishErrorBreakdown, eventMetricsSnapshot.capiPublishErrorBreakdown)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.domainsReceivedBreakdown, eventMetricsSnapshot.domainsReceivedBreakdown)) {
            return false;
        }
        return Intrinsics.areEqual(this.domainsSentBreakdown, eventMetricsSnapshot.domainsSentBreakdown);
    }
}

