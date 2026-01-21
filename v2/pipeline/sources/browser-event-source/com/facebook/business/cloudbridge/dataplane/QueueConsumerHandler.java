/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustCookieDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.RequestIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdValidationResult
 *  com.facebook.business.cloudbridge.queue.QueueMessage
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.fasterxml.jackson.core.json.JsonReadFeature
 *  com.fasterxml.jackson.databind.JavaType
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.jackson.DatabindCodec
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.EventHandlerUtils;
import com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler;
import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustCookieDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.RequestIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdValidationResult;
import com.facebook.business.cloudbridge.queue.QueueMessage;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.jackson.DatabindCodec;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0015H\u0002J>\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0015H\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010#\u001a\u00020\u0013H\u0002JB\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130(H\u0002J\u0006\u0010)\u001a\u00020*J2\u0010+\u001a\u00020%2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00152\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130(H\u0002J$\u0010,\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0015H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/dataplane/QueueConsumerHandler;", "", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "queueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "dispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "eventHandlerUtils", "Lcom/facebook/business/cloudbridge/dataplane/EventHandlerUtils;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/queue/QueueService;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/pipeline/api/PipelineDispatcher;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dataplane/EventHandlerUtils;)V", "checkCEETags", "", "", "attributeMap", "", "createPipelineRequest", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "bag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "tenantId", "pixelId", "messageId", "emitEvent", "", "message", "Lcom/facebook/business/cloudbridge/queue/QueueMessage;", "(Lcom/facebook/business/cloudbridge/queue/QueueMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseBodyToDataBag", "bodyString", "prepareEventDataBag", "", "requestId", "tags", "", "runJob", "Lkotlinx/coroutines/Job;", "setClickIdIfMissing", "updateAdvancedMatchingData", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nQueueConsumerHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QueueConsumerHandler.kt\ncom/facebook/business/cloudbridge/dataplane/QueueConsumerHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
public final class QueueConsumerHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final QueueService queueService;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final PipelineDispatcher dispatcher;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final EventHandlerUtils eventHandlerUtils;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final ObjectMapper objectMapper;
    @NotNull
    private static final JavaType dataBagType;

    @Inject
    public QueueConsumerHandler(@NotNull Counters counters, @NotNull QueueService queueService, @NotNull CloudbridgeMetrics metrics, @NotNull PipelineDispatcher dispatcher, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull EventHandlerUtils eventHandlerUtils) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)queueService, (String)"queueService");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)eventHandlerUtils, (String)"eventHandlerUtils");
        this.counters = counters;
        this.queueService = queueService;
        this.metrics = metrics;
        this.dispatcher = dispatcher;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.clusterMetadata = clusterMetadata;
        this.eventHandlerUtils = eventHandlerUtils;
    }

    @NotNull
    public final Job runJob() {
        return BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getIO())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ QueueConsumerHandler this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = QueueConsumerHandler.access$getQueueService$p(this.this$0).batchDequeue((Continuation)this);
                        if (v0 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        var2_3 = (Iterable)v0;
                        var3_4 = this.this$0;
                        $i$f$forEach = false;
                        var5_6 = $this$forEach$iv.iterator();
lbl17:
                        // 4 sources

                        while (var5_6.hasNext()) {
                            element$iv = var5_6.next();
                            message = (QueueMessage)element$iv;
                            $i$a$-forEach-QueueConsumerHandler$runJob$1$1 = false;
                            this.L$0 = var3_4;
                            this.L$1 = var5_6;
                            this.L$2 = message;
                            this.label = 2;
                            v1 = QueueConsumerHandler.access$emitEvent(var3_4, message, (Continuation)this);
                            if (v1 == var13_2) {
                                return var13_2;
                            }
                            ** GOTO lbl38
                        }
                        break;
                    }
                    case 2: {
                        $i$f$forEach = false;
                        $i$a$-forEach-QueueConsumerHandler$runJob$1$1 = false;
                        message = (QueueMessage)this.L$2;
                        var5_6 = (Iterator)this.L$1;
                        var3_4 = (QueueConsumerHandler)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl38:
                        // 2 sources

                        var9_10 = v1;
                        it = (Boolean)var9_10;
                        $i$a$-takeIf-QueueConsumerHandler$runJob$1$1$1 = false;
                        var12_13 = (Boolean)(it == false != false ? var9_10 : null);
                        if (var12_13 == null) ** GOTO lbl17
                        var12_13.booleanValue();
                        $i$a$-let-QueueConsumerHandler$runJob$1$1$2 = false;
                        this.L$0 = var3_4;
                        this.L$1 = var5_6;
                        this.L$2 = null;
                        this.label = 3;
                        v2 = QueueConsumerHandler.access$getQueueService$p(var3_4).batchAcknowledge(CollectionsKt.listOf((Object)message.getMessageId()), (Continuation)this);
                        if (v2 != var13_2) ** GOTO lbl17
                        return var13_2;
                    }
                    case 3: {
                        $i$f$forEach = false;
                        $i$a$-forEach-QueueConsumerHandler$runJob$1$1 = false;
                        $i$a$-let-QueueConsumerHandler$runJob$1$1$2 = false;
                        var5_6 = (Iterator<T>)this.L$1;
                        var3_4 = (QueueConsumerHandler)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
                        ** GOTO lbl17
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object emitEvent(QueueMessage var1_1, Continuation<? super Boolean> $completion) {
        block19: {
            if (!($completion instanceof emitEvent.1)) ** GOTO lbl-1000
            var12_3 = $completion;
            if ((var12_3.label & -2147483648) != 0) {
                var12_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ QueueConsumerHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return QueueConsumerHandler.access$emitEvent(this.this$0, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = this.parseBodyToDataBag(message.getPayload());
                    if (v0 == null) {
                        return Boxing.boxBoolean((boolean)false);
                    }
                    bag = v0;
                    pixelId = (String)bag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
                    if (message.getDeliveryAttempt() > 1 && pixelId != null) {
                        this.counters.incEventRetriesInQueue(pixelId, "");
                    }
                    if (this.clusterMetadata.getPixelAgnosticEnabled()) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = message;
                    $continuation.L$2 = bag;
                    $continuation.L$3 = pixelId;
                    $continuation.label = 1;
                    v1 = DataSourceIdHelper.validateId$default((DataSourceIdHelper)this.dataSourceIdHelper, (String)pixelId, (boolean)false, (Continuation)$continuation, (int)2, null);
                    if (v1 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl36
                }
                case 1: {
                    pixelId = (String)$continuation.L$3;
                    bag = (DataBag)$continuation.L$2;
                    message = (QueueMessage)$continuation.L$1;
                    this = (QueueConsumerHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl36:
                    // 2 sources

                    if (v1 == DataSourceIdValidationResult.OK) ** GOTO lbl39
                    v2 = null;
                    break block19;
lbl39:
                    // 1 sources

                    v3 = pixelId;
                    Intrinsics.checkNotNull((Object)v3);
                    $continuation.L$0 = this;
                    $continuation.L$1 = message;
                    $continuation.L$2 = bag;
                    $continuation.L$3 = pixelId;
                    $continuation.label = 2;
                    v4 = this.dataSourceIdHelper.getTenantId(v3, (Continuation)$continuation);
                    if (v4 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl57
                }
                case 2: {
                    pixelId = (String)$continuation.L$3;
                    bag = (DataBag)$continuation.L$2;
                    message = (QueueMessage)$continuation.L$1;
                    this = (QueueConsumerHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl57:
                    // 2 sources

                    Intrinsics.checkNotNull((Object)v4);
                    v2 = (String)v4;
                    break block19;
                }
            }
            v2 = tenantId = "DefaultSystemTenant";
        }
        if (tenantId == null) {
            return Boxing.boxBoolean((boolean)false);
        }
        this.updateAdvancedMatchingData(bag, message.getAttributeMap());
        v5 = pixelId;
        Intrinsics.checkNotNull((Object)v5);
        v6 = this.createPipelineRequest(bag, tenantId, v5, message.getMessageId(), message.getAttributeMap());
        if (v6 == null) {
            return Boxing.boxBoolean((boolean)false);
        }
        pipelineRequest = v6;
        var7_10 = this;
        $this$emitEvent_u24lambda_u240 = (QueueConsumerHandler)var7_10;
        $i$a$-runCatching-QueueConsumerHandler$emitEvent$2 = false;
        $continuation.L$0 = message;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.label = 3;
        v7 = $this$emitEvent_u24lambda_u240.dispatcher.dispatch(pipelineRequest, (Continuation)$continuation);
        ** if (v7 != var13_5) goto lbl85
lbl84:
        // 1 sources

        return var13_5;
lbl85:
        // 1 sources

        ** GOTO lbl93
        {
            case 3: {
                $i$a$-runCatching-QueueConsumerHandler$emitEvent$2 = false;
                message = (QueueMessage)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl93:
                    // 2 sources

                    var8_11 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-QueueConsumerHandler$emitEvent$2) {
                    var8_11 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-QueueConsumerHandler$emitEvent$2));
                }
                var7_10 = var8_11;
                v8 = Result.exceptionOrNull-impl((Object)var7_10);
                if (v8 != null) {
                    e = var8_11 = v8;
                    $i$a$-onFailure-QueueConsumerHandler$emitEvent$3 = false;
                    QueueConsumerHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(message){
                        final /* synthetic */ QueueMessage $message;
                        {
                            this.$message = $message;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Event dispatch failure for message: " + this.$message;
                        }
                    });
                }
                return Boxing.boxBoolean((boolean)Result.isSuccess-impl((Object)var7_10));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void updateAdvancedMatchingData(DataBag bag, Map<String, String> attributeMap) {
        block4: {
            JsonObject eventEnrichmentJson;
            JsonObject jsonObject;
            String string = attributeMap.get("EVENT_ENRICHMENT");
            if (string != null) {
                String it = string;
                boolean bl = false;
                jsonObject = new JsonObject(it);
            } else {
                jsonObject = null;
            }
            JsonObject jsonObject2 = eventEnrichmentJson = jsonObject;
            if (jsonObject2 == null) break block4;
            JsonObject it = jsonObject2;
            boolean bl = false;
            try {
                bag.set((DataBagWriter)AdvancedMatchingDataBagItem.INSTANCE, (Object)AdvancedMatchingData.Companion.mergeAdvancedMatchingData((AdvancedMatchingData)bag.get((DataBagReader)AdvancedMatchingDataBagItem.INSTANCE), it));
            }
            catch (Exception e) {
                logger.debug((Throwable)e, (Function0)updateAdvancedMatchingData.1.1.INSTANCE);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final PipelineDataRequestVO createPipelineRequest(DataBag bag, String tenantId, String pixelId, String messageId, Map<String, String> attributeMap) {
        Object object;
        Object $this$createPipelineRequest_u24lambda_u245;
        Object object2 = this;
        try {
            void $this$createPipelineRequest_u24lambda_u245_u24lambda_u244;
            EventMetaInfoData eventMetaInfoData;
            $this$createPipelineRequest_u24lambda_u245 = object2;
            boolean bl = false;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            String requestId = string;
            List tags = CollectionsKt.toMutableList((Collection)super.checkCEETags(attributeMap));
            super.prepareEventDataBag(bag, tenantId, requestId, attributeMap, tags);
            PipelineDataRequestVO pipelineRequest2 = ((QueueConsumerHandler)$this$createPipelineRequest_u24lambda_u245).eventHandlerUtils.buildPipelineDataRequest(bag, requestId, pixelId, tenantId, tags, (Function1<? super EventExperimentDetail, EventExperimentDetail>)((Function1)new Function1<EventExperimentDetail, EventExperimentDetail>((List<String>)tags){
                final /* synthetic */ List<String> $tags;
                {
                    this.$tags = $tags;
                    super(1);
                }

                public final EventExperimentDetail invoke(EventExperimentDetail detail) {
                    EventExperimentDetail eventExperimentDetail;
                    if (detail != null && Intrinsics.areEqual((Object)detail.getName(), (Object)"CEE_STRONG_PII")) {
                        boolean bl = !((Collection)this.$tags).isEmpty();
                        boolean bl2 = this.$tags.isEmpty();
                        eventExperimentDetail = EventExperimentDetail.copy$default((EventExperimentDetail)detail, null, (Boolean)true, (Boolean)bl2, (Boolean)bl, (int)1, null);
                    } else {
                        eventExperimentDetail = detail;
                    }
                    return eventExperimentDetail;
                }
            }));
            ServerSideEvent serverSideEvent = (ServerSideEvent)pipelineRequest2.getEventList().get(0);
            EventMetaInfoData eventMetaInfoData2 = ((ServerSideEvent)pipelineRequest2.getEventList().get(0)).getEventMetaInfoData();
            if (eventMetaInfoData2 == null) {
                eventMetaInfoData2 = new EventMetaInfoData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
            }
            EventMetaInfoData eventMetaInfoData3 = eventMetaInfoData = eventMetaInfoData2;
            ServerSideEvent serverSideEvent2 = serverSideEvent;
            boolean bl2 = false;
            $this$createPipelineRequest_u24lambda_u245_u24lambda_u244.setQueueMessageId(messageId);
            serverSideEvent2.setEventMetaInfoData(eventMetaInfoData);
            $this$createPipelineRequest_u24lambda_u245 = Result.constructor-impl((Object)pipelineRequest2);
        }
        catch (Throwable bl) {
            $this$createPipelineRequest_u24lambda_u245 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$createPipelineRequest_u24lambda_u245;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            logger.error(it, (Function0)createPipelineRequest.2.1.INSTANCE);
            object = null;
        }
        return (PipelineDataRequestVO)object;
    }

    private final List<String> checkCEETags(Map<String, String> attributeMap) {
        String string = attributeMap.get("CEE_STRONG_PII");
        boolean hasStrongPii = string != null ? Boolean.parseBoolean(string) : false;
        List tags = hasStrongPii ? CollectionsKt.listOf((Object)"CEE_STRONG_PII") : CollectionsKt.emptyList();
        return tags;
    }

    private final void prepareEventDataBag(DataBag bag, String tenantId, String requestId, Map<String, String> attributeMap, List<String> tags) {
        bag.set((DataBagWriter)EventProcessingTimeInfoDataBagItem.INSTANCE, (Object)new EventProcessingTimeInfoData(this.metrics.start(), "browser_source"));
        bag.set((DataBagWriter)TenantIDDataBagItem.INSTANCE, (Object)tenantId);
        bag.set((DataBagWriter)RequestIDDataBagItem.INSTANCE, (Object)requestId);
        bag.set((DataBagWriter)OneTrustCookieDataBagItem.INSTANCE, null);
        bag.set((DataBagWriter)InstanceIDDataBagItem.INSTANCE, (Object)this.clusterMetadata.getInstanceId());
        DataBagHttpRequestInfo dataBagHttpRequestInfo = (DataBagHttpRequestInfo)bag.get((DataBagReader)HttpRequestInfoDataBagItem.INSTANCE);
        bag.set((DataBagWriter)HttpRequestInfoDataBagItem.INSTANCE, (Object)new DataBagHttpRequestInfo(dataBagHttpRequestInfo != null ? dataBagHttpRequestInfo.getIpAddress() : null, null));
        this.setClickIdIfMissing(attributeMap, bag, tags);
        bag.setIfAbsent((DataBagWriter)ActionSourceDataBagItem.INSTANCE, (Object)ActionSource.WEBSITE);
    }

    private final void setClickIdIfMissing(Map<String, String> attributeMap, DataBag bag, List<String> tags) {
        block1: {
            String clickID = (String)bag.get((DataBagReader)ClickIDDataBagItem.INSTANCE);
            CharSequence charSequence = clickID;
            if (!(charSequence == null || StringsKt.isBlank((CharSequence)charSequence))) break block1;
            String string = attributeMap.get("fbclid");
            if (string != null) {
                String it = string;
                boolean bl = false;
                bag.set((DataBagWriter)ClickIDDataBagItem.INSTANCE, (Object)it);
                tags.add("fbclid");
            }
        }
    }

    private final DataBag parseBodyToDataBag(String bodyString) {
        Object object;
        Object $this$parseBodyToDataBag_u24lambda_u248;
        Object object2 = this;
        try {
            $this$parseBodyToDataBag_u24lambda_u248 = object2;
            boolean bl = false;
            $this$parseBodyToDataBag_u24lambda_u248 = Result.constructor-impl((Object)((DataBag)objectMapper.readValue(bodyString, dataBagType)));
        }
        catch (Throwable bl) {
            $this$parseBodyToDataBag_u24lambda_u248 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$parseBodyToDataBag_u24lambda_u248;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable exception = throwable;
            boolean bl = false;
            logger.error(exception, (Function0)new Function0<Object>(exception){
                final /* synthetic */ Throwable $exception;
                {
                    this.$exception = $exception;
                    super(0);
                }

                public final Object invoke() {
                    return "parseBodyToDataBag failed: " + this.$exception;
                }
            });
            object = null;
        }
        return (DataBag)object;
    }

    public static final /* synthetic */ QueueService access$getQueueService$p(QueueConsumerHandler $this) {
        return $this.queueService;
    }

    public static final /* synthetic */ Object access$emitEvent(QueueConsumerHandler $this, QueueMessage message, Continuation $completion) {
        return $this.emitEvent(message, (Continuation<? super Boolean>)$completion);
    }

    static {
        ObjectMapper objectMapper = DatabindCodec.mapper().configure(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS.mappedFeature(), true);
        Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"configure(...)");
        QueueConsumerHandler.objectMapper = objectMapper;
        JavaType javaType = QueueConsumerHandler.objectMapper.getTypeFactory().constructType((Type)((Object)DataBag.class));
        Intrinsics.checkNotNullExpressionValue((Object)javaType, (String)"constructType(...)");
        dataBagType = javaType;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/QueueConsumerHandler$Companion;", "", "()V", "dataBagType", "Lcom/fasterxml/jackson/databind/JavaType;", "logger", "Lmu/KLogger;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

