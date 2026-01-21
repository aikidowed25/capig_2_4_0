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

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareApiTokenUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.validator.CloudflareValidator;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareApiTokenUpdater_Factory
implements Factory<CloudflareApiTokenUpdater> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<CloudflareValidator> cloudflareValidatorProvider;
    private final Provider<DomainUpdater> domainUpdaterProvider;

    public CloudflareApiTokenUpdater_Factory(Provider<ConfigDao> configDaoProvider, Provider<CloudflareValidator> cloudflareValidatorProvider, Provider<DomainUpdater> domainUpdaterProvider) {
        this.configDaoProvider = configDaoProvider;
        this.cloudflareValidatorProvider = cloudflareValidatorProvider;
        this.domainUpdaterProvider = domainUpdaterProvider;
    }

    public CloudflareApiTokenUpdater get() {
        return CloudflareApiTokenUpdater_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (CloudflareValidator)this.cloudflareValidatorProvider.get(), (DomainUpdater)this.domainUpdaterProvider.get());
    }

    public static CloudflareApiTokenUpdater_Factory create(Provider<ConfigDao> configDaoProvider, Provider<CloudflareValidator> cloudflareValidatorProvider, Provider<DomainUpdater> domainUpdaterProvider) {
        return new CloudflareApiTokenUpdater_Factory(configDaoProvider, cloudflareValidatorProvider, domainUpdaterProvider);
    }

    public static CloudflareApiTokenUpdater newInstance(ConfigDao configDao, CloudflareValidator cloudflareValidator, DomainUpdater domainUpdater) {
        return new CloudflareApiTokenUpdater(configDao, cloudflareValidator, domainUpdater);
    }
}

