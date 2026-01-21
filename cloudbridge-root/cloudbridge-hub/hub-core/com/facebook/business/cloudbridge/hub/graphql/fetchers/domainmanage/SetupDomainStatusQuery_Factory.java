/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SetupDomainStatusQuery;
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
public final class SetupDomainStatusQuery_Factory
implements Factory<SetupDomainStatusQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<CloudflareEncryptionProcessor> encryptionProcessorProvider;
    private final Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider;
    private final Provider<DomainManagementHandler> domainManagementHandlerProvider;
    private final Provider<ExternalCertificateHandler> externalCertificateHandlerProvider;

    public SetupDomainStatusQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<CloudflareEncryptionProcessor> encryptionProcessorProvider, Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider, Provider<DomainManagementHandler> domainManagementHandlerProvider, Provider<ExternalCertificateHandler> externalCertificateHandlerProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.encryptionProcessorProvider = encryptionProcessorProvider;
        this.cloudflareFallbackDomainCreatorProvider = cloudflareFallbackDomainCreatorProvider;
        this.domainManagementHandlerProvider = domainManagementHandlerProvider;
        this.externalCertificateHandlerProvider = externalCertificateHandlerProvider;
    }

    public SetupDomainStatusQuery get() {
        return SetupDomainStatusQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (CloudflareEncryptionProcessor)this.encryptionProcessorProvider.get(), (CloudflareFallbackDomainCreator)this.cloudflareFallbackDomainCreatorProvider.get(), (DomainManagementHandler)this.domainManagementHandlerProvider.get(), (ExternalCertificateHandler)this.externalCertificateHandlerProvider.get());
    }

    public static SetupDomainStatusQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<CloudflareEncryptionProcessor> encryptionProcessorProvider, Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider, Provider<DomainManagementHandler> domainManagementHandlerProvider, Provider<ExternalCertificateHandler> externalCertificateHandlerProvider) {
        return new SetupDomainStatusQuery_Factory(scopesProvider, configDaoProvider, encryptionProcessorProvider, cloudflareFallbackDomainCreatorProvider, domainManagementHandlerProvider, externalCertificateHandlerProvider);
    }

    public static SetupDomainStatusQuery newInstance(CloudBridgeScopes scopes, ConfigDao configDao, CloudflareEncryptionProcessor encryptionProcessor, CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator, DomainManagementHandler domainManagementHandler, ExternalCertificateHandler externalCertificateHandler) {
        return new SetupDomainStatusQuery(scopes, configDao, encryptionProcessor, cloudflareFallbackDomainCreator, domainManagementHandler, externalCertificateHandler);
    }
}

