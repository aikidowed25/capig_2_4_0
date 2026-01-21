/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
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
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPDomainHandler;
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
public final class GCPDomainHandler_Factory
implements Factory<GCPDomainHandler> {
    private final Provider<GCPCertificateManager> gcpCertificateManagerProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public GCPDomainHandler_Factory(Provider<GCPCertificateManager> gcpCertificateManagerProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider) {
        this.gcpCertificateManagerProvider = gcpCertificateManagerProvider;
        this.configDaoProvider = configDaoProvider;
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public GCPDomainHandler get() {
        return GCPDomainHandler_Factory.newInstance((GCPCertificateManager)this.gcpCertificateManagerProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DNSValidator)this.dnsValidatorProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static GCPDomainHandler_Factory create(Provider<GCPCertificateManager> gcpCertificateManagerProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider) {
        return new GCPDomainHandler_Factory(gcpCertificateManagerProvider, configDaoProvider, dnsValidatorProvider, ingressDomainServiceProvider, tenantDbDaoProvider, openBridgeClientDomainServiceProvider, infraTelemetryPublisherProvider, clusterMetadataProvider, domainHelperProvider);
    }

    public static GCPDomainHandler newInstance(GCPCertificateManager gcpCertificateManager, ConfigDao configDao, DNSValidator dnsValidator, IngressDomainService ingressDomainService, TenantDbDao tenantDbDao, OpenBridgeClientDomainService openBridgeClientDomainService, InfraTelemetryPublisher infraTelemetryPublisher, ClusterMetadata clusterMetadata, DomainHelper domainHelper) {
        return new GCPDomainHandler(gcpCertificateManager, configDao, dnsValidator, ingressDomainService, tenantDbDao, openBridgeClientDomainService, infraTelemetryPublisher, clusterMetadata, domainHelper);
    }
}

