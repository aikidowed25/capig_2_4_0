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
package com.facebook.business.cloudbridge.hub.web.domain;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainSetupChangeDetector;
import com.facebook.business.cloudbridge.hub.web.domain.CloudFlareDomainSetupChangeDetectorService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudFlareDomainSetupChangeDetectorService_Factory
implements Factory<CloudFlareDomainSetupChangeDetectorService> {
    private final Provider<DomainSetupChangeDetector> domainSetupChangeDetectorProvider;
    private final Provider<DomainManagementHandler> domainManagementHandlerProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public CloudFlareDomainSetupChangeDetectorService_Factory(Provider<DomainSetupChangeDetector> domainSetupChangeDetectorProvider, Provider<DomainManagementHandler> domainManagementHandlerProvider, Provider<ConfigDao> configDaoProvider) {
        this.domainSetupChangeDetectorProvider = domainSetupChangeDetectorProvider;
        this.domainManagementHandlerProvider = domainManagementHandlerProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public CloudFlareDomainSetupChangeDetectorService get() {
        return CloudFlareDomainSetupChangeDetectorService_Factory.newInstance((DomainSetupChangeDetector)this.domainSetupChangeDetectorProvider.get(), (DomainManagementHandler)this.domainManagementHandlerProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static CloudFlareDomainSetupChangeDetectorService_Factory create(Provider<DomainSetupChangeDetector> domainSetupChangeDetectorProvider, Provider<DomainManagementHandler> domainManagementHandlerProvider, Provider<ConfigDao> configDaoProvider) {
        return new CloudFlareDomainSetupChangeDetectorService_Factory(domainSetupChangeDetectorProvider, domainManagementHandlerProvider, configDaoProvider);
    }

    public static CloudFlareDomainSetupChangeDetectorService newInstance(DomainSetupChangeDetector domainSetupChangeDetector, DomainManagementHandler domainManagementHandler, ConfigDao configDao) {
        return new CloudFlareDomainSetupChangeDetectorService(domainSetupChangeDetector, domainManagementHandler, configDao);
    }
}

