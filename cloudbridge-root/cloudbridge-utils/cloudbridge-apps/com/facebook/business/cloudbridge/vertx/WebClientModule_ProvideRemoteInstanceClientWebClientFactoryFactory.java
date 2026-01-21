/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class WebClientModule_ProvideRemoteInstanceClientWebClientFactoryFactory
implements Factory<WebClientFactory> {
    private final WebClientModule module;
    private final Provider<Vertx> vertxProvider;
    private final Provider<WebRequestScreener> webRequestScreenerProvider;

    public WebClientModule_ProvideRemoteInstanceClientWebClientFactoryFactory(WebClientModule module, Provider<Vertx> vertxProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        this.module = module;
        this.vertxProvider = vertxProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
    }

    public WebClientFactory get() {
        return WebClientModule_ProvideRemoteInstanceClientWebClientFactoryFactory.provideRemoteInstanceClientWebClientFactory(this.module, (Vertx)this.vertxProvider.get(), (WebRequestScreener)this.webRequestScreenerProvider.get());
    }

    public static WebClientModule_ProvideRemoteInstanceClientWebClientFactoryFactory create(WebClientModule module, Provider<Vertx> vertxProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        return new WebClientModule_ProvideRemoteInstanceClientWebClientFactoryFactory(module, vertxProvider, webRequestScreenerProvider);
    }

    public static WebClientFactory provideRemoteInstanceClientWebClientFactory(WebClientModule instance, Vertx vertx2, WebRequestScreener webRequestScreener) {
        return (WebClientFactory)Preconditions.checkNotNullFromProvides((Object)instance.provideRemoteInstanceClientWebClientFactory(vertx2, webRequestScreener));
    }
}

