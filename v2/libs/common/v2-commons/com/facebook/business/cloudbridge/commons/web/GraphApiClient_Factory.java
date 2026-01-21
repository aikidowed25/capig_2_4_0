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
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.GraphApiClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GraphApiClient_Factory
implements Factory<GraphApiClient> {
    private final Provider<WebClient> httpClientProvider;

    public GraphApiClient_Factory(Provider<WebClient> httpClientProvider) {
        this.httpClientProvider = httpClientProvider;
    }

    public GraphApiClient get() {
        return GraphApiClient_Factory.newInstance((WebClient)this.httpClientProvider.get());
    }

    public static GraphApiClient_Factory create(Provider<WebClient> httpClientProvider) {
        return new GraphApiClient_Factory(httpClientProvider);
    }

    public static GraphApiClient newInstance(WebClient httpClient) {
        return new GraphApiClient(httpClient);
    }
}

