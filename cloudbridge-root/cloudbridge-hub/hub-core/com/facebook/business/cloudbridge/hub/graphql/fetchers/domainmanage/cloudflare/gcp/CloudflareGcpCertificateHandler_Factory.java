/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp.CloudflareGcpCertificateHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareGcpCertificateHandler_Factory
implements Factory<CloudflareGcpCertificateHandler> {
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider;
    private final Provider<CloudflareDnsRecordsHelper> cloudflareDnsRecordsHelperProvider;
    private final Provider<GCPCertificateManager> gcpCertificateManagerProvider;

    public CloudflareGcpCertificateHandler_Factory(Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigDao> configDaoProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareDnsRecordsHelper> cloudflareDnsRecordsHelperProvider, Provider<GCPCertificateManager> gcpCertificateManagerProvider) {
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configDaoProvider = configDaoProvider;
        this.cloudflareDnsRecordsCreatorProvider = cloudflareDnsRecordsCreatorProvider;
        this.cloudflareDnsRecordsHelperProvider = cloudflareDnsRecordsHelperProvider;
        this.gcpCertificateManagerProvider = gcpCertificateManagerProvider;
    }

    public CloudflareGcpCertificateHandler get() {
        return CloudflareGcpCertificateHandler_Factory.newInstance((IngressDomainService)this.ingressDomainServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ConfigDao)this.configDaoProvider.get(), (CloudflareDnsRecordsCreator)this.cloudflareDnsRecordsCreatorProvider.get(), (CloudflareDnsRecordsHelper)this.cloudflareDnsRecordsHelperProvider.get(), (GCPCertificateManager)this.gcpCertificateManagerProvider.get());
    }

    public static CloudflareGcpCertificateHandler_Factory create(Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigDao> configDaoProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareDnsRecordsHelper> cloudflareDnsRecordsHelperProvider, Provider<GCPCertificateManager> gcpCertificateManagerProvider) {
        return new CloudflareGcpCertificateHandler_Factory(ingressDomainServiceProvider, clusterMetadataProvider, configDaoProvider, cloudflareDnsRecordsCreatorProvider, cloudflareDnsRecordsHelperProvider, gcpCertificateManagerProvider);
    }

    public static CloudflareGcpCertificateHandler newInstance(IngressDomainService ingressDomainService, ClusterMetadata clusterMetadata, ConfigDao configDao, CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, CloudflareDnsRecordsHelper cloudflareDnsRecordsHelper, GCPCertificateManager gcpCertificateManager) {
        return new CloudflareGcpCertificateHandler(ingressDomainService, clusterMetadata, configDao, cloudflareDnsRecordsCreator, cloudflareDnsRecordsHelper, gcpCertificateManager);
    }
}

