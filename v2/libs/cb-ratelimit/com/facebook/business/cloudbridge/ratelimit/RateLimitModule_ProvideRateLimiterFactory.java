/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.ratelimit;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.ratelimit.RateLimitModule;
import com.facebook.business.cloudbridge.ratelimit.RateLimiter;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RateLimitModule_ProvideRateLimiterFactory
implements Factory<RateLimiter> {
    private final RateLimitModule module;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ConfigImageCacheWrapper> configImageCacheWrapperProvider;
    private final Provider<Meters> metersProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;

    public RateLimitModule_ProvideRateLimiterFactory(RateLimitModule module, Provider<ConfigDao> configDaoProvider, Provider<ConfigImageCacheWrapper> configImageCacheWrapperProvider, Provider<Meters> metersProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ClusterDataService> clusterDataServiceProvider) {
        this.module = module;
        this.configDaoProvider = configDaoProvider;
        this.configImageCacheWrapperProvider = configImageCacheWrapperProvider;
        this.metersProvider = metersProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
    }

    public RateLimiter get() {
        return RateLimitModule_ProvideRateLimiterFactory.provideRateLimiter(this.module, (ConfigDao)this.configDaoProvider.get(), (ConfigImageCacheWrapper)this.configImageCacheWrapperProvider.get(), (Meters)this.metersProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get());
    }

    public static RateLimitModule_ProvideRateLimiterFactory create(RateLimitModule module, Provider<ConfigDao> configDaoProvider, Provider<ConfigImageCacheWrapper> configImageCacheWrapperProvider, Provider<Meters> metersProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ClusterDataService> clusterDataServiceProvider) {
        return new RateLimitModule_ProvideRateLimiterFactory(module, configDaoProvider, configImageCacheWrapperProvider, metersProvider, clusterMetadataProvider, clusterDataServiceProvider);
    }

    public static RateLimiter provideRateLimiter(RateLimitModule instance, ConfigDao configDao, ConfigImageCacheWrapper configImageCacheWrapper, Meters meters, ClusterMetadata clusterMetadata, ClusterDataService clusterDataService) {
        return (RateLimiter)Preconditions.checkNotNullFromProvides((Object)instance.provideRateLimiter(configDao, configImageCacheWrapper, meters, clusterMetadata, clusterDataService));
    }
}

