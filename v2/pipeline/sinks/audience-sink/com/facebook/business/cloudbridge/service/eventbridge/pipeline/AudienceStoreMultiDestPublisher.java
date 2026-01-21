/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.meta.business.cloudbridge.service.pipeline.MultiDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.service.pipeline.MultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreMultiDestPublisher;", "Lcom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "factory", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/PipelineServiceAudienceStorePublisherFactory;", "sinkDataMapper", "Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/PipelineServiceAudienceStorePublisherFactory;Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;)V", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldPublish", "", "Companion", "signals.cloudbridge.v2.pipeline.sinks.audience-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceStoreMultiDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceStoreMultiDestPublisher.kt\ncom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreMultiDestPublisher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1755#2,3:57\n774#2:60\n865#2,2:61\n1368#2:63\n1454#2,5:64\n*S KotlinDebug\n*F\n+ 1 AudienceStoreMultiDestPublisher.kt\ncom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreMultiDestPublisher\n*L\n31#1:57,3\n40#1:60\n40#1:61,2\n44#1:63\n44#1:64,5\n*E\n"})
public final class AudienceStoreMultiDestPublisher
extends MultiDestPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SinkDataMapper sinkDataMapper;
    @NotNull
    private final DataDestinationType destinationType;
    public static final int MAX_BATCH_SIZE = 1000;
    public static final long BATCH_PUBLISH_PERIOD = 1000L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AudienceStoreMultiDestPublisher(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeMetrics cbMetrics, @NotNull PipelineServiceAudienceStorePublisherFactory factory, @NotNull SinkDataMapper sinkDataMapper) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        Intrinsics.checkNotNullParameter((Object)factory, (String)"factory");
        Intrinsics.checkNotNullParameter((Object)sinkDataMapper, (String)"sinkDataMapper");
        super(scopes, cbMetrics, (PipelineServicePublisherFactory)factory, true, 1000L, 1000);
        this.sinkDataMapper = sinkDataMapper;
        this.destinationType = DataDestinationType.AUDIENCE_STORAGE;
    }

    public /* synthetic */ AudienceStoreMultiDestPublisher(CloudBridgeScopes cloudBridgeScopes, CloudbridgeMetrics cloudbridgeMetrics, PipelineServiceAudienceStorePublisherFactory pipelineServiceAudienceStorePublisherFactory, SinkDataMapper sinkDataMapper, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            sinkDataMapper = new SinkDataMapper();
        }
        this(cloudBridgeScopes, cloudbridgeMetrics, pipelineServiceAudienceStorePublisherFactory, sinkDataMapper);
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    @Nullable
    public Object shouldPublish(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Boolean> $completion) {
        boolean bl;
        block5: {
            Object object = data.getConfig();
            if (object != null && (object = object.getDestinationConfig()) != null) {
                Iterable $this$any$iv = (Iterable)object;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        DestinationConfig it = (DestinationConfig)element$iv;
                        boolean bl2 = false;
                        if (!Intrinsics.areEqual((Object)it.getType(), (Object)"AUDIENCE_STORAGE")) continue;
                        bl = true;
                        break block5;
                    }
                    bl = false;
                }
            } else {
                bl = false;
            }
        }
        return Boxing.boxBoolean((boolean)bl);
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        void $this$flatMapTo$iv$iv;
        List list;
        List list2;
        List list3;
        PipelineConfig pipelineConfig = data.getConfig();
        if (pipelineConfig != null && (list3 = pipelineConfig.getDestinationConfig()) != null) {
            void $this$filterTo$iv$iv;
            void $this$filter$iv;
            Iterable iterable = list3;
            boolean $i$f$filter = false;
            void var8_9 = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                DestinationConfig it = (DestinationConfig)element$iv$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getType(), (Object)"AUDIENCE_STORAGE")) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            list2 = (List)destination$iv$iv;
        } else {
            list2 = list = null;
        }
        if (list2 == null) {
            list = CollectionsKt.emptyList();
        }
        List destinationConfigs = list;
        Iterable $this$flatMap$iv = destinationConfigs;
        boolean $i$f$flatMap = false;
        Iterable $i$f$filter = $this$flatMap$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            DestinationConfig config = (DestinationConfig)element$iv$iv;
            boolean bl = false;
            PipelineDataRequestVO filteredData = this.applyDestinationEventFilters(data, config);
            Iterable list$iv$iv = this.sinkDataMapper.toListProcessableEvent(filteredData, config.getId());
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        List events = (List)destination$iv$iv;
        logger.debug((Function0)new Function0<Object>((List<ProcessableEvent>)events){
            final /* synthetic */ List<ProcessableEvent> $events;
            {
                this.$events = $events;
                super(0);
            }

            public final Object invoke() {
                return "Publishing " + this.$events.size() + " events to AUDIENCE_STORAGE";
            }
        });
        return events;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/AudienceStoreMultiDestPublisher$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "MAX_BATCH_SIZE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.audience-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

