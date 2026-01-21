/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.RouteUtilsKt
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PipelineSource$DefaultImpls
 *  com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler
 *  com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler
 *  com.meta.business.ubaia.webhooks.ChatWebhookHandler
 *  com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.commons.web.RouteUtilsKt;
import com.facebook.business.cloudbridge.dataplane.BrowserEventsHandler;
import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkRoutes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler;
import com.meta.business.ubaia.webhooks.ChatWebhookHandler;
import com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler;
import io.vertx.core.Handler;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserEventsPipelineSource;", "Lcom/facebook/business/pipeline/api/PipelineSource;", "router", "Lio/vertx/ext/web/Router;", "cookieMiddlewareHandler", "Lcom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler;", "handler", "Lcom/facebook/business/cloudbridge/dataplane/BrowserEventsHandler;", "corsFailureHandler", "Lcom/facebook/business/cloudbridge/dataplane/CorsInvalidOriginFailureHandler;", "browserSDKRoutes", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkRoutes;", "chatHandler", "Lcom/meta/business/ubaia/webhooks/ChatWebhookHandler;", "dataHandler", "Lcom/meta/business/ubaia/webhooks/PartnerDataWebhookHandler;", "endpointHandler", "Lcom/meta/business/ubaia/routes/OmniAiAgentEndpointHandler;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lio/vertx/ext/web/Router;Lcom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler;Lcom/facebook/business/cloudbridge/dataplane/BrowserEventsHandler;Lcom/facebook/business/cloudbridge/dataplane/CorsInvalidOriginFailureHandler;Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkRoutes;Lcom/meta/business/ubaia/webhooks/ChatWebhookHandler;Lcom/meta/business/ubaia/webhooks/PartnerDataWebhookHandler;Lcom/meta/business/ubaia/routes/OmniAiAgentEndpointHandler;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "trackingHandler", "Lcom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler;", "addRoutes", "", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserEventsPipelineSource
implements PipelineSource {
    @NotNull
    private final Router router;
    @NotNull
    private final CookieMiddlewareHandler cookieMiddlewareHandler;
    @NotNull
    private final BrowserEventsHandler handler;
    @NotNull
    private final CorsInvalidOriginFailureHandler corsFailureHandler;
    @NotNull
    private final BrowserSdkRoutes browserSDKRoutes;
    @NotNull
    private final ChatWebhookHandler chatHandler;
    @NotNull
    private final PartnerDataWebhookHandler dataHandler;
    @NotNull
    private final OmniAiAgentEndpointHandler endpointHandler;
    @NotNull
    private final CloudbridgeFlags cloudbridgeFlags;
    @NotNull
    private final PipelineSourceMetricsHandler trackingHandler;

    @Inject
    public BrowserEventsPipelineSource(@NotNull Router router, @NotNull CookieMiddlewareHandler cookieMiddlewareHandler, @NotNull BrowserEventsHandler handler, @NotNull CorsInvalidOriginFailureHandler corsFailureHandler, @NotNull BrowserSdkRoutes browserSDKRoutes, @NotNull ChatWebhookHandler chatHandler, @NotNull PartnerDataWebhookHandler dataHandler, @NotNull OmniAiAgentEndpointHandler endpointHandler, @NotNull CloudbridgeMetrics metrics, @NotNull CloudbridgeFlags cloudbridgeFlags) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        Intrinsics.checkNotNullParameter((Object)((Object)cookieMiddlewareHandler), (String)"cookieMiddlewareHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)handler), (String)"handler");
        Intrinsics.checkNotNullParameter((Object)corsFailureHandler, (String)"corsFailureHandler");
        Intrinsics.checkNotNullParameter((Object)browserSDKRoutes, (String)"browserSDKRoutes");
        Intrinsics.checkNotNullParameter((Object)chatHandler, (String)"chatHandler");
        Intrinsics.checkNotNullParameter((Object)dataHandler, (String)"dataHandler");
        Intrinsics.checkNotNullParameter((Object)endpointHandler, (String)"endpointHandler");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        this.router = router;
        this.cookieMiddlewareHandler = cookieMiddlewareHandler;
        this.handler = handler;
        this.corsFailureHandler = corsFailureHandler;
        this.browserSDKRoutes = browserSDKRoutes;
        this.chatHandler = chatHandler;
        this.dataHandler = dataHandler;
        this.endpointHandler = endpointHandler;
        this.cloudbridgeFlags = cloudbridgeFlags;
        this.trackingHandler = new PipelineSourceMetricsHandler("browser_events", metrics);
    }

    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object addRoutes(@NotNull RouterBuilder router, @NotNull Continuation<? super Unit> $completion) {
        router.getRoute("postBrowserEvents").addHandler(RouteUtilsKt.jsonContentTypeHandler()).addHandler((Handler)this.trackingHandler).addHandler((Handler)this.cookieMiddlewareHandler).addHandler((Handler)this.handler).addFailureHandler((Handler)this.corsFailureHandler);
        router.getRoute("optionsBrowserEvents").addHandler(RouteUtilsKt.jsonContentTypeHandler()).addHandler((Handler)this.trackingHandler).addHandler((Handler)this.cookieMiddlewareHandler).addHandler((Handler)this.handler).addFailureHandler((Handler)this.corsFailureHandler);
        router.getRoute("postBrowserEventsWithDomain").addHandler(RouteUtilsKt.jsonContentTypeHandler()).addHandler((Handler)this.trackingHandler).addHandler((Handler)this.cookieMiddlewareHandler).addHandler((Handler)this.handler).addFailureHandler((Handler)this.corsFailureHandler);
        router.getRoute("optionsBrowserEventsWithDomain").addHandler(RouteUtilsKt.jsonContentTypeHandler()).addHandler((Handler)this.trackingHandler).addHandler((Handler)this.cookieMiddlewareHandler).addHandler((Handler)this.handler).addFailureHandler((Handler)this.corsFailureHandler);
        router.getRoute("postChatWebhook").addHandler((Handler)this.endpointHandler).addHandler((Handler)this.chatHandler);
        router.getRoute("postDataRequestWebhook").addHandler((Handler)this.endpointHandler).addHandler((Handler)this.dataHandler);
        Object object = BrowserSdkRoutes.addBrowserSDKOpenApiRoutes$default(this.browserSDKRoutes, router, null, $completion, 2, null);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSource.DefaultImpls.stop((PipelineSource)this, $completion);
    }
}

