/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.IpAddressKt
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomHeaders
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomHttpConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.google.auth.oauth2.AccessToken
 *  com.google.auth.oauth2.ServiceAccountCredentials
 *  com.meta.business.cloudbridge.service.pipeline.PublishFailureException
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.multipart.MultipartForm
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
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

import com.facebook.business.capig.common.vertx.IpAddressKt;
import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpSingleDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomHeaders;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomHttpConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.meta.business.cloudbridge.service.pipeline.PublishFailureException;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.micrometer.core.instrument.Timer;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.multipart.MultipartForm;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 :2\u00020\u0001:\u0001:BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J.\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0082@\u00a2\u0006\u0002\u0010(J&\u0010)\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0082@\u00a2\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0.H\u0002J&\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020#2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020.H\u0002J\b\u00103\u001a\u00020#H\u0002J\b\u00104\u001a\u000205H\u0002J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020,0.2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020.H\u0002J\u001c\u00107\u001a\u00020!2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020.H\u0096@\u00a2\u0006\u0002\u00108J\u0016\u00109\u001a\u00020!2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020.H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006;"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/CustomHttpSingleDestPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "destConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;", "schemaParser", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "timeout", "", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;J)V", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "httpConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomHttpConfig;", "retryTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "tracker", "addAuth", "", "destId", "", "customHttpConfig", "req", "Lio/vertx/ext/web/client/HttpRequest;", "Lio/vertx/core/buffer/Buffer;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomHttpConfig;Lio/vertx/ext/web/client/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addHeaders", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomHttpConfig;Lio/vertx/ext/web/client/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRequestBody", "Lio/vertx/core/json/JsonObject;", "events", "", "createRequestBodyWithCustomSchema", "schema", "schemaEngine", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "getRequestBodyParamName", "isValidConfig", "", "prepareEvents", "publish", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordEventProcessingTime", "Companion", "signals.cloudbridge.v2.pipeline.sinks.custom-http-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCustomHttpSingleDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomHttpSingleDestPublisher.kt\ncom/facebook/business/cloudbridge/service/eventbridge/pipeline/CustomHttpSingleDestPublisher\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,390:1\n59#2,2:391\n61#2:396\n62#2,2:400\n66#2:403\n55#3,3:393\n59#3:402\n1#4:397\n1#4:415\n1863#5,2:398\n1863#5,2:404\n1557#5:408\n1628#5,3:409\n1557#5:412\n1628#5,2:413\n1630#5:416\n1557#5:418\n1628#5,3:419\n216#6,2:406\n62#7:417\n*S KotlinDebug\n*F\n+ 1 CustomHttpSingleDestPublisher.kt\ncom/facebook/business/cloudbridge/service/eventbridge/pipeline/CustomHttpSingleDestPublisher\n*L\n104#1:391,2\n104#1:396\n104#1:400,2\n104#1:403\n104#1:393,3\n104#1:402\n104#1:397\n140#1:398,2\n181#1:404,2\n323#1:408\n323#1:409,3\n340#1:412\n340#1:413,2\n340#1:416\n370#1:418\n370#1:419,3\n201#1:406,2\n354#1:417\n*E\n"})
public final class CustomHttpSingleDestPublisher
implements EventsPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final DataDestinationConfig destConfig;
    @NotNull
    private final Counters counters;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final ClusterSecretServiceCacheWrapper secretService;
    @NotNull
    private final EventCustomSchemaParser schemaParser;
    @NotNull
    private final WebRequestScreener webRequestScreener;
    private final long timeout;
    @NotNull
    private final DataDestinationType destinationType;
    @NotNull
    private final CloudbridgeMetricsTracker tracker;
    @NotNull
    private final CloudbridgeMetricsTracker retryTracker;
    @Nullable
    private final CustomHttpConfig httpConfig;
    @NotNull
    public static final String CUSTOM_HTTP_DEST = "custom_http_dest";
    @NotNull
    public static final String GOOGLE_CLOUD_SECRET_ID = "gcp-token";
    @NotNull
    public static final String GOOGLE_CLOUD_SECRET_EXP_TIME_ID = "gcp-token-exp-time";
    @NotNull
    public static final String GOOGLE_CLOUD_SECRET_VALUE_ID = "gcp-token-value";
    @NotNull
    private static final List<String> GOOGLE_BIGQUERY_SCOPE = CollectionsKt.listOf((Object)"https://www.googleapis.com/auth/bigquery");
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public CustomHttpSingleDestPublisher(@NotNull WebClient webClient2, @NotNull DataDestinationConfig destConfig, @NotNull Counters counters, @NotNull CloudbridgeFlags flags, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeMetrics metrics, @NotNull ClusterSecretServiceCacheWrapper secretService, @NotNull EventCustomSchemaParser schemaParser, @NotNull WebRequestScreener webRequestScreener, long timeout) {
        Intrinsics.checkNotNullParameter((Object)webClient2, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)destConfig, (String)"destConfig");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        Intrinsics.checkNotNullParameter((Object)schemaParser, (String)"schemaParser");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        this.webClient = webClient2;
        this.destConfig = destConfig;
        this.counters = counters;
        this.flags = flags;
        this.clusterMetadata = clusterMetadata;
        this.metrics = metrics;
        this.secretService = secretService;
        this.schemaParser = schemaParser;
        this.webRequestScreener = webRequestScreener;
        this.timeout = timeout;
        this.destinationType = DataDestinationType.CUSTOM_HTTP_API;
        this.tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"pipeline_dest_custom_http_publisher", (boolean)false, (int)2, null);
        this.retryTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"custom_http_publisher_retry", (boolean)false, (int)2, null);
        this.httpConfig = (CustomHttpConfig)ConversionKt.readConfig((Map)this.destConfig.getCustomConfigs(), (String)CustomHttpConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(CustomHttpConfig.class));
    }

    public /* synthetic */ CustomHttpSingleDestPublisher(WebClient webClient2, DataDestinationConfig dataDestinationConfig, Counters counters, CloudbridgeFlags cloudbridgeFlags, ClusterMetadata clusterMetadata, CloudbridgeMetrics cloudbridgeMetrics, ClusterSecretServiceCacheWrapper clusterSecretServiceCacheWrapper, EventCustomSchemaParser eventCustomSchemaParser, WebRequestScreener webRequestScreener, long l, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x200) != 0) {
            l = 5000L;
        }
        this(webClient2, dataDestinationConfig, counters, cloudbridgeFlags, clusterMetadata, cloudbridgeMetrics, clusterSecretServiceCacheWrapper, eventCustomSchemaParser, webRequestScreener, l);
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> var1_1, @NotNull Continuation<? super Unit> $completion) {
        block47: {
            if (!($completion instanceof publish.1)) ** GOTO lbl-1000
            var36_3 = $completion;
            if ((var36_3.label & -2147483648) != 0) {
                var36_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    long J$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ CustomHttpSingleDestPublisher this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.publish(null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var37_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (!this.isValidConfig()) {
                        return Unit.INSTANCE;
                    }
                    CustomHttpSingleDestPublisher.logger.debug((Function0)new Function0<Object>((List<ProcessableEvent>)events, this){
                        final /* synthetic */ List<ProcessableEvent> $events;
                        final /* synthetic */ CustomHttpSingleDestPublisher this$0;
                        {
                            this.$events = $events;
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Total events Custom Http Publisher received: {" + this.$events.size() + " for destination Id: " + CustomHttpSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + "} ";
                        }
                    });
                    if (events.isEmpty()) {
                        CustomHttpSingleDestPublisher.logger.info((Function0)publish.3.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    v0 = this.httpConfig;
                    v1 /* !! */  = customSchema = v0 != null ? v0.getPayloadSchemaConfig() : null;
                    if (customSchema != null && ((CharSequence)customSchema.getSchema()).length() > 0) {
                        v2 = this.createRequestBodyWithCustomSchema(customSchema.getSchema(), customSchema.getEngine(), events);
                    } else {
                        preparedEvents = this.prepareEvents(events);
                        if (preparedEvents.isEmpty()) {
                            CustomHttpSingleDestPublisher.logger.info((Function0)publish.body.1.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        v2 = this.createRequestBody(preparedEvents);
                    }
                    body = v2;
                    var5_7 = this;
                    try {
                        $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)var5_7;
                        $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                        this_$iv = $this$publish_u24lambda_u242.tracker;
                        $i$f$track = false;
                        if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) ** GOTO lbl210
                        this_$iv$iv = this_$iv.getMeters().timer();
                        $i$f$record = false;
                        sample$iv$iv = this_$iv$iv.start();
                        $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                        var14_22 = this_$iv;
                        try {
                            $this$track_u24lambda_u242_u24lambda_u240$iv = var14_22;
                            $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                            markUsed = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                            $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                            startTime = System.currentTimeMillis();
                            v3 = $this$publish_u24lambda_u242.httpConfig;
                            endpoint = v3 != null ? v3.getEndpoint() : null;
                            req = $this$publish_u24lambda_u242.webClient.postAbs(endpoint);
                            req.putHeader("instance", $this$publish_u24lambda_u242.clusterMetadata.getInstanceId());
                            v4 = $this$publish_u24lambda_u242.destConfig.getId();
                            v5 = $this$publish_u24lambda_u242.httpConfig;
                            Intrinsics.checkNotNull((Object)req);
                            $continuation.L$0 = this;
                            $continuation.L$1 = events;
                            $continuation.L$2 = body;
                            $continuation.L$3 = $this$publish_u24lambda_u242;
                            $continuation.L$4 = this_$iv;
                            $continuation.L$5 = this_$iv$iv;
                            $continuation.L$6 = sample$iv$iv;
                            $continuation.L$7 = markUsed;
                            $continuation.L$8 = req;
                            $continuation.J$0 = startTime;
                            $continuation.label = 1;
                            v6 = $this$publish_u24lambda_u242.addAuth(v4, v5, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$continuation);
                        }
                        catch (Throwable var16_25) {
                            var15_23 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var16_25));
                            ** GOTO lbl201
                        }
                    }
                    catch (Throwable $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4) {
                        var6_9 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4));
                        ** GOTO lbl325
                    }
                    v7 = v6;
                    if (v6 == var37_5) {
                        return var37_5;
                    }
                    ** GOTO lbl108
                }
                case 1: {
                    $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                    $i$f$track = false;
                    $i$f$record = false;
                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                    startTime = $continuation.J$0;
                    req = (HttpRequest)$continuation.L$8;
                    markUsed = (CloudbridgeMetricsTracker)$continuation.L$7;
                    sample$iv$iv = (Timer.Sample)$continuation.L$6;
                    this_$iv$iv = (MetersTimer)$continuation.L$5;
                    this_$iv = (CloudbridgeMetricsTracker)$continuation.L$4;
                    $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)$continuation.L$3;
                    body = (JsonObject)$continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    {
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl108:
                        // 2 sources

                        v8 = $this$publish_u24lambda_u242.httpConfig;
                        Intrinsics.checkNotNull((Object)req);
                        $continuation.L$0 = this;
                        $continuation.L$1 = events;
                        $continuation.L$2 = body;
                        $continuation.L$3 = $this$publish_u24lambda_u242;
                        $continuation.L$4 = this_$iv;
                        $continuation.L$5 = this_$iv$iv;
                        $continuation.L$6 = sample$iv$iv;
                        $continuation.L$7 = markUsed;
                        $continuation.L$8 = req;
                        $continuation.J$0 = startTime;
                        $continuation.label = 2;
                        v9 = $this$publish_u24lambda_u242.addHeaders(v8, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$continuation);
                        ** if (v9 != var37_5) goto lbl124
                    }
lbl123:
                    // 1 sources

                    return var37_5;
lbl124:
                    // 1 sources

                    ** GOTO lbl145
                }
                case 2: {
                    $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                    $i$f$track = false;
                    $i$f$record = false;
                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                    startTime = $continuation.J$0;
                    req = (HttpRequest)$continuation.L$8;
                    markUsed = (CloudbridgeMetricsTracker)$continuation.L$7;
                    sample$iv$iv = (Timer.Sample)$continuation.L$6;
                    this_$iv$iv = (MetersTimer)$continuation.L$5;
                    this_$iv = (CloudbridgeMetricsTracker)$continuation.L$4;
                    $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)$continuation.L$3;
                    body = (JsonObject)$continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    {
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl145:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = events;
                        $continuation.L$2 = $this$publish_u24lambda_u242;
                        $continuation.L$3 = this_$iv;
                        $continuation.L$4 = this_$iv$iv;
                        $continuation.L$5 = sample$iv$iv;
                        $continuation.L$6 = markUsed;
                        $continuation.L$7 = null;
                        $continuation.L$8 = null;
                        $continuation.J$0 = startTime;
                        $continuation.label = 3;
                        v10 = PipelineUtilsKt.requestWithRetry((int)1, (Function1)publish.4.1.response.1.INSTANCE, (long)1000L, (Function0)((Function0)new Function0<Unit>($this$publish_u24lambda_u242, (List<ProcessableEvent>)events){
                            final /* synthetic */ CustomHttpSingleDestPublisher $this_runCatching;
                            final /* synthetic */ List<ProcessableEvent> $events;
                            {
                                this.$this_runCatching = $receiver;
                                this.$events = $events;
                                super(0);
                            }

                            /*
                             * WARNING - Removed try catching itself - possible behaviour change.
                             * WARNING - void declaration
                             */
                            public final void invoke() {
                                void this_$iv;
                                CloudbridgeMetricsTracker cloudbridgeMetricsTracker = CustomHttpSingleDestPublisher.access$getRetryTracker$p(this.$this_runCatching);
                                List<ProcessableEvent> list = this.$events;
                                boolean $i$f$track = false;
                                if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
                                    MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
                                    boolean $i$f$record = false;
                                    Timer.Sample sample$iv$iv = this_$iv$iv.start();
                                    try {
                                        Object object;
                                        boolean bl = false;
                                        Object object2 = this_$iv;
                                        try {
                                            void $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                                            boolean bl2 = false;
                                            CloudbridgeMetricsTracker saved = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                                            boolean bl3 = false;
                                            UsageTracker.invoke-impl((CloudbridgeMetricsTracker)saved, (double)list.size());
                                            object = Result.constructor-impl((Object)Unit.INSTANCE);
                                        }
                                        catch (Throwable bl2) {
                                            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                                        }
                                        object2 = object;
                                        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                                        if (throwable != null) {
                                            Throwable it$iv = throwable;
                                            boolean bl4 = false;
                                            this_$iv.getMeters().errorCounter().increment();
                                        }
                                        ResultKt.throwOnFailure((Object)object2);
                                        Object object3 = object2;
                                    }
                                    finally {
                                        this_$iv$iv.stop(sample$iv$iv);
                                    }
                                }
                                CloudbridgeMetricsTracker saved = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
                                boolean bl = false;
                                UsageTracker.invoke-impl((CloudbridgeMetricsTracker)saved, (double)list.size());
                            }
                        }), (Function0)((Function0)new Function0<Future<HttpResponse<Buffer>>>((HttpRequest<Buffer>)req, $this$publish_u24lambda_u242, body){
                            final /* synthetic */ HttpRequest<Buffer> $req;
                            final /* synthetic */ CustomHttpSingleDestPublisher $this_runCatching;
                            final /* synthetic */ JsonObject $body;
                            {
                                this.$req = $req;
                                this.$this_runCatching = $receiver;
                                this.$body = $body;
                                super(0);
                            }

                            public final Future<HttpResponse<Buffer>> invoke() {
                                Future future = this.$req.timeout(CustomHttpSingleDestPublisher.access$getTimeout$p(this.$this_runCatching)).sendJson((Object)this.$body);
                                Intrinsics.checkNotNullExpressionValue((Object)future, (String)"sendJson(...)");
                                return future;
                            }
                        }), (Continuation)$continuation);
                        ** if (v10 != var37_5) goto lbl159
                    }
