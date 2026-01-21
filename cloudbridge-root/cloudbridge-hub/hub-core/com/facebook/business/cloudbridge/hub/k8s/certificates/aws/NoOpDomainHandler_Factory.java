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
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.NoOpDomainHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoOpDomainHandler_Factory
implements Factory<NoOpDomainHandler> {
    private final Provider<ConfigDao> configDaoProvider;

    public NoOpDomainHandler_Factory(Provider<ConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public NoOpDomainHandler get() {
        return NoOpDomainHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get());
    }

    public static NoOpDomainHandler_Factory create(Provider<ConfigDao> configDaoProvider) {
        return new NoOpDomainHandler_Factory(configDaoProvider);
    }

    public static NoOpDomainHandler newInstance(ConfigDao configDao) {
        return new NoOpDomainHandler(configDao);
    }
}

