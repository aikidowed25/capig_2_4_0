/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dao.cache;

import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ConfigImageCacheWrapper_Factory
implements Factory<ConfigImageCacheWrapper> {
    private final Provider<ConfigImageDao> configImageDaoProvider;

    public ConfigImageCacheWrapper_Factory(Provider<ConfigImageDao> configImageDaoProvider) {
        this.configImageDaoProvider = configImageDaoProvider;
    }

    public ConfigImageCacheWrapper get() {
        return ConfigImageCacheWrapper_Factory.newInstance((ConfigImageDao)this.configImageDaoProvider.get());
    }

    public static ConfigImageCacheWrapper_Factory create(Provider<ConfigImageDao> configImageDaoProvider) {
        return new ConfigImageCacheWrapper_Factory(configImageDaoProvider);
    }

    public static ConfigImageCacheWrapper newInstance(ConfigImageDao configImageDao) {
        return new ConfigImageCacheWrapper(configImageDao);
    }
}

