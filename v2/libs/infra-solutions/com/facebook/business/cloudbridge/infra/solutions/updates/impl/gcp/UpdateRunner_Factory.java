/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateRunner;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class UpdateRunner_Factory
implements Factory<UpdateRunner> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<VersionResolver> versionResolverProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public UpdateRunner_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<VersionResolver> versionResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.versionResolverProvider = versionResolverProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.scopesProvider = scopesProvider;
    }

    public UpdateRunner get() {
        return UpdateRunner_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (VersionResolver)this.versionResolverProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static UpdateRunner_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<VersionResolver> versionResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new UpdateRunner_Factory(clusterMetadataProvider, versionResolverProvider, builtinSolutionsManagerProvider, scopesProvider);
    }

    public static UpdateRunner newInstance(ClusterMetadata clusterMetadata, VersionResolver versionResolver, BuiltinSolutionsManager builtinSolutionsManager, CloudBridgeScopes scopes) {
        return new UpdateRunner(clusterMetadata, versionResolver, builtinSolutionsManager, scopes);
    }
}

