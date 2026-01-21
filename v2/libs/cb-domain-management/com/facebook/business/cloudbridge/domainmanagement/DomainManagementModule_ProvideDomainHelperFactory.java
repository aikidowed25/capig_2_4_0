/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.domainmanagement;

import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule;
import com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.gcp.GCPDomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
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
public final class DomainManagementModule_ProvideDomainHelperFactory
implements Factory<DomainHelper> {
    private final DomainManagementModule module;
    private final Provider<ALBDomainServiceImpl> albDomainServiceImplProvider;
    private final Provider<NLBDomainServiceImpl> nlbDomainServiceImplProvider;
    private final Provider<GCPDomainHelper> gcpDomainHelperProvider;
    private final Provider<LCSDomainServiceImpl> lcsDomainServiceImplProvider;
    private final Provider<NoOpDomainHelper> noOpDomainHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;

    public DomainManagementModule_ProvideDomainHelperFactory(DomainManagementModule module, Provider<ALBDomainServiceImpl> albDomainServiceImplProvider, Provider<NLBDomainServiceImpl> nlbDomainServiceImplProvider, Provider<GCPDomainHelper> gcpDomainHelperProvider, Provider<LCSDomainServiceImpl> lcsDomainServiceImplProvider, Provider<NoOpDomainHelper> noOpDomainHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        this.module = module;
        this.albDomainServiceImplProvider = albDomainServiceImplProvider;
        this.nlbDomainServiceImplProvider = nlbDomainServiceImplProvider;
        this.gcpDomainHelperProvider = gcpDomainHelperProvider;
        this.lcsDomainServiceImplProvider = lcsDomainServiceImplProvider;
        this.noOpDomainHelperProvider = noOpDomainHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
    }

    public DomainHelper get() {
        return DomainManagementModule_ProvideDomainHelperFactory.provideDomainHelper(this.module, this.albDomainServiceImplProvider, this.nlbDomainServiceImplProvider, this.gcpDomainHelperProvider, this.lcsDomainServiceImplProvider, this.noOpDomainHelperProvider, (ClusterMetadata)this.clusterMetadataProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get());
    }

    public static DomainManagementModule_ProvideDomainHelperFactory create(DomainManagementModule module, Provider<ALBDomainServiceImpl> albDomainServiceImplProvider, Provider<NLBDomainServiceImpl> nlbDomainServiceImplProvider, Provider<GCPDomainHelper> gcpDomainHelperProvider, Provider<LCSDomainServiceImpl> lcsDomainServiceImplProvider, Provider<NoOpDomainHelper> noOpDomainHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        return new DomainManagementModule_ProvideDomainHelperFactory(module, albDomainServiceImplProvider, nlbDomainServiceImplProvider, gcpDomainHelperProvider, lcsDomainServiceImplProvider, noOpDomainHelperProvider, clusterMetadataProvider, ingressDomainServiceProvider);
    }

    public static DomainHelper provideDomainHelper(DomainManagementModule instance, Provider<ALBDomainServiceImpl> albDomainServiceImpl, Provider<NLBDomainServiceImpl> nlbDomainServiceImpl, Provider<GCPDomainHelper> gcpDomainHelper, Provider<LCSDomainServiceImpl> lcsDomainServiceImpl, Provider<NoOpDomainHelper> noOpDomainHelper, ClusterMetadata clusterMetadata, IngressDomainService ingressDomainService) {
        return (DomainHelper)Preconditions.checkNotNullFromProvides((Object)instance.provideDomainHelper(albDomainServiceImpl, nlbDomainServiceImpl, gcpDomainHelper, lcsDomainServiceImpl, noOpDomainHelper, clusterMetadata, ingressDomainService));
    }
}

