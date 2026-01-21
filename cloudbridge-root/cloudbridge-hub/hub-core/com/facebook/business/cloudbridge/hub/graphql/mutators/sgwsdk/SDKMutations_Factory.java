/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.sgwsdk;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.hub.graphql.mutators.sgwsdk.SDKMutations;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SDKMutations_Factory
implements Factory<SDKMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<GatewaySDKManager> gatewaySDKManagerProvider;
    private final Provider<AuthzEngine> authzEngineProvider;

    public SDKMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewaySDKManager> gatewaySDKManagerProvider, Provider<AuthzEngine> authzEngineProvider) {
        this.scopesProvider = scopesProvider;
        this.gatewaySDKManagerProvider = gatewaySDKManagerProvider;
        this.authzEngineProvider = authzEngineProvider;
    }

    public SDKMutations get() {
        return SDKMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (GatewaySDKManager)this.gatewaySDKManagerProvider.get(), (AuthzEngine)this.authzEngineProvider.get());
    }

    public static SDKMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewaySDKManager> gatewaySDKManagerProvider, Provider<AuthzEngine> authzEngineProvider) {
        return new SDKMutations_Factory(scopesProvider, gatewaySDKManagerProvider, authzEngineProvider);
    }

    public static SDKMutations newInstance(CloudBridgeScopes scopes, GatewaySDKManager gatewaySDKManager, AuthzEngine authzEngine) {
        return new SDKMutations(scopes, gatewaySDKManager, authzEngine);
    }
}

