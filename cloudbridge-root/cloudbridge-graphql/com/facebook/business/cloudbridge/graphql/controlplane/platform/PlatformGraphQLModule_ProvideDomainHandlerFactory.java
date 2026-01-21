/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.NoOpDomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPDomainHandler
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
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.NoOpDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPDomainHandler;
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
public final class PlatformGraphQLModule_ProvideDomainHandlerFactory
implements Factory<DomainHandler> {
    private final Provider<EKSDomainHandler> eksDomainHandlerProvider;
    private final Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider;
    private final Provider<GCPDomainHandler> gcpDomainHandlerProvider;
    private final Provider<NoOpDomainHandler> noOpDomainHandlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public PlatformGraphQLModule_ProvideDomainHandlerFactory(Provider<EKSDomainHandler> eksDomainHandlerProvider, Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider, Provider<GCPDomainHandler> gcpDomainHandlerProvider, Provider<NoOpDomainHandler> noOpDomainHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.eksDomainHandlerProvider = eksDomainHandlerProvider;
        this.appRunnerDomainHandlerProvider = appRunnerDomainHandlerProvider;
        this.gcpDomainHandlerProvider = gcpDomainHandlerProvider;
        this.noOpDomainHandlerProvider = noOpDomainHandlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public DomainHandler get() {
        return PlatformGraphQLModule_ProvideDomainHandlerFactory.provideDomainHandler(this.eksDomainHandlerProvider, this.appRunnerDomainHandlerProvider, this.gcpDomainHandlerProvider, this.noOpDomainHandlerProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static PlatformGraphQLModule_ProvideDomainHandlerFactory create(Provider<EKSDomainHandler> eksDomainHandlerProvider, Provider<AppRunnerDomainHandler> appRunnerDomainHandlerProvider, Provider<GCPDomainHandler> gcpDomainHandlerProvider, Provider<NoOpDomainHandler> noOpDomainHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new PlatformGraphQLModule_ProvideDomainHandlerFactory(eksDomainHandlerProvider, appRunnerDomainHandlerProvider, gcpDomainHandlerProvider, noOpDomainHandlerProvider, clusterMetadataProvider);
    }

    public static DomainHandler provideDomainHandler(Provider<EKSDomainHandler> eksDomainHandler, Provider<AppRunnerDomainHandler> appRunnerDomainHandler, Provider<GCPDomainHandler> gcpDomainHandler, Provider<NoOpDomainHandler> noOpDomainHandler, ClusterMetadata clusterMetadata) {
        return (DomainHandler)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideDomainHandler(eksDomainHandler, appRunnerDomainHandler, gcpDomainHandler, noOpDomainHandler, clusterMetadata));
    }
}

