/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.ClusterRegionSupportedQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClusterRegionSupportedQuery_Factory
implements Factory<ClusterRegionSupportedQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public ClusterRegionSupportedQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.scopesProvider = scopesProvider;
        this.flagsProvider = flagsProvider;
    }

    public ClusterRegionSupportedQuery get() {
        return ClusterRegionSupportedQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static ClusterRegionSupportedQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new ClusterRegionSupportedQuery_Factory(scopesProvider, flagsProvider);
    }

    public static ClusterRegionSupportedQuery newInstance(CloudBridgeScopes scopes, CloudbridgeFlags flags) {
        return new ClusterRegionSupportedQuery(scopes, flags);
    }
}

