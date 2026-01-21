/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.UiRefreshQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UiRefreshQuery_Factory
implements Factory<UiRefreshQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public UiRefreshQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public UiRefreshQuery get() {
        return UiRefreshQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static UiRefreshQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new UiRefreshQuery_Factory(scopesProvider, clusterMetadataProvider);
    }

    public static UiRefreshQuery newInstance(CloudBridgeScopes scopes, ClusterMetadata clusterMetadata) {
        return new UiRefreshQuery(scopes, clusterMetadata);
    }
}

