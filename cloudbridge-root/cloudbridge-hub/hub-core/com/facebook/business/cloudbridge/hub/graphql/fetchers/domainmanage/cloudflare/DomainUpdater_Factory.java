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

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SuggestedDomainsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainUpdater_Factory
implements Factory<DomainUpdater> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<SuggestedDomainsQuery> suggestedDomainsQueryProvider;
    private final Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider;
    private final Provider<CloudflareEncryptionProcessor> encryptionProcessorProvider;
    private final Provider<DomainHandler> domainHandlerProvider;

    public DomainUpdater_Factory(Provider<ConfigDao> configDaoProvider, Provider<SuggestedDomainsQuery> suggestedDomainsQueryProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareEncryptionProcessor> encryptionProcessorProvider, Provider<DomainHandler> domainHandlerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.suggestedDomainsQueryProvider = suggestedDomainsQueryProvider;
        this.cloudflareDnsRecordsCreatorProvider = cloudflareDnsRecordsCreatorProvider;
        this.encryptionProcessorProvider = encryptionProcessorProvider;
        this.domainHandlerProvider = domainHandlerProvider;
    }

    public DomainUpdater get() {
        return DomainUpdater_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (SuggestedDomainsQuery)this.suggestedDomainsQueryProvider.get(), (CloudflareDnsRecordsCreator)this.cloudflareDnsRecordsCreatorProvider.get(), (CloudflareEncryptionProcessor)this.encryptionProcessorProvider.get(), (DomainHandler)this.domainHandlerProvider.get());
    }

    public static DomainUpdater_Factory create(Provider<ConfigDao> configDaoProvider, Provider<SuggestedDomainsQuery> suggestedDomainsQueryProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareEncryptionProcessor> encryptionProcessorProvider, Provider<DomainHandler> domainHandlerProvider) {
        return new DomainUpdater_Factory(configDaoProvider, suggestedDomainsQueryProvider, cloudflareDnsRecordsCreatorProvider, encryptionProcessorProvider, domainHandlerProvider);
    }

    public static DomainUpdater newInstance(ConfigDao configDao, SuggestedDomainsQuery suggestedDomainsQuery, CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, CloudflareEncryptionProcessor encryptionProcessor, DomainHandler domainHandler) {
        return new DomainUpdater(configDao, suggestedDomainsQuery, cloudflareDnsRecordsCreator, encryptionProcessor, domainHandler);
    }
}

