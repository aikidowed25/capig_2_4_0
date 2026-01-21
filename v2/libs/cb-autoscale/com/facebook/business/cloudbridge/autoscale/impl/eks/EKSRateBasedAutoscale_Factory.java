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

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSRateBasedAutoscale;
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
public final class EKSRateBasedAutoscale_Factory
implements Factory<EKSRateBasedAutoscale> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<EKSScalingManager> eksScalingManagerProvider;

    public EKSRateBasedAutoscale_Factory(Provider<ConfigDao> configDaoProvider, Provider<EKSScalingManager> eksScalingManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.eksScalingManagerProvider = eksScalingManagerProvider;
    }

    public EKSRateBasedAutoscale get() {
        return EKSRateBasedAutoscale_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (EKSScalingManager)this.eksScalingManagerProvider.get());
    }

    public static EKSRateBasedAutoscale_Factory create(Provider<ConfigDao> configDaoProvider, Provider<EKSScalingManager> eksScalingManagerProvider) {
        return new EKSRateBasedAutoscale_Factory(configDaoProvider, eksScalingManagerProvider);
    }

    public static EKSRateBasedAutoscale newInstance(ConfigDao configDao, EKSScalingManager eksScalingManager) {
        return new EKSRateBasedAutoscale(configDao, eksScalingManager);
    }
}

