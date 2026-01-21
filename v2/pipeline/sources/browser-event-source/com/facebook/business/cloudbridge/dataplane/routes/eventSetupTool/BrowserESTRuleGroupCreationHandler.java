/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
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
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupCreationHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserESTRuleGroupsTransformer;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupCreationHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "transformer", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserESTRuleGroupCreationHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final BrowserESTRuleGroupsTransformer transformer;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int MAX_AGE_VALUE = 86400;

    @Inject
    public BrowserESTRuleGroupCreationHandler(@NotNull AhPixelService ahPixelService, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull BrowserESTRuleGroupsTransformer transformer) {
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)transformer, (String)"transformer");
        this.ahPixelService = ahPixelService;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.transformer = transformer;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserESTRuleGroupCreationHandler this$0;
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
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                response = ctx.response();
                pixelId = ctx.pathParam("pixel_id");
                Intrinsics.checkNotNull((Object)pixelId);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = response;
                $continuation.L$3 = pixelId;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(pixelId, (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl31
            }
            case 1: {
                pixelId = (String)$continuation.L$3;
                response = (HttpServerResponse)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (BrowserESTRuleGroupCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                tenantId = (String)v0;
                if (pixelId == null || tenantId == null) {
                    BrowserESTRuleGroupCreationHandler.logger.error((Function0)new Function0<Object>(pixelId, tenantId){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$pixelId = $pixelId;
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Pixel or tenant is null, pixelId: " + this.$pixelId + ", tenantId: " + this.$tenantId;
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end("No valid data source or tenant found.");
                    return Unit.INSTANCE;
                }
                body = ESTUtils.Companion.safeGetJsonObject(ctx);
                if (body == null) {
                    BrowserESTRuleGroupCreationHandler.logger.error((Function0)new Function0<Object>(pixelId){
                        final /* synthetic */ String $pixelId;
                        {
                            this.$pixelId = $pixelId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Empty body payload, pixelId: " + this.$pixelId;
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                eventType = body.getString("event_type");
                creationSource = body.getString("creation_source");
                rawConditionGroup = body.getJsonObject("condition_group");
                if (eventType == null || creationSource == null || rawConditionGroup.isEmpty()) {
                    BrowserESTRuleGroupCreationHandler.logger.error((Function0)new Function0<Object>(pixelId, body){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ JsonObject $body;
                        {
                            this.$pixelId = $pixelId;
                            this.$body = $body;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Invalid body payload, pixelId: " + this.$pixelId + ",  payload: " + this.$body;
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                v1 = Json.decodeValue((String)rawConditionGroup.toString(), BrowserESTRuleGroupsTransformer.ClientSideConditionGroups.class);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"decodeValue(...)");
                convertedToStorageConditionGroup = this.transformer.convertToCloudbridgeConditionGroups((BrowserESTRuleGroupsTransformer.ClientSideConditionGroups)v1);
                v2 = IWLRuleEventType.Companion.fromType(eventType);
                Intrinsics.checkNotNull((Object)v2);
                var12_15 = Json.encode((Object)convertedToStorageConditionGroup);
                Intrinsics.checkNotNullExpressionValue((Object)var12_15, (String)"encode(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v3 = AhPixelService.addNewESTRule$default((AhPixelService)this.ahPixelService, (String)tenantId, (String)pixelId, (IWLRuleEventType)v2, (String)creationSource, (String)var12_15, null, (Continuation)$continuation, (int)32, null);
                ** if (v3 != var15_5) goto lbl68
lbl67:
                // 1 sources

                return var15_5;
lbl68:
                // 1 sources

                ** GOTO lbl77
            }
            case 2: {
                pixelId = (String)$continuation.L$2;
                response = (HttpServerResponse)$continuation.L$1;
                this = (BrowserESTRuleGroupCreationHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl77:
                    // 2 sources

                    newESTRuleGroupResult = (EventRuleGroupVO)v3;
                    transformedNewESTRuleGroup = this.transformer.convertToClientSideRuleGroup(newESTRuleGroupResult);
                    response.setStatusCode(HttpResponseStatus.OK.code());
                    response.putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"public, max-age=86400");
                    response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/json");
                    response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, (CharSequence)"*");
                    response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, (CharSequence)"token");
                    response.putHeader((CharSequence)HttpHeaderNames.PRAGMA, (CharSequence)"public");
                    response.end(Json.encode((Object)transformedNewESTRuleGroup));
                }
                catch (Exception e) {
                    BrowserESTRuleGroupCreationHandler.logger.error((Function0)new Function0<Object>(pixelId, e){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ Exception $e;
                        {
                            this.$pixelId = $pixelId;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to create a new EST rule group, pixelId: " + this.$pixelId + ", exception: " + this.$e.getMessage() + ", " + this.$e.getCause();
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupCreationHandler$Companion;", "", "()V", "MAX_AGE_VALUE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

