/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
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
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsApiSingleDestPublisher;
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
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0001+B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001eJ2\u0010\u001f\u001a\u00020 2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001c2\u0006\u0010#\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010$J\u001c\u0010%\u001a\u00020\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0082@\u00a2\u0006\u0002\u0010)J\u001c\u0010*\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0096@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateConversionsApiSingleDestPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "baseUrl", "", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "partnerAgent", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "queueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Ljava/lang/String;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/queue/QueueService;)V", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "retryTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "tracker", "getTracker", "()Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "batchAcknowledgeMessages", "", "events", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRequestBody", "Lio/vertx/core/json/JsonObject;", "requestPlatform", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/Platform;", "accessToken", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processPublishFailure", "response", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "(Lio/vertx/ext/web/client/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "Companion", "signals.cloudbridge.v2.pipeline.sinks.private-capi-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPrivateConversionsApiSingleDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivateConversionsApiSingleDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/PrivateConversionsApiSingleDestPublisher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 4 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,143:1\n1557#2:144\n1628#2,3:145\n1611#2,9:161\n1863#2:170\n1864#2:172\n1620#2:173\n59#3,2:148\n61#3:153\n62#3,5:156\n55#4,3:150\n59#4:155\n1#5:154\n1#5:171\n62#6:174\n*S KotlinDebug\n*F\n+ 1 PrivateConversionsApiSingleDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/PrivateConversionsApiSingleDestPublisher\n*L\n56#1:144\n56#1:145,3\n114#1:161,9\n114#1:170\n114#1:172\n114#1:173\n61#1:148,2\n61#1:153\n61#1:156,5\n61#1:150,3\n61#1:155\n61#1:154\n114#1:171\n134#1:174\n*E\n"})
public final class PrivateConversionsApiSingleDestPublisher
implements EventsPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String baseUrl;
    @NotNull
    private final Counters counters;
    @NotNull
    private final String partnerAgent;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final QueueService queueService;
    @NotNull
    private final DataDestinationType destinationType;
    @NotNull
    private final CloudbridgeMetricsTracker tracker;
    @NotNull
    private final CloudbridgeMetricsTracker retryTracker;
    public static final long RETRY_INTERVAL = 1500L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public PrivateConversionsApiSingleDestPublisher(@NotNull WebClient webClient2, @NotNull String baseUrl, @NotNull Counters counters, @NotNull String partnerAgent, @NotNull CloudbridgeMetrics metrics, @NotNull ConfigDao configDao, @NotNull QueueService queueService) {
        Intrinsics.checkNotNullParameter((Object)webClient2, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)partnerAgent, (String)"partnerAgent");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)queueService, (String)"queueService");
        this.webClient = webClient2;
        this.baseUrl = baseUrl;
        this.counters = counters;
        this.partnerAgent = partnerAgent;
        this.configDao = configDao;
        this.queueService = queueService;
        this.destinationType = DataDestinationType.PRIVATE_META_CONVERSIONS_API;
        this.tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"pipeline_e2e_private_capi", (boolean)false, (int)2, null);
        this.retryTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"private_capi_publisher_retry", (boolean)false, (int)2, null);
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    @NotNull
    public final CloudbridgeMetricsTracker getTracker() {
        return this.tracker;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[CASE], 13[SWITCH]], but top level block is 4[TRYBLOCK]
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

    private final Object processPublishFailure(HttpResponse<Buffer> response2, Continuation<? super Unit> $completion) {
        String responseErrorCode = PipelineUtilsKt.getResponseErrorCode(response2, (KLogger)logger);
        logger.error((Throwable)new PublishFailureException(response2), (Function0)new Function0<Object>(response2, responseErrorCode){
            final /* synthetic */ HttpResponse<Buffer> $response;
            final /* synthetic */ String $responseErrorCode;
            {
                this.$response = $response;
                this.$responseErrorCode = $responseErrorCode;
                super(0);
            }

            public final Object invoke() {
                return "Private Conversions API call failed with Http error code: " + this.$response.statusCode() + " with internal error code: " + this.$responseErrorCode + " - response: " + this.$response.body();
            }
        });
        return Unit.INSTANCE;
    }

    private final Object createRequestBody(List<? extends JsonObject> events, List<Platform> requestPlatform, String accessToken, Continuation<? super JsonObject> $completion) {
        boolean $i$f$json = false;
        Json $this$createRequestBody_u24lambda_u245 = Json.INSTANCE;
        boolean bl = false;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"access_token", (Object)accessToken), TuplesKt.to((Object)"partner_agent", (Object)this.partnerAgent), TuplesKt.to((Object)"platforms", requestPlatform), TuplesKt.to((Object)"data", (Object)JsonKt.array((Json)$this$createRequestBody_u24lambda_u245, (Iterable)events))};
        return JsonKt.obj((Json)$this$createRequestBody_u24lambda_u245, (Pair[])pairArray);
    }

    public void close() {
        EventsPublisher.DefaultImpls.close((EventsPublisher)this);
    }

    public static final /* synthetic */ Object access$batchAcknowledgeMessages(PrivateConversionsApiSingleDestPublisher $this, List events, Continuation $completion) {
        return $this.batchAcknowledgeMessages(events, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$processPublishFailure(PrivateConversionsApiSingleDestPublisher $this, HttpResponse response2, Continuation $completion) {
        return $this.processPublishFailure((HttpResponse<Buffer>)response2, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$createRequestBody(PrivateConversionsApiSingleDestPublisher $this, List events, List requestPlatform, String accessToken, Continuation $completion) {
        return $this.createRequestBody(events, requestPlatform, accessToken, (Continuation<? super JsonObject>)$completion);
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getRetryTracker$p(PrivateConversionsApiSingleDestPublisher $this) {
        return $this.retryTracker;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ WebClient access$getWebClient$p(PrivateConversionsApiSingleDestPublisher $this) {
        return $this.webClient;
    }

    public static final /* synthetic */ String access$getBaseUrl$p(PrivateConversionsApiSingleDestPublisher $this) {
        return $this.baseUrl;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateConversionsApiSingleDestPublisher$Companion;", "", "()V", "RETRY_INTERVAL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.private-capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

