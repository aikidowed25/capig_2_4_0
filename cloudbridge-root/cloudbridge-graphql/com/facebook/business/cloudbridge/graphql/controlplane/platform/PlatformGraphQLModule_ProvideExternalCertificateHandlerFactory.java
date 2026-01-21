/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.NoOpCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareApprunnerCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareAwsCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp.CloudflareGcpCertificateHandler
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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.NoOpCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareApprunnerCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareAwsCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp.CloudflareGcpCertificateHandler;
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
public final class PlatformGraphQLModule_ProvideExternalCertificateHandlerFactory
implements Factory<ExternalCertificateHandler> {
    private final Provider<CloudflareAwsCertificateHandler> cloudflareAwsCertificateHandlerProvider;
    private final Provider<CloudflareApprunnerCertificateHandler> cloudflareApprunnerCertificateHandlerProvider;
    private final Provider<CloudflareGcpCertificateHandler> cloudflareGcpCertificateHandlerProvider;
    private final Provider<NoOpCertificateHandler> noOpCertificateHandlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public PlatformGraphQLModule_ProvideExternalCertificateHandlerFactory(Provider<CloudflareAwsCertificateHandler> cloudflareAwsCertificateHandlerProvider, Provider<CloudflareApprunnerCertificateHandler> cloudflareApprunnerCertificateHandlerProvider, Provider<CloudflareGcpCertificateHandler> cloudflareGcpCertificateHandlerProvider, Provider<NoOpCertificateHandler> noOpCertificateHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.cloudflareAwsCertificateHandlerProvider = cloudflareAwsCertificateHandlerProvider;
        this.cloudflareApprunnerCertificateHandlerProvider = cloudflareApprunnerCertificateHandlerProvider;
        this.cloudflareGcpCertificateHandlerProvider = cloudflareGcpCertificateHandlerProvider;
        this.noOpCertificateHandlerProvider = noOpCertificateHandlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ExternalCertificateHandler get() {
        return PlatformGraphQLModule_ProvideExternalCertificateHandlerFactory.provideExternalCertificateHandler(this.cloudflareAwsCertificateHandlerProvider, this.cloudflareApprunnerCertificateHandlerProvider, this.cloudflareGcpCertificateHandlerProvider, this.noOpCertificateHandlerProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static PlatformGraphQLModule_ProvideExternalCertificateHandlerFactory create(Provider<CloudflareAwsCertificateHandler> cloudflareAwsCertificateHandlerProvider, Provider<CloudflareApprunnerCertificateHandler> cloudflareApprunnerCertificateHandlerProvider, Provider<CloudflareGcpCertificateHandler> cloudflareGcpCertificateHandlerProvider, Provider<NoOpCertificateHandler> noOpCertificateHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new PlatformGraphQLModule_ProvideExternalCertificateHandlerFactory(cloudflareAwsCertificateHandlerProvider, cloudflareApprunnerCertificateHandlerProvider, cloudflareGcpCertificateHandlerProvider, noOpCertificateHandlerProvider, clusterMetadataProvider);
    }

    public static ExternalCertificateHandler provideExternalCertificateHandler(Provider<CloudflareAwsCertificateHandler> cloudflareAwsCertificateHandler, Provider<CloudflareApprunnerCertificateHandler> cloudflareApprunnerCertificateHandler, Provider<CloudflareGcpCertificateHandler> cloudflareGcpCertificateHandler, Provider<NoOpCertificateHandler> noOpCertificateHandler, ClusterMetadata clusterMetadata) {
        return (ExternalCertificateHandler)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideExternalCertificateHandler(cloudflareAwsCertificateHandler, cloudflareApprunnerCertificateHandler, cloudflareGcpCertificateHandler, noOpCertificateHandler, clusterMetadata));
    }
}

