/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEDataPipelineBasedAutoscale;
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
public final class GKEDataPipelineBasedAutoscale_Factory
implements Factory<GKEDataPipelineBasedAutoscale> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<GKEScalingManager> gkeScalingManagerProvider;

    public GKEDataPipelineBasedAutoscale_Factory(Provider<ConfigDao> configDaoProvider, Provider<GKEScalingManager> gkeScalingManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.gkeScalingManagerProvider = gkeScalingManagerProvider;
    }

    public GKEDataPipelineBasedAutoscale get() {
        return GKEDataPipelineBasedAutoscale_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (GKEScalingManager)this.gkeScalingManagerProvider.get());
    }

    public static GKEDataPipelineBasedAutoscale_Factory create(Provider<ConfigDao> configDaoProvider, Provider<GKEScalingManager> gkeScalingManagerProvider) {
        return new GKEDataPipelineBasedAutoscale_Factory(configDaoProvider, gkeScalingManagerProvider);
    }

    public static GKEDataPipelineBasedAutoscale newInstance(ConfigDao configDao, GKEScalingManager gkeScalingManager) {
        return new GKEDataPipelineBasedAutoscale(configDao, gkeScalingManager);
    }
}

