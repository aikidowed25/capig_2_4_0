/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSScalingManager;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSScalingManager_Factory
implements Factory<LCSScalingManager> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider;
    private final Provider<MeterConfig> meterConfigProvider;

    public LCSScalingManager_Factory(Provider<ConfigDao> configDaoProvider, Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider, Provider<MeterConfig> meterConfigProvider) {
        this.configDaoProvider = configDaoProvider;
        this.clusterAutoscaleServiceProvider = clusterAutoscaleServiceProvider;
        this.meterConfigProvider = meterConfigProvider;
    }

    public LCSScalingManager get() {
        return LCSScalingManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ClusterAutoscaleService)this.clusterAutoscaleServiceProvider.get(), (MeterConfig)this.meterConfigProvider.get());
    }

    public static LCSScalingManager_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider, Provider<MeterConfig> meterConfigProvider) {
        return new LCSScalingManager_Factory(configDaoProvider, clusterAutoscaleServiceProvider, meterConfigProvider);
    }

    public static LCSScalingManager newInstance(ConfigDao configDao, ClusterAutoscaleService clusterAutoscaleService, MeterConfig meterConfig) {
        return new LCSScalingManager(configDao, clusterAutoscaleService, meterConfig);
    }
}

