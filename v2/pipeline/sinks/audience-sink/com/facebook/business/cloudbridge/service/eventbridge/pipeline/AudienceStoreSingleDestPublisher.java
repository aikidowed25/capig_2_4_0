/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.managers.interfaces.AudienceDataManager
 *  com.facebook.business.audience.vos.AudienceEventVO
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AudienceStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.audience.managers.interfaces.AudienceDataManager;
import com.facebook.business.audience.vos.AudienceEventVO;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreSingleDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AudienceStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreSingleDestPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "audienceDataManager", "Lcom/facebook/business/audience/managers/interfaces/AudienceDataManager;", "destConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/audience/managers/interfaces/AudienceDataManager;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "audienceConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AudienceStorageConfig;", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "isValidConfig", "", "publish", "", "events", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordEventProcessingTime", "toAudienceEventVO", "Lcom/facebook/business/audience/vos/AudienceEventVO;", "from", "Companion", "signals.cloudbridge.v2.pipeline.sinks.audience-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceStoreSingleDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceStoreSingleDestPublisher.kt\ncom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreSingleDestPublisher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1557#2:123\n1628#2,3:124\n1863#2,2:127\n1863#2,2:129\n1#3:131\n*S KotlinDebug\n*F\n+ 1 AudienceStoreSingleDestPublisher.kt\ncom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreSingleDestPublisher\n*L\n46#1:123\n46#1:124,3\n50#1:127,2\n59#1:129,2\n*E\n"})
public final class AudienceStoreSingleDestPublisher
implements EventsPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceDataManager audienceDataManager;
    @NotNull
    private final DataDestinationConfig destConfig;
    @NotNull
    private final Counters counters;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final DataDestinationType destinationType;
    @Nullable
    private final AudienceStorageConfig audienceConfig;
    @NotNull
    public static final String DEST_NAME = "audience_store_dest";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public AudienceStoreSingleDestPublisher(@NotNull AudienceDataManager audienceDataManager, @NotNull DataDestinationConfig destConfig, @NotNull Counters counters, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)audienceDataManager, (String)"audienceDataManager");
        Intrinsics.checkNotNullParameter((Object)destConfig, (String)"destConfig");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.audienceDataManager = audienceDataManager;
        this.destConfig = destConfig;
        this.counters = counters;
        this.metrics = metrics;
        this.destinationType = DataDestinationType.AUDIENCE_STORAGE;
        this.audienceConfig = (AudienceStorageConfig)ConversionKt.readConfig((Map)this.destConfig.getCustomConfigs(), (String)AudienceStorageConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(AudienceStorageConfig.class));
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> events, @NotNull Continuation<? super Unit> $completion) {
        void $this$mapTo$iv$iv;
        if (!this.isValidConfig()) {
            return Unit.INSTANCE;
        }
        AudienceStorageConfig audienceStorageConfig = this.audienceConfig;
        Intrinsics.checkNotNull((Object)audienceStorageConfig);
        AudienceStorageConfig validatedAudienceConfig = audienceStorageConfig;
        logger.debug((Function0)new Function0<Object>(events, this){
            final /* synthetic */ List<ProcessableEvent> $events;
            final /* synthetic */ AudienceStoreSingleDestPublisher this$0;
            {
                this.$events = $events;
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                return "Total events Audience Store Publisher received: {" + this.$events.size() + " for destination Id: " + AudienceStoreSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + "} ";
            }
        });
        if (events.isEmpty()) {
            logger.info((Function0)publish.3.INSTANCE);
            return Unit.INSTANCE;
        }
        Iterable $this$map$iv = events;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            ProcessableEvent processableEvent = (ProcessableEvent)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toAudienceEventVO((ProcessableEvent)it));
        }
        List audienceEvents = (List)destination$iv$iv;
        this.audienceDataManager.addEventsToStore(validatedAudienceConfig.getStoreId(), audienceEvents);
        Iterable $this$forEach$iv = events;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ProcessableEvent it = (ProcessableEvent)element$iv;
            boolean bl = false;
            String string = it.getServerSideEvent().getOriginalEventName();
            if (string == null) {
                string = it.getServerSideEvent().getEventName();
            }
            String eventName = string;
            this.counters.incEventSent(this.destConfig.getId(), PipelineUtilsKt.getEventName((String)eventName));
        }
        this.recordEventProcessingTime(events);
        return Unit.INSTANCE;
    }

    private final void recordEventProcessingTime(List<ProcessableEvent> events) {
        Iterable $this$forEach$iv = events;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ProcessableEvent it = (ProcessableEvent)element$iv;
            boolean bl = false;
            EventProcessingTimeInfoData eventProcessingTimeInfo = it.getEventProcessingTimeInfo();
            CloudbridgeMetricsTime cloudbridgeMetricsTime = eventProcessingTimeInfo.getCloudbridgeMetricsTime();
            CloudbridgeMetricsTracker tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("pipeline_e2e_" + eventProcessingTimeInfo.getSource() + "_audience_store_dest"), (boolean)false, (int)2, null);
            if (!((Boolean)tracker.isEnabled().invoke()).booleanValue()) continue;
            tracker.stop(cloudbridgeMetricsTime);
        }
    }

    private final boolean isValidConfig() {
        if (!this.destConfig.getEnabled()) {
            logger.info((Function0)new Function0<Object>(this){
                final /* synthetic */ AudienceStoreSingleDestPublisher this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final Object invoke() {
                    return "Publishing disabled for " + AudienceStoreSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + "; not sending event to audience store.";
                }
            });
            return false;
        }
        AudienceStorageConfig audienceStorageConfig = this.audienceConfig;
        CharSequence charSequence = audienceStorageConfig != null ? audienceStorageConfig.getStoreId() : null;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            logger.info((Function0)new Function0<Object>(this){
                final /* synthetic */ AudienceStoreSingleDestPublisher this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final Object invoke() {
                    return "Invalid audience Config:" + AudienceStoreSingleDestPublisher.access$getAudienceConfig$p(this.this$0) + " for: " + AudienceStoreSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + "; not sending event to Audience Store API.";
                }
            });
            return false;
        }
        return true;
    }

    private final AudienceEventVO toAudienceEventVO(ProcessableEvent from) {
        Map map;
        Comparable<Long> comparable;
        String string;
        block6: {
            block5: {
                String string2 = from.getServerSideEvent().getEventName();
                if (string2 == null) {
                    string2 = string = "";
                }
                if ((comparable = from.getServerSideEvent().getEventTimeMillis()) == null) break block5;
                long it = ((Number)((Object)comparable)).longValue();
                boolean bl = false;
                Instant instant = Instant.ofEpochMilli(it);
                comparable = instant;
                if (instant != null) break block6;
            }
            comparable = Instant.now();
        }
        Comparable<Long> comparable2 = comparable;
        Object object = from.getServerSideEvent().getCustomData();
        Map map2 = map = object != null && (object = object.getProperties()) != null ? (Map)object : MapsKt.emptyMap();
        Object object2 = from.getServerSideEvent().getActionSource();
        if (object2 == null || (object2 = object2.toString()) == null) {
            object2 = "";
        }
        Object object3 = object2;
        String string3 = from.getServerSideEvent().getEventSourceUrl();
        String string4 = from.getServerSideEvent().getReferrerUrl();
        ServerSideEvent.UserData userData = from.getServerSideEvent().getUserData();
        String string5 = userData != null ? userData.getClientIpAddress() : null;
        ServerSideEvent.UserData userData2 = from.getServerSideEvent().getUserData();
        String string6 = userData2 != null ? userData2.getClientUserAgent() : null;
        Object object4 = from.getServerSideEvent().getUserData();
        String string7 = object4 != null && (object4 = object4.getEmail()) != null ? (String)CollectionsKt.firstOrNull((List)object4) : null;
        Object object5 = from.getServerSideEvent().getUserData();
        String string8 = object5 != null && (object5 = object5.getPhone()) != null ? (String)CollectionsKt.firstOrNull((List)object5) : null;
        Object object6 = from.getServerSideEvent().getUserData();
        String string9 = object6 != null && (object6 = object6.getGender()) != null ? (String)CollectionsKt.firstOrNull((List)object6) : null;
        Object object7 = from.getServerSideEvent().getUserData();
        String string10 = object7 != null && (object7 = object7.getState()) != null ? (String)CollectionsKt.firstOrNull((List)object7) : null;
        Object object8 = from.getServerSideEvent().getUserData();
        String string11 = object8 != null && (object8 = object8.getFirstName()) != null ? (String)CollectionsKt.firstOrNull((List)object8) : null;
        Object object9 = from.getServerSideEvent().getUserData();
        String string12 = object9 != null && (object9 = object9.getLastName()) != null ? (String)CollectionsKt.firstOrNull((List)object9) : null;
        Object object10 = from.getServerSideEvent().getUserData();
        String string13 = object10 != null && (object10 = object10.getCity()) != null ? (String)CollectionsKt.firstOrNull((List)object10) : null;
        Object object11 = from.getServerSideEvent().getUserData();
        String string14 = object11 != null && (object11 = object11.getZip()) != null ? (String)CollectionsKt.firstOrNull((List)object11) : null;
        Object object12 = from.getServerSideEvent().getUserData();
        String string15 = object12 != null && (object12 = object12.getCountry()) != null ? (String)CollectionsKt.firstOrNull((List)object12) : null;
        Object object13 = from.getServerSideEvent().getUserData();
        String string16 = object13 != null && (object13 = object13.getMadId()) != null ? (String)CollectionsKt.firstOrNull((List)object13) : null;
        Object object14 = from.getServerSideEvent().getUserData();
        String string17 = object14 != null && (object14 = object14.getExternalId()) != null ? (String)CollectionsKt.firstOrNull((List)object14) : null;
        ServerSideEvent.UserData userData3 = from.getServerSideEvent().getUserData();
        String string18 = userData3 != null ? userData3.getClickId() : null;
        ServerSideEvent.AppData appData = from.getServerSideEvent().getAppData();
        String string19 = appData != null ? appData.getCampaignIds() : null;
        ServerSideEvent.UserData userData4 = from.getServerSideEvent().getUserData();
        String string20 = userData4 != null ? userData4.getAnonid() : null;
        ServerSideEvent.CustomData customData = from.getServerSideEvent().getCustomData();
        String string21 = customData != null ? customData.getSgwEntityId() : null;
        ServerSideEvent.UserData userData5 = from.getServerSideEvent().getUserData();
        String string22 = userData5 != null ? userData5.getBrowserId() : null;
        Intrinsics.checkNotNull((Object)comparable2);
        return new AudienceEventVO(string, (Instant)comparable2, map, (String)object3, string3, string4, string5, string6, string7, string8, string9, null, null, null, string11, string12, null, string10, string13, string14, string15, string16, string21, string17, string18, string19, string20, string22);
    }

    public void close() {
        EventsPublisher.DefaultImpls.close((EventsPublisher)this);
    }

    public static final /* synthetic */ DataDestinationConfig access$getDestConfig$p(AudienceStoreSingleDestPublisher $this) {
        return $this.destConfig;
    }

    public static final /* synthetic */ AudienceStorageConfig access$getAudienceConfig$p(AudienceStoreSingleDestPublisher $this) {
        return $this.audienceConfig;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreSingleDestPublisher$Companion;", "", "()V", "DEST_NAME", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.audience-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