lbl158:
                    // 1 sources

                    return var37_5;
lbl159:
                    // 1 sources

                    ** GOTO lbl178
                }
                case 3: {
                    $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                    $i$f$track = false;
                    $i$f$record = false;
                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                    startTime = $continuation.J$0;
                    markUsed = (CloudbridgeMetricsTracker)$continuation.L$6;
                    sample$iv$iv = (Timer.Sample)$continuation.L$5;
                    this_$iv$iv = (MetersTimer)$continuation.L$4;
                    this_$iv = (CloudbridgeMetricsTracker)$continuation.L$3;
                    $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)$continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    {
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl178:
                        // 2 sources

                        response = (HttpResponse)v10;
                        endTime = System.currentTimeMillis();
                        CustomHttpSingleDestPublisher.logger.debug((Function0)new Function0<Object>(endTime, startTime){
                            final /* synthetic */ long $endTime;
                            final /* synthetic */ long $startTime;
                            {
                                this.$endTime = $endTime;
                                this.$startTime = $startTime;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Custom Http API response time: " + (this.$endTime - this.$startTime) + " ms";
                            }
                        });
                        if (!HttpStatusClass.SUCCESS.contains(response.statusCode())) {
                            throw new PublishFailureException(response);
                        }
                        UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed, (double)events.size());
                        $this$publish_u24lambda_u242.counters.incHttpPublishSuccess($this$publish_u24lambda_u242.destConfig.getId(), String.valueOf(response.statusCode()));
                        $this$forEach$iv = events;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            it = (ProcessableEvent)element$iv;
                            $i$a$-forEach-CustomHttpSingleDestPublisher$publish$4$1$2 = false;
                            v11 = it.getServerSideEvent().getOriginalEventName();
                            if (v11 == null) {
                                v11 = it.getServerSideEvent().getEventName();
                            }
                            eventName = v11;
                            $this$publish_u24lambda_u242.counters.incEventSent($this$publish_u24lambda_u242.destConfig.getId(), PipelineUtilsKt.getEventName((String)eventName));
                            $this$publish_u24lambda_u242.counters.incPixelDomainEventSent($this$publish_u24lambda_u242.destConfig.getId(), PipelineUtilsKt.getWebsiteDomain((String)it.getServerSideEvent().getEventSourceUrl()));
                        }
                        CustomHttpSingleDestPublisher.logger.debug((Function0)new Function0<Object>((HttpResponse<Buffer>)response){
                            final /* synthetic */ HttpResponse<Buffer> $response;
                            {
                                this.$response = $response;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Custom Http API call successful - response: " + this.$response.bodyAsJsonObject();
                            }
                        });
                        var15_23 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
