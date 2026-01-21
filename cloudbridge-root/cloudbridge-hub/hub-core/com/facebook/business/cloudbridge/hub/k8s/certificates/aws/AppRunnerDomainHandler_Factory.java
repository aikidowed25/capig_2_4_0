/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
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
 *  software.amazon.awssdk.services.apprunner.AppRunnerClient
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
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
import software.amazon.awssdk.services.apprunner.AppRunnerClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppRunnerDomainHandler_Factory
implements Factory<AppRunnerDomainHandler> {
    private final Provider<CloudfrontHandler> cloudfrontHandlerProvider;
    private final Provider<ACMManager> acmManagerProvider;
    private final Provider<EKSDomainHandler> eksDomainHandlerProvider;
    private final Provider<AppRunnerClient> appRunnerClientProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider;
    private final Provider<WebClient> webClientProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public AppRunnerDomainHandler_Factory(Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<ACMManager> acmManagerProvider, Provider<EKSDomainHandler> eksDomainHandlerProvider, Provider<AppRunnerClient> appRunnerClientProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<TenantManager> tenantManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider, Provider<WebClient> webClientProvider, Provider<DomainHelper> domainHelperProvider) {
        this.cloudfrontHandlerProvider = cloudfrontHandlerProvider;
        this.acmManagerProvider = acmManagerProvider;
        this.eksDomainHandlerProvider = eksDomainHandlerProvider;
        this.appRunnerClientProvider = appRunnerClientProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.configDaoProvider = configDaoProvider;
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.cloudflareSnippetCreatorProvider = cloudflareSnippetCreatorProvider;
        this.webClientProvider = webClientProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public AppRunnerDomainHandler get() {
        return AppRunnerDomainHandler_Factory.newInstance((CloudfrontHandler)this.cloudfrontHandlerProvider.get(), (ACMManager)this.acmManagerProvider.get(), (EKSDomainHandler)this.eksDomainHandlerProvider.get(), (AppRunnerClient)this.appRunnerClientProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DNSValidator)this.dnsValidatorProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get(), (CloudflareSnippetCreator)this.cloudflareSnippetCreatorProvider.get(), (WebClient)this.webClientProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static AppRunnerDomainHandler_Factory create(Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<ACMManager> acmManagerProvider, Provider<EKSDomainHandler> eksDomainHandlerProvider, Provider<AppRunnerClient> appRunnerClientProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<ConfigDao> configDaoProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<TenantManager> tenantManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider, Provider<WebClient> webClientProvider, Provider<DomainHelper> domainHelperProvider) {
        return new AppRunnerDomainHandler_Factory(cloudfrontHandlerProvider, acmManagerProvider, eksDomainHandlerProvider, appRunnerClientProvider, openBridgeClientDomainServiceProvider, infraTelemetryPublisherProvider, configDaoProvider, dnsValidatorProvider, tenantManagerProvider, clusterMetadataProvider, clusterDataServiceProvider, cloudflareSnippetCreatorProvider, webClientProvider, domainHelperProvider);
    }

    public static AppRunnerDomainHandler newInstance(CloudfrontHandler cloudfrontHandler, ACMManager acmManager, EKSDomainHandler eksDomainHandler, AppRunnerClient appRunnerClient, OpenBridgeClientDomainService openBridgeClientDomainService, InfraTelemetryPublisher infraTelemetryPublisher, ConfigDao configDao, DNSValidator dnsValidator, TenantManager tenantManager, ClusterMetadata clusterMetadata, ClusterDataService clusterDataService, CloudflareSnippetCreator cloudflareSnippetCreator, WebClient webClient, DomainHelper domainHelper) {
        return new AppRunnerDomainHandler(cloudfrontHandler, acmManager, eksDomainHandler, appRunnerClient, openBridgeClientDomainService, infraTelemetryPublisher, configDao, dnsValidator, tenantManager, clusterMetadata, clusterDataService, cloudflareSnippetCreator, webClient, domainHelper);
    }
}

