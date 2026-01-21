/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareApprunnerCertificateHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareApprunnerCertificateHandler_Factory
implements Factory<CloudflareApprunnerCertificateHandler> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<ACMManager> acmManagerProvider;
    private final Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider;
    private final Provider<CloudfrontHandler> cloudfrontHandlerProvider;
    private final Provider<AWSCertificateManager> awsCertificateManagerProvider;
    private final Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider;
    private final Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider;
    private final Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider;

    public CloudflareApprunnerCertificateHandler_Factory(Provider<ConfigDao> configDaoProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<ACMManager> acmManagerProvider, Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider, Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider, Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider) {
        this.configDaoProvider = configDaoProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.acmManagerProvider = acmManagerProvider;
        this.appRunnerDomainHandlerProvider = appRunnerDomainHandlerProvider;
        this.cloudfrontHandlerProvider = cloudfrontHandlerProvider;
        this.awsCertificateManagerProvider = awsCertificateManagerProvider;
        this.cloudflareDnsRecordsCreatorProvider = cloudflareDnsRecordsCreatorProvider;
        this.certificateBootstrapTaskProvider = certificateBootstrapTaskProvider;
        this.cloudflareSnippetCreatorProvider = cloudflareSnippetCreatorProvider;
    }

    public CloudflareApprunnerCertificateHandler get() {
        return CloudflareApprunnerCertificateHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get(), (ACMManager)this.acmManagerProvider.get(), (AppRunnerDomainHandler)this.appRunnerDomainHandlerProvider.get(), (CloudfrontHandler)this.cloudfrontHandlerProvider.get(), (AWSCertificateManager)this.awsCertificateManagerProvider.get(), (CloudflareDnsRecordsCreator)this.cloudflareDnsRecordsCreatorProvider.get(), (CertificateBootstrapTask)this.certificateBootstrapTaskProvider.get(), (CloudflareSnippetCreator)this.cloudflareSnippetCreatorProvider.get());
    }

    public static CloudflareApprunnerCertificateHandler_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<ACMManager> acmManagerProvider, Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider, Provider<CloudfrontHandler> cloudfrontHandlerProvider, Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider, Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider) {
        return new CloudflareApprunnerCertificateHandler_Factory(configDaoProvider, clusterDataServiceProvider, acmManagerProvider, appRunnerDomainHandlerProvider, cloudfrontHandlerProvider, awsCertificateManagerProvider, cloudflareDnsRecordsCreatorProvider, certificateBootstrapTaskProvider, cloudflareSnippetCreatorProvider);
    }

    public static CloudflareApprunnerCertificateHandler newInstance(ConfigDao configDao, ClusterDataService clusterDataService, ACMManager acmManager, AppRunnerDomainHandler appRunnerDomainHandler, CloudfrontHandler cloudfrontHandler, AWSCertificateManager awsCertificateManager, CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, CertificateBootstrapTask certificateBootstrapTask, CloudflareSnippetCreator cloudflareSnippetCreator) {
        return new CloudflareApprunnerCertificateHandler(configDao, clusterDataService, acmManager, appRunnerDomainHandler, cloudfrontHandler, awsCertificateManager, cloudflareDnsRecordsCreator, certificateBootstrapTask, cloudflareSnippetCreator);
    }
}

