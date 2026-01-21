/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebDetectionQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WebDetectionQuery_Factory
implements Factory<WebDetectionQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;

    public WebDetectionQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<OpenBridgeClient> openBridgeClientProvider) {
        this.scopesProvider = scopesProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
    }

    public WebDetectionQuery get() {
        return WebDetectionQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get());
    }

    public static WebDetectionQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<OpenBridgeClient> openBridgeClientProvider) {
        return new WebDetectionQuery_Factory(scopesProvider, openBridgeClientProvider);
    }

    public static WebDetectionQuery newInstance(CloudBridgeScopes scopes, OpenBridgeClient openBridgeClient) {
        return new WebDetectionQuery(scopes, openBridgeClient);
    }
}

