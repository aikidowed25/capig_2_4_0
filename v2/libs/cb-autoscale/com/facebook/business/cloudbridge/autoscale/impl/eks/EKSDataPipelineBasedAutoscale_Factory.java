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
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSScalingManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSDataPipelineBasedAutoscale_Factory
implements Factory<EKSDataPipelineBasedAutoscale> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<EKSScalingManager> eksScalingManagerProvider;

    public EKSDataPipelineBasedAutoscale_Factory(Provider<ConfigDao> configDaoProvider, Provider<EKSScalingManager> eksScalingManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.eksScalingManagerProvider = eksScalingManagerProvider;
    }

    public EKSDataPipelineBasedAutoscale get() {
        return EKSDataPipelineBasedAutoscale_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (EKSScalingManager)this.eksScalingManagerProvider.get());
    }

    public static EKSDataPipelineBasedAutoscale_Factory create(Provider<ConfigDao> configDaoProvider, Provider<EKSScalingManager> eksScalingManagerProvider) {
        return new EKSDataPipelineBasedAutoscale_Factory(configDaoProvider, eksScalingManagerProvider);
    }

    public static EKSDataPipelineBasedAutoscale newInstance(ConfigDao configDao, EKSScalingManager eksScalingManager) {
        return new EKSDataPipelineBasedAutoscale(configDao, eksScalingManager);
    }
}

