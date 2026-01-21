/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AppConfigMetaClient_Factory
implements Factory<AppConfigMetaClient> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<String> graphApiBaseUrlProvider;

    public AppConfigMetaClient_Factory(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider) {
        this.webClientProvider = webClientProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
    }

    public AppConfigMetaClient get() {
        return AppConfigMetaClient_Factory.newInstance((WebClient)this.webClientProvider.get(), (String)this.graphApiBaseUrlProvider.get());
    }

    public static AppConfigMetaClient_Factory create(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider) {
        return new AppConfigMetaClient_Factory(webClientProvider, graphApiBaseUrlProvider);
    }

    public static AppConfigMetaClient newInstance(WebClient webClient, String graphApiBaseUrl) {
        return new AppConfigMetaClient(webClient, graphApiBaseUrl);
    }
}

