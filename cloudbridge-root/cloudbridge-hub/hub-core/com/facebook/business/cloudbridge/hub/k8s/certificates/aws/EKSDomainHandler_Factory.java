/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.aws.ALBManager
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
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
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.aws.ALBManager;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler;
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
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSDomainHandler_Factory
implements Factory<EKSDomainHandler> {
    private final Provider<CloudfrontHandler> cloudfrontHandlerProvider;
    private final Provider<ACMManager> acmManagerProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<ALBManager> albManagerProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<AWSCertificateManager> awsCertificateManagerProvider;
    private final Provider<ElasticLoadBalancingV2Client> elbClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public EKSDomainHandler_Factory(Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<ACMManager> acmManagerProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<ALBManager> albManagerProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<ElasticLoadBalancingV2Client> elbClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<DomainHelper> domainHelperProvider) {
        this.cloudfrontHandlerProvider = cloudfrontHandlerProvider;
        this.acmManagerProvider = acmManagerProvider;
        this.configDaoProvider = configDaoProvider;
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.albManagerProvider = albManagerProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.awsCertificateManagerProvider = awsCertificateManagerProvider;
        this.elbClientProvider = elbClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.flagsProvider = flagsProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public EKSDomainHandler get() {
        return EKSDomainHandler_Factory.newInstance((CloudfrontHandler)this.cloudfrontHandlerProvider.get(), (ACMManager)this.acmManagerProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DNSValidator)this.dnsValidatorProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (ALBManager)this.albManagerProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (AWSCertificateManager)this.awsCertificateManagerProvider.get(), (ElasticLoadBalancingV2Client)this.elbClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static EKSDomainHandler_Factory create(Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<ACMManager> acmManagerProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<ALBManager> albManagerProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<ElasticLoadBalancingV2Client> elbClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<DomainHelper> domainHelperProvider) {
        return new EKSDomainHandler_Factory(cloudfrontHandlerProvider, acmManagerProvider, configDaoProvider, dnsValidatorProvider, tenantDbDaoProvider, openBridgeClientDomainServiceProvider, albManagerProvider, infraTelemetryPublisherProvider, ingressDomainServiceProvider, awsCertificateManagerProvider, elbClientProvider, clusterMetadataProvider, ahpConfigFeaturesProvider, flagsProvider, domainHelperProvider);
    }

    public static EKSDomainHandler newInstance(CloudfrontHandler cloudfrontHandler, ACMManager acmManager, ConfigDao configDao, DNSValidator dnsValidator, TenantDbDao tenantDbDao, OpenBridgeClientDomainService openBridgeClientDomainService, ALBManager albManager, InfraTelemetryPublisher infraTelemetryPublisher, IngressDomainService ingressDomainService, AWSCertificateManager awsCertificateManager, ElasticLoadBalancingV2Client elbClient, ClusterMetadata clusterMetadata, AHPConfigFeatures ahpConfigFeatures, CloudbridgeFlags flags, DomainHelper domainHelper) {
        return new EKSDomainHandler(cloudfrontHandler, acmManager, configDao, dnsValidator, tenantDbDao, openBridgeClientDomainService, albManager, infraTelemetryPublisher, ingressDomainService, awsCertificateManager, elbClient, clusterMetadata, ahpConfigFeatures, flags, domainHelper);
    }
}