lbl201:
                    // 2 sources

                    var14_22 = var15_23;
                    if (Result.exceptionOrNull-impl((Object)var14_22) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var14_22);
                    var34_55 = var14_22;
                    v12 = var34_55;
                    ** GOTO lbl324
                }
lbl210:
                // 1 sources

                markUsed = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
                $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                startTime = System.currentTimeMillis();
                v13 = $this$publish_u24lambda_u242.httpConfig;
                endpoint = v13 != null ? v13.getEndpoint() : null;
                req = $this$publish_u24lambda_u242.webClient.postAbs(endpoint);
                req.putHeader("instance", $this$publish_u24lambda_u242.clusterMetadata.getInstanceId());
                v14 = $this$publish_u24lambda_u242.destConfig.getId();
                v15 = $this$publish_u24lambda_u242.httpConfig;
                Intrinsics.checkNotNull((Object)req);
                $continuation.L$0 = this;
                $continuation.L$1 = events;
                $continuation.L$2 = body;
                $continuation.L$3 = $this$publish_u24lambda_u242;
                $continuation.L$4 = markUsed;
                $continuation.L$5 = req;
                $continuation.J$0 = startTime;
                $continuation.label = 4;
                v16 = $this$publish_u24lambda_u242.addAuth(v14, v15, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$continuation);
                if (v16 == var37_5) {
                    return var37_5;
                }
                ** GOTO lbl247
                case 4: {
                    $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                    $i$f$track = false;
                    $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                    startTime = $continuation.J$0;
                    req = (HttpRequest)$continuation.L$5;
                    markUsed = (CloudbridgeMetricsTracker)$continuation.L$4;
                    $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)$continuation.L$3;
                    body = (JsonObject)$continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    {
                        ResultKt.throwOnFailure((Object)$result);
                        v16 = $result;
lbl247:
                        // 2 sources

                        v17 = $this$publish_u24lambda_u242.httpConfig;
                        Intrinsics.checkNotNull((Object)req);
                        $continuation.L$0 = this;
                        $continuation.L$1 = events;
                        $continuation.L$2 = body;
                        $continuation.L$3 = $this$publish_u24lambda_u242;
                        $continuation.L$4 = markUsed;
                        $continuation.L$5 = req;
                        $continuation.J$0 = startTime;
                        $continuation.label = 5;
                        v18 = $this$publish_u24lambda_u242.addHeaders(v17, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$continuation);
                        ** if (v18 != var37_5) goto lbl260
                    }
