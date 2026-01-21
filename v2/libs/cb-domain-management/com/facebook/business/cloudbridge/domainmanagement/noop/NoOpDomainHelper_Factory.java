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
package com.facebook.business.cloudbridge.domainmanagement.noop;

import com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoOpDomainHelper_Factory
implements Factory<NoOpDomainHelper> {
    private final Provider<ConfigDao> configDaoProvider;

    public NoOpDomainHelper_Factory(Provider<ConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public NoOpDomainHelper get() {
        return NoOpDomainHelper_Factory.newInstance((ConfigDao)this.configDaoProvider.get());
    }

    public static NoOpDomainHelper_Factory create(Provider<ConfigDao> configDaoProvider) {
        return new NoOpDomainHelper_Factory(configDaoProvider);
    }

    public static NoOpDomainHelper newInstance(ConfigDao configDao) {
        return new NoOpDomainHelper(configDao);
    }
}

