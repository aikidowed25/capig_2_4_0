/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetaPixelConfigClient_Factory
implements Factory<MetaPixelConfigClient> {
    private final Provider<WebClient> webClientProvider;

    public MetaPixelConfigClient_Factory(Provider<WebClient> webClientProvider) {
        this.webClientProvider = webClientProvider;
    }

    public MetaPixelConfigClient get() {
        return MetaPixelConfigClient_Factory.newInstance((WebClient)this.webClientProvider.get());
    }

    public static MetaPixelConfigClient_Factory create(Provider<WebClient> webClientProvider) {
        return new MetaPixelConfigClient_Factory(webClientProvider);
    }

    public static MetaPixelConfigClient newInstance(WebClient webClient) {
        return new MetaPixelConfigClient(webClient);
    }
}

