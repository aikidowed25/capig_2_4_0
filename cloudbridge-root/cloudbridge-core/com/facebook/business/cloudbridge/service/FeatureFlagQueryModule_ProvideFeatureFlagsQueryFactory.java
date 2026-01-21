/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.service;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.graphql.fetchers.FeatureFlagQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.service.FeatureFlagQueryModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class FeatureFlagQueryModule_ProvideFeatureFlagsQueryFactory
implements Factory<FeatureFlagQuery> {
    private final FeatureFlagQueryModule module;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public FeatureFlagQueryModule_ProvideFeatureFlagsQueryFactory(FeatureFlagQueryModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.scopesProvider = scopesProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public FeatureFlagQuery get() {
        return FeatureFlagQueryModule_ProvideFeatureFlagsQueryFactory.provideFeatureFlagsQuery(this.module, (CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static FeatureFlagQueryModule_ProvideFeatureFlagsQueryFactory create(FeatureFlagQueryModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new FeatureFlagQueryModule_ProvideFeatureFlagsQueryFactory(module, scopesProvider, flagsProvider, clusterMetadataProvider);
    }

    public static FeatureFlagQuery provideFeatureFlagsQuery(FeatureFlagQueryModule instance, CloudBridgeScopes scopes, CloudbridgeFlags flags, ClusterMetadata clusterMetadata) {
        return (FeatureFlagQuery)Preconditions.checkNotNullFromProvides((Object)instance.provideFeatureFlagsQuery(scopes, flags, clusterMetadata));
    }
}

