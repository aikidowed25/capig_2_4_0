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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKInstallationResultQuery;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SDKInstallationResultQuery_Factory
implements Factory<SDKInstallationResultQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<GatewaySDKManager> gatewaySDKManagerProvider;
    private final Provider<AuthzEngine> authzEngineProvider;

    public SDKInstallationResultQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewaySDKManager> gatewaySDKManagerProvider, Provider<AuthzEngine> authzEngineProvider) {
        this.scopesProvider = scopesProvider;
        this.gatewaySDKManagerProvider = gatewaySDKManagerProvider;
        this.authzEngineProvider = authzEngineProvider;
    }

    public SDKInstallationResultQuery get() {
        return SDKInstallationResultQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (GatewaySDKManager)this.gatewaySDKManagerProvider.get(), (AuthzEngine)this.authzEngineProvider.get());
    }

    public static SDKInstallationResultQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewaySDKManager> gatewaySDKManagerProvider, Provider<AuthzEngine> authzEngineProvider) {
        return new SDKInstallationResultQuery_Factory(scopesProvider, gatewaySDKManagerProvider, authzEngineProvider);
    }

    public static SDKInstallationResultQuery newInstance(CloudBridgeScopes scopes, GatewaySDKManager gatewaySDKManager, AuthzEngine authzEngine) {
        return new SDKInstallationResultQuery(scopes, gatewaySDKManager, authzEngine);
    }
}

