/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler
 *  com.meta.business.ubaia.webhooks.ChatWebhookHandler
 *  com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.Router
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.BrowserEventsHandler;
import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkRoutes;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler;
import com.meta.business.ubaia.webhooks.ChatWebhookHandler;
import com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.Router;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserEventsPipelineSource_Factory
implements Factory<BrowserEventsPipelineSource> {
    private final Provider<Router> routerProvider;
    private final Provider<CookieMiddlewareHandler> cookieMiddlewareHandlerProvider;
    private final Provider<BrowserEventsHandler> handlerProvider;
    private final Provider<CorsInvalidOriginFailureHandler> corsFailureHandlerProvider;
    private final Provider<BrowserSdkRoutes> browserSDKRoutesProvider;
    private final Provider<ChatWebhookHandler> chatHandlerProvider;
    private final Provider<PartnerDataWebhookHandler> dataHandlerProvider;
    private final Provider<OmniAiAgentEndpointHandler> endpointHandlerProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CloudbridgeFlags> cloudbridgeFlagsProvider;

    public BrowserEventsPipelineSource_Factory(Provider<Router> routerProvider, Provider<CookieMiddlewareHandler> cookieMiddlewareHandlerProvider, Provider<BrowserEventsHandler> handlerProvider, Provider<CorsInvalidOriginFailureHandler> corsFailureHandlerProvider, Provider<BrowserSdkRoutes> browserSDKRoutesProvider, Provider<ChatWebhookHandler> chatHandlerProvider, Provider<PartnerDataWebhookHandler> dataHandlerProvider, Provider<OmniAiAgentEndpointHandler> endpointHandlerProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider) {
        this.routerProvider = routerProvider;
        this.cookieMiddlewareHandlerProvider = cookieMiddlewareHandlerProvider;
        this.handlerProvider = handlerProvider;
        this.corsFailureHandlerProvider = corsFailureHandlerProvider;
        this.browserSDKRoutesProvider = browserSDKRoutesProvider;
        this.chatHandlerProvider = chatHandlerProvider;
        this.dataHandlerProvider = dataHandlerProvider;
        this.endpointHandlerProvider = endpointHandlerProvider;
        this.metricsProvider = metricsProvider;
        this.cloudbridgeFlagsProvider = cloudbridgeFlagsProvider;
    }

    public BrowserEventsPipelineSource get() {
        return BrowserEventsPipelineSource_Factory.newInstance((Router)this.routerProvider.get(), (CookieMiddlewareHandler)((Object)this.cookieMiddlewareHandlerProvider.get()), (BrowserEventsHandler)((Object)this.handlerProvider.get()), (CorsInvalidOriginFailureHandler)this.corsFailureHandlerProvider.get(), (BrowserSdkRoutes)this.browserSDKRoutesProvider.get(), (ChatWebhookHandler)this.chatHandlerProvider.get(), (PartnerDataWebhookHandler)this.dataHandlerProvider.get(), (OmniAiAgentEndpointHandler)this.endpointHandlerProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CloudbridgeFlags)this.cloudbridgeFlagsProvider.get());
    }

    public static BrowserEventsPipelineSource_Factory create(Provider<Router> routerProvider, Provider<CookieMiddlewareHandler> cookieMiddlewareHandlerProvider, Provider<BrowserEventsHandler> handlerProvider, Provider<CorsInvalidOriginFailureHandler> corsFailureHandlerProvider, Provider<BrowserSdkRoutes> browserSDKRoutesProvider, Provider<ChatWebhookHandler> chatHandlerProvider, Provider<PartnerDataWebhookHandler> dataHandlerProvider, Provider<OmniAiAgentEndpointHandler> endpointHandlerProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider) {
        return new BrowserEventsPipelineSource_Factory(routerProvider, cookieMiddlewareHandlerProvider, handlerProvider, corsFailureHandlerProvider, browserSDKRoutesProvider, chatHandlerProvider, dataHandlerProvider, endpointHandlerProvider, metricsProvider, cloudbridgeFlagsProvider);
    }

    public static BrowserEventsPipelineSource newInstance(Router router, CookieMiddlewareHandler cookieMiddlewareHandler, BrowserEventsHandler handler, CorsInvalidOriginFailureHandler corsFailureHandler, BrowserSdkRoutes browserSDKRoutes, ChatWebhookHandler chatHandler, PartnerDataWebhookHandler dataHandler, OmniAiAgentEndpointHandler endpointHandler, CloudbridgeMetrics metrics, CloudbridgeFlags cloudbridgeFlags) {
        return new BrowserEventsPipelineSource(router, cookieMiddlewareHandler, handler, corsFailureHandler, browserSDKRoutes, chatHandler, dataHandler, endpointHandler, metrics, cloudbridgeFlags);
    }
}

