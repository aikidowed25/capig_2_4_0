/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideCertificateManagerFactory
implements Factory<CertificateManager> {
    private final Provider<AWSCertificateManager> awsCertificateManagerProvider;
    private final Provider<AppRunnerCertificateManager> appRunnerCertificateManagerProvider;
    private final Provider<GCPCertificateManager> gcpCertificateManagerProvider;
    private final Provider<NoOpCertificateManager> noOpCertificateManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public PlatformGraphQLModule_ProvideCertificateManagerFactory(Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<AppRunnerCertificateManager> appRunnerCertificateManagerProvider, Provider<GCPCertificateManager> gcpCertificateManagerProvider, Provider<NoOpCertificateManager> noOpCertificateManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.awsCertificateManagerProvider = awsCertificateManagerProvider;
        this.appRunnerCertificateManagerProvider = appRunnerCertificateManagerProvider;
        this.gcpCertificateManagerProvider = gcpCertificateManagerProvider;
        this.noOpCertificateManagerProvider = noOpCertificateManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CertificateManager get() {
        return PlatformGraphQLModule_ProvideCertificateManagerFactory.provideCertificateManager(this.awsCertificateManagerProvider, this.appRunnerCertificateManagerProvider, this.gcpCertificateManagerProvider, this.noOpCertificateManagerProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static PlatformGraphQLModule_ProvideCertificateManagerFactory create(Provider<AWSCertificateManager> awsCertificateManagerProvider, Provider<AppRunnerCertificateManager> appRunnerCertificateManagerProvider, Provider<GCPCertificateManager> gcpCertificateManagerProvider, Provider<NoOpCertificateManager> noOpCertificateManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new PlatformGraphQLModule_ProvideCertificateManagerFactory(awsCertificateManagerProvider, appRunnerCertificateManagerProvider, gcpCertificateManagerProvider, noOpCertificateManagerProvider, clusterMetadataProvider);
    }

    public static CertificateManager provideCertificateManager(Provider<AWSCertificateManager> awsCertificateManager, Provider<AppRunnerCertificateManager> appRunnerCertificateManager, Provider<GCPCertificateManager> gcpCertificateManager, Provider<NoOpCertificateManager> noOpCertificateManager, ClusterMetadata clusterMetadata) {
        return (CertificateManager)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideCertificateManager(awsCertificateManager, appRunnerCertificateManager, gcpCertificateManager, noOpCertificateManager, clusterMetadata));
    }
}

