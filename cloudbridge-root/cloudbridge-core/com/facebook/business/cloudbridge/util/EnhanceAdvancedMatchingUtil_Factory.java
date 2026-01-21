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
package com.facebook.business.cloudbridge.util;

import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EnhanceAdvancedMatchingUtil_Factory
implements Factory<EnhanceAdvancedMatchingUtil> {
    private final Provider<TenantAwareConfigDao> configDaoProvider;

    public EnhanceAdvancedMatchingUtil_Factory(Provider<TenantAwareConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public EnhanceAdvancedMatchingUtil get() {
        return EnhanceAdvancedMatchingUtil_Factory.newInstance((TenantAwareConfigDao)this.configDaoProvider.get());
    }

    public static EnhanceAdvancedMatchingUtil_Factory create(Provider<TenantAwareConfigDao> configDaoProvider) {
        return new EnhanceAdvancedMatchingUtil_Factory(configDaoProvider);
    }

    public static EnhanceAdvancedMatchingUtil newInstance(TenantAwareConfigDao configDao) {
        return new EnhanceAdvancedMatchingUtil(configDao);
    }
}

