/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.lock.LockService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigBootstrap;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigBootstrap_Factory
implements Factory<CapigBootstrap> {
    private final Provider<CloudbridgeAppBootstrapServiceFactory> bootstrapServiceFactoryProvider;
    private final Provider<LockService> lockServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CapigBootstrap_Factory(Provider<CloudbridgeAppBootstrapServiceFactory> bootstrapServiceFactoryProvider, Provider<LockService> lockServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.bootstrapServiceFactoryProvider = bootstrapServiceFactoryProvider;
        this.lockServiceProvider = lockServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CapigBootstrap get() {
        return CapigBootstrap_Factory.newInstance((CloudbridgeAppBootstrapServiceFactory)this.bootstrapServiceFactoryProvider.get(), (LockService)this.lockServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CapigBootstrap_Factory create(Provider<CloudbridgeAppBootstrapServiceFactory> bootstrapServiceFactoryProvider, Provider<LockService> lockServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CapigBootstrap_Factory(bootstrapServiceFactoryProvider, lockServiceProvider, configDaoProvider, clusterMetadataProvider);
    }

    public static CapigBootstrap newInstance(CloudbridgeAppBootstrapServiceFactory bootstrapServiceFactory, LockService lockService, ConfigDao configDao, ClusterMetadata clusterMetadata) {
        return new CapigBootstrap(bootstrapServiceFactory, lockService, configDao, clusterMetadata);
    }
}

