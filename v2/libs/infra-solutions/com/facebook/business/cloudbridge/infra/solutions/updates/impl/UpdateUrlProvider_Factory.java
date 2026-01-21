/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateUrlProvider;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UpdateUrlProvider_Factory
implements Factory<UpdateUrlProvider> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public UpdateUrlProvider_Factory(Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public UpdateUrlProvider get() {
        return UpdateUrlProvider_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static UpdateUrlProvider_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new UpdateUrlProvider_Factory(configDaoProvider, clusterMetadataProvider);
    }

    public static UpdateUrlProvider newInstance(ConfigDao configDao, ClusterMetadata clusterMetadata) {
        return new UpdateUrlProvider(configDao, clusterMetadata);
    }
}

