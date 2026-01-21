/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEScalingManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GKEScalingManager_Factory
implements Factory<GKEScalingManager> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider;

    public GKEScalingManager_Factory(Provider<ConfigDao> configDaoProvider, Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider) {
        this.configDaoProvider = configDaoProvider;
        this.clusterAutoscaleServiceProvider = clusterAutoscaleServiceProvider;
    }

    public GKEScalingManager get() {
        return GKEScalingManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ClusterAutoscaleService)this.clusterAutoscaleServiceProvider.get());
    }

    public static GKEScalingManager_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider) {
        return new GKEScalingManager_Factory(configDaoProvider, clusterAutoscaleServiceProvider);
    }

    public static GKEScalingManager newInstance(ConfigDao configDao, ClusterAutoscaleService clusterAutoscaleService) {
        return new GKEScalingManager(configDao, clusterAutoscaleService);
    }
}

