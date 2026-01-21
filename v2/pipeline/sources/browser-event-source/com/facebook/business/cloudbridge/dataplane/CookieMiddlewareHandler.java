/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.dataplane.browsertags.BrowserTagsMiddleware
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem
 *  com.facebook.business.cloudbridge.dataplane.eventenrichment.EventEnrichmentMiddleware
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookiesConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.vertx.core.Handler
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.browsertags.BrowserTagsMiddleware;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import com.facebook.business.cloudbridge.dataplane.eventenrichment.EventEnrichmentMiddleware;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CookiesConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import io.micrometer.core.instrument.Timer;
import io.vertx.core.Handler;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0094@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "logger", "Lmu/KLogger;", "tracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "getEventEnrichment", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCoro", "", "handleInternal", "get", "", "Lio/vertx/core/json/JsonObject;", "amd", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCookieMiddlewareHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CookieMiddlewareHandler.kt\ncom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n59#2,2:112\n61#2:117\n62#2,2:119\n66#2:122\n55#3,3:114\n59#3:121\n1#4:118\n1#4:123\n*S KotlinDebug\n*F\n+ 1 CookieMiddlewareHandler.kt\ncom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler\n*L\n35#1:112,2\n35#1:117\n35#1:119,2\n35#1:122\n35#1:114,3\n35#1:121\n35#1:118\n*E\n"})
public final class CookieMiddlewareHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final TenantAwareConfigAccessor configAccessor;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeMetricsTracker tracker;
    @NotNull
    private final KLogger logger;

    @Inject
    public CookieMiddlewareHandler(@NotNull TenantAwareConfigAccessor configAccessor, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeMetrics cbMetrics) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        this.configAccessor = configAccessor;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.clusterMetadata = clusterMetadata;
        this.tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"pipeline_source_CookieMiddlewareHandler", (boolean)false, (int)2, null);
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CookieMiddlewareHandler this$0;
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
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.tracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-CookieMiddlewareHandler$handleCoro$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.handleInternal((RoutingContext)ctx, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-CookieMiddlewareHandler$handleCoro$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    ** GOTO lbl84
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-CookieMiddlewareHandler$handleCoro$2 = false;
        $continuation.label = 2;
        v1 = this.handleInternal((RoutingContext)ctx, (Continuation<? super Unit>)$continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-CookieMiddlewareHandler$handleCoro$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object handleInternal(RoutingContext var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleInternal.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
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
                final /* synthetic */ CookieMiddlewareHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CookieMiddlewareHandler.access$handleInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(CookiesConfig.class), (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (CookieMiddlewareHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                cookiesConfig = (CookiesConfig)v0;
                browserTagHandler = new BrowserTagsMiddleware(cookiesConfig);
                var5_8 = this;
                try {
                    $i$a$-runCatching-CookieMiddlewareHandler$handleInternal$2 = false;
                    browserTagHandler.handle(ctx);
                    var6_11 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var7_10) {
                    var6_11 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_10));
                }
                eventEnrichmentHandler = new EventEnrichmentMiddleware(cookiesConfig);
                enrichmentEnabled = new Ref.BooleanRef();
                enrichmentEnabled.element = true;
                if (this.clusterMetadata.getPixelAgnosticEnabled()) ** GOTO lbl64
                var8_12 = enrichmentEnabled;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = browserTagHandler;
                $continuation.L$3 = eventEnrichmentHandler;
                $continuation.L$4 = enrichmentEnabled;
                $continuation.L$5 = var8_12;
                $continuation.label = 2;
                v1 = this.getEventEnrichment(ctx, (Continuation<? super Boolean>)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl63
            }
            case 2: {
                var8_12 = (Ref.BooleanRef)$continuation.L$5;
                enrichmentEnabled = (Ref.BooleanRef)$continuation.L$4;
                eventEnrichmentHandler = (EventEnrichmentMiddleware)$continuation.L$3;
                browserTagHandler = (BrowserTagsMiddleware)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (CookieMiddlewareHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl63:
                // 2 sources

                var8_12.element = (Boolean)v1;
lbl64:
                // 2 sources

                v2 = ctx.queryParams();
                if (StringsKt.equals$default((String)(v2 != null ? v2.get("cee") : null), (String)"no", (boolean)false, (int)2, null)) {
                    this.logger.debug((Function0)handleInternal.3.INSTANCE);
                    enrichmentEnabled.element = false;
                }
                if (enrichmentEnabled.element) {
                    eventEnrichmentHandler.handle(ctx);
                }
                ctx.response().headersEndHandler((Handler)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, handleInternal$lambda$2(com.facebook.business.cloudbridge.dataplane.browsertags.BrowserTagsMiddleware io.vertx.ext.web.RoutingContext kotlin.jvm.internal.Ref$BooleanRef com.facebook.business.cloudbridge.dataplane.eventenrichment.EventEnrichmentMiddleware java.lang.Void ), (Ljava/lang/Void;)V)((BrowserTagsMiddleware)browserTagHandler, (RoutingContext)ctx, (Ref.BooleanRef)enrichmentEnabled, (EventEnrichmentMiddleware)eventEnrichmentHandler));
                ctx.next();
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getEventEnrichment(RoutingContext var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof getEventEnrichment.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CookieMiddlewareHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CookieMiddlewareHandler.access$getEventEnrichment(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                requestBodyAsJson = ctx.body().asJsonObject();
                if (requestBodyAsJson == null || requestBodyAsJson.isEmpty()) {
                    this.logger.debug((Function0)getEventEnrichment.2.INSTANCE);
                    return Boxing.boxBoolean((boolean)false);
                }
                pixelId = this.get(requestBodyAsJson, (DataBagItem)PixelIDDataBagItem.INSTANCE);
                eventName = this.get(requestBodyAsJson, (DataBagItem)EventNameDataBagItem.INSTANCE);
                var6_10 = pixelId;
                if (var6_10 == null || var6_10.length() == 0) {
                    this.logger.debug((Function0)getEventEnrichment.3.INSTANCE);
                    return Boxing.boxBoolean((boolean)false);
                }
                if (Intrinsics.areEqual((Object)"SubscribedButtonClick", (Object)eventName) || Intrinsics.areEqual((Object)"Microdata", (Object)eventName)) {
                    return Boxing.boxBoolean((boolean)false);
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(pixelId, (Continuation)$continuation);
                ** if (v0 != var10_5) goto lbl31
lbl30:
                // 1 sources

                return var10_5;
lbl31:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                this = (CookieMiddlewareHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                if ((tenantId = (String)v0) != null) ** GOTO lbl41
                v1 = false;
                ** GOTO lbl55
lbl41:
                // 1 sources

                $continuation.L$0 = this;
                $continuation.label = 2;
                v2 = this.configAccessor.forTenant(tenantId).readConfigFast(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                ** if (v2 != var10_5) goto lbl46
lbl45:
                // 1 sources

                return var10_5;
lbl46:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                this = (CookieMiddlewareHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl53:
                    // 2 sources

                    eventBridgeConfig = (EventBridgeConfig)v2;
                    v1 = eventBridgeConfig.getEventEnrichment();
lbl55:
                    // 2 sources

                    return Boxing.boxBoolean((boolean)v1);
                }
                catch (Exception e) {
                    this.logger.debug((Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to determine event enrichment flag because " + this.$e.getMessage();
                        }
                    });
                    return Boxing.boxBoolean((boolean)false);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String get(JsonObject $this$get, DataBagItem<?> amd) {
        String string;
        block1: {
            for (String it : (Iterable)CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)amd.getKey()), (Iterable)amd.getAlias())) {
                boolean bl = false;
                String string2 = $this$get.getString(it);
                if (string2 == null) continue;
                string = string2;
                break block1;
            }
            string = null;
        }
        return string;
    }

    private static final void handleInternal$lambda$2(BrowserTagsMiddleware $browserTagHandler, RoutingContext $ctx, Ref.BooleanRef $enrichmentEnabled, EventEnrichmentMiddleware $eventEnrichmentHandler, Void it) {
        $browserTagHandler.handleHeadersEnd($ctx);
        if ($enrichmentEnabled.element) {
            $eventEnrichmentHandler.handleHeadersEnd($ctx);
        }
    }

    public static final /* synthetic */ Object access$handleInternal(CookieMiddlewareHandler $this, RoutingContext ctx, Continuation $completion) {
        return $this.handleInternal(ctx, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getEventEnrichment(CookieMiddlewareHandler $this, RoutingContext ctx, Continuation $completion) {
        return $this.getEventEnrichment(ctx, (Continuation<? super Boolean>)$completion);
    }
}