lbl259:
                    // 1 sources

                    return var37_5;
lbl260:
                    // 1 sources

                    ** GOTO lbl275
                }
                case 5: {
                    $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                    $i$f$track = false;
                    $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                    startTime = $continuation.J$0;
                    req = (HttpRequest)$continuation.L$5;
                    markUsed = (CloudbridgeMetricsTracker)$continuation.L$4;
                    $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)$continuation.L$3;
                    body = (JsonObject)$continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    {
                        ResultKt.throwOnFailure((Object)$result);
                        v18 = $result;
lbl275:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = events;
                        $continuation.L$2 = $this$publish_u24lambda_u242;
                        $continuation.L$3 = markUsed;
                        $continuation.L$4 = null;
                        $continuation.L$5 = null;
                        $continuation.J$0 = startTime;
                        $continuation.label = 6;
                        v19 = PipelineUtilsKt.requestWithRetry((int)1, (Function1)publish.4.1.response.1.INSTANCE, (long)1000L, (Function0)((Function0)new /* invalid duplicate definition of identical inner class */), (Function0)((Function0)new /* invalid duplicate definition of identical inner class */), (Continuation)$continuation);
                        ** if (v19 != var37_5) goto lbl286
                    }
lbl285:
                    // 1 sources

                    return var37_5;
