/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AhSdkConfigMetaClient_Factory
implements Factory<AhSdkConfigMetaClient> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<String> graphApiBaseUrlProvider;

    public AhSdkConfigMetaClient_Factory(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider) {
        this.webClientProvider = webClientProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
    }

    public AhSdkConfigMetaClient get() {
        return AhSdkConfigMetaClient_Factory.newInstance((WebClient)this.webClientProvider.get(), (String)this.graphApiBaseUrlProvider.get());
    }

    public static AhSdkConfigMetaClient_Factory create(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider) {
        return new AhSdkConfigMetaClient_Factory(webClientProvider, graphApiBaseUrlProvider);
    }

    public static AhSdkConfigMetaClient newInstance(WebClient webClient, String graphApiBaseUrl) {
        return new AhSdkConfigMetaClient(webClient, graphApiBaseUrl);
    }
}

