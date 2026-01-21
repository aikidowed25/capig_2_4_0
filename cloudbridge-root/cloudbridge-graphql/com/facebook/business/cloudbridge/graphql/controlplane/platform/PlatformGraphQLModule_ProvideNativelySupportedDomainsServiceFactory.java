/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpNativelySupportedDomainsService
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSNativelySupportedDomainsService
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpNativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSNativelySupportedDomainsService;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideNativelySupportedDomainsServiceFactory
implements Factory<NativelySupportedDomainsService> {
    private final Provider<EKSNativelySupportedDomainsService> eksNativelySupportedDomainsServiceProvider;
    private final Provider<NoOpNativelySupportedDomainsService> noOpNativelySupportedDomainsServiceProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;

    public PlatformGraphQLModule_ProvideNativelySupportedDomainsServiceFactory(Provider<EKSNativelySupportedDomainsService> eksNativelySupportedDomainsServiceProvider, Provider<NoOpNativelySupportedDomainsService> noOpNativelySupportedDomainsServiceProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        this.eksNativelySupportedDomainsServiceProvider = eksNativelySupportedDomainsServiceProvider;
        this.noOpNativelySupportedDomainsServiceProvider = noOpNativelySupportedDomainsServiceProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
    }

    public NativelySupportedDomainsService get() {
        return PlatformGraphQLModule_ProvideNativelySupportedDomainsServiceFactory.provideNativelySupportedDomainsService(this.eksNativelySupportedDomainsServiceProvider, this.noOpNativelySupportedDomainsServiceProvider, (IngressDomainService)this.ingressDomainServiceProvider.get());
    }

    public static PlatformGraphQLModule_ProvideNativelySupportedDomainsServiceFactory create(Provider<EKSNativelySupportedDomainsService> eksNativelySupportedDomainsServiceProvider, Provider<NoOpNativelySupportedDomainsService> noOpNativelySupportedDomainsServiceProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        return new PlatformGraphQLModule_ProvideNativelySupportedDomainsServiceFactory(eksNativelySupportedDomainsServiceProvider, noOpNativelySupportedDomainsServiceProvider, ingressDomainServiceProvider);
    }

    public static NativelySupportedDomainsService provideNativelySupportedDomainsService(Provider<EKSNativelySupportedDomainsService> eksNativelySupportedDomainsService, Provider<NoOpNativelySupportedDomainsService> noOpNativelySupportedDomainsService, IngressDomainService ingressDomainService) {
        return (NativelySupportedDomainsService)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideNativelySupportedDomainsService(eksNativelySupportedDomainsService, noOpNativelySupportedDomainsService, ingressDomainService));
    }
}

