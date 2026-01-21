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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SetupDomainStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainSetupChangeDetector;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainSetupChangeDetector_Factory
implements Factory<DomainSetupChangeDetector> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<SetupDomainStatusQuery> setupDomainStatusQueryProvider;

    public DomainSetupChangeDetector_Factory(Provider<ConfigDao> configDaoProvider, Provider<SetupDomainStatusQuery> setupDomainStatusQueryProvider) {
        this.configDaoProvider = configDaoProvider;
        this.setupDomainStatusQueryProvider = setupDomainStatusQueryProvider;
    }

    public DomainSetupChangeDetector get() {
        return DomainSetupChangeDetector_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (SetupDomainStatusQuery)this.setupDomainStatusQueryProvider.get());
    }

    public static DomainSetupChangeDetector_Factory create(Provider<ConfigDao> configDaoProvider, Provider<SetupDomainStatusQuery> setupDomainStatusQueryProvider) {
        return new DomainSetupChangeDetector_Factory(configDaoProvider, setupDomainStatusQueryProvider);
    }

    public static DomainSetupChangeDetector newInstance(ConfigDao configDao, SetupDomainStatusQuery setupDomainStatusQuery) {
        return new DomainSetupChangeDetector(configDao, setupDomainStatusQuery);
    }
}