lbl286:
                    // 1 sources

                    ** GOTO lbl299
                }
                case 6: {
                    $i$a$-runCatching-CustomHttpSingleDestPublisher$publish$4 = false;
                    $i$f$track = false;
                    $i$a$-track-CustomHttpSingleDestPublisher$publish$4$1 = false;
                    startTime = $continuation.J$0;
                    markUsed = (CloudbridgeMetricsTracker)$continuation.L$3;
                    $this$publish_u24lambda_u242 = (CustomHttpSingleDestPublisher)$continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    {
                        ResultKt.throwOnFailure((Object)$result);
                        v19 = $result;
lbl299:
                        // 2 sources

                        response = (HttpResponse)v19;
                        endTime = System.currentTimeMillis();
                        CustomHttpSingleDestPublisher.logger.debug((Function0)new /* invalid duplicate definition of identical inner class */);
                        if (!HttpStatusClass.SUCCESS.contains(response.statusCode())) {
                            throw new PublishFailureException(response);
                        }
                        UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed, (double)events.size());
                        $this$publish_u24lambda_u242.counters.incHttpPublishSuccess($this$publish_u24lambda_u242.destConfig.getId(), String.valueOf(response.statusCode()));
                        $this$forEach$iv = events;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            it = (ProcessableEvent)element$iv;
                            $i$a$-forEach-CustomHttpSingleDestPublisher$publish$4$1$2 = false;
                            v20 = it.getServerSideEvent().getOriginalEventName();
                            if (v20 == null) {
                                v20 = it.getServerSideEvent().getEventName();
                            }
                            eventName = v20;
                            $this$publish_u24lambda_u242.counters.incEventSent($this$publish_u24lambda_u242.destConfig.getId(), PipelineUtilsKt.getEventName((String)eventName));
                            $this$publish_u24lambda_u242.counters.incPixelDomainEventSent($this$publish_u24lambda_u242.destConfig.getId(), PipelineUtilsKt.getWebsiteDomain((String)it.getServerSideEvent().getEventSourceUrl()));
                        }
                        CustomHttpSingleDestPublisher.logger.debug((Function0)new /* invalid duplicate definition of identical inner class */);
                        v12 = Unit.INSTANCE;
lbl324:
                        // 2 sources

                        var6_9 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
