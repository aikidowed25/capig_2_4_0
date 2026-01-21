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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.ScalingConfigProvider;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ScalingConfigProvider_Factory
implements Factory<ScalingConfigProvider> {
    private final Provider<ConfigDao> configDaoProvider;

    public ScalingConfigProvider_Factory(Provider<ConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public ScalingConfigProvider get() {
        return ScalingConfigProvider_Factory.newInstance((ConfigDao)this.configDaoProvider.get());
    }

    public static ScalingConfigProvider_Factory create(Provider<ConfigDao> configDaoProvider) {
        return new ScalingConfigProvider_Factory(configDaoProvider);
    }

    public static ScalingConfigProvider newInstance(ConfigDao configDao) {
        return new ScalingConfigProvider(configDao);
    }
}

