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
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCountersUtils;
import io.micrometer.core.instrument.Counter;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 <2\u00020\u0001:\u0001<B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J \u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J \u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010!\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010$\u001a\u00020\u001fH\u0016J\u0018\u0010%\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u001fH\u0016J\u0018\u0010'\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u0018\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u0018\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010+\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010,\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u0010-\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J \u0010.\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0018\u0010/\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0018\u00100\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J \u00101\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0018\u00102\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u0018\u00103\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u00104\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0018\u00105\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0018\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020\u000709H\u0016J\u0014\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100;H\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\n\u00a8\u0006="}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/InMemoryCounters;", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "(Lcom/facebook/business/capig/extension/service/meters/Meters;)V", "lastFiredTimes", "", "", "Ljava/util/concurrent/atomic/AtomicLong;", "getLastFiredTimes", "()Ljava/util/Map;", "pixelCategoryDomains", "", "getPixelCategoryDomains", "()Ljava/util/Set;", "pixelCategoryEventNameCounter", "", "getPixelCategoryEventNameCounter", "getPixelDomainCount", "", "category", "pixelID", "domainName", "getPixelDomainCounter", "Lio/micrometer/core/instrument/Counter;", "getPixelEventCount", "eventName", "getPixelEventCounter", "getPixelLastFiredTimeRef", "getProducerCounter", "incConversionsAPIPublishSuccess", "", "code", "incConversionsAPIResponseErrorCode", "incEventPublishFailed", "id", "incEventPublishToQueueFailed", "incEventReceived", "incEventReceivedByProducer", "incEventRetriesInQueue", "incEventSent", "incHttpPublishSuccess", "destId", "incHttpResponseErrorCode", "incKinesisPublishSuccess", "incKinesisResponseErrorCode", "incPixelDomain", "incPixelDomainEventReceived", "incPixelDomainEventSent", "incPixelEvent", "incPixelEventPolicyDropped", "incPixelSourceEventError", "incProducerEvent", "incSDKSourceEventError", "incWebhookEventReceived", "webhookId", "readAndResetPixelCategoryDomains", "", "readAndResetPixelCategoryEventNameCounter", "", "Companion", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class InMemoryCounters
implements Counters {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Meters meters;
    @NotNull
    private final Set<String> pixelCategoryDomains;
    @NotNull
    private final Map<String, Integer> pixelCategoryEventNameCounter;
    @NotNull
    private final Map<String, AtomicLong> lastFiredTimes;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public InMemoryCounters(@NotNull Meters meters) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        this.meters = meters;
        ConcurrentHashMap.KeySetView keySetView = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetView, (String)"newKeySet(...)");
        this.pixelCategoryDomains = keySetView;
        this.pixelCategoryEventNameCounter = new ConcurrentHashMap();
        this.lastFiredTimes = new ConcurrentHashMap();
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
    public Map<String, AtomicLong> getLastFiredTimes() {
        return this.lastFiredTimes;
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

    private final Counter getProducerCounter(String category) {
        return InMemoryCountersUtils.INSTANCE.getProducerCounter(this.meters, category);
    }

    private final Counter getPixelEventCounter(String category, String pixelID, String eventName) {
        return InMemoryCountersUtils.INSTANCE.getPixelEventCounter(this.meters, category, pixelID, eventName);
    }

    private final Counter getPixelDomainCounter(String category, String pixelID, String domainName) {
        return InMemoryCountersUtils.INSTANCE.getPixelDomainCounter(this.meters, category, pixelID, domainName);
    }

    private final AtomicLong getPixelLastFiredTimeRef(String category, String pixelID, String eventName) {
        AtomicLong atomicLong = this.getLastFiredTimes().computeIfAbsent(pixelID + "." + category + "." + InMemoryCountersUtils.INSTANCE.encode(eventName), arg_0 -> InMemoryCounters.getPixelLastFiredTimeRef$lambda$0((Function1)new Function1<String, AtomicLong>(this, pixelID, category, eventName){
            final /* synthetic */ InMemoryCounters this$0;
            final /* synthetic */ String $pixelID;
            final /* synthetic */ String $category;
            final /* synthetic */ String $eventName;
            {
                this.this$0 = $receiver;
                this.$pixelID = $pixelID;
                this.$category = $category;
                this.$eventName = $eventName;
                super(1);
            }

            public final AtomicLong invoke(String it) {
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                String[] stringArray = new String[]{"pixel", this.$pixelID, "category", this.$category, "event", InMemoryCountersUtils.INSTANCE.encode(this.$eventName)};
                return InMemoryCounters.access$getMeters$p(this.this$0).gaugeLong("lastFired", stringArray);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)atomicLong, (String)"computeIfAbsent(...)");
        return atomicLong;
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

    public void incSDKSourceEventError(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("sdk_source_error", pixelID, code);
    }

    public void incPixelSourceEventError(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("pixel_source_error", pixelID, code);
    }

    public void incConversionsAPIPublishSuccess(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("capi_publish_success", pixelID, code);
    }

    public void incConversionsAPIResponseErrorCode(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("capi_response_error", pixelID, code);
    }

    public void incKinesisPublishSuccess(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("kinesis_publish_success", pixelID, code);
    }

    public void incKinesisResponseErrorCode(@NotNull String pixelID, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("kinesis_response_error", pixelID, code);
    }

    public void incHttpPublishSuccess(@NotNull String destId, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)destId, (String)"destId");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("http_publish_success", destId, code);
    }

    public void incHttpResponseErrorCode(@NotNull String destId, @NotNull String code) {
        Intrinsics.checkNotNullParameter((Object)destId, (String)"destId");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.incPixelEvent("http_response_error", destId, code);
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
        this.getPixelLastFiredTimeRef(category, pixelID, eventName).set(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
        this.getPixelEventCounter(category, pixelID, eventName).increment();
        logger.trace((Function0)new Function0<Object>(category, pixelID, eventName){
            final /* synthetic */ String $category;
            final /* synthetic */ String $pixelID;
            final /* synthetic */ String $eventName;
            {
                this.$category = $category;
                this.$pixelID = $pixelID;
                this.$eventName = $eventName;
                super(0);
            }

            public final Object invoke() {
                return "Incrementing pixel counters: category=" + this.$category + " pixelID=" + this.$pixelID + " eventName=" + this.$eventName;
            }
        });
    }

    private final void incProducerEvent(String category) {
        InMemoryCountersUtils.INSTANCE.incProducerEvent(this.meters, category);
    }

    private final void incPixelDomain(String category, String pixelID, String domainName) {
        this.getPixelCategoryDomains().add(pixelID + "." + category + "." + InMemoryCountersUtils.INSTANCE.encode(domainName));
        this.getPixelDomainCounter(category, pixelID, domainName).increment();
    }

    @NotNull
    public String decode(@NotNull String data) {
        return Counters.DefaultImpls.decode((Counters)this, (String)data);
    }

    @NotNull
    public String encode(@NotNull String data) {
        return Counters.DefaultImpls.encode((Counters)this, (String)data);
    }

    private static final AtomicLong getPixelLastFiredTimeRef$lambda$0(Function1 $tmp0, Object p0) {
        return (AtomicLong)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Meters access$getMeters$p(InMemoryCounters $this) {
        return $this.meters;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/InMemoryCounters$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

