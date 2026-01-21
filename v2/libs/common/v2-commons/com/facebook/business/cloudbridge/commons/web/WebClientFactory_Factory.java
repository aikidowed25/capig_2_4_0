/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.client.WebClientOptions
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import io.vertx.ext.web.client.WebClientOptions;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WebClientFactory_Factory
implements Factory<WebClientFactory> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<WebRequestScreener> webRequestScreenerProvider;
    private final Provider<WebClientOptions> baseOptionsProvider;

    public WebClientFactory_Factory(Provider<Vertx> vertxProvider, Provider<WebRequestScreener> webRequestScreenerProvider, Provider<WebClientOptions> baseOptionsProvider) {
        this.vertxProvider = vertxProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
        this.baseOptionsProvider = baseOptionsProvider;
    }

    public WebClientFactory get() {
        return WebClientFactory_Factory.newInstance((Vertx)this.vertxProvider.get(), (WebRequestScreener)this.webRequestScreenerProvider.get(), (WebClientOptions)this.baseOptionsProvider.get());
    }

    public static WebClientFactory_Factory create(Provider<Vertx> vertxProvider, Provider<WebRequestScreener> webRequestScreenerProvider, Provider<WebClientOptions> baseOptionsProvider) {
        return new WebClientFactory_Factory(vertxProvider, webRequestScreenerProvider, baseOptionsProvider);
    }

    public static WebClientFactory newInstance(Vertx vertx, WebRequestScreener webRequestScreener, WebClientOptions baseOptions) {
        return new WebClientFactory(vertx, webRequestScreener, baseOptions);
    }
}

