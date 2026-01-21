/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.capig.common.vertx.ExtractIpAddressKt
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKUtils
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler
 *  com.fasterxml.jackson.core.json.JsonReadFeature
 *  com.fasterxml.jackson.databind.DeserializationFeature
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.micrometer.core.instrument.Counter
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpServerRequest
 *  io.vertx.core.json.jackson.DatabindCodec
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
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
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.CapiEventsRequestBodyHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKUtils;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.core.instrument.Counter;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.json.jackson.DatabindCodec;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0001?BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014JD\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0082@\u00a2\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001dH\u0094@\u00a2\u0006\u0002\u0010*J\u0018\u0010+\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\"H\u0002J\u0016\u0010,\u001a\u00020&2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020\"H\u0002J\u0012\u0010-\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010\"H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002J(\u00102\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u000100032\u0006\u00105\u001a\u0002042\b\u00101\u001a\u0004\u0018\u000100H\u0002J\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010*J$\u00107\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001d2\n\u00108\u001a\u000609j\u0002`:2\u0006\u0010$\u001a\u00020\"H\u0002J\u0018\u0010;\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\"H\u0002J*\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020 2\b\u0010>\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006@"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CapiEventsRequestBodyHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "dispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "versioningHelper", "Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;", "textHasher", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "(Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/pipeline/api/PipelineDispatcher;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;)V", "appSdkRequestTracker", "Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker;", "batchUploadCounter", "Lio/micrometer/core/instrument/Counter;", "requestsCounter", "buildPipelineDataRequest", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "ctx", "Lio/vertx/ext/web/RoutingContext;", "events", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "dataSourceId", "", "requestId", "userAgent", "isAppSdkRequest", "", "(Lio/vertx/ext/web/RoutingContext;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCoro", "", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleInvalidEvent", "hasInvalidEvent", "isRequestFromSameInstance", "instanceId", "normalizeAndValidateAppData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "appData", "normalizeAndValidatingData", "Lkotlin/Pair;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "userData", "parseEventsFromRequest", "respondWithError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "respondWithSuccess", "updateEvents", "event", "clientIpAddress", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapiEventsRequestBodyHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapiEventsRequestBodyHandler.kt\ncom/facebook/business/cloudbridge/dataplane/CapiEventsRequestBodyHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ContextualCloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker\n+ 4 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 5 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1755#2,3:260\n1557#2:275\n1628#2,3:276\n1611#2,9:280\n1863#2:289\n1864#2:291\n1620#2:292\n42#3:263\n59#4,2:264\n61#4:269\n62#4,2:271\n66#4:274\n55#5,3:266\n59#5:273\n1#6:270\n1#6:279\n1#6:290\n*S KotlinDebug\n*F\n+ 1 CapiEventsRequestBodyHandler.kt\ncom/facebook/business/cloudbridge/dataplane/CapiEventsRequestBodyHandler\n*L\n76#1:260,3\n194#1:275\n194#1:276,3\n248#1:280,9\n248#1:289\n248#1:291\n248#1:292\n114#1:263\n114#1:264,2\n114#1:269\n114#1:271,2\n114#1:274\n114#1:266,3\n114#1:273\n114#1:270\n248#1:290\n*E\n"})
public final class CapiEventsRequestBodyHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final PipelineDispatcher dispatcher;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AhSdkApiVersioningHelper versioningHelper;
    @NotNull
    private final TextHasher textHasher;
    @NotNull
    private final UserDataFieldProcessor userDataFieldProcessor;
    @NotNull
    private final Counter requestsCounter;
    @NotNull
    private final Counter batchUploadCounter;
    @NotNull
    private final ContextualCloudbridgeMetricsTracker appSdkRequestTracker;
    @NotNull
    private static final KLogger logger;
    private static final ObjectMapper objectMapper;
    @NotNull
    public static final String META_IOS_USER_AGENT = "MetaiOSSDK";
    @NotNull
    public static final String FB_IOS_USER_AGENT = "FBiOSSDK";
    @NotNull
    public static final String AHSDK_USER_AGENT = "AHiOSSDK";
    @NotNull
    public static final String CAPI_SOURCE = "capi_source";

    @Inject
    public CapiEventsRequestBodyHandler(@NotNull Meters meters, @NotNull PipelineDispatcher dispatcher, @NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeMetrics metrics, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull AhSdkApiVersioningHelper versioningHelper, @NotNull TextHasher textHasher, @NotNull UserDataFieldProcessor userDataFieldProcessor) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)versioningHelper, (String)"versioningHelper");
        Intrinsics.checkNotNullParameter((Object)textHasher, (String)"textHasher");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        this.dispatcher = dispatcher;
        this.scopes = scopes;
        this.metrics = metrics;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.clusterMetadata = clusterMetadata;
        this.versioningHelper = versioningHelper;
        this.textHasher = textHasher;
        this.userDataFieldProcessor = userDataFieldProcessor;
        String[] stringArray = new String[]{"target", "capi_endpoint"};
        this.requestsCounter = meters.counter("ingress_hit", stringArray);
        stringArray = new String[]{"target", "capi_endpoint_batch_upload"};
        this.batchUploadCounter = meters.counter("ingress_hit", stringArray);
        this.appSdkRequestTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"app_sdk_request", (CloudbridgeMetricDimension)CloudbridgeMetricDimension.DATASET, (boolean)false, (int)4, null);
    }

    private final void handleInvalidEvent(RoutingContext ctx, String userAgent) {
        String message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
        ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end(message);
    }

    private final boolean hasInvalidEvent(List<ServerSideEvent> events) {
        boolean bl;
        block3: {
            Iterable $this$any$iv = events;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    ServerSideEvent it = (ServerSideEvent)element$iv;
                    boolean bl2 = false;
                    CharSequence charSequence = it.getEventName();
                    boolean bl3 = charSequence == null || charSequence.length() == 0;
                    if (!bl3) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    private final void respondWithSuccess(RoutingContext ctx, String userAgent) {
        String message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, true);
        ctx.response().setStatusCode(HttpResponseStatus.ACCEPTED.code()).end(message);
    }

    private final void respondWithError(RoutingContext ctx, Exception e, String userAgent) {
        logger.error((Throwable)e, (Function0)respondWithError.1.INSTANCE);
        String message = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
        ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(message);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var25_3 = $completion;
        if ((var25_3.label & -2147483648) != 0) {
            var25_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapiEventsRequestBodyHandler this$0;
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
        var26_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                instanceId = ctx.request().getHeader("instance");
                if (this.isRequestFromSameInstance(instanceId)) {
                    ctx.fail(HttpResponseStatus.FORBIDDEN.code(), (Throwable)new Exception("Request coming from same instance!"));
                    return Unit.INSTANCE;
                }
                v0 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                requestId = v0;
                CapiEventsRequestBodyHandler.logger.trace((Function0)new Function0<Object>(requestId){
                    final /* synthetic */ String $requestId;
                    {
                        this.$requestId = $requestId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Received event (requestId: " + this.$requestId + ")";
                    }
                });
                userAgent = ctx.request().getHeader("User-Agent");
                Intrinsics.checkNotNull((Object)userAgent);
                isAppSdkRequest = this.isAppSdkRequest(userAgent);
                this.requestsCounter.increment();
                if (Intrinsics.areEqual((Object)ctx.request().getParam("dataType"), (Object)"UI_UPLOAD")) {
                    this.batchUploadCounter.increment();
                }
                dataSourceId = (String)ctx.get("cb-data-source-id");
                if (isAppSdkRequest) {
                    var8_11 = this.appSdkRequestTracker;
                    Intrinsics.checkNotNull((Object)dataSourceId);
                    context$iv = dataSourceId;
                    $i$f$track = false;
                    this_$iv$iv = new CloudbridgeMetricsTracker(this_$iv.getContextualMeters().forContext(context$iv), this_$iv.isEnabled());
                    $i$f$track = false;
                    if (((Boolean)this_$iv$iv.isEnabled().invoke()).booleanValue()) {
                        this_$iv$iv$iv = this_$iv$iv.getMeters().timer();
                        $i$f$record = false;
                        sample$iv$iv$iv = this_$iv$iv$iv.start();
                        try {
                            $i$a$-record-CloudbridgeMetricsTracker$track$1$iv$iv = false;
                            var17_21 /* !! */  = this_$iv$iv;
                            try {
                                $this$track_u24lambda_u242_u24lambda_u240$iv$iv = var17_21 /* !! */ ;
                                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv$iv = false;
                                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv$iv);
                                $i$a$-track-CapiEventsRequestBodyHandler$handleCoro$3 = false;
                                var18_22 = Result.constructor-impl((Object)Unit.INSTANCE);
                            }
                            catch (Throwable var19_24) {
                                var18_22 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var19_24));
                            }
                            var17_21 /* !! */  = var18_22;
                            if (Result.exceptionOrNull-impl((Object)var17_21 /* !! */ ) != null) {
                                $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv$iv = false;
                                this_$iv$iv.getMeters().errorCounter().increment();
                            }
                            ResultKt.throwOnFailure((Object)var17_21 /* !! */ );
                            var20_27 /* !! */  = var17_21 /* !! */ ;
                        }
                        finally {
                            this_$iv$iv$iv.stop(sample$iv$iv$iv);
                        }
                    }
                    CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
                    $i$a$-track-CapiEventsRequestBodyHandler$handleCoro$3 = false;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = requestId;
                $continuation.L$3 = userAgent;
                $continuation.L$4 = dataSourceId;
                $continuation.Z$0 = isAppSdkRequest;
                $continuation.label = 1;
                v1 = this.dataSourceIdHelper.processWithContext(dataSourceId, ctx, this.clusterMetadata.getPixelAgnosticEnabled(), (Continuation)$continuation);
                if (v1 == var26_5) {
                    return var26_5;
                }
                ** GOTO lbl93
            }
            case 1: {
                isAppSdkRequest = $continuation.Z$0;
                dataSourceId = (String)$continuation.L$4;
                userAgent = (String)$continuation.L$3;
                requestId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (CapiEventsRequestBodyHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl93:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    return Unit.INSTANCE;
                }
                CapiEventsRequestBodyHandler.logger.debug((Function0)new Function0<Object>(ctx){
                    final /* synthetic */ RoutingContext $ctx;
                    {
                        this.$ctx = $ctx;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Received event with headers: " + this.$ctx.request().headers().entries();
                    }
                });
                CapiEventsRequestBodyHandler.logger.debug((Function0)new Function0<Object>(dataSourceId, ctx){
                    final /* synthetic */ String $dataSourceId;
                    final /* synthetic */ RoutingContext $ctx;
                    {
                        this.$dataSourceId = $dataSourceId;
                        this.$ctx = $ctx;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Received incoming events body for dataSourceId: " + this.$dataSourceId + ": " + this.$ctx.body().asString();
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = requestId;
                $continuation.L$3 = userAgent;
                $continuation.L$4 = dataSourceId;
                $continuation.Z$0 = isAppSdkRequest;
                $continuation.label = 2;
                v2 = this.parseEventsFromRequest(ctx, (Continuation<? super List<ServerSideEvent>>)$continuation);
                if (v2 == var26_5) {
                    return var26_5;
                }
                ** GOTO lbl117
            }
            case 2: {
                isAppSdkRequest = $continuation.Z$0;
                dataSourceId = (String)$continuation.L$4;
                userAgent = (String)$continuation.L$3;
                requestId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (CapiEventsRequestBodyHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl117:
                // 2 sources

                v3 = (List)v2;
                if (v3 == null) {
                    Intrinsics.checkNotNull((Object)userAgent);
                    this.handleInvalidEvent(ctx, userAgent);
                    return Unit.INSTANCE;
                }
                events = v3;
                if (this.hasInvalidEvent(events)) {
                    Intrinsics.checkNotNull((Object)userAgent);
                    this.handleInvalidEvent(ctx, userAgent);
                    return Unit.INSTANCE;
                }
                CapiEventsRequestBodyHandler.logger.trace((Function0)new Function0<Object>(requestId){
                    final /* synthetic */ String $requestId;
                    {
                        this.$requestId = $requestId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Sending event to new pipeline (requestId: " + this.$requestId + ")";
                    }
                });
                Intrinsics.checkNotNull((Object)dataSourceId);
                Intrinsics.checkNotNull((Object)userAgent);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = events;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v4 = this.buildPipelineDataRequest(ctx, events, dataSourceId, requestId, userAgent, isAppSdkRequest != false, (Continuation<? super PipelineDataRequestVO>)$continuation);
                if (v4 == var26_5) {
                    return var26_5;
                }
                ** GOTO lbl147
            }
            case 3: {
                events = (List)$continuation.L$3;
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (CapiEventsRequestBodyHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl147:
                // 2 sources

                pipelineRequestVO = (PipelineDataRequestVO)v4;
                PipelineSourceMetricsHandler.Companion.setEventsEmitted(ctx, events.size());
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v5 = this.dispatcher.dispatch(pipelineRequestVO, (Continuation)$continuation);
                ** if (v5 != var26_5) goto lbl159
lbl158:
                // 1 sources

                return var26_5;
lbl159:
                // 1 sources

                ** GOTO lbl168
            }
            case 4: {
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (CapiEventsRequestBodyHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl168:
                    // 2 sources

                    Intrinsics.checkNotNull((Object)userAgent);
                    this.respondWithSuccess(ctx, userAgent);
                }
                catch (Exception e) {
                    Intrinsics.checkNotNull((Object)userAgent);
                    this.respondWithError(ctx, e, userAgent);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean isRequestFromSameInstance(String instanceId) {
        return Intrinsics.areEqual((Object)instanceId, (Object)this.clusterMetadata.getInstanceId());
    }

    private final boolean isAppSdkRequest(String userAgent) {
        return StringsKt.contains$default((CharSequence)userAgent, (CharSequence)META_IOS_USER_AGENT, (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)userAgent, (CharSequence)FB_IOS_USER_AGENT, (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)userAgent, (CharSequence)AHSDK_USER_AGENT, (boolean)false, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object parseEventsFromRequest(RoutingContext var1_1, Continuation<? super List<ServerSideEvent>> $completion) {
        if (!($completion instanceof parseEventsFromRequest.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CapiEventsRequestBodyHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapiEventsRequestBodyHandler.access$parseEventsFromRequest(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<ServerSideEvent[]>((RoutingContext)ctx){
                    final /* synthetic */ RoutingContext $ctx;
                    {
                        this.$ctx = $ctx;
                        super(0);
                    }

                    public final ServerSideEvent[] invoke() {
                        return (ServerSideEvent[])CapiEventsRequestBodyHandler.access$getObjectMapper$cp().readValue(this.$ctx.body().asJsonObject().getJsonArray("data").encode(), ServerSideEvent[].class);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl18
lbl17:
                // 1 sources

                return var7_5;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                    var3_6 = ArraysKt.toList((Object[])((Object[])v0));
                }
                catch (Exception e) {
                    CapiEventsRequestBodyHandler.logger.error((Throwable)e, (Function0)parseEventsFromRequest.3.INSTANCE);
                    var3_6 = null;
                }
                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object buildPipelineDataRequest(RoutingContext var1_1, List<ServerSideEvent> var2_2, String var3_3, String var4_4, String var5_5, boolean var6_6, Continuation<? super PipelineDataRequestVO> $completion) {
        block8: {
            if (!($completion instanceof buildPipelineDataRequest.1)) ** GOTO lbl-1000
            var22_8 = $completion;
            if ((var22_8.label & -2147483648) != 0) {
                var22_8.label -= -2147483648;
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
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ CapiEventsRequestBodyHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return CapiEventsRequestBodyHandler.access$buildPipelineDataRequest(this.this$0, null, null, null, null, null, false, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var23_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (this.clusterMetadata.getPixelAgnosticEnabled()) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = events;
                    $continuation.L$3 = dataSourceId;
                    $continuation.L$4 = requestId;
                    $continuation.L$5 = userAgent;
                    $continuation.Z$0 = isAppSdkRequest;
                    $continuation.label = 1;
                    v0 = this.dataSourceIdHelper.getTenantId(dataSourceId, (Continuation)$continuation);
                    if (v0 == var23_10) {
                        return var23_10;
                    }
                    ** GOTO lbl35
                }
                case 1: {
                    isAppSdkRequest = $continuation.Z$0;
                    userAgent = (String)$continuation.L$5;
                    requestId = (String)$continuation.L$4;
                    dataSourceId = (String)$continuation.L$3;
                    events = (List)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (CapiEventsRequestBodyHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl35:
                    // 2 sources

                    v1 = (String)v0;
                    break block8;
                }
            }
            v1 = "DefaultSystemTenant";
        }
        tenantId = v1;
        v2 = ctx.request();
        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"request(...)");
        clientIpAddress = ExtractIpAddressKt.extractIpAddress((HttpServerRequest)v2);
        $this$map$iv = events;
        $i$f$map = false;
        var13_16 = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            var18_23 = (ServerSideEvent)item$iv$iv;
            var20_25 = destination$iv$iv;
            $i$a$-map-CapiEventsRequestBodyHandler$buildPipelineDataRequest$processedEvents$1 = false;
            var20_25.add(this.updateEvents((ServerSideEvent)it, clientIpAddress, userAgent, isAppSdkRequest != false));
        }
        processedEvents = (List)destination$iv$iv;
        v3 = ctx.request();
        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"request(...)");
        var11_13 = ExtractIpAddressKt.extractIpAddress((HttpServerRequest)v3);
        v4 = tenantId;
        Intrinsics.checkNotNull((Object)v4);
        var12_15 = v4;
        var13_17 = this.metrics.start().getValue();
        var15_20 = this.clusterMetadata.getInstanceId();
        var16_21 = ctx.body().asJsonObject().getString("test_event_code");
        return new PipelineDataRequestVO(requestId, dataSourceId, var12_15, var11_13, userAgent, processedEvents, "capi_source", var13_17, var15_20, null, var16_21, null, 2560, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final ServerSideEvent updateEvents(ServerSideEvent event, String clientIpAddress, String userAgent, boolean isAppSdkRequest) {
        ServerSideEvent.UserData userData = event.getUserData();
        if (userData == null) {
            userData = new ServerSideEvent.UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null);
        }
        ServerSideEvent.UserData userData2 = userData;
        Pair<ServerSideEvent.UserData, ServerSideEvent.AppData> pair = this.normalizeAndValidatingData(userData2, event.getAppData());
        ServerSideEvent.UserData hashedUserData = (ServerSideEvent.UserData)pair.component1();
        ServerSideEvent.AppData hashedAppData = (ServerSideEvent.AppData)pair.component2();
        ServerSideEvent.UserData $this$updateEvents_u24lambda_u243 = hashedUserData;
        boolean bl = false;
        ServerSideEvent.UserData updatedUserData = isAppSdkRequest ? ServerSideEvent.UserData.copy$default((ServerSideEvent.UserData)$this$updateEvents_u24lambda_u243, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (String)clientIpAddress, (String)userAgent, null, null, null, null, null, null, null, null, (int)0xFF3FFFF, null) : $this$updateEvents_u24lambda_u243;
        return ServerSideEvent.copy$default((ServerSideEvent)event, null, (ServerSideEvent.UserData)updatedUserData, null, null, null, null, null, null, null, null, null, (ServerSideEvent.AppData)hashedAppData, null, null, null, null, (String)this.clusterMetadata.getInstanceId(), null, null, null, null, null, (boolean)false, null, (int)16709629, null);
    }

    private final Pair<ServerSideEvent.UserData, ServerSideEvent.AppData> normalizeAndValidatingData(ServerSideEvent.UserData userData, ServerSideEvent.AppData appData) {
        ServerSideEvent.AppData appData2;
        ServerSideEvent.UserData processedUserData = this.userDataFieldProcessor.normalizeAndValidation(userData);
        ServerSideEvent.AppData appData3 = appData;
        if (appData3 != null) {
            ServerSideEvent.AppData it = appData3;
            boolean bl = false;
            appData2 = this.normalizeAndValidateAppData(appData);
        } else {
            appData2 = null;
        }
        ServerSideEvent.AppData processedAppData = appData2;
        return TuplesKt.to((Object)processedUserData, (Object)processedAppData);
    }

    /*
     * WARNING - void declaration
     */
    private final ServerSideEvent.AppData normalizeAndValidateAppData(ServerSideEvent.AppData appData) {
        void $this$mapNotNullTo$iv$iv;
        void $this$mapNotNull$iv;
        Set allowedAamKeys = AHSDKUtils.INSTANCE.getAAM_CONFIGS().keySet();
        Map map = appData.getAamKeys();
        if (map == null) {
            return appData;
        }
        Map aamKeyValues = map;
        Iterable iterable = allowedAamKeys;
        boolean $i$f$mapNotNull = false;
        void var7_6 = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            Pair pair;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            String allowedKey = (String)element$iv$iv;
            boolean bl2 = false;
            if ((String)aamKeyValues.get(allowedKey) != null) {
                String it;
                boolean bl3 = false;
                String hashedValue = this.textHasher.isHashedValue(it) ? it : TextEscaper.INSTANCE.unescapeField(it);
                pair = TuplesKt.to((Object)allowedKey, (Object)hashedValue);
            } else {
                pair = null;
            }
            if (pair == null) continue;
            Pair it$iv$iv = pair;
            boolean bl4 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        Map hashedAamKeyValues = MapsKt.toMap((Iterable)((List)destination$iv$iv));
        return ServerSideEvent.AppData.copy$default((ServerSideEvent.AppData)appData, null, null, null, null, null, null, null, null, null, null, null, (Map)hashedAamKeyValues, null, null, (int)14335, null);
    }

    public static final /* synthetic */ Object access$parseEventsFromRequest(CapiEventsRequestBodyHandler $this, RoutingContext ctx, Continuation $completion) {
        return $this.parseEventsFromRequest(ctx, (Continuation<? super List<ServerSideEvent>>)$completion);
    }

    public static final /* synthetic */ ObjectMapper access$getObjectMapper$cp() {
        return objectMapper;
    }

    public static final /* synthetic */ Object access$buildPipelineDataRequest(CapiEventsRequestBodyHandler $this, RoutingContext ctx, List events, String dataSourceId, String requestId, String userAgent, boolean isAppSdkRequest, Continuation $completion) {
        return $this.buildPipelineDataRequest(ctx, events, dataSourceId, requestId, userAgent, isAppSdkRequest, (Continuation<? super PipelineDataRequestVO>)$completion);
    }

    static {
        ObjectMapper objectMapper;
        Companion = new Companion(null);
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
        ObjectMapper $this$objectMapper_u24lambda_u247 = objectMapper = DatabindCodec.mapper();
        boolean bl = false;
        $this$objectMapper_u24lambda_u247.configure(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS.mappedFeature(), true);
        $this$objectMapper_u24lambda_u247.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
        CapiEventsRequestBodyHandler.objectMapper = objectMapper;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CapiEventsRequestBodyHandler$Companion;", "", "()V", "AHSDK_USER_AGENT", "", "CAPI_SOURCE", "FB_IOS_USER_AGENT", "META_IOS_USER_AGENT", "logger", "Lmu/KLogger;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

