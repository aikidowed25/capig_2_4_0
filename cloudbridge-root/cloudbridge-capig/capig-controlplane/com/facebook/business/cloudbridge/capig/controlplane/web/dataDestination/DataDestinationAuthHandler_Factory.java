/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination.DataDestinationAuthHandler;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationAuthHandler_Factory
implements Factory<DataDestinationAuthHandler> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<WebRequestScreener> webRequestScreenerProvider;

    public DataDestinationAuthHandler_Factory(Provider<WebClient> webClientProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        this.webClientProvider = webClientProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
    }

    public DataDestinationAuthHandler get() {
        return DataDestinationAuthHandler_Factory.newInstance((WebClient)this.webClientProvider.get(), (WebRequestScreener)this.webRequestScreenerProvider.get());
    }

    public static DataDestinationAuthHandler_Factory create(Provider<WebClient> webClientProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        return new DataDestinationAuthHandler_Factory(webClientProvider, webRequestScreenerProvider);
    }

    public static DataDestinationAuthHandler newInstance(WebClient webClient, WebRequestScreener webRequestScreener) {
        return new DataDestinationAuthHandler(webClient, webRequestScreener);
    }
}

