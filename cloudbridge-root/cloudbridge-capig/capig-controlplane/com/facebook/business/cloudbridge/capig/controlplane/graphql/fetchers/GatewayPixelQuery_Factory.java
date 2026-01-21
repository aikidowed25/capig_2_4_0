/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.GatewayPixelQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GatewayPixelQuery_Factory
implements Factory<GatewayPixelQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;

    public GatewayPixelQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<OpenBridgeClient> openBridgeClientProvider) {
        this.scopesProvider = scopesProvider;
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
    }

    public GatewayPixelQuery get() {
        return GatewayPixelQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AhPixelService)this.ahPixelServiceProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get());
    }

    public static GatewayPixelQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<OpenBridgeClient> openBridgeClientProvider) {
        return new GatewayPixelQuery_Factory(scopesProvider, ahPixelServiceProvider, openBridgeClientProvider);
    }

    public static GatewayPixelQuery newInstance(CloudBridgeScopes scopes, AhPixelService ahPixelService, OpenBridgeClient openBridgeClient) {
        return new GatewayPixelQuery(scopes, ahPixelService, openBridgeClient);
    }
}

