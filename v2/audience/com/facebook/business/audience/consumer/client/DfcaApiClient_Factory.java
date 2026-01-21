/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.client;

import com.facebook.business.audience.consumer.AudienceConsumerHelper;
import com.facebook.business.audience.consumer.client.DfcaApiClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DfcaApiClient_Factory
implements Factory<DfcaApiClient> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<AudienceConsumerHelper> helperProvider;

    public DfcaApiClient_Factory(Provider<WebClient> webClientProvider, Provider<AudienceConsumerHelper> helperProvider) {
        this.webClientProvider = webClientProvider;
        this.helperProvider = helperProvider;
    }

    public DfcaApiClient get() {
        return DfcaApiClient_Factory.newInstance((WebClient)this.webClientProvider.get(), (AudienceConsumerHelper)this.helperProvider.get());
    }

    public static DfcaApiClient_Factory create(Provider<WebClient> webClientProvider, Provider<AudienceConsumerHelper> helperProvider) {
        return new DfcaApiClient_Factory(webClientProvider, helperProvider);
    }

    public static DfcaApiClient newInstance(WebClient webClient, AudienceConsumerHelper helper) {
        return new DfcaApiClient(webClient, helper);
    }
}

