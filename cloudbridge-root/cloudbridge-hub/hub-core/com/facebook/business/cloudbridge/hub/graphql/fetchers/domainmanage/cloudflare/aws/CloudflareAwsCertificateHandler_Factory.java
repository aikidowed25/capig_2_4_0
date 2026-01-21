/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareAwsCertificateHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareAwsCertificateHandler_Factory
implements Factory<CloudflareAwsCertificateHandler> {
    private final Provider<ACMManager> acmManagerProvider;
    private final Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AWSCertificateManager> awsCertificateManagerProvider;
    private final Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider;
    private final Provider<CloudflareDnsRecordsHelper> cloudflareDnsRecordsHelperProvider;

    public CloudflareAwsCertificateHandler_Factory(Provider<ACMManager> acmManagerProvider, Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider, Provider<ConfigDao> configDaoProvider, Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareDnsRecordsHelper> cloudflareDnsRecordsHelperProvider) {
        this.acmManagerProvider = acmManagerProvider;
        this.certificateBootstrapTaskProvider = certificateBootstrapTaskProvider;
        this.configDaoProvider = configDaoProvider;
        this.awsCertificateManagerProvider = awsCertificateManagerProvider;
        this.cloudflareDnsRecordsCreatorProvider = cloudflareDnsRecordsCreatorProvider;
        this.cloudflareDnsRecordsHelperProvider = cloudflareDnsRecordsHelperProvider;
    }

    public CloudflareAwsCertificateHandler get() {
        return CloudflareAwsCertificateHandler_Factory.newInstance((ACMManager)this.acmManagerProvider.get(), (CertificateBootstrapTask)this.certificateBootstrapTaskProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AWSCertificateManager)this.awsCertificateManagerProvider.get(), (CloudflareDnsRecordsCreator)this.cloudflareDnsRecordsCreatorProvider.get(), (CloudflareDnsRecordsHelper)this.cloudflareDnsRecordsHelperProvider.get());
    }

    public static CloudflareAwsCertificateHandler_Factory create(Provider<ACMManager> acmManagerProvider, Provider<CertificateBootstrapTask> certificateBootstrapTaskProvider, Provider<ConfigDao> configDaoProvider, Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareDnsRecordsHelper> cloudflareDnsRecordsHelperProvider) {
        return new CloudflareAwsCertificateHandler_Factory(acmManagerProvider, certificateBootstrapTaskProvider, configDaoProvider, awsCertificateManagerProvider, cloudflareDnsRecordsCreatorProvider, cloudflareDnsRecordsHelperProvider);
    }

    public static CloudflareAwsCertificateHandler newInstance(ACMManager acmManager, CertificateBootstrapTask certificateBootstrapTask, ConfigDao configDao, AWSCertificateManager awsCertificateManager, CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, CloudflareDnsRecordsHelper cloudflareDnsRecordsHelper) {
        return new CloudflareAwsCertificateHandler(acmManager, certificateBootstrapTask, configDao, awsCertificateManager, cloudflareDnsRecordsCreator, cloudflareDnsRecordsHelper);
    }
}

