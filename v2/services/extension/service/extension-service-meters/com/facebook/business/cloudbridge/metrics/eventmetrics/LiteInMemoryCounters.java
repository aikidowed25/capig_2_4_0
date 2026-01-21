/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters$DefaultImpls
 *  io.micrometer.core.instrument.Counter
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCountersUtils;
import com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters;
import io.micrometer.core.instrument.Counter;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\"\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J \u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010!\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010$\u001a\u00020\u001fH\u0016J\u0018\u0010%\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u001fH\u0016J\u0018\u0010'\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u0018\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u0018\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010+\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010,\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010-\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J \u0010.\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010/\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0018\u00100\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J \u00101\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0018\u00102\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J \u00103\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0018\u00104\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u00105\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0018\u00106\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070:H\u0016J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0006H\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\n\u00a8\u0006<"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/LiteInMemoryCounters;", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "(Lcom/facebook/business/capig/extension/service/meters/Meters;)V", "lastFiredTimes", "", "", "Ljava/util/concurrent/atomic/AtomicLong;", "getLastFiredTimes", "()Ljava/util/Map;", "pixelCategoryDomains", "", "getPixelCategoryDomains", "()Ljava/util/Set;", "pixelCategoryEventNameCounter", "", "", "getPixelCategoryEventNameCounter", "getPixelDomainCount", "", "category", "pixelID", "domainName", "getPixelDomainCounter", "Lio/micrometer/core/instrument/Counter;", "getPixelEventCount", "eventName", "getPixelEventCounter", "getProducerCounter", "incConversionsAPIPublishSuccess", "", "code", "incConversionsAPIResponseErrorCode", "incEventPublishFailed", "id", "incEventPublishToQueueFailed", "incEventReceived", "incEventReceivedByProducer", "incEventRetriesInQueue", "incEventSent", "incHttpPublishSuccess", "destId", "incHttpResponseErrorCode", "incKinesisPublishSuccess", "incKinesisResponseErrorCode", "incPixelDomain", "incPixelDomainEventReceived", "incPixelDomainEventSent", "incPixelEvent", "incPixelEventPolicyDropped", "incPixelPublish", "incPixelSourceEventError", "incProducerEvent", "incSDKSourceEventError", "incWebhookEventReceived", "webhookId", "readAndResetPixelCategoryDomains", "", "readAndResetPixelCategoryEventNameCounter", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class LiteInMemoryCounters
implements Counters {
    @NotNull
    private final Meters meters;
    @NotNull
    private final Map<String, AtomicLong> lastFiredTimes;
    @NotNull
    private final Set<String> pixelCategoryDomains;
    @NotNull
    private final Map<String, Integer> pixelCategoryEventNameCounter;

    @Inject
    public LiteInMemoryCounters(@NotNull Meters meters) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        this.meters = meters;
        this.lastFiredTimes = MapsKt.emptyMap();
        ConcurrentHashMap.KeySetView keySetView = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetView, (String)"newKeySet(...)");
        this.pixelCategoryDomains = keySetView;
        this.pixelCategoryEventNameCounter = new ConcurrentHashMap();
    }

    @NotNull
    public Map<String, AtomicLong> getLastFiredTimes() {
        return this.lastFiredTimes;
    }

    @NotNull
    public Set<String> getPixelCategoryDomains() {
        return this.pixelCategoryDomains;
    }

    @NotNull
    public Map<String, Integer> getPixelCategoryEventNameCounter() {
        return this.pixelCategoryEventNameCounter;
    }

    @NotNull
    public Set<String> readAndResetPixelCategoryDomains() {
        Set domains = CollectionsKt.toSet((Iterable)this.getPixelCategoryDomains());
        this.getPixelCategoryDomains().clear();
        return domains;
    }

    @NotNull
    public Map<String, Integer> readAndResetPixelCategoryEventNameCounter() {
        Map counter = MapsKt.toMap(this.getPixelCategoryEventNameCounter());
        this.getPixelCategoryEventNameCounter().clear();
        return counter;
    }

    private final Counter getPixelEventCounter(String category, String pixelID, String eventName) {
        return InMemoryCountersUtils.INSTANCE.getPixelEventCounter(this.meters, category, pixelID, eventName);
    }

    private final Counter getProducerCounter(String category) {
        return InMemoryCountersUtils.INSTANCE.getProducerCounter(this.meters, category);
    }

    private final Counter getPixelDomainCounter(String category, String pixelID, String domainName) {
        return InMemoryCountersUtils.INSTANCE.getPixelDomainCounter(this.meters, category, pixelID, domainName);
    }

    public long getPixelEventCount(@NotNull String category, @NotNull String pixelID, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)category, (String)"category");
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        return (long)this.getPixelEventCounter(category, pixelID, eventName).count();
    }

    public long getPixelDomainCount(@NotNull String category, @NotNull String pixelID, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter((Object)category, (String)"category");
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        return (long)this.getPixelDomainCounter(category, pixelID, domainName).count();
    }

    public void incEventReceived(@NotNull String id, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.incPixelEvent("received", id, eventName);
    }

    public void incEventPublishFailed(@NotNull String id, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.incPixelEvent("publish_failed", id, eventName);
    }

    public void incEventReceivedByProducer() {
        this.incProducerEvent("received_by_producer");
    }

    public void incEventPublishToQueueFailed() {
        this.incProducerEvent("publish_to_queue_failed");
    }

    public void incEventRetriesInQueue(@NotNull String id, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.incPixelEvent("retried_in_queue", id, eventName);
    }

    public void incPixelEventPolicyDropped(@NotNull String pixelID, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.incPixelEvent("dropped_policy", pixelID, eventName);
    }

    public void incEventSent(@NotNull String id, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.incPixelEvent("sent", id, eventName);
    }

    public void incSDKSourceEventError(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("sdk_source_error", pixelID, code);
    }

    public void incPixelSourceEventError(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("pixel_source_error", pixelID, code);
    }

    public void incConversionsAPIPublishSuccess(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("capi_publish_success", pixelID, code);
    }

    public void incConversionsAPIResponseErrorCode(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("capi_response_error", pixelID, code);
    }

    public void incKinesisPublishSuccess(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("kinesis_publish_success", pixelID, code);
    }

    public void incKinesisResponseErrorCode(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("kinesis_response_error", pixelID, code);
    }

    public void incHttpPublishSuccess(@NotNull String destId, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)destId, (String)"destId");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("http_publish_success", destId, code);
    }

    public void incHttpResponseErrorCode(@NotNull String destId, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)destId, (String)"destId");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelPublish("http_response_error", destId, code);
    }

    public void incPixelDomainEventReceived(@NotNull String pixelID, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        this.incPixelDomain("received", pixelID, domainName);
    }

    public void incPixelDomainEventSent(@NotNull String pixelID, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        this.incPixelDomain("sent", pixelID, domainName);
    }

    public void incWebhookEventReceived(@NotNull String webhookId, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)webhookId, (String)"webhookId");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.incPixelEvent("webhook_received", webhookId, eventName);
    }

    private final void incPixelEvent(String category, String pixelID, String eventName) {
        String eventNameKey = pixelID + "." + category + "." + InMemoryCountersUtils.INSTANCE.encode(eventName);
        this.getPixelCategoryEventNameCounter().merge(eventNameKey, 1, (arg_0, arg_1) -> LiteInMemoryCounters.incPixelEvent$lambda$0(incPixelEvent.1.INSTANCE, arg_0, arg_1));
        this.getPixelEventCounter(category, pixelID, "").increment();
    }

    private final void incPixelPublish(String category, String pixelID, String eventName) {
        this.getPixelEventCounter(category, pixelID, eventName).increment();
    }

    private final void incProducerEvent(String category) {
        InMemoryCountersUtils.INSTANCE.incProducerEvent(this.meters, category);
    }

    private final void incPixelDomain(String category, String pixelID, String domainName) {
        String domainNameKey = pixelID + "." + category + "." + InMemoryCountersUtils.INSTANCE.encode(domainName);
        this.getPixelCategoryDomains().add(domainNameKey);
        this.getPixelDomainCounter(category, pixelID, "").increment();
    }

    @NotNull
    public String decode(@NotNull String data) {
        return Counters.DefaultImpls.decode((Counters)this, (String)data);
    }

    @NotNull
    public String encode(@NotNull String data) {
        return Counters.DefaultImpls.encode((Counters)this, (String)data);
    }

    private static final Integer incPixelEvent$lambda$0(Function2 $tmp0, Object p0, Object p1) {
        return (Integer)$tmp0.invoke(p0, p1);
    }
}

