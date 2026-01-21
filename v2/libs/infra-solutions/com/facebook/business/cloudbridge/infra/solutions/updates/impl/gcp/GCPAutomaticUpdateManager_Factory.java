/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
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
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfigBucketProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPAutomaticUpdateManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GCPAutomaticUpdateManager_Factory
implements Factory<GCPAutomaticUpdateManager> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<BuildTopicConfigBucketProvider> buildTopicProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public GCPAutomaticUpdateManager_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<BuildTopicConfigBucketProvider> buildTopicProvider, Provider<ConfigDao> configDaoProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.scopesProvider = scopesProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.buildTopicProvider = buildTopicProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public GCPAutomaticUpdateManager get() {
        return GCPAutomaticUpdateManager_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (BuildTopicConfigBucketProvider)this.buildTopicProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static GCPAutomaticUpdateManager_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<BuildTopicConfigBucketProvider> buildTopicProvider, Provider<ConfigDao> configDaoProvider) {
        return new GCPAutomaticUpdateManager_Factory(clusterMetadataProvider, scopesProvider, builtinSolutionsManagerProvider, buildTopicProvider, configDaoProvider);
    }

    public static GCPAutomaticUpdateManager newInstance(ClusterMetadata clusterMetadata, CloudBridgeScopes scopes, BuiltinSolutionsManager builtinSolutionsManager, BuildTopicConfigBucketProvider buildTopicProvider, ConfigDao configDao) {
        return new GCPAutomaticUpdateManager(clusterMetadata, scopes, builtinSolutionsManager, buildTopicProvider, configDao);
    }
}

