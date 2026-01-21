/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.capig.common.vertx.ExtractIpAddressKt
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.BridgedClientEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.BridgedClientEvent$Companion
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$Companion
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.extensions.BridgedClientEventExtensionKt
 *  com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromBridgedClientEventExtensionKt
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler
 *  io.micrometer.core.instrument.Counter
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.MultiMap
 *  io.vertx.core.http.HttpServerRequest
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.capig.common.vertx.ExtractIpAddressKt;
import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.dataplane.ImagePixelRequestParamsHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.BridgedClientEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.BridgedClientEventExtensionKt;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromBridgedClientEventExtensionKt;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import io.micrometer.core.instrument.Counter;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.MultiMap;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.RoutingContext;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0018H\u0094@\u00a2\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010!J\"\u0010#\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/ImagePixelRequestParamsHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "dispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "(Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/pipeline/api/PipelineDispatcher;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;)V", "logger", "Lmu/KLogger;", "getMetrics", "()Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "requests", "Lio/micrometer/core/instrument/Counter;", "buildPipelineDataRequest", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "ctx", "Lio/vertx/ext/web/RoutingContext;", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "requestId", "", "dataSourceId", "(Lio/vertx/ext/web/RoutingContext;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCoro", "", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendPixelResponse", "updateEventForImagePixelEvent", "clientIpAddress", "userAgent", "Companion", "signals.cloudbridge.v2.pipeline.sources.image-pixel-source.jar-java17"})
public final class ImagePixelRequestParamsHandler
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
    private final UserDataFieldProcessor userDataFieldProcessor;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final Counter requests;
    @NotNull
    public static final String IMAGE_SOURCE = "image_source";
    @NotNull
    public static final String IMAGE_GIF = "image/gif";
    @NotNull
    public static final String IMAGE_FILE = "webroot/1px.gif";

    @Inject
    public ImagePixelRequestParamsHandler(@NotNull Meters meters, @NotNull PipelineDispatcher dispatcher, @NotNull CloudbridgeMetrics metrics, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull UserDataFieldProcessor userDataFieldProcessor) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        this.dispatcher = dispatcher;
        this.metrics = metrics;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.clusterMetadata = clusterMetadata;
        this.userDataFieldProcessor = userDataFieldProcessor;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        String[] stringArray = new String[]{"target", "img_endpoint"};
        this.requests = meters.counter("ingress_hit", stringArray);
    }

    @NotNull
    public final CloudbridgeMetrics getMetrics() {
        return this.metrics;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ ImagePixelRequestParamsHandler this$0;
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
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                requestId = v0;
                this.logger.trace((Function0)new Function0<Object>(requestId){
                    final /* synthetic */ String $requestId;
                    {
                        this.$requestId = $requestId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Received img event (requestId: " + this.$requestId + ")";
                    }
                });
                this.requests.increment();
                dataSourceId = ctx.queryParams().get("id");
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = requestId;
                $continuation.L$3 = dataSourceId;
                $continuation.label = 1;
                v1 = this.dataSourceIdHelper.processWithContext(dataSourceId, ctx, this.clusterMetadata.getPixelAgnosticEnabled(), (Continuation)$continuation);
                if (v1 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl34
            }
            case 1: {
                dataSourceId = (String)$continuation.L$3;
                requestId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (ImagePixelRequestParamsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNull((Object)dataSourceId);
                v2 = ctx.queryParams();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"queryParams(...)");
                event = BridgedClientEventExtensionKt.from((BridgedClientEvent.Companion)BridgedClientEvent.Companion, (String)dataSourceId, (MultiMap)v2);
                serverSideEvent = ServerSideEventFromBridgedClientEventExtensionKt.from((ServerSideEvent.Companion)ServerSideEvent.Companion, (BridgedClientEvent)event);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = requestId;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v3 = this.buildPipelineDataRequest(ctx, serverSideEvent, requestId, dataSourceId, (Continuation<? super PipelineDataRequestVO>)$continuation);
                if (v3 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl56
            }
            case 2: {
                requestId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (ImagePixelRequestParamsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl56:
                // 2 sources

                pipelineRequestVO = (PipelineDataRequestVO)v3;
                this.logger.trace((Function0)new Function0<Object>(requestId){
                    final /* synthetic */ String $requestId;
                    {
                        this.$requestId = $requestId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Sending to databag pipeline (requestId: " + this.$requestId + ")";
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v4 = this.dispatcher.dispatch(pipelineRequestVO, (Continuation)$continuation);
                if (v4 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl71
            }
            case 3: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (ImagePixelRequestParamsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl71:
                // 2 sources

                PipelineSourceMetricsHandler.Companion.setEventsEmitted(ctx, 1);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v5 = this.sendPixelResponse(ctx, (Continuation<? super Unit>)$continuation);
                if (v5 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl82
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl82:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object sendPixelResponse(RoutingContext var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof sendPixelResponse.1)) ** GOTO lbl-1000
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
                final /* synthetic */ ImagePixelRequestParamsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ImagePixelRequestParamsHandler.access$sendPixelResponse(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                response = ctx.response();
                response.setStatusCode(HttpResponseStatus.OK.code());
                response.putHeader("Content-Type", "image/gif");
                v0 = response.sendFile("webroot/1px.gif");
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"sendFile(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                ** if (v1 != var7_5) goto lbl27
lbl26:
                // 1 sources

                return var7_5;
lbl27:
                // 1 sources

                ** GOTO lbl43
            }
            case 1: {
                response = (HttpServerResponse)$continuation.L$1;
                this = (ImagePixelRequestParamsHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    this.logger.warn((Throwable)e, (Function0)sendPixelResponse.2.INSTANCE);
                    if (response.ended() || response.closed()) ** GOTO lbl43
                    response.setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
                    response.end();
                }
lbl43:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object buildPipelineDataRequest(RoutingContext var1_1, ServerSideEvent var2_2, String var3_3, String var4_4, Continuation<? super PipelineDataRequestVO> $completion) {
        block7: {
            if (!($completion instanceof buildPipelineDataRequest.1)) ** GOTO lbl-1000
            var16_6 = $completion;
            if ((var16_6.label & -2147483648) != 0) {
                var16_6.label -= -2147483648;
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
                    /* synthetic */ Object result;
                    final /* synthetic */ ImagePixelRequestParamsHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return ImagePixelRequestParamsHandler.access$buildPipelineDataRequest(this.this$0, null, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var17_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    request = ctx.request();
                    Intrinsics.checkNotNull((Object)request);
                    ipAddress = ExtractIpAddressKt.extractIpAddress((HttpServerRequest)request);
                    userAgent = request.getHeader("User-Agent");
                    if (this.clusterMetadata.getPixelAgnosticEnabled()) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = event;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = dataSourceId;
                    $continuation.L$4 = ipAddress;
                    $continuation.L$5 = userAgent;
                    $continuation.label = 1;
                    v0 = this.dataSourceIdHelper.getTenantId(dataSourceId, (Continuation)$continuation);
                    if (v0 == var17_8) {
                        return var17_8;
                    }
                    ** GOTO lbl37
                }
                case 1: {
                    userAgent = (String)$continuation.L$5;
                    ipAddress = (String)$continuation.L$4;
                    dataSourceId = (String)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    event = (ServerSideEvent)$continuation.L$1;
                    this = (ImagePixelRequestParamsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl37:
                    // 2 sources

                    Intrinsics.checkNotNull((Object)v0);
                    v1 = (String)v0;
                    break block7;
                }
            }
            v1 = "DefaultSystemTenant";
        }
        tenantId = v1;
        Intrinsics.checkNotNull((Object)userAgent);
        processedEvent = this.updateEventForImagePixelEvent(event, ipAddress, userAgent);
        var11_14 = CollectionsKt.listOf((Object)processedEvent);
        var12_15 = this.metrics.start().getValue();
        var14_16 = this.clusterMetadata.getInstanceId();
        return new PipelineDataRequestVO(requestId, dataSourceId, tenantId, ipAddress, userAgent, var11_14, "image_source", var12_15, var14_16, null, null, null, 3584, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final ServerSideEvent updateEventForImagePixelEvent(ServerSideEvent event, String clientIpAddress, String userAgent) {
        ServerSideEvent.UserData userData = event.getUserData();
        if (userData == null) {
            userData = new ServerSideEvent.UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null);
        }
        ServerSideEvent.UserData userData2 = userData;
        ServerSideEvent.UserData hashedUserData = this.userDataFieldProcessor.normalizeAndValidation(userData2);
        ServerSideEvent.UserData processedUserData = ServerSideEvent.UserData.copy$default((ServerSideEvent.UserData)hashedUserData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (String)clientIpAddress, (String)userAgent, null, null, null, null, null, null, null, null, (int)0xFF3FFFF, null);
        return ServerSideEvent.copy$default((ServerSideEvent)event, null, (ServerSideEvent.UserData)processedUserData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (String)this.clusterMetadata.getInstanceId(), null, null, null, null, null, (boolean)false, null, (int)0xFEFFFD, null);
    }

    public static final /* synthetic */ Object access$sendPixelResponse(ImagePixelRequestParamsHandler $this, RoutingContext ctx, Continuation $completion) {
        return $this.sendPixelResponse(ctx, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$buildPipelineDataRequest(ImagePixelRequestParamsHandler $this, RoutingContext ctx, ServerSideEvent event, String requestId, String dataSourceId, Continuation $completion) {
        return $this.buildPipelineDataRequest(ctx, event, requestId, dataSourceId, (Continuation<? super PipelineDataRequestVO>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/ImagePixelRequestParamsHandler$Companion;", "", "()V", "IMAGE_FILE", "", "IMAGE_GIF", "IMAGE_SOURCE", "signals.cloudbridge.v2.pipeline.sources.image-pixel-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

