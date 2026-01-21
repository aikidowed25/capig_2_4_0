/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKVersionInfoQuery;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SDKVersionInfoQuery_Factory
implements Factory<SDKVersionInfoQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<GatewaySDKManager> gatewaySDKManagerProvider;

    public SDKVersionInfoQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewaySDKManager> gatewaySDKManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.gatewaySDKManagerProvider = gatewaySDKManagerProvider;
    }

    public SDKVersionInfoQuery get() {
        return SDKVersionInfoQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (GatewaySDKManager)this.gatewaySDKManagerProvider.get());
    }

    public static SDKVersionInfoQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewaySDKManager> gatewaySDKManagerProvider) {
        return new SDKVersionInfoQuery_Factory(scopesProvider, gatewaySDKManagerProvider);
    }

    public static SDKVersionInfoQuery newInstance(CloudBridgeScopes scopes, GatewaySDKManager gatewaySDKManager) {
        return new SDKVersionInfoQuery(scopes, gatewaySDKManager);
    }
}

