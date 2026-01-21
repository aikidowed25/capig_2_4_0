/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler
 *  com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler
 *  com.facebook.business.cloudbridge.dataplane.RateLimitHandler
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import com.facebook.business.cloudbridge.dataplane.RateLimitHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.producer.ProducerHealthChecks;
import com.facebook.business.cloudbridge.producer.main.ProducerPublicRoutes;
import com.facebook.business.cloudbridge.producer.main.ProducerRouteHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerPublicRoutes_Factory
implements Factory<ProducerPublicRoutes> {
    private final Provider<CookieMiddlewareHandler> cookieMiddlewareHandlerProvider;
    private final Provider<ProducerRouteHandler> handlerProvider;
    private final Provider<CorsInvalidOriginFailureHandler> corsFailureHandlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<RateLimitHandler> rateLimitHandlerProvider;
    private final Provider<ProducerHealthChecks> producerHealthChecksProvider;

    public ProducerPublicRoutes_Factory(Provider<CookieMiddlewareHandler> cookieMiddlewareHandlerProvider, Provider<ProducerRouteHandler> handlerProvider, Provider<CorsInvalidOriginFailureHandler> corsFailureHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<RateLimitHandler> rateLimitHandlerProvider, Provider<ProducerHealthChecks> producerHealthChecksProvider) {
        this.cookieMiddlewareHandlerProvider = cookieMiddlewareHandlerProvider;
        this.handlerProvider = handlerProvider;
        this.corsFailureHandlerProvider = corsFailureHandlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.rateLimitHandlerProvider = rateLimitHandlerProvider;
        this.producerHealthChecksProvider = producerHealthChecksProvider;
    }

    public ProducerPublicRoutes get() {
        return ProducerPublicRoutes_Factory.newInstance((CookieMiddlewareHandler)this.cookieMiddlewareHandlerProvider.get(), (ProducerRouteHandler)((Object)this.handlerProvider.get()), (CorsInvalidOriginFailureHandler)this.corsFailureHandlerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (RateLimitHandler)this.rateLimitHandlerProvider.get(), (ProducerHealthChecks)this.producerHealthChecksProvider.get());
    }

    public static ProducerPublicRoutes_Factory create(Provider<CookieMiddlewareHandler> cookieMiddlewareHandlerProvider, Provider<ProducerRouteHandler> handlerProvider, Provider<CorsInvalidOriginFailureHandler> corsFailureHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<RateLimitHandler> rateLimitHandlerProvider, Provider<ProducerHealthChecks> producerHealthChecksProvider) {
        return new ProducerPublicRoutes_Factory(cookieMiddlewareHandlerProvider, handlerProvider, corsFailureHandlerProvider, clusterMetadataProvider, rateLimitHandlerProvider, producerHealthChecksProvider);
    }

    public static ProducerPublicRoutes newInstance(CookieMiddlewareHandler cookieMiddlewareHandler, ProducerRouteHandler handler, CorsInvalidOriginFailureHandler corsFailureHandler, ClusterMetadata clusterMetadata, RateLimitHandler rateLimitHandler, ProducerHealthChecks producerHealthChecks) {
        return new ProducerPublicRoutes(cookieMiddlewareHandler, handler, corsFailureHandler, clusterMetadata, rateLimitHandler, producerHealthChecks);
    }
}

