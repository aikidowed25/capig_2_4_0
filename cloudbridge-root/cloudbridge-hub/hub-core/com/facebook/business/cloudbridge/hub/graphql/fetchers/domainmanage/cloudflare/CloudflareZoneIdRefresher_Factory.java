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

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareZoneIdRefresher;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareZoneIdRefresher_Factory
implements Factory<CloudflareZoneIdRefresher> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DomainUpdater> domainUpdaterProvider;

    public CloudflareZoneIdRefresher_Factory(Provider<ConfigDao> configDaoProvider, Provider<DomainUpdater> domainUpdaterProvider) {
        this.configDaoProvider = configDaoProvider;
        this.domainUpdaterProvider = domainUpdaterProvider;
    }

    public CloudflareZoneIdRefresher get() {
        return CloudflareZoneIdRefresher_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (DomainUpdater)this.domainUpdaterProvider.get());
    }

    public static CloudflareZoneIdRefresher_Factory create(Provider<ConfigDao> configDaoProvider, Provider<DomainUpdater> domainUpdaterProvider) {
        return new CloudflareZoneIdRefresher_Factory(configDaoProvider, domainUpdaterProvider);
    }

    public static CloudflareZoneIdRefresher newInstance(ConfigDao configDao, DomainUpdater domainUpdater) {
        return new CloudflareZoneIdRefresher(configDao, domainUpdater);
    }
}

