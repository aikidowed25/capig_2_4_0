/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.gcp;

import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCloudRunManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GCPCertificateManager_Factory
implements Factory<GCPCertificateManager> {
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<GCPCloudRunManager> gcpCloudrunManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public GCPCertificateManager_Factory(Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<GCPCloudRunManager> gcpCloudrunManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.gcpCloudrunManagerProvider = gcpCloudrunManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.flagsProvider = flagsProvider;
    }

    public GCPCertificateManager get() {
        return GCPCertificateManager_Factory.newInstance((IngressDomainService)this.ingressDomainServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DNSValidator)this.dnsValidatorProvider.get(), (GCPCloudRunManager)this.gcpCloudrunManagerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static GCPCertificateManager_Factory create(Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<GCPCloudRunManager> gcpCloudrunManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new GCPCertificateManager_Factory(ingressDomainServiceProvider, configDaoProvider, dnsValidatorProvider, gcpCloudrunManagerProvider, clusterMetadataProvider, domainHelperProvider, openBridgeClientDomainServiceProvider, tenantDbDaoProvider, infraTelemetryPublisherProvider, flagsProvider);
    }

    public static GCPCertificateManager newInstance(IngressDomainService ingressDomainService, ConfigDao configDao, DNSValidator dnsValidator, GCPCloudRunManager gcpCloudrunManager, ClusterMetadata clusterMetadata, DomainHelper domainHelper, OpenBridgeClientDomainService openBridgeClientDomainService, TenantDbDao tenantDbDao, InfraTelemetryPublisher infraTelemetryPublisher, CloudbridgeFlags flags) {
        return new GCPCertificateManager(ingressDomainService, configDao, dnsValidator, gcpCloudrunManager, clusterMetadata, domainHelper, openBridgeClientDomainService, tenantDbDao, infraTelemetryPublisher, flags);
    }
}

