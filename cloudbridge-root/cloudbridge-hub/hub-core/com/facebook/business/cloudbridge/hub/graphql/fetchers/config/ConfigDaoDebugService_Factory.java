/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigDaoDebugService;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigDaoDebugService_Factory
implements Factory<ConfigDaoDebugService> {
    private final Provider<TenantAwareConfigDao> configDaoProvider;

    public ConfigDaoDebugService_Factory(Provider<TenantAwareConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public ConfigDaoDebugService get() {
        return ConfigDaoDebugService_Factory.newInstance((TenantAwareConfigDao)this.configDaoProvider.get());
    }

    public static ConfigDaoDebugService_Factory create(Provider<TenantAwareConfigDao> configDaoProvider) {
        return new ConfigDaoDebugService_Factory(configDaoProvider);
    }

    public static ConfigDaoDebugService newInstance(TenantAwareConfigDao configDao) {
        return new ConfigDaoDebugService(configDao);
    }
}

