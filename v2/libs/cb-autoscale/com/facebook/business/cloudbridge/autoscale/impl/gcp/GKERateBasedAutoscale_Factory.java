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

import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKERateBasedAutoscale;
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
public final class GKERateBasedAutoscale_Factory
implements Factory<GKERateBasedAutoscale> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<GKEScalingManager> gkeScalingManagerProvider;

    public GKERateBasedAutoscale_Factory(Provider<ConfigDao> configDaoProvider, Provider<GKEScalingManager> gkeScalingManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.gkeScalingManagerProvider = gkeScalingManagerProvider;
    }

    public GKERateBasedAutoscale get() {
        return GKERateBasedAutoscale_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (GKEScalingManager)this.gkeScalingManagerProvider.get());
    }

    public static GKERateBasedAutoscale_Factory create(Provider<ConfigDao> configDaoProvider, Provider<GKEScalingManager> gkeScalingManagerProvider) {
        return new GKERateBasedAutoscale_Factory(configDaoProvider, gkeScalingManagerProvider);
    }

    public static GKERateBasedAutoscale newInstance(ConfigDao configDao, GKEScalingManager gkeScalingManager) {
        return new GKERateBasedAutoscale(configDao, gkeScalingManager);
    }
}

