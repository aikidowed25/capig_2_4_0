/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class WebClientModule_ProvideRemoteInstanceClientWebClientFactory
implements Factory<WebClient> {
    private final WebClientModule module;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public WebClientModule_ProvideRemoteInstanceClientWebClientFactory(WebClientModule module, Provider<WebClientFactory> webClientFactoryProvider) {
        this.module = module;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public WebClient get() {
        return WebClientModule_ProvideRemoteInstanceClientWebClientFactory.provideRemoteInstanceClientWebClient(this.module, (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static WebClientModule_ProvideRemoteInstanceClientWebClientFactory create(WebClientModule module, Provider<WebClientFactory> webClientFactoryProvider) {
        return new WebClientModule_ProvideRemoteInstanceClientWebClientFactory(module, webClientFactoryProvider);
    }

    public static WebClient provideRemoteInstanceClientWebClient(WebClientModule instance, WebClientFactory webClientFactory) {
        return (WebClient)Preconditions.checkNotNullFromProvides((Object)instance.provideRemoteInstanceClientWebClient(webClientFactory));
    }
}

