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

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainManagementHandler_Factory
implements Factory<DomainManagementHandler> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<CloudflareEncryptionProcessor> cloudflareEncryptionProcessorProvider;
    private final Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider;
    private final Provider<ExternalCertificateHandler> externalCertificateHandlerProvider;

    public DomainManagementHandler_Factory(Provider<ConfigDao> configDaoProvider, Provider<CloudflareEncryptionProcessor> cloudflareEncryptionProcessorProvider, Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider, Provider<ExternalCertificateHandler> externalCertificateHandlerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.cloudflareEncryptionProcessorProvider = cloudflareEncryptionProcessorProvider;
        this.cloudflareFallbackDomainCreatorProvider = cloudflareFallbackDomainCreatorProvider;
        this.externalCertificateHandlerProvider = externalCertificateHandlerProvider;
    }

    public DomainManagementHandler get() {
        return DomainManagementHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (CloudflareEncryptionProcessor)this.cloudflareEncryptionProcessorProvider.get(), (CloudflareFallbackDomainCreator)this.cloudflareFallbackDomainCreatorProvider.get(), (ExternalCertificateHandler)this.externalCertificateHandlerProvider.get());
    }

    public static DomainManagementHandler_Factory create(Provider<ConfigDao> configDaoProvider, Provider<CloudflareEncryptionProcessor> cloudflareEncryptionProcessorProvider, Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider, Provider<ExternalCertificateHandler> externalCertificateHandlerProvider) {
        return new DomainManagementHandler_Factory(configDaoProvider, cloudflareEncryptionProcessorProvider, cloudflareFallbackDomainCreatorProvider, externalCertificateHandlerProvider);
    }

    public static DomainManagementHandler newInstance(ConfigDao configDao, CloudflareEncryptionProcessor cloudflareEncryptionProcessor, CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator, ExternalCertificateHandler externalCertificateHandler) {
        return new DomainManagementHandler(configDao, cloudflareEncryptionProcessor, cloudflareFallbackDomainCreator, externalCertificateHandler);
    }
}

