/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.capig.common.vertx.ExtractIpAddressKt
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dataplane.browsertags.BrowserTagsMiddlewareKt
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustCookieDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.RequestIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContext
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContextDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler
 *  com.fasterxml.jackson.core.json.JsonReadFeature
 *  com.fasterxml.jackson.databind.JavaType
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.micrometer.core.instrument.Counter
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.Cookie
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerRequest
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.jackson.DatabindCodec
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.capig.common.vertx.ExtractIpAddressKt;
import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.BrowserEventsHandler;
import com.facebook.business.cloudbridge.dataplane.EventHandlerUtils;
import com.facebook.business.cloudbridge.dataplane.browsertags.BrowserTagsMiddlewareKt;
import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustCookieDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.RequestIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContext;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContextDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.core.instrument.Counter;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.Cookie;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.jackson.DatabindCodec;
import io.vertx.ext.web.RoutingContext;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u0001:\u00011B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0094@\u00a2\u0006\u0002\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0017H\u0002J6\u0010 \u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170%H\u0002J \u0010&\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0017H\u0002J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J&\u0010+\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170%H\u0002J\u0018\u0010,\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0017H\u0002J\u0018\u0010-\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010.\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010/\u001a\u000200H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/BrowserEventsHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "dispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "configFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "(Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/pipeline/api/PipelineDispatcher;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;)V", "eventHandlerUtils", "Lcom/facebook/business/cloudbridge/dataplane/EventHandlerUtils;", "requestsCounter", "Lio/micrometer/core/instrument/Counter;", "checkCEETags", "", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "handleCoro", "", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseBodyToDataBag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "bodyString", "prepareEventDataBag", "bag", "tenantId", "requestId", "tags", "", "respondWithBadRequest", "throwable", "", "message", "respondWithNoContent", "setClickIdIfMissing", "tryParseBodyToJsonString", "updateAdvancedMatchingData", "updateWebsiteContextFromHeader", "request", "Lio/vertx/core/http/HttpServerRequest;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBrowserEventsHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowserEventsHandler.kt\ncom/facebook/business/cloudbridge/dataplane/BrowserEventsHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
public final class BrowserEventsHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PipelineDispatcher dispatcher;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AHPConfigFeatures configFeatures;
    @NotNull
    private final Counter requestsCounter;
    @NotNull
    private final EventHandlerUtils eventHandlerUtils;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String FB_CLICK_ID_BROWSER_TAG_KEY = "fbclid";
    @NotNull
    public static final String BROWSER_SOURCE = "browser_source";
    @NotNull
    private static final ObjectMapper objectMapper;
    @NotNull
    private static final JavaType dataBagType;

    @Inject
    public BrowserEventsHandler(@NotNull Meters meters, @NotNull PipelineDispatcher dispatcher, @NotNull CloudbridgeMetrics metrics, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull AHPConfigFeatures configFeatures, @NotNull UserDataFieldProcessor userDataFieldProcessor) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configFeatures, (String)"configFeatures");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        this.dispatcher = dispatcher;
        this.metrics = metrics;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.clusterMetadata = clusterMetadata;
        this.configFeatures = configFeatures;
        String[] stringArray = new String[]{"target", "events_endpoint"};
        this.requestsCounter = meters.counter("ingress_hit", stringArray);
        this.eventHandlerUtils = new EventHandlerUtils(userDataFieldProcessor, this.metrics, this.clusterMetadata);
    }

    private final void respondWithNoContent(RoutingContext ctx) {
        logger.debug((Function0)new Function0<Object>(ctx){
            final /* synthetic */ RoutingContext $ctx;
            {
                this.$ctx = $ctx;
                super(0);
            }

            public final Object invoke() {
                return "Received empty body with Method " + this.$ctx.request().method() + ". No further processing required.";
            }
        });
        ctx.response().setStatusCode(HttpResponseStatus.NO_CONTENT.code()).end();
    }

    private final void respondWithBadRequest(RoutingContext ctx, Throwable throwable, String message) {
        double logSamplingRate = 0.1;
        if (Random.Default.nextDouble() < logSamplingRate) {
            logger.error(throwable, (Function0)new Function0<Object>(message){
                final /* synthetic */ String $message;
                {
                    this.$message = $message;
                    super(0);
                }

                public final Object invoke() {
                    return "Bad request: " + this.$message;
                }
            });
        }
        ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end(message);
    }

    private final String tryParseBodyToJsonString(RoutingContext ctx, String requestId) {
        try {
            String string = ctx.body().asJsonObject().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            return string;
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(requestId){
                final /* synthetic */ String $requestId;
                {
                    this.$requestId = $requestId;
                    super(0);
                }

                public final Object invoke() {
                    return "ERROR - could not parse the event body to a json string for requestId: " + this.$requestId;
                }
            });
            throw e;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        block26: {
            if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
            var17_3 = $completion;
            if ((var17_3.label & -2147483648) != 0) {
                var17_3.label -= -2147483648;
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
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ BrowserEventsHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                    requestId = v0;
                    BrowserEventsHandler.logger.trace((Function0)new Function0<Object>(requestId, ctx){
                        final /* synthetic */ String $requestId;
                        final /* synthetic */ RoutingContext $ctx;
                        {
                            this.$requestId = $requestId;
                            this.$ctx = $ctx;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Received event with requestId: " + this.$requestId + ", headers: " + this.$ctx.request().headers().entries();
                        }
                    });
                    this.requestsCounter.increment();
                    try {
                        bodyString = ctx.body().asString();
                    }
                    catch (Exception e) {
                        BrowserEventsHandler.logger.trace((Throwable)e, (Function0)new Function0<Object>(requestId){
                            final /* synthetic */ String $requestId;
                            {
                                this.$requestId = $requestId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "WARNING - could not decode the request for requestId: " + this.$requestId;
                            }
                        });
                        bodyString = this.tryParseBodyToJsonString(ctx, requestId);
                    }
                    e = bodyString;
                    if (e == null || e.length() == 0) {
                        this.respondWithNoContent(ctx);
                        return Unit.INSTANCE;
                    }
                    v1 = this.parseBodyToDataBag(ctx, bodyString);
                    if (v1 == null) {
                        return Unit.INSTANCE;
                    }
                    bag = v1;
                    pixelId = (String)bag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
                    eventId = (String)bag.get((DataBagReader)EventIDDataBagItem.INSTANCE);
                    eventName = (String)bag.get((DataBagReader)EventNameDataBagItem.INSTANCE);
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = bag;
                    $continuation.L$4 = pixelId;
                    $continuation.L$5 = eventId;
                    $continuation.L$6 = eventName;
                    $continuation.label = 1;
                    v2 = this.configFeatures.isEventDebugLossEnabled(pixelId, (Continuation)$continuation);
                    if (v2 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl58
                }
                case 1: {
                    eventName = (String)$continuation.L$6;
                    eventId = (String)$continuation.L$5;
                    pixelId = (String)$continuation.L$4;
                    bag = (DataBag)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (BrowserEventsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl58:
                    // 2 sources

                    if (shouldEnableDebugLogs = ((Boolean)v2).booleanValue()) {
                        BrowserEventsHandler.logger.warn((Function0)new Function0<Object>(eventId, eventName, pixelId, requestId){
                            final /* synthetic */ String $eventId;
                            final /* synthetic */ String $eventName;
                            final /* synthetic */ String $pixelId;
                            final /* synthetic */ String $requestId;
                            {
                                this.$eventId = $eventId;
                                this.$eventName = $eventName;
                                this.$pixelId = $pixelId;
                                this.$requestId = $requestId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "PIXEL_DEBUG: Received event with eventId: [" + this.$eventId + "], eventName: [" + this.$eventName + "] for pixel id: [" + this.$pixelId + "], request id: [" + this.$requestId + "]";
                            }
                        });
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = bag;
                    $continuation.L$4 = pixelId;
                    $continuation.L$5 = eventId;
                    $continuation.L$6 = eventName;
                    $continuation.Z$0 = shouldEnableDebugLogs;
                    $continuation.label = 2;
                    v3 = this.dataSourceIdHelper.processWithContext(pixelId, ctx, this.clusterMetadata.getPixelAgnosticEnabled(), (Continuation)$continuation);
                    if (v3 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl84
                }
                case 2: {
                    shouldEnableDebugLogs = $continuation.Z$0;
                    eventName = (String)$continuation.L$6;
                    eventId = (String)$continuation.L$5;
                    pixelId = (String)$continuation.L$4;
                    bag = (DataBag)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (BrowserEventsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl84:
                    // 2 sources

                    if (!((Boolean)v3).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    if (this.clusterMetadata.getPixelAgnosticEnabled()) break;
                    v4 = pixelId;
                    Intrinsics.checkNotNull((Object)v4);
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = bag;
                    $continuation.L$4 = pixelId;
                    $continuation.L$5 = eventId;
                    $continuation.L$6 = eventName;
                    $continuation.Z$0 = shouldEnableDebugLogs;
                    $continuation.label = 3;
                    v5 = this.dataSourceIdHelper.getTenantId(v4, (Continuation)$continuation);
                    if (v5 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl113
                }
                case 3: {
                    shouldEnableDebugLogs = $continuation.Z$0;
                    eventName = (String)$continuation.L$6;
                    eventId = (String)$continuation.L$5;
                    pixelId = (String)$continuation.L$4;
                    bag = (DataBag)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (BrowserEventsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl113:
                    // 2 sources

                    Intrinsics.checkNotNull((Object)v5);
                    v6 = (String)v5;
                    break block26;
                }
            }
            v6 = "DefaultSystemTenant";
        }
        tenantId = v6;
        var12_15 = this;
        try {
            $this$handleCoro_u24lambda_u240 = var12_15;
            $i$a$-runCatching-BrowserEventsHandler$handleCoro$pipelineRequestVO$1 = false;
            tags = CollectionsKt.toMutableList((Collection)$this$handleCoro_u24lambda_u240.checkCEETags(ctx));
            super.prepareEventDataBag(ctx, bag, tenantId, requestId, tags);
            v7 = $this$handleCoro_u24lambda_u240.eventHandlerUtils;
            v8 = pixelId;
            Intrinsics.checkNotNull((Object)v8);
            $this$handleCoro_u24lambda_u240 = Result.constructor-impl((Object)v7.buildPipelineDataRequest(bag, requestId, v8, tenantId, tags, (Function1<? super EventExperimentDetail, EventExperimentDetail>)((Function1)new Function1<EventExperimentDetail, EventExperimentDetail>((List<String>)tags){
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
            })));
        }
        catch (Throwable $i$a$-runCatching-BrowserEventsHandler$handleCoro$pipelineRequestVO$1) {
            $this$handleCoro_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-BrowserEventsHandler$handleCoro$pipelineRequestVO$1));
        }
        var12_15 = $this$handleCoro_u24lambda_u240;
        v9 = Result.exceptionOrNull-impl((Object)var12_15);
        if (v9 != null) {
            it = v9;
            $i$a$-getOrElse-BrowserEventsHandler$handleCoro$pipelineRequestVO$2 = false;
            this.respondWithBadRequest(ctx, it, "Malformed Payload");
            return Unit.INSTANCE;
        }
        pipelineRequestVO = (PipelineDataRequestVO)var12_15;
        PipelineSourceMetricsHandler.Companion.setEventsEmitted(ctx, 1);
        ctx.response().setStatusCode(HttpResponseStatus.OK.code()).end();
        $continuation.L$0 = requestId;
        $continuation.L$1 = pixelId;
        $continuation.L$2 = eventId;
        $continuation.L$3 = eventName;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.Z$0 = shouldEnableDebugLogs;
        $continuation.label = 4;
        v10 = this.dispatcher.dispatch(pipelineRequestVO, (Continuation)$continuation);
        ** if (v10 != var18_5) goto lbl161
lbl160:
        // 1 sources

        return var18_5;
lbl161:
        // 1 sources

        ** GOTO lbl172
        {
            case 4: {
                shouldEnableDebugLogs = $continuation.Z$0;
                eventName = (String)$continuation.L$3;
                eventId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                requestId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
lbl172:
                    // 2 sources

                    if (shouldEnableDebugLogs) {
                        BrowserEventsHandler.logger.warn((Function0)new Function0<Object>(eventId, eventName, pixelId, requestId){
                            final /* synthetic */ String $eventId;
                            final /* synthetic */ String $eventName;
                            final /* synthetic */ String $pixelId;
                            final /* synthetic */ String $requestId;
                            {
                                this.$eventId = $eventId;
                                this.$eventName = $eventName;
                                this.$pixelId = $pixelId;
                                this.$requestId = $requestId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "PIXEL_DEBUG: Dispatched event with eventId: [" + this.$eventId + "], eventName: [" + this.$eventName + "] for pixel id: [" + this.$pixelId + "], request id: [" + this.$requestId + "]";
                            }
                        });
                    }
                    BrowserEventsHandler.logger.trace((Function0)new Function0<Object>(requestId){
                        final /* synthetic */ String $requestId;
                        {
                            this.$requestId = $requestId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Successfully dispatched event (requestId: " + this.$requestId + ")";
                        }
                    });
                }
                catch (IllegalArgumentException e) {
                    BrowserEventsHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(requestId){
                        final /* synthetic */ String $requestId;
                        {
                            this.$requestId = $requestId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Event dispatch failure for requestId: " + this.$requestId;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<String> checkCEETags(RoutingContext ctx) {
        Boolean bl = (Boolean)ctx.get("CEE_STRONG_PII");
        boolean hasStrongPii = bl == null ? false : bl;
        List tags = hasStrongPii ? CollectionsKt.listOf((Object)"CEE_STRONG_PII") : CollectionsKt.emptyList();
        return tags;
    }

    private final DataBag parseBodyToDataBag(RoutingContext ctx, String bodyString) {
        BrowserEventsHandler browserEventsHandler;
        Object $this$parseBodyToDataBag_u24lambda_u242;
        BrowserEventsHandler browserEventsHandler2 = this;
        try {
            $this$parseBodyToDataBag_u24lambda_u242 = browserEventsHandler2;
            boolean bl = false;
            $this$parseBodyToDataBag_u24lambda_u242 = Result.constructor-impl((Object)((DataBag)objectMapper.readValue(bodyString, dataBagType)));
        }
        catch (Throwable bl) {
            $this$parseBodyToDataBag_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        browserEventsHandler2 = $this$parseBodyToDataBag_u24lambda_u242;
        Throwable throwable = Result.exceptionOrNull-impl((Object)((Object)browserEventsHandler2));
        if (throwable == null) {
            browserEventsHandler = browserEventsHandler2;
        } else {
            Throwable exception = throwable;
            boolean bl = false;
            this.respondWithBadRequest(ctx, exception, "Malformed Payload");
            browserEventsHandler = null;
        }
        return (DataBag)browserEventsHandler;
    }

    private final void prepareEventDataBag(RoutingContext ctx, DataBag bag, String tenantId, String requestId, List<String> tags) {
        HttpServerRequest request = ctx.request();
        DataBagWriter dataBagWriter = (DataBagWriter)EventProcessingTimeInfoDataBagItem.INSTANCE;
        CloudbridgeMetricsTime cloudbridgeMetricsTime = (CloudbridgeMetricsTime)ctx.get("eventProcessingStartTime");
        if (cloudbridgeMetricsTime == null) {
            cloudbridgeMetricsTime = this.metrics.start();
        }
        bag.set(dataBagWriter, (Object)new EventProcessingTimeInfoData(cloudbridgeMetricsTime, BROWSER_SOURCE));
        bag.set((DataBagWriter)TenantIDDataBagItem.INSTANCE, (Object)tenantId);
        bag.set((DataBagWriter)RequestIDDataBagItem.INSTANCE, (Object)requestId);
        Cookie cookie = request.getCookie("OptanonConsent");
        bag.set((DataBagWriter)OneTrustCookieDataBagItem.INSTANCE, (Object)(cookie != null ? cookie.getValue() : null));
        bag.set((DataBagWriter)InstanceIDDataBagItem.INSTANCE, (Object)this.clusterMetadata.getInstanceId());
        DataBagWriter dataBagWriter2 = (DataBagWriter)HttpRequestInfoDataBagItem.INSTANCE;
        Object object = (DataBagHttpRequestInfo)bag.get((DataBagReader)HttpRequestInfoDataBagItem.INSTANCE);
        if (object == null || (object = object.getIpAddress()) == null) {
            Intrinsics.checkNotNull((Object)request);
            object = ExtractIpAddressKt.extractIpAddress((HttpServerRequest)request);
        }
        bag.set(dataBagWriter2, (Object)new DataBagHttpRequestInfo((String)object, request.getHeader("User-Agent")));
        this.updateAdvancedMatchingData(bag, ctx);
        Intrinsics.checkNotNull((Object)request);
        this.updateWebsiteContextFromHeader(bag, request);
        this.setClickIdIfMissing(ctx, bag, tags);
        bag.setIfAbsent((DataBagWriter)ActionSourceDataBagItem.INSTANCE, (Object)ActionSource.WEBSITE);
    }

    private final void updateAdvancedMatchingData(DataBag bag, RoutingContext ctx) {
        block2: {
            JsonObject eventEnrichmentJson;
            JsonObject jsonObject = eventEnrichmentJson = (JsonObject)ctx.get("EVENT_ENRICHMENT");
            if (jsonObject == null) break block2;
            JsonObject it = jsonObject;
            boolean bl = false;
            try {
                bag.set((DataBagWriter)AdvancedMatchingDataBagItem.INSTANCE, (Object)AdvancedMatchingData.Companion.mergeAdvancedMatchingData((AdvancedMatchingData)bag.get((DataBagReader)AdvancedMatchingDataBagItem.INSTANCE), it));
            }
            catch (Exception e) {
                logger.debug((Throwable)e, (Function0)updateAdvancedMatchingData.1.1.INSTANCE);
            }
        }
    }

    private final void updateWebsiteContextFromHeader(DataBag bag, HttpServerRequest request) {
        String string;
        String string2;
        WebsiteContext websiteContext;
        WebsiteContext websiteContext2 = websiteContext = (WebsiteContext)bag.get((DataBagReader)WebsiteContextDataBagItem.INSTANCE);
        String it = string2 = websiteContext2 != null ? websiteContext2.getLocation() : null;
        boolean bl = false;
        CharSequence charSequence = it;
        String string3 = !(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) ? string2 : null;
        if (string3 == null) {
            string3 = request.getHeader(HttpHeaders.ORIGIN);
        }
        String location = string3;
        WebsiteContext websiteContext3 = websiteContext;
        String it2 = string = websiteContext3 != null ? websiteContext3.getReferrer() : null;
        boolean bl2 = false;
        CharSequence charSequence2 = it2;
        String string4 = !(charSequence2 == null || StringsKt.isBlank((CharSequence)charSequence2)) ? string : null;
        if (string4 == null) {
            string4 = request.getHeader(HttpHeaders.REFERER);
        }
        String referrer = string4;
        bag.set((DataBagWriter)WebsiteContextDataBagItem.INSTANCE, (Object)new WebsiteContext(location, referrer));
    }

    private final void setClickIdIfMissing(RoutingContext ctx, DataBag bag, List<String> tags) {
        block1: {
            String storedClickID;
            String clickID = (String)bag.get((DataBagReader)ClickIDDataBagItem.INSTANCE);
            if (clickID != null) break block1;
            String string = storedClickID = (String)BrowserTagsMiddlewareKt.getBrowserTag((RoutingContext)ctx, (String)FB_CLICK_ID_BROWSER_TAG_KEY);
            if (string != null) {
                String it = string;
                boolean bl = false;
                bag.set((DataBagWriter)ClickIDDataBagItem.INSTANCE, (Object)it);
                tags.add(FB_CLICK_ID_BROWSER_TAG_KEY);
            }
        }
    }

    static {
        ObjectMapper objectMapper = DatabindCodec.mapper().configure(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS.mappedFeature(), true);
        Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"configure(...)");
        BrowserEventsHandler.objectMapper = objectMapper;
        JavaType javaType = BrowserEventsHandler.objectMapper.getTypeFactory().constructType((Type)((Object)DataBag.class));
        Intrinsics.checkNotNullExpressionValue((Object)javaType, (String)"constructType(...)");
        dataBagType = javaType;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/BrowserEventsHandler$Companion;", "", "()V", "BROWSER_SOURCE", "", "FB_CLICK_ID_BROWSER_TAG_KEY", "dataBagType", "Lcom/fasterxml/jackson/databind/JavaType;", "logger", "Lmu/KLogger;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

