/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.aws.ALBManager
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.aws.ALBManager;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSCertificateManager_Factory
implements Factory<AWSCertificateManager> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ACMManager> acmManagerProvider;
    private final Provider<ALBManager> albManagerProvider;
    private final Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<WebClient> webClientProvider;
    private final Provider<CloudfrontHandler> cloudfrontHandlerProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public AWSCertificateManager_Factory(Provider<ConfigDao> configDaoProvider, Provider<ACMManager> acmManagerProvider, Provider<ALBManager> albManagerProvider, Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<WebClient> webClientProvider, Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.configDaoProvider = configDaoProvider;
        this.acmManagerProvider = acmManagerProvider;
        this.albManagerProvider = albManagerProvider;
        this.certificateBootstrapTaskProvider = certificateBootstrapTaskProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.webClientProvider = webClientProvider;
        this.cloudfrontHandlerProvider = cloudfrontHandlerProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.flagsProvider = flagsProvider;
    }

    public AWSCertificateManager get() {
        return AWSCertificateManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ACMManager)this.acmManagerProvider.get(), (ALBManager)this.albManagerProvider.get(), (CertificateBootstrapTask)this.certificateBootstrapTaskProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (DNSValidator)this.dnsValidatorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (WebClient)this.webClientProvider.get(), (CloudfrontHandler)this.cloudfrontHandlerProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static AWSCertificateManager_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ACMManager> acmManagerProvider, Provider<ALBManager> albManagerProvider, Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<WebClient> webClientProvider, Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new AWSCertificateManager_Factory(configDaoProvider, acmManagerProvider, albManagerProvider, certificateBootstrapTaskProvider, openBridgeClientDomainServiceProvider, dnsValidatorProvider, clusterMetadataProvider, webClientProvider, cloudfrontHandlerProvider, tenantDbDaoProvider, infraTelemetryPublisherProvider, domainHelperProvider, flagsProvider);
    }

    public static AWSCertificateManager newInstance(ConfigDao configDao, ACMManager acmManager, ALBManager albManager, CertificateBootstrapTask certificateBootstrapTask, OpenBridgeClientDomainService openBridgeClientDomainService, DNSValidator dnsValidator, ClusterMetadata clusterMetadata, WebClient webClient, CloudfrontHandler cloudfrontHandler, TenantDbDao tenantDbDao, InfraTelemetryPublisher infraTelemetryPublisher, DomainHelper domainHelper, CloudbridgeFlags flags) {
        return new AWSCertificateManager(configDao, acmManager, albManager, certificateBootstrapTask, openBridgeClientDomainService, dnsValidator, clusterMetadata, webClient, cloudfrontHandler, tenantDbDao, infraTelemetryPublisher, domainHelper, flags);
    }
}

