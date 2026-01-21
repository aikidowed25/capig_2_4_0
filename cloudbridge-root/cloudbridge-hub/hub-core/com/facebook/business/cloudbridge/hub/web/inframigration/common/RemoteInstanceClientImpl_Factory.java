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
package com.facebook.business.cloudbridge.hub.web.inframigration.common;

import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClientImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class RemoteInstanceClientImpl_Factory
implements Factory<RemoteInstanceClientImpl> {
    private final Provider<WebClient> webClientProvider;

    public RemoteInstanceClientImpl_Factory(Provider<WebClient> webClientProvider) {
        this.webClientProvider = webClientProvider;
    }

    public RemoteInstanceClientImpl get() {
        return RemoteInstanceClientImpl_Factory.newInstance((WebClient)this.webClientProvider.get());
    }

    public static RemoteInstanceClientImpl_Factory create(Provider<WebClient> webClientProvider) {
        return new RemoteInstanceClientImpl_Factory(webClientProvider);
    }

    public static RemoteInstanceClientImpl newInstance(WebClient webClient) {
        return new RemoteInstanceClientImpl(webClient);
    }
}

