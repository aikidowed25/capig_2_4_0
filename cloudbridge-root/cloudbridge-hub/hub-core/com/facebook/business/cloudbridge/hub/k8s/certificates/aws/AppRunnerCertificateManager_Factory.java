/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppRunnerCertificateManager_Factory
implements Factory<AppRunnerCertificateManager> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public AppRunnerCertificateManager_Factory(Provider<ConfigDao> configDaoProvider, Provider<TenantManager> tenantManagerProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.configDaoProvider = configDaoProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.appRunnerDomainHandlerProvider = appRunnerDomainHandlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.flagsProvider = flagsProvider;
    }

    public AppRunnerCertificateManager get() {
        return AppRunnerCertificateManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (AppRunnerDomainHandler)this.appRunnerDomainHandlerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static AppRunnerCertificateManager_Factory create(Provider<ConfigDao> configDaoProvider, Provider<TenantManager> tenantManagerProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new AppRunnerCertificateManager_Factory(configDaoProvider, tenantManagerProvider, openBridgeClientDomainServiceProvider, appRunnerDomainHandlerProvider, clusterMetadataProvider, domainHelperProvider, flagsProvider);
    }

    public static AppRunnerCertificateManager newInstance(ConfigDao configDao, TenantManager tenantManager, OpenBridgeClientDomainService openBridgeClientDomainService, AppRunnerDomainHandler appRunnerDomainHandler, ClusterMetadata clusterMetadata, DomainHelper domainHelper, CloudbridgeFlags flags) {
        return new AppRunnerCertificateManager(configDao, tenantManager, openBridgeClientDomainService, appRunnerDomainHandler, clusterMetadata, domainHelper, flags);
    }
}

