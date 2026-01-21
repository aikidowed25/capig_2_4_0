/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.FeatureMigrationProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FeatureMigrationProvider_Factory
implements Factory<FeatureMigrationProvider> {
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public FeatureMigrationProvider_Factory(Provider<ClusterDataService> clusterDataServiceProvider, Provider<ConfigDao> configDaoProvider) {
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public FeatureMigrationProvider get() {
        return FeatureMigrationProvider_Factory.newInstance((ClusterDataService)this.clusterDataServiceProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static FeatureMigrationProvider_Factory create(Provider<ClusterDataService> clusterDataServiceProvider, Provider<ConfigDao> configDaoProvider) {
        return new FeatureMigrationProvider_Factory(clusterDataServiceProvider, configDaoProvider);
    }

    public static FeatureMigrationProvider newInstance(ClusterDataService clusterDataService, ConfigDao configDao) {
        return new FeatureMigrationProvider(clusterDataService, configDao);
    }
}

