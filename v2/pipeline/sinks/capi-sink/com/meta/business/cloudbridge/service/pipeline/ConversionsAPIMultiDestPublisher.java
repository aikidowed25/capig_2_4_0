/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhProhibitedSourceBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedEventNameBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.meta.business.cloudbridge.service.pipeline.MultiDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhProhibitedSourceBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedEventNameBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.pipeline.api.PipelineSinkProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiTestEventPublisher;
import com.meta.business.cloudbridge.service.pipeline.MultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00a4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\u00020\u0001:\u0001<B\u0081\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\u0002\u0010 J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010/\u001a\u000200H\u0080@\u00a2\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0002J\u0010\u00106\u001a\u00020*2\u0006\u0010)\u001a\u00020*H\u0002J\u001c\u00107\u001a\b\u0012\u0004\u0012\u0002080-2\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+J\u001c\u00109\u001a\b\u0012\u0004\u0012\u0002080-2\u0006\u00105\u001a\u000208H\u0082@\u00a2\u0006\u0002\u0010:J\u0016\u0010;\u001a\u0002002\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020$X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/ConversionsAPIMultiDestPublisher;", "Lcom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "factory", "Lcom/meta/business/cloudbridge/service/pipeline/PipelineServiceCAPIPublisherFactory;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "testEventPublisher", "Lcom/meta/business/cloudbridge/service/pipeline/ConversionsApiTestEventPublisher;", "ahSdkPipelineProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhSdkPipelineProcessor;", "ahUnwantedDataFilteringProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedDataFilteringProcessor;", "ahProhibitedSourceBlockingProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhProhibitedSourceBlockingProcessor;", "ahUnverifiedEventBlockingProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnverifiedEventBlockingProcessor;", "ahUnwantedEventNameBlockingProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedEventNameBlockingProcessor;", "ahIntegrityPayloadBlockingProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhIntegrityPayloadBlockingProcessor;", "ccRuleEvaluateProcessor", "Lcom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "textHasher", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "sinkDataMapper", "Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/meta/business/cloudbridge/service/pipeline/PipelineServiceCAPIPublisherFactory;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/meta/business/cloudbridge/service/pipeline/ConversionsApiTestEventPublisher;Lcom/facebook/business/cloudbridge/dataplane/processors/AhSdkPipelineProcessor;Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedDataFilteringProcessor;Lcom/facebook/business/cloudbridge/dataplane/processors/AhProhibitedSourceBlockingProcessor;Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnverifiedEventBlockingProcessor;Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedEventNameBlockingProcessor;Lcom/facebook/business/cloudbridge/dataplane/processors/AhIntegrityPayloadBlockingProcessor;Lcom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;)V", "destinationProcessorTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "consume", "", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProcessors", "", "Lcom/facebook/business/pipeline/api/PipelineSinkProcessor;", "isMetaSource", "", "getProcessors$signals_cloudbridge_v2_pipeline_sinks_capi_sink_jar_java17", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hashContactDataForEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "event", "hashContactDataToRequest", "process", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "processWithProcessors", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldPublish", "Companion", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConversionsAPIMultiDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversionsAPIMultiDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/ConversionsAPIMultiDestPublisher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 4 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,138:1\n774#2:139\n865#2,2:140\n1368#2:149\n1454#2,5:150\n1368#2:155\n1454#2,5:156\n1368#2:165\n1454#2,5:166\n1368#2:171\n1454#2,5:172\n1797#2,2:177\n1368#2:179\n1454#2,5:180\n1799#2:185\n1755#2,3:186\n1557#2:189\n1628#2,3:190\n1246#2,4:196\n59#3,2:142\n61#3:147\n62#3,2:161\n66#3:164\n55#4,3:144\n59#4:163\n1#5:148\n1#5:193\n462#6:194\n412#6:195\n*S KotlinDebug\n*F\n+ 1 ConversionsAPIMultiDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/ConversionsAPIMultiDestPublisher\n*L\n70#1:139\n70#1:140,2\n76#1:149\n76#1:150,5\n81#1:155\n81#1:156,5\n76#1:165\n76#1:166,5\n81#1:171\n81#1:172,5\n92#1:177,2\n93#1:179\n93#1:180,5\n92#1:185\n119#1:186,3\n125#1:189\n125#1:190,3\n133#1:196,4\n74#1:142,2\n74#1:147\n74#1:161,2\n74#1:164\n74#1:144,3\n74#1:163\n74#1:148\n133#1:194\n133#1:195\n*E\n"})
public final class ConversionsAPIMultiDestPublisher
extends MultiDestPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConversionsApiTestEventPublisher testEventPublisher;
    @NotNull
    private final AhSdkPipelineProcessor ahSdkPipelineProcessor;
    @NotNull
    private final AhUnwantedDataFilteringProcessor ahUnwantedDataFilteringProcessor;
    @NotNull
    private final AhProhibitedSourceBlockingProcessor ahProhibitedSourceBlockingProcessor;
    @NotNull
    private final AhUnverifiedEventBlockingProcessor ahUnverifiedEventBlockingProcessor;
    @NotNull
    private final AhUnwantedEventNameBlockingProcessor ahUnwantedEventNameBlockingProcessor;
    @NotNull
    private final AhIntegrityPayloadBlockingProcessor ahIntegrityPayloadBlockingProcessor;
    @NotNull
    private final CCRuleEvaluateProcessor ccRuleEvaluateProcessor;
    @NotNull
    private final UserDataFieldProcessor userDataFieldProcessor;
    @NotNull
    private final TextHasher textHasher;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final SinkDataMapper sinkDataMapper;
    @NotNull
    private final DataDestinationType destinationType;
    @NotNull
    private final CloudbridgeMetricsTracker destinationProcessorTracker;
    public static final int MAX_BATCH_SIZE = 1000;
    public static final long BATCH_PUBLISH_PERIOD = 1000L;

    @Inject
    public ConversionsAPIMultiDestPublisher(@NotNull CloudBridgeScopes scopes, @NotNull PipelineServiceCAPIPublisherFactory factory, @NotNull CloudbridgeMetrics cbMetrics, @NotNull ConversionsApiTestEventPublisher testEventPublisher, @NotNull AhSdkPipelineProcessor ahSdkPipelineProcessor, @NotNull AhUnwantedDataFilteringProcessor ahUnwantedDataFilteringProcessor, @NotNull AhProhibitedSourceBlockingProcessor ahProhibitedSourceBlockingProcessor, @NotNull AhUnverifiedEventBlockingProcessor ahUnverifiedEventBlockingProcessor, @NotNull AhUnwantedEventNameBlockingProcessor ahUnwantedEventNameBlockingProcessor, @NotNull AhIntegrityPayloadBlockingProcessor ahIntegrityPayloadBlockingProcessor, @NotNull CCRuleEvaluateProcessor ccRuleEvaluateProcessor, @NotNull UserDataFieldProcessor userDataFieldProcessor, @NotNull TextHasher textHasher, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull SinkDataMapper sinkDataMapper) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)factory, (String)"factory");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        Intrinsics.checkNotNullParameter((Object)testEventPublisher, (String)"testEventPublisher");
        Intrinsics.checkNotNullParameter((Object)ahSdkPipelineProcessor, (String)"ahSdkPipelineProcessor");
        Intrinsics.checkNotNullParameter((Object)ahUnwantedDataFilteringProcessor, (String)"ahUnwantedDataFilteringProcessor");
        Intrinsics.checkNotNullParameter((Object)ahProhibitedSourceBlockingProcessor, (String)"ahProhibitedSourceBlockingProcessor");
        Intrinsics.checkNotNullParameter((Object)ahUnverifiedEventBlockingProcessor, (String)"ahUnverifiedEventBlockingProcessor");
        Intrinsics.checkNotNullParameter((Object)ahUnwantedEventNameBlockingProcessor, (String)"ahUnwantedEventNameBlockingProcessor");
        Intrinsics.checkNotNullParameter((Object)ahIntegrityPayloadBlockingProcessor, (String)"ahIntegrityPayloadBlockingProcessor");
        Intrinsics.checkNotNullParameter((Object)ccRuleEvaluateProcessor, (String)"ccRuleEvaluateProcessor");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        Intrinsics.checkNotNullParameter((Object)textHasher, (String)"textHasher");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)sinkDataMapper, (String)"sinkDataMapper");
        super(scopes, cbMetrics, (PipelineServicePublisherFactory)factory, true, 1000L, 1000);
        this.testEventPublisher = testEventPublisher;
        this.ahSdkPipelineProcessor = ahSdkPipelineProcessor;
        this.ahUnwantedDataFilteringProcessor = ahUnwantedDataFilteringProcessor;
        this.ahProhibitedSourceBlockingProcessor = ahProhibitedSourceBlockingProcessor;
        this.ahUnverifiedEventBlockingProcessor = ahUnverifiedEventBlockingProcessor;
        this.ahUnwantedEventNameBlockingProcessor = ahUnwantedEventNameBlockingProcessor;
        this.ahIntegrityPayloadBlockingProcessor = ahIntegrityPayloadBlockingProcessor;
        this.ccRuleEvaluateProcessor = ccRuleEvaluateProcessor;
        this.userDataFieldProcessor = userDataFieldProcessor;
        this.textHasher = textHasher;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.sinkDataMapper = sinkDataMapper;
        this.destinationType = DataDestinationType.META_CONVERSIONS_API;
        this.destinationProcessorTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"pipeline_dest_processor", (boolean)false, (int)2, null);
    }

    public /* synthetic */ ConversionsAPIMultiDestPublisher(CloudBridgeScopes cloudBridgeScopes, PipelineServiceCAPIPublisherFactory pipelineServiceCAPIPublisherFactory, CloudbridgeMetrics cloudbridgeMetrics, ConversionsApiTestEventPublisher conversionsApiTestEventPublisher, AhSdkPipelineProcessor ahSdkPipelineProcessor, AhUnwantedDataFilteringProcessor ahUnwantedDataFilteringProcessor, AhProhibitedSourceBlockingProcessor ahProhibitedSourceBlockingProcessor, AhUnverifiedEventBlockingProcessor ahUnverifiedEventBlockingProcessor, AhUnwantedEventNameBlockingProcessor ahUnwantedEventNameBlockingProcessor, AhIntegrityPayloadBlockingProcessor ahIntegrityPayloadBlockingProcessor, CCRuleEvaluateProcessor cCRuleEvaluateProcessor, UserDataFieldProcessor userDataFieldProcessor, TextHasher textHasher, AHPConfigFeatures aHPConfigFeatures, SinkDataMapper sinkDataMapper, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x4000) != 0) {
            sinkDataMapper = new SinkDataMapper();
        }
        this(cloudBridgeScopes, pipelineServiceCAPIPublisherFactory, cloudbridgeMetrics, conversionsApiTestEventPublisher, ahSdkPipelineProcessor, ahUnwantedDataFilteringProcessor, ahProhibitedSourceBlockingProcessor, ahUnverifiedEventBlockingProcessor, ahUnwantedEventNameBlockingProcessor, ahIntegrityPayloadBlockingProcessor, cCRuleEvaluateProcessor, userDataFieldProcessor, textHasher, aHPConfigFeatures, sinkDataMapper);
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object consume(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof consume.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConversionsAPIMultiDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.consume(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = data;
                $continuation.label = 1;
                v0 = this.shouldPublish(data, (Continuation<? super Boolean>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (ConversionsAPIMultiDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) break;
                $continuation.L$0 = this;
                $continuation.L$1 = data;
                $continuation.label = 2;
                v1 = this.process(data, (Continuation<? super List<ProcessableEvent>>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (ConversionsAPIMultiDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                processed = (List)v1;
                if (data.getTestEventCode() == null) break;
                v2 = (ProcessableEvent)CollectionsKt.firstOrNull((List)processed);
                v3 = data.getTestEventCode();
                Intrinsics.checkNotNull((Object)v3);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v4 = this.testEventPublisher.publish(v2, v3, (Continuation<? super Unit>)$continuation);
                if (v4 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl52
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl52:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.label = 4;
        v5 = this.publish(processed, (Continuation)$continuation);
        if (v5 == var6_5) {
            return var6_5;
        }
        ** GOTO lbl63
        {
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl63:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK], 1[TRYBLOCK]], but top level block is 13[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processWithProcessors(ProcessableEvent var1_1, Continuation<? super List<ProcessableEvent>> $completion) {
        block11: {
            if (!($completion instanceof processWithProcessors.1)) ** GOTO lbl-1000
            var23_3 = $completion;
            if ((var23_3.label & -2147483648) != 0) {
                var23_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ ConversionsAPIMultiDestPublisher this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return ConversionsAPIMultiDestPublisher.access$processWithProcessors(this.this$0, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var24_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            block0 : switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = event;
                    $continuation.label = 1;
                    v0 = this.getProcessors$signals_cloudbridge_v2_pipeline_sinks_capi_sink_jar_java17(event.getSourceType() == DataSourceType.META_PIXEL, (Continuation<? super List<? extends PipelineSinkProcessor>>)$continuation);
                    if (v0 == var24_5) {
                        return var24_5;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    event = (ProcessableEvent)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    processors = (List)v0;
                    var4_7 = processors;
                    initial$iv = CollectionsKt.listOf((Object)event);
                    $i$f$fold = false;
                    accumulator$iv = initial$iv;
                    var8_11 = $this$fold$iv.iterator();
lbl28:
                    // 2 sources

                    while (var8_11.hasNext()) {
                        element$iv = var8_11.next();
                        var10_13 = (PipelineSinkProcessor)element$iv;
                        events = accumulator$iv;
                        $i$a$-fold-ConversionsAPIMultiDestPublisher$processWithProcessors$2 = false;
                        $this$flatMap$iv = events;
                        $i$f$flatMap = false;
                        var15_18 = $this$flatMap$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$flatMapTo = false;
                        var18_21 = $this$flatMapTo$iv$iv.iterator();
lbl39:
                        // 2 sources

                        while (var18_21.hasNext()) {
                            element$iv$iv = var18_21.next();
                            it = (ProcessableEvent)element$iv$iv;
                            $i$a$-flatMap-ConversionsAPIMultiDestPublisher$processWithProcessors$2$1 = false;
                            $continuation.L$0 = var8_11;
                            $continuation.L$1 = processor;
                            $continuation.L$2 = destination$iv$iv;
                            $continuation.L$3 = var18_21;
                            $continuation.label = 2;
                            v1 = processor.process(it, (Continuation)$continuation);
                            if (v1 == var24_5) {
                                return var24_5;
                            }
                            ** GOTO lbl66
                        }
                        break block0;
                    }
                    break block11;
                }
                case 2: {
                    $i$f$fold = false;
                    $i$a$-fold-ConversionsAPIMultiDestPublisher$processWithProcessors$2 = false;
                    $i$f$flatMap = false;
                    $i$f$flatMapTo = false;
                    $i$a$-flatMap-ConversionsAPIMultiDestPublisher$processWithProcessors$2$1 = false;
                    var18_21 = (Iterator<T>)$continuation.L$3;
                    destination$iv$iv = (Collection)$continuation.L$2;
                    processor = (PipelineSinkProcessor)$continuation.L$1;
                    var8_11 = (Iterator)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl66:
                    // 2 sources

                    list$iv$iv = (List)v1;
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                    ** GOTO lbl39
                }
            }
            accumulator$iv = (List)destination$iv$iv;
            ** GOTO lbl28
        }
        return accumulator$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getProcessors$signals_cloudbridge_v2_pipeline_sinks_capi_sink_jar_java17(boolean var1_1, @NotNull Continuation<? super List<? extends PipelineSinkProcessor>> $completion) {
        if (!($completion instanceof getProcessors.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConversionsAPIMultiDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getProcessors$signals_cloudbridge_v2_pipeline_sinks_capi_sink_jar_java17(false, (Continuation<? super List<? extends PipelineSinkProcessor>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = new PipelineSinkProcessor[]{this.ahSdkPipelineProcessor};
                processors = CollectionsKt.mutableListOf((Object[])var4_6);
                if (isMetaSource != false) ** GOTO lbl31
                $continuation.L$0 = this;
                $continuation.L$1 = processors;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                processors = (List)$continuation.L$1;
                this = (ConversionsAPIMultiDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    var4_6 = new PipelineSinkProcessor[]{this.ahUnwantedDataFilteringProcessor, this.ahUnverifiedEventBlockingProcessor, this.ahUnwantedEventNameBlockingProcessor, this.ccRuleEvaluateProcessor, this.ahProhibitedSourceBlockingProcessor, this.ahIntegrityPayloadBlockingProcessor};
                    processors.addAll(CollectionsKt.listOf((Object[])var4_6));
                }
lbl31:
                // 4 sources

                return processors;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                        if (!Intrinsics.areEqual((Object)it.getType(), (Object)"META_CONVERSIONS_API")) continue;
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
    private final PipelineDataRequestVO hashContactDataToRequest(PipelineDataRequestVO data) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = data.getEventList();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            ServerSideEvent serverSideEvent = (ServerSideEvent)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.hashContactDataForEvent((ServerSideEvent)it));
        }
        List hashedEvents = (List)destination$iv$iv;
        return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)hashedEvents, null, (long)0L, null, null, null, null, (int)4063, null);
    }

    /*
     * WARNING - void declaration
     */
    private final ServerSideEvent hashContactDataForEvent(ServerSideEvent event) {
        ServerSideEvent.AppData appData;
        ServerSideEvent.AppData appData2;
        ServerSideEvent.UserData hashedUserData;
        ServerSideEvent.UserData userData = event.getUserData();
        if (userData != null) {
            ServerSideEvent.UserData it = userData;
            boolean bl = false;
            v1 = this.userDataFieldProcessor.applyHashing(it);
        } else {
            v1 = hashedUserData = null;
        }
        if ((appData2 = event.getAppData()) != null) {
            Map map;
            Boolean bl = null;
            Boolean bl2 = null;
            Boolean bl3 = null;
            Boolean bl4 = null;
            Boolean bl5 = null;
            String string = null;
            String string2 = null;
            String string3 = null;
            List list = null;
            List list2 = null;
            String string4 = null;
            Object object = event.getAppData();
            if (object != null && (object = object.getAamKeys()) != null) {
                Map map2;
                void $this$mapValuesTo$iv$iv;
                void $this$mapValues$iv;
                Object object2 = object;
                String string5 = string4;
                List list3 = list2;
                List list4 = list;
                String string6 = string3;
                String string7 = string2;
                String string8 = string;
                Boolean bl6 = bl5;
                Boolean bl7 = bl4;
                Boolean bl8 = bl3;
                Boolean bl9 = bl2;
                Boolean bl10 = bl;
                ServerSideEvent.AppData appData3 = appData2;
                boolean $i$f$mapValues = false;
                void var8_19 = $this$mapValues$iv;
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                boolean $i$f$mapValuesTo = false;
                Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                boolean $i$f$associateByTo = false;
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    void it$iv$iv;
                    Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                    Map map3 = destination$iv$iv;
                    boolean bl11 = false;
                    Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
                    Object k = it$iv$iv.getKey();
                    map2 = map3;
                    boolean bl12 = false;
                    String v = (String)entry2.getValue();
                    String string9 = this.textHasher.hashIfNotHashed(v);
                    map2.put(k, string9);
                }
                map2 = destination$iv$iv;
                appData2 = appData3;
                bl = bl10;
                bl2 = bl9;
                bl3 = bl8;
                bl4 = bl7;
                bl5 = bl6;
                string = string8;
                string2 = string7;
                string3 = string6;
                list = list4;
                list2 = list3;
                string4 = string5;
                map = map2;
            } else {
                map = null;
            }
            appData = ServerSideEvent.AppData.copy$default((ServerSideEvent.AppData)appData2, bl, bl2, bl3, bl4, bl5, string, string2, string3, list, list2, string4, map, null, null, (int)14335, null);
        } else {
            appData = null;
        }
        ServerSideEvent.AppData hashedAppData = appData;
        return ServerSideEvent.copy$default((ServerSideEvent)event, null, (ServerSideEvent.UserData)hashedUserData, null, null, null, null, null, null, null, null, null, (ServerSideEvent.AppData)hashedAppData, null, null, null, null, null, null, null, null, null, null, (boolean)false, null, (int)0xFFF7FD, null);
    }

    public static final /* synthetic */ Object access$processWithProcessors(ConversionsAPIMultiDestPublisher $this, ProcessableEvent event, Continuation $completion) {
        return $this.processWithProcessors(event, (Continuation<? super List<ProcessableEvent>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/ConversionsAPIMultiDestPublisher$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "MAX_BATCH_SIZE", "", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

