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
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSScalingManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSDataPipelineBasedAutoscale_Factory
implements Factory<LCSDataPipelineBasedAutoscale> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<LCSScalingManager> lcsScalingManagerProvider;

    public LCSDataPipelineBasedAutoscale_Factory(Provider<ConfigDao> configDaoProvider, Provider<LCSScalingManager> lcsScalingManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.lcsScalingManagerProvider = lcsScalingManagerProvider;
    }

    public LCSDataPipelineBasedAutoscale get() {
        return LCSDataPipelineBasedAutoscale_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (LCSScalingManager)this.lcsScalingManagerProvider.get());
    }

    public static LCSDataPipelineBasedAutoscale_Factory create(Provider<ConfigDao> configDaoProvider, Provider<LCSScalingManager> lcsScalingManagerProvider) {
        return new LCSDataPipelineBasedAutoscale_Factory(configDaoProvider, lcsScalingManagerProvider);
    }

    public static LCSDataPipelineBasedAutoscale newInstance(ConfigDao configDao, LCSScalingManager lcsScalingManager) {
        return new LCSDataPipelineBasedAutoscale(configDao, lcsScalingManager);
    }
}

