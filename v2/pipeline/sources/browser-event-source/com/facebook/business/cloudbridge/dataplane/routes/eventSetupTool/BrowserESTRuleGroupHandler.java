/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.RoutingContext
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
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupHandler;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserESTRuleGroupsTransformer;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "transformer", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBrowserESTRuleGroupHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowserESTRuleGroupHandler.kt\ncom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n774#2:81\n865#2,2:82\n*S KotlinDebug\n*F\n+ 1 BrowserESTRuleGroupHandler.kt\ncom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupHandler\n*L\n62#1:81\n62#1:82,2\n*E\n"})
public final class BrowserESTRuleGroupHandler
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

    @Inject
    public BrowserESTRuleGroupHandler(@NotNull AhPixelService ahPixelService, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull BrowserESTRuleGroupsTransformer transformer) {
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
        var20_3 = $completion;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserESTRuleGroupHandler this$0;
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
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                response = ctx.response();
                pixelId = ctx.pathParam("pixel_id");
                ruleGroupId = ctx.pathParam("rule_id");
                Intrinsics.checkNotNull((Object)pixelId);
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = ruleGroupId;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(pixelId, (Continuation)$continuation);
                if (v0 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl32
            }
            case 1: {
                ruleGroupId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                response = (HttpServerResponse)$continuation.L$1;
                this = (BrowserESTRuleGroupHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                tenantId = (String)v0;
                if (pixelId == null || tenantId == null) {
                    BrowserESTRuleGroupHandler.logger.error((Function0)new Function0<Object>(pixelId, tenantId){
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
                response.putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"no-cache");
                response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/json");
                response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, (CharSequence)"*");
                response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, (CharSequence)"token");
                response.putHeader((CharSequence)HttpHeaderNames.PRAGMA, (CharSequence)"public");
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = ruleGroupId;
                $continuation.label = 2;
                v1 = this.ahPixelService.getAHPixel(tenantId, pixelId, (Continuation)$continuation);
                ** if (v1 != var21_5) goto lbl58
lbl57:
                // 1 sources

                return var21_5;
lbl58:
                // 1 sources

                ** GOTO lbl68
            }
            case 2: {
                ruleGroupId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                response = (HttpServerResponse)$continuation.L$1;
                this = (BrowserESTRuleGroupHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl68:
                    // 2 sources

                    v2 = (AhPixelConfigVO)v1;
                    if (v2 == null) {
                        throw new NotFoundSGException("Pixel VO config does not exist, pixelId: " + pixelId, null, 2, null);
                    }
                    pixelConfig = v2;
                    v3 = pixelConfig.getEstRuleGroups();
                    if (v3 == null) {
                        v3 = estRuleGroups = CollectionsKt.emptyList();
                    }
                    if (ruleGroupId == null) {
                        response.setStatusCode(HttpResponseStatus.OK.code());
                        response.end(Json.encode(this.transformer.convertToClientSideESTRuleGroups(estRuleGroups)));
                    }
                    $this$filter$iv = estRuleGroups;
                    $i$f$filter = false;
                    var12_15 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        event = (EventRuleGroupVO)element$iv$iv;
                        $i$a$-filter-BrowserESTRuleGroupHandler$handleCoro$filteredESTRuleGroup$1 = false;
                        if (!Intrinsics.areEqual((Object)event.getRuleId(), (Object)ruleGroupId)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    filteredESTRuleGroup = (List)destination$iv$iv;
                    if (filteredESTRuleGroup.size() != 1) {
                        throw new NotFoundSGException("No event rule or more than one rules found, pixelId: " + pixelId + ", ruleId: " + ruleGroupId, null, 2, null);
                    }
                    response.setStatusCode(HttpResponseStatus.OK.code());
                    response.end(Json.encode((Object)this.transformer.convertToClientSideRuleGroup((EventRuleGroupVO)filteredESTRuleGroup.get(0))));
                }
                catch (Exception e) {
                    BrowserESTRuleGroupHandler.logger.error((Function0)new Function0<Object>(pixelId, e){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ Exception $e;
                        {
                            this.$pixelId = $pixelId;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to fetch or transform EST rule groups, pixelId: " + this.$pixelId + ", exception: " + this.$e.getMessage() + ", " + this.$e.getCause();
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

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserESTRuleGroupHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

