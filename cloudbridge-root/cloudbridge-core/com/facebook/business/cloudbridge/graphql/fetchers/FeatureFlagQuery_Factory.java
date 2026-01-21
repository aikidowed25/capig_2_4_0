/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.graphql.fetchers.FeatureFlagQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FeatureFlagQuery_Factory
implements Factory<FeatureFlagQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public FeatureFlagQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public FeatureFlagQuery get() {
        return FeatureFlagQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static FeatureFlagQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new FeatureFlagQuery_Factory(scopesProvider, flagsProvider, clusterMetadataProvider);
    }

    public static FeatureFlagQuery newInstance(CloudBridgeScopes scopes, CloudbridgeFlags flags, ClusterMetadata clusterMetadata) {
        return new FeatureFlagQuery(scopes, flags, clusterMetadata);
    }
}

