/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.client;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiClient;
import com.facebook.business.audience.consumer.client.AudienceCustomSchemaParser;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerApiClient_Factory
implements Factory<AudienceConsumerApiClient> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<AudienceCustomSchemaParser> parserProvider;
    private final Provider<ClusterSecretServiceCacheWrapper> secretServiceProvider;

    public AudienceConsumerApiClient_Factory(Provider<WebClient> webClientProvider, Provider<AudienceCustomSchemaParser> parserProvider, Provider<ClusterSecretServiceCacheWrapper> secretServiceProvider) {
        this.webClientProvider = webClientProvider;
        this.parserProvider = parserProvider;
        this.secretServiceProvider = secretServiceProvider;
    }

    public AudienceConsumerApiClient get() {
        return AudienceConsumerApiClient_Factory.newInstance((WebClient)this.webClientProvider.get(), (AudienceCustomSchemaParser)this.parserProvider.get(), (ClusterSecretServiceCacheWrapper)this.secretServiceProvider.get());
    }

    public static AudienceConsumerApiClient_Factory create(Provider<WebClient> webClientProvider, Provider<AudienceCustomSchemaParser> parserProvider, Provider<ClusterSecretServiceCacheWrapper> secretServiceProvider) {
        return new AudienceConsumerApiClient_Factory(webClientProvider, parserProvider, secretServiceProvider);
    }

    public static AudienceConsumerApiClient newInstance(WebClient webClient, AudienceCustomSchemaParser parser, ClusterSecretServiceCacheWrapper secretService) {
        return new AudienceConsumerApiClient(webClient, parser, secretService);
    }
}