lbl325:
                    // 2 sources

                    var5_7 = var6_9;
                    v21 = Result.exceptionOrNull-impl((Object)var5_7);
                    if (v21 == null) break block47;
                    t = var6_9 = v21;
                    $i$a$-onFailure-CustomHttpSingleDestPublisher$publish$5 = false;
                    if (!(t instanceof PublishFailureException)) break;
                    this.counters.incHttpResponseErrorCode(this.destConfig.getId(), String.valueOf(((PublishFailureException)t).getResponse().statusCode()));
                    $continuation.L$0 = this;
                    $continuation.L$1 = events;
                    $continuation.L$2 = var5_7;
                    $continuation.L$3 = t;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.L$7 = null;
                    $continuation.L$8 = null;
                    $continuation.label = 7;
                    v22 = this.flags.get("publish_error_logger", (Continuation)$continuation);
                    if (v22 == var37_5) {
                        return var37_5;
                    }
                    ** GOTO lbl354
                }
                case 7: {
                    $i$a$-onFailure-CustomHttpSingleDestPublisher$publish$5 = false;
                    t = (Throwable)$continuation.L$3;
                    var5_7 = $continuation.L$2;
                    events = (List)$continuation.L$1;
                    this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v22 = $result;
lbl354:
                    // 2 sources

                    publishErrorLoggerFlagSet = (CloudbridgeFlagSet)v22;
                    v23 = publishErrorLoggerFlagSet.getBool("enable_error_log");
                    v24 = publishErrorLoggerEnabled = v23 != null ? v23 : false;
                    if (publishErrorLoggerEnabled) {
                        CustomHttpSingleDestPublisher.logger.error((Throwable)t, (Function0)new Function0<Object>((Throwable)t){
                            final /* synthetic */ Throwable $t;
                            {
                                this.$t = $t;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Custom Http API call failed with Http error code: " + ((PublishFailureException)this.$t).getResponse().statusCode() + " - response: " + ((PublishFailureException)this.$t).getResponse().body();
                            }
                        });
                    }
                    break block47;
                }
            }
            v25 = this.destConfig.getId();
            v26 = t.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue((Object)v26, (String)"getSimpleName(...)");
            this.counters.incHttpResponseErrorCode(v25, v26);
            CustomHttpSingleDestPublisher.logger.error((Throwable)t, (Function0)new Function0<Object>((Throwable)t){
                final /* synthetic */ Throwable $t;
                {
                    this.$t = $t;
                    super(0);
                }

                public final Object invoke() {
                    return "Custom Http API call failed with unknown exception: " + this.$t.getMessage() + " " + this.$t.getCause();
                }
            });
        }
        this.recordEventProcessingTime(events);
        return Unit.INSTANCE;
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
            CloudbridgeMetricsTracker tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("pipeline_e2e_" + eventProcessingTimeInfo.getSource() + "_custom_http_dest"), (boolean)false, (int)2, null);
            if (!((Boolean)tracker.isEnabled().invoke()).booleanValue()) continue;
            tracker.stop(cloudbridgeMetricsTime);
        }
    }

    private final Object addHeaders(CustomHttpConfig customHttpConfig, HttpRequest<Buffer> req, Continuation<? super Unit> $completion) {
        CustomHeaders customHeaders;
        Object object = customHttpConfig;
        CustomHeaders customHeaders2 = object != null && (object = object.getCustomConfigs()) != null ? (CustomHeaders)ConversionKt.readConfig((Map)object, (String)CustomHeaders.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(CustomHeaders.class)) : (customHeaders = null);
        if (customHeaders == null) {
            return Unit.INSTANCE;
        }
        Map $this$forEach$iv = customHeaders.getCustomHeaders();
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry element$iv;
            Map.Entry entry = element$iv = iterator.next();
            boolean bl = false;
            String key = (String)entry.getKey();
            String value = (String)entry.getValue();
            if (this.webRequestScreener.isHeaderRestricted(key)) {
                throw new BadRequestSGException(key + " is not allowed for the header.", null, 2, null);
            }
            req.putHeader(key, value);
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object addAuth(String var1_1, CustomHttpConfig var2_2, HttpRequest<Buffer> var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof addAuth.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                boolean Z$0;
                boolean Z$1;
                /* synthetic */ Object result;
                final /* synthetic */ CustomHttpSingleDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CustomHttpSingleDestPublisher.access$addAuth(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = customHttpConfig;
                if (Intrinsics.areEqual((Object)(v0 != null ? v0.getAuthType() : null), (Object)"NONE")) ** GOTO lbl16
                v1 = customHttpConfig;
                if (!Intrinsics.areEqual((Object)(v1 != null ? v1.getAuthType() : null), (Object)"UNKNOWN")) ** GOTO lbl17
lbl16:
                // 2 sources

                return Unit.INSTANCE;
lbl17:
                // 1 sources

                v2 = customHttpConfig;
                if (!Intrinsics.areEqual((Object)(v2 != null ? v2.getAuthType() : null), (Object)"API_KEY")) ** GOTO lbl33
                v3 = apiKeyAuth = (ApiKeyAuth)ConversionKt.readConfig((Map)customHttpConfig.getCustomConfigs(), (String)ApiKeyAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(ApiKeyAuth.class));
                if (Intrinsics.areEqual((Object)(v3 != null ? v3.getAddTo() : null), (Object)"HEADER")) {
                    if (this.webRequestScreener.isHeaderRestricted(apiKeyAuth.getName())) {
                        throw new BadRequestSGException(apiKeyAuth.getName() + " is not allowed for the API key.", null, 2, null);
                    }
                    req.putHeader(apiKeyAuth.getName(), apiKeyAuth.getValue());
                } else {
                    v4 = apiKeyAuth;
                    if (Intrinsics.areEqual((Object)(v4 != null ? v4.getAddTo() : null), (Object)"QUERY_PARAM")) {
                        if (this.webRequestScreener.isHeaderRestricted(apiKeyAuth.getName())) {
                            throw new BadRequestSGException(apiKeyAuth.getName() + " is not allowed for the API key.", null, 2, null);
                        }
                        req.addQueryParam(apiKeyAuth.getName(), apiKeyAuth.getValue());
                    }
                }
                ** GOTO lbl219
lbl33:
                // 1 sources

                v5 = customHttpConfig;
                if (!Intrinsics.areEqual((Object)(v5 != null ? v5.getAuthType() : null), (Object)"BASIC")) ** GOTO lbl39
                v6 = basicAuth = (BasicAuth)ConversionKt.readConfig((Map)customHttpConfig.getCustomConfigs(), (String)BasicAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(BasicAuth.class));
                req.putHeader("Authorization", "Basic " + (v6 != null ? v6.getCredentials() : null));
                ** GOTO lbl219
lbl39:
                // 1 sources

                v7 = customHttpConfig;
                if (!Intrinsics.areEqual((Object)(v7 != null ? v7.getAuthType() : null), (Object)"CLIENT_CREDENTIALS")) break;
                clientCredentialsAuth = (ClientCredentialsAuth)ConversionKt.readConfig((Map)customHttpConfig.getCustomConfigs(), (String)ClientCredentialsAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(ClientCredentialsAuth.class));
                $continuation.L$0 = this;
                $continuation.L$1 = destId;
                $continuation.L$2 = req;
                $continuation.L$3 = clientCredentialsAuth;
                $continuation.label = 1;
                v8 = this.secretService.getSecretValue(destId, "client-id", (Continuation)$continuation);
                if (v8 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl58
            }
            case 1: {
                clientCredentialsAuth = (ClientCredentialsAuth)$continuation.L$3;
                req = (HttpRequest)$continuation.L$2;
                destId = (String)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl58:
                // 2 sources

                clientId = (String)v8;
                $continuation.L$0 = this;
                $continuation.L$1 = req;
                $continuation.L$2 = clientCredentialsAuth;
                $continuation.L$3 = clientId;
                $continuation.label = 2;
                v9 = this.secretService.getSecretValue(destId, "client-secret", (Continuation)$continuation);
                if (v9 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl75
            }
            case 2: {
                clientId = (String)$continuation.L$3;
                clientCredentialsAuth = (ClientCredentialsAuth)$continuation.L$2;
                req = (HttpRequest)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl75:
                // 2 sources

                clientSecret = (String)v9;
                requestData = MultipartForm.create().attribute("client_id", clientId).attribute("client_secret", clientSecret).attribute("grant_type", "client_credentials");
                v10 /* !! */  = clientCredentialsAuth;
                if (v10 /* !! */  != null && (v10 /* !! */  = v10 /* !! */ .getAuthEndpoint()) != null) {
                    it /* !! */  = v10 /* !! */ ;
                    $i$a$-let-CustomHttpSingleDestPublisher$addAuth$2 = false;
                    if (IpAddressKt.isUrlHostRestricted((String)it /* !! */ )) {
                        throw new BadRequestSGException("Invalid URL", null, 2, null);
                    }
                }
                v11 = clientCredentialsAuth;
                v12 = clientCredentialsAuth;
                var10_23 = this.webClient.requestAbs(new HttpMethod(v11 != null ? v11.getHttpMethod() : null), v12 != null ? v12.getAuthEndpoint() : null).sendMultipartForm(requestData);
                Intrinsics.checkNotNullExpressionValue((Object)var10_23, (String)"sendMultipartForm(...)");
                $continuation.L$0 = req;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v13 = VertxCoroutineKt.coAwait((Future)var10_23, (Continuation)$continuation);
                if (v13 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl100
            }
            case 3: {
                req = (HttpRequest)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl100:
                // 2 sources

                response = (HttpResponse)v13;
                accessToken = response.bodyAsJsonObject().getString("access_token");
                req.putHeader("Authorization", "Bearer " + accessToken);
                ** GOTO lbl219
            }
        }
        v14 = customHttpConfig;
        if (!Intrinsics.areEqual((Object)(v14 != null ? v14.getAuthType() : null), (Object)"JSON_WEB_TOKEN") || !Intrinsics.areEqual((Object)this.destConfig.getType(), (Object)"GOOGLE_BIGQUERY_API")) ** GOTO lbl219
        tokenValue = null;
        isExpired = 0;
        $continuation.L$0 = this;
        $continuation.L$1 = destId;
        $continuation.L$2 = req;
        $continuation.I$0 = isExpired;
        $continuation.label = 4;
        v15 = this.secretService.isSecretAvailable("gcp-token", (Continuation)$continuation);
        if (v15 == var16_7) {
            return var16_7;
        }
        ** GOTO lbl126
        {
            case 4: {
                isExpired = $continuation.I$0;
                tokenValue = null;
                req = (HttpRequest)$continuation.L$2;
                destId = (String)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v15 = $result;
lbl126:
                // 2 sources

                if (!(isTokenCached = ((Boolean)v15).booleanValue())) ** GOTO lbl166
                $continuation.L$0 = this;
                $continuation.L$1 = destId;
                $continuation.L$2 = req;
                $continuation.Z$0 = isTokenCached;
                $continuation.label = 5;
                v16 = this.secretService.getSecretValue("gcp-token", "gcp-token-exp-time", (Continuation)$continuation);
                if (v16 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl144
            }
            case 5: {
                isTokenCached = $continuation.Z$0;
                req = (HttpRequest)$continuation.L$2;
                destId = (String)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v16 = $result;
lbl144:
                // 2 sources

                expTimestamp = Long.parseLong((String)v16);
                tokenExpTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(expTimestamp), ZoneId.systemDefault());
                isExpired = (int)tokenExpTime.isBefore(LocalDateTime.now());
                $continuation.L$0 = this;
                $continuation.L$1 = destId;
                $continuation.L$2 = req;
                $continuation.Z$0 = isExpired;
                $continuation.Z$1 = isTokenCached;
                $continuation.label = 6;
                v17 = this.secretService.getSecretValue("gcp-token", "gcp-token-value", (Continuation)$continuation);
                if (v17 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl165
            }
            case 6: {
                isTokenCached = $continuation.Z$1;
                isExpired = (int)$continuation.Z$0;
                req = (HttpRequest)$continuation.L$2;
                destId = (String)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v17 = $result;
lbl165:
                // 2 sources

                tokenValue = (String)v17;
lbl166:
                // 2 sources

                if (isTokenCached && isExpired == 0) ** GOTO lbl217
                $continuation.L$0 = this;
                $continuation.L$1 = destId;
                $continuation.L$2 = req;
                $continuation.label = 7;
                v18 = this.secretService.getSecretValue(destId, "service-user-account", (Continuation)$continuation);
                if (v18 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl181
            }
            case 7: {
                req = (HttpRequest)$continuation.L$2;
                destId = (String)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v18 = $result;
lbl181:
                // 2 sources

                serviceUserAccount = (String)v18;
                $continuation.L$0 = this;
                $continuation.L$1 = req;
                $continuation.L$2 = serviceUserAccount;
                $continuation.label = 8;
                v19 = this.secretService.getSecretValue(destId, "private-key", (Continuation)$continuation);
                if (v19 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl196
            }
            case 8: {
                serviceUserAccount = (String)$continuation.L$2;
                req = (HttpRequest)$continuation.L$1;
                this = (CustomHttpSingleDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v19 = $result;
lbl196:
                // 2 sources

                privateKey = (String)v19;
                privateKeyUnescaped = StringsKt.replace$default((String)privateKey, (String)"\\n", (String)"\n", (boolean)false, (int)4, null);
                v20 = ServiceAccountCredentials.fromPkcs8(null, (String)serviceUserAccount, (String)privateKeyUnescaped, null, (Collection)CustomHttpSingleDestPublisher.GOOGLE_BIGQUERY_SCOPE);
                Intrinsics.checkNotNullExpressionValue((Object)v20, (String)"fromPkcs8(...)");
                credential = v20;
                token = credential.refreshAccessToken();
                var13_27 = new Pair[]{TuplesKt.to((Object)"gcp-token-value", (Object)token.getTokenValue()), TuplesKt.to((Object)"gcp-token-exp-time", (Object)String.valueOf(token.getExpirationTime().getTime()))};
                $continuation.L$0 = req;
                $continuation.L$1 = token;
                $continuation.L$2 = null;
                $continuation.label = 9;
                v21 = this.secretService.createOrReplaceSecret("gcp-token", MapsKt.mapOf((Pair[])var13_27), (Continuation)$continuation);
                if (v21 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl216
            }
            case 9: {
                token = (AccessToken)$continuation.L$1;
                req = (HttpRequest)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v21 = $result;
lbl216:
                // 2 sources

                tokenValue = token.getTokenValue();
lbl217:
                // 2 sources

                req.putHeader("Authorization", "Bearer " + tokenValue);
lbl219:
                // 6 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<JsonObject> prepareEvents(List<ProcessableEvent> events) {
        List list;
        if (Intrinsics.areEqual((Object)this.destConfig.getType(), (Object)"GOOGLE_BIGQUERY_API")) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = events;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                void event;
                JsonObject jsonObject;
                ProcessableEvent processableEvent = (ProcessableEvent)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                Pair[] pairArray = new Pair[1];
                Pair[] pairArray2 = new Pair[1];
                JsonObject jsonObject2 = jsonObject = JsonObject.mapFrom((Object)event.getServerSideEvent());
                String string = "data";
                int n = 0;
                Pair[] pairArray3 = pairArray2;
                String string2 = "json";
                int n2 = 0;
                Pair[] pairArray4 = pairArray;
                boolean bl2 = false;
                it.remove("eventTimeMillis");
                Unit unit = Unit.INSTANCE;
                String string3 = jsonObject.toString();
                String string4 = string;
                pairArray3[n] = new Pair((Object)string4, (Object)string3);
                JsonObject jsonObject3 = JsonKt.jsonObjectOf((Pair[])pairArray2);
                String string5 = string2;
                pairArray4[n2] = new Pair((Object)string5, (Object)jsonObject3);
                collection.add(JsonKt.jsonObjectOf((Pair[])pairArray));
            }
            list = (List)destination$iv$iv;
        } else {
            Iterable $this$map$iv = events;
            boolean $i$f$map = false;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                JsonObject jsonObject;
                ProcessableEvent event = (ProcessableEvent)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                JsonObject it = jsonObject = JsonObject.mapFrom((Object)event.getServerSideEvent());
                boolean bl3 = false;
                it.remove("eventTimeMillis");
                collection.add(jsonObject);
            }
            list = (List)destination$iv$iv;
        }
        return list;
    }

    private final String getRequestBodyParamName() {
        String string = this.destConfig.getType();
        if (Intrinsics.areEqual((Object)string, (Object)"GOOGLE_BIGQUERY_API")) {
            return "rows";
        }
        if (Intrinsics.areEqual((Object)string, (Object)"CUSTOM_HTTP_API")) {
            return "data";
        }
        return "data";
    }

    private final JsonObject createRequestBody(List<? extends JsonObject> events) {
        JsonObject jsonObject;
        boolean $i$f$json = false;
        Json $this$createRequestBody_u24lambda_u2411 = Json.INSTANCE;
        boolean bl = false;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)this.getRequestBodyParamName(), (Object)JsonKt.array((Json)$this$createRequestBody_u24lambda_u2411, (Iterable)events))};
        JsonObject it = jsonObject = JsonKt.obj((Json)$this$createRequestBody_u24lambda_u2411, (Pair[])pairArray);
        boolean bl2 = false;
        logger.debug((Function0)new Function0<Object>(this, it){
            final /* synthetic */ CustomHttpSingleDestPublisher this$0;
            final /* synthetic */ JsonObject $it;
            {
                this.this$0 = $receiver;
                this.$it = $it;
                super(0);
            }

            public final Object invoke() {
                return "Sending final Custom Http API post request for destination id " + CustomHttpSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + ": " + this.$it;
            }
        });
        return jsonObject;
    }

    /*
     * WARNING - void declaration
     */
    private final JsonObject createRequestBodyWithCustomSchema(String schema, String schemaEngine, List<ProcessableEvent> events) {
        void $this$mapTo$iv$iv;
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
            collection.add(it.getServerSideEvent());
        }
        List serverSideEvents = (List)destination$iv$iv;
        return this.schemaParser.traverseAndReplace(schema, schemaEngine, serverSideEvents);
    }

    private final boolean isValidConfig() {
        if (!this.destConfig.getEnabled()) {
            logger.info((Function0)new Function0<Object>(this){
                final /* synthetic */ CustomHttpSingleDestPublisher this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final Object invoke() {
                    return "Publishing disabled for " + CustomHttpSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + "; not sending event to Custom Http endpoint.";
                }
            });
            return false;
        }
        CustomHttpConfig customHttpConfig = this.httpConfig;
        CharSequence charSequence = customHttpConfig != null ? customHttpConfig.getEndpoint() : null;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            logger.info((Function0)new Function0<Object>(this){
                final /* synthetic */ CustomHttpSingleDestPublisher this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final Object invoke() {
                    return "Invalid Http Config:" + CustomHttpSingleDestPublisher.access$getHttpConfig$p(this.this$0) + " for: " + CustomHttpSingleDestPublisher.access$getDestConfig$p(this.this$0).getId() + "; not sending event to Custom Http API.";
                }
            });
            return false;
        }
        return true;
    }

    public void close() {
        EventsPublisher.DefaultImpls.close((EventsPublisher)this);
    }

    public static final /* synthetic */ DataDestinationConfig access$getDestConfig$p(CustomHttpSingleDestPublisher $this) {
        return $this.destConfig;
    }

    public static final /* synthetic */ Object access$addHeaders(CustomHttpSingleDestPublisher $this, CustomHttpConfig customHttpConfig, HttpRequest req, Continuation $completion) {
        return $this.addHeaders(customHttpConfig, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$addAuth(CustomHttpSingleDestPublisher $this, String destId, CustomHttpConfig customHttpConfig, HttpRequest req, Continuation $completion) {
        return $this.addAuth(destId, customHttpConfig, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ CustomHttpConfig access$getHttpConfig$p(CustomHttpSingleDestPublisher $this) {
        return $this.httpConfig;
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getRetryTracker$p(CustomHttpSingleDestPublisher $this) {
        return $this.retryTracker;
    }

    public static final /* synthetic */ long access$getTimeout$p(CustomHttpSingleDestPublisher $this) {
        return $this.timeout;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/CustomHttpSingleDestPublisher$Companion;", "", "()V", "CUSTOM_HTTP_DEST", "", "GOOGLE_BIGQUERY_SCOPE", "", "GOOGLE_CLOUD_SECRET_EXP_TIME_ID", "GOOGLE_CLOUD_SECRET_ID", "GOOGLE_CLOUD_SECRET_VALUE_ID", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.custom-http-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

