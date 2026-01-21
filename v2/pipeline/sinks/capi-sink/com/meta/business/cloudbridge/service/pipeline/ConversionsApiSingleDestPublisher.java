/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.logging.pii.PIIRedactionUtil
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.meta.business.cloudbridge.service.pipeline.PublishFailureException
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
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
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.logging.pii.PIIRedactionUtil;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiPublisherHelperKt;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiSingleDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PublishFailureException;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0014J\u001c\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0082@\u00a2\u0006\u0002\u0010#J$\u0010$\u001a\u00020%2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020%0!2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0!H\u0002J\u001c\u0010(\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0082@\u00a2\u0006\u0002\u0010#J<\u0010)\u001a\u00020\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010-\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u0007H\u0082@\u00a2\u0006\u0002\u0010/J\u001c\u00100\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0096@\u00a2\u0006\u0002\u0010#J\u0016\u00101\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/ConversionsApiSingleDestPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "baseUrl", "", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "partnerAgent", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "configFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "queueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "mpcRecoveryUrl", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Ljava/lang/String;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Ljava/lang/String;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/queue/QueueService;Ljava/lang/String;)V", "capiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "retryTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "tracker", "batchAcknowledgeMessages", "", "events", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRequestBody", "Lio/vertx/core/json/JsonObject;", "requestPlatform", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/Platform;", "logFailedEventsPayload", "processPublishFailure", "response", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "sinkId", "capiDataSetId", "(Lio/vertx/ext/web/client/HttpResponse;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "recordEventProcessingTime", "Companion", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConversionsApiSingleDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversionsApiSingleDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/ConversionsApiSingleDestPublisher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 4 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,241:1\n1557#2:242\n1628#2,3:243\n1557#2:246\n1628#2,3:247\n1863#2,2:258\n1611#2,9:265\n1863#2:274\n1864#2:276\n1620#2:277\n1863#2,2:278\n1557#2:280\n1628#2,3:281\n1557#2:284\n1628#2,3:285\n1863#2,2:288\n59#3,2:250\n61#3:255\n62#3,5:260\n55#4,3:252\n59#4:257\n1#5:256\n1#5:275\n62#6:290\n*S KotlinDebug\n*F\n+ 1 ConversionsApiSingleDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/ConversionsApiSingleDestPublisher\n*L\n69#1:242\n69#1:243,3\n70#1:246\n70#1:247,3\n130#1:258,2\n164#1:265,9\n164#1:274\n164#1:276\n164#1:277\n177#1:278,2\n206#1:280\n206#1:281,3\n207#1:284\n207#1:285,3\n213#1:288,2\n77#1:250,2\n77#1:255\n77#1:260,5\n77#1:252,3\n77#1:257\n77#1:256\n164#1:275\n226#1:290\n*E\n"})
public final class ConversionsApiSingleDestPublisher
implements EventsPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final DataDestinationConfig config;
    @NotNull
    private final String baseUrl;
    @NotNull
    private final Counters counters;
    @NotNull
    private final String partnerAgent;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final AHPConfigFeatures configFeatures;
    @NotNull
    private final QueueService queueService;
    @NotNull
    private final String mpcRecoveryUrl;
    @NotNull
    private final DataDestinationType destinationType;
    @NotNull
    private final CloudbridgeMetricsTracker tracker;
    @NotNull
    private final CloudbridgeMetricsTracker retryTracker;
    @Nullable
    private final MetaCAPIConfig capiConfig;
    @NotNull
    public static final String CAPI_DEST = "capi_dest";
    public static final long RETRY_INTERVAL = 1500L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public ConversionsApiSingleDestPublisher(@NotNull WebClient webClient2, @NotNull DataDestinationConfig config, @NotNull String baseUrl, @NotNull Counters counters, @NotNull String partnerAgent, @NotNull CloudbridgeMetrics metrics, @NotNull CloudbridgeFlags flags, @NotNull AHPConfigFeatures configFeatures, @NotNull QueueService queueService, @NotNull String mpcRecoveryUrl) {
        Intrinsics.checkNotNullParameter((Object)webClient2, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)partnerAgent, (String)"partnerAgent");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)configFeatures, (String)"configFeatures");
        Intrinsics.checkNotNullParameter((Object)queueService, (String)"queueService");
        Intrinsics.checkNotNullParameter((Object)mpcRecoveryUrl, (String)"mpcRecoveryUrl");
        this.webClient = webClient2;
        this.config = config;
        this.baseUrl = baseUrl;
        this.counters = counters;
        this.partnerAgent = partnerAgent;
        this.metrics = metrics;
        this.flags = flags;
        this.configFeatures = configFeatures;
        this.queueService = queueService;
        this.mpcRecoveryUrl = mpcRecoveryUrl;
        this.destinationType = DataDestinationType.META_CONVERSIONS_API;
        this.tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"pipeline_dest_capi_publisher", (boolean)false, (int)2, null);
        this.retryTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"capi_publisher_retry", (boolean)false, (int)2, null);
        this.capiConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)this.config.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [15[SWITCH], 20[CASE]], but top level block is 5[TRYBLOCK]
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
     * WARNING - void declaration
     */
    private final Object batchAcknowledgeMessages(List<ProcessableEvent> events, Continuation<? super Unit> $completion) {
        void $this$mapNotNullTo$iv$iv;
        Iterable $this$mapNotNull$iv = events;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            String it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            ProcessableEvent event = (ProcessableEvent)element$iv$iv;
            boolean bl2 = false;
            EventMetaInfoData eventMetaInfoData = event.getServerSideEvent().getEventMetaInfoData();
            if ((eventMetaInfoData != null ? eventMetaInfoData.getQueueMessageId() : null) == null) continue;
            it$iv$iv = it$iv$iv;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        List messageIds = (List)destination$iv$iv;
        if (!((Collection)messageIds).isEmpty()) {
            Object object = this.queueService.batchAcknowledge(messageIds, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object processPublishFailure(HttpResponse<Buffer> var1_1, List<ProcessableEvent> var2_2, String var3_3, String var4_4, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processPublishFailure.1)) ** GOTO lbl-1000
        var15_6 = $completion;
        if ((var15_6.label & -2147483648) != 0) {
            var15_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ ConversionsApiSingleDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ConversionsApiSingleDestPublisher.access$processPublishFailure(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                responseErrorCode = PipelineUtilsKt.getResponseErrorCode((HttpResponse)response, (KLogger)ConversionsApiSingleDestPublisher.logger);
                $this$forEach$iv = (Iterable)events;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    it = (ProcessableEvent)element$iv;
                    $i$a$-forEach-ConversionsApiSingleDestPublisher$processPublishFailure$2 = false;
                    v0 = it.getServerSideEvent().getOriginalEventName();
                    if (v0 == null) {
                        v0 = it.getServerSideEvent().getEventName();
                    }
                    eventName = v0;
                    this.counters.incEventPublishFailed((String)sinkId, PipelineUtilsKt.getEventName((String)eventName));
                }
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = capiDataSetId;
                $continuation.L$3 = responseErrorCode;
                $continuation.label = 1;
                v1 = this.logFailedEventsPayload((List<ProcessableEvent>)events, (Continuation<? super Unit>)$continuation);
                if (v1 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl41
            }
            case 1: {
                responseErrorCode = (String)$continuation.L$3;
                capiDataSetId = (String)$continuation.L$2;
                response = (HttpResponse)$continuation.L$1;
                this = (ConversionsApiSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = capiDataSetId;
                $continuation.L$3 = responseErrorCode;
                $continuation.label = 2;
                v2 = this.flags.get("publish_error_logger", (Continuation)$continuation);
                if (v2 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl57
            }
            case 2: {
                responseErrorCode = (String)$continuation.L$3;
                capiDataSetId = (String)$continuation.L$2;
                response = (HttpResponse)$continuation.L$1;
                this = (ConversionsApiSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl57:
                // 2 sources

                publishErrorLoggerFlagSet = (CloudbridgeFlagSet)v2;
                v3 = publishErrorLoggerFlagSet.getBool("enable_error_log");
                v4 = publishErrorLoggerEnabled = v3 != null ? v3 : false;
                if (publishErrorLoggerEnabled) {
                    ConversionsApiSingleDestPublisher.logger.error((Throwable)new PublishFailureException(response), (Function0)new Function0<Object>((HttpResponse<Buffer>)response, responseErrorCode){
                        final /* synthetic */ HttpResponse<Buffer> $response;
                        final /* synthetic */ String $responseErrorCode;
                        {
                            this.$response = $response;
                            this.$responseErrorCode = $responseErrorCode;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Conversions API call failed with Http error code: " + this.$response.statusCode() + " with internal error code: " + this.$responseErrorCode + " - response: " + this.$response.body();
                        }
                    });
                }
                v5 = capiDataSetId;
                Intrinsics.checkNotNull((Object)v5);
                this.counters.incConversionsAPIResponseErrorCode(v5, responseErrorCode);
                var9_12 = new String[]{"100.33", "190"};
                if (!CollectionsKt.listOf((Object[])var9_12).contains(responseErrorCode) && !StringsKt.startsWith$default((String)responseErrorCode, (String)"190.", (boolean)false, (int)2, null)) {
                    this.tracker.getMeters().errorCounter().increment();
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object logFailedEventsPayload(List<ProcessableEvent> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof logFailedEventsPayload.1)) ** GOTO lbl-1000
        var18_3 = $completion;
        if ((var18_3.label & -2147483648) != 0) {
            var18_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConversionsApiSingleDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ConversionsApiSingleDestPublisher.access$logFailedEventsPayload(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = events;
                $continuation.label = 1;
                v0 = this.flags.get("failed_event_payload_logger", (Continuation)$continuation);
                if (v0 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                events = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                eventPayloadLoggerFlagSet = (CloudbridgeFlagSet)v0;
                v1 = eventPayloadLoggerFlagSet.getBool("enable_payload_log");
                v2 = eventPayloadLoggerEnabled = v1 != null ? v1 : false;
                if (eventPayloadLoggerEnabled) {
                    $this$map$iv = events;
                    $i$f$map = false;
                    var8_11 = $this$map$iv;
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var13_19 = (ProcessableEvent)item$iv$iv;
                        var16_22 = destination$iv$iv /* !! */ ;
                        $i$a$-map-ConversionsApiSingleDestPublisher$logFailedEventsPayload$eventsPayload$1 = false;
                        var16_22.add(JsonObject.mapFrom((Object)it.getServerSideEvent()).encode());
                    }
                    eventsPayload = (List)destination$iv$iv /* !! */ ;
                    $this$map$iv = eventsPayload;
                    $i$f$map = false;
                    destination$iv$iv /* !! */  = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        $i$a$-map-ConversionsApiSingleDestPublisher$logFailedEventsPayload$eventsPayload$1 = (String)item$iv$iv;
                        var16_22 = destination$iv$iv;
                        $i$a$-map-ConversionsApiSingleDestPublisher$logFailedEventsPayload$maskedPayload$1 = false;
                        Intrinsics.checkNotNull((Object)it);
                        var16_22.add(PIIRedactionUtil.Companion.maskMessage((String)it));
                    }
                    maskedPayload = (List)destination$iv$iv;
                    ConversionsApiSingleDestPublisher.logger.error((Function0)new Function0<Object>((List<String>)maskedPayload){
                        final /* synthetic */ List<String> $maskedPayload;
                        {
                            this.$maskedPayload = $maskedPayload;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed events payload (PII masked): " + this.$maskedPayload;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void recordEventProcessingTime(List<ProcessableEvent> events) {
        Iterable $this$forEach$iv = events;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ProcessableEvent it = (ProcessableEvent)element$iv;
            boolean bl = false;
            EventProcessingTimeInfoData eventProcessingTimeInfo = it.getEventProcessingTimeInfo();
            CloudbridgeMetricsTime cloudbridgeMetricsTime = eventProcessingTimeInfo.getCloudbridgeMetricsTime();
            CloudbridgeMetricsTracker tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("pipeline_e2e_" + eventProcessingTimeInfo.getSource() + "_capi_dest"), (boolean)false, (int)2, null);
            if (!((Boolean)tracker.isEnabled().invoke()).booleanValue()) continue;
            tracker.stop(cloudbridgeMetricsTime);
        }
    }

    private final JsonObject createRequestBody(List<? extends JsonObject> events, List<Platform> requestPlatform) {
        JsonObject jsonObject;
        boolean $i$f$json = false;
        Json $this$createRequestBody_u24lambda_u2411 = Json.INSTANCE;
        boolean bl = false;
        Pair[] pairArray = new Pair[4];
        Object object = this.capiConfig;
        if (object == null || (object = object.getAccessToken()) == null) {
            object = "";
        }
        pairArray[0] = TuplesKt.to((Object)"access_token", (Object)object);
        pairArray[1] = TuplesKt.to((Object)"partner_agent", (Object)this.partnerAgent);
        pairArray[2] = TuplesKt.to((Object)"platforms", requestPlatform);
        pairArray[3] = TuplesKt.to((Object)"data", (Object)JsonKt.array((Json)$this$createRequestBody_u24lambda_u2411, (Iterable)events));
        JsonObject it = jsonObject = JsonKt.obj((Json)$this$createRequestBody_u24lambda_u2411, (Pair[])pairArray);
        boolean bl2 = false;
        logger.debug((Function0)new Function0<Object>(it, this){
            final /* synthetic */ JsonObject $it;
            final /* synthetic */ ConversionsApiSingleDestPublisher this$0;
            {
                this.$it = $it;
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                JsonObject redactedBody = this.$it.copy().put("access_token", (Object)ConversionsApiPublisherHelperKt.getRedactedToken(ConversionsApiSingleDestPublisher.access$getCapiConfig$p(this.this$0)));
                return "Sending final Conversions API post request for Sink " + ConversionsApiSingleDestPublisher.access$getConfig$p(this.this$0).getId() + ": " + redactedBody;
            }
        });
        return jsonObject;
    }

    public void close() {
        EventsPublisher.DefaultImpls.close((EventsPublisher)this);
    }

    public static final /* synthetic */ Object access$batchAcknowledgeMessages(ConversionsApiSingleDestPublisher $this, List events, Continuation $completion) {
        return $this.batchAcknowledgeMessages(events, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$processPublishFailure(ConversionsApiSingleDestPublisher $this, HttpResponse response2, List events, String sinkId, String capiDataSetId, Continuation $completion) {
        return $this.processPublishFailure((HttpResponse<Buffer>)response2, events, sinkId, capiDataSetId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$logFailedEventsPayload(ConversionsApiSingleDestPublisher $this, List events, Continuation $completion) {
        return $this.logFailedEventsPayload(events, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getRetryTracker$p(ConversionsApiSingleDestPublisher $this) {
        return $this.retryTracker;
    }

    public static final /* synthetic */ WebClient access$getWebClient$p(ConversionsApiSingleDestPublisher $this) {
        return $this.webClient;
    }

    public static final /* synthetic */ String access$getBaseUrl$p(ConversionsApiSingleDestPublisher $this) {
        return $this.baseUrl;
    }

    public static final /* synthetic */ String access$getMpcRecoveryUrl$p(ConversionsApiSingleDestPublisher $this) {
        return $this.mpcRecoveryUrl;
    }

    public static final /* synthetic */ MetaCAPIConfig access$getCapiConfig$p(ConversionsApiSingleDestPublisher $this) {
        return $this.capiConfig;
    }

    public static final /* synthetic */ DataDestinationConfig access$getConfig$p(ConversionsApiSingleDestPublisher $this) {
        return $this.config;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/ConversionsApiSingleDestPublisher$Companion;", "", "()V", "CAPI_DEST", "", "RETRY_INTERVAL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

