/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists;

import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.CommonMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.GKEMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.PeakQPSProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp.GCPCloudBuildMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp.GKELoadBalancerMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.CertMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.HelmMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sCertExpireTimeMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sVersionMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodResourceMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.NodeResourceMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GKEMetricsProviderList_Factory
implements Factory<GKEMetricsProviderList> {
    private final Provider<CommonMetricsProviderList> commonMetricsProviderListProvider;
    private final Provider<CertMetricsProvider> certMetricsProvider;
    private final Provider<K8sCertExpireTimeMetricsProvider> k8sCertExpireTimeMetricsProvider;
    private final Provider<K8sVersionMetricsProvider> k8sVersionMetricsProvider;
    private final Provider<PodMetricsProvider> podMetricsProvider;
    private final Provider<PodResourceMetricsProvider> podResourceMetricsProvider;
    private final Provider<NodeResourceMetricsProvider> nodeResourceMetricsProvider;
    private final Provider<GCPCloudBuildMetricsProvider> cloudBuildMetricsProvider;
    private final Provider<PeakQPSProvider> peakQPSProvider;
    private final Provider<GKELoadBalancerMetricsProvider> gkeLoadBalancerMetricsProvider;
    private final Provider<HelmMetricsProvider> helmMetricsProvider;

    public GKEMetricsProviderList_Factory(Provider<CommonMetricsProviderList> commonMetricsProviderListProvider, Provider<CertMetricsProvider> certMetricsProvider, Provider<K8sCertExpireTimeMetricsProvider> k8sCertExpireTimeMetricsProvider, Provider<K8sVersionMetricsProvider> k8sVersionMetricsProvider, Provider<PodMetricsProvider> podMetricsProvider, Provider<PodResourceMetricsProvider> podResourceMetricsProvider, Provider<NodeResourceMetricsProvider> nodeResourceMetricsProvider, Provider<GCPCloudBuildMetricsProvider> cloudBuildMetricsProvider, Provider<PeakQPSProvider> peakQPSProvider, Provider<GKELoadBalancerMetricsProvider> gkeLoadBalancerMetricsProvider, Provider<HelmMetricsProvider> helmMetricsProvider) {
        this.commonMetricsProviderListProvider = commonMetricsProviderListProvider;
        this.certMetricsProvider = certMetricsProvider;
        this.k8sCertExpireTimeMetricsProvider = k8sCertExpireTimeMetricsProvider;
        this.k8sVersionMetricsProvider = k8sVersionMetricsProvider;
        this.podMetricsProvider = podMetricsProvider;
        this.podResourceMetricsProvider = podResourceMetricsProvider;
        this.nodeResourceMetricsProvider = nodeResourceMetricsProvider;
        this.cloudBuildMetricsProvider = cloudBuildMetricsProvider;
        this.peakQPSProvider = peakQPSProvider;
        this.gkeLoadBalancerMetricsProvider = gkeLoadBalancerMetricsProvider;
        this.helmMetricsProvider = helmMetricsProvider;
    }

    public GKEMetricsProviderList get() {
        return GKEMetricsProviderList_Factory.newInstance((CommonMetricsProviderList)this.commonMetricsProviderListProvider.get(), (CertMetricsProvider)this.certMetricsProvider.get(), (K8sCertExpireTimeMetricsProvider)this.k8sCertExpireTimeMetricsProvider.get(), (K8sVersionMetricsProvider)this.k8sVersionMetricsProvider.get(), (PodMetricsProvider)this.podMetricsProvider.get(), (PodResourceMetricsProvider)this.podResourceMetricsProvider.get(), (NodeResourceMetricsProvider)this.nodeResourceMetricsProvider.get(), (GCPCloudBuildMetricsProvider)this.cloudBuildMetricsProvider.get(), (PeakQPSProvider)this.peakQPSProvider.get(), (GKELoadBalancerMetricsProvider)this.gkeLoadBalancerMetricsProvider.get(), (HelmMetricsProvider)this.helmMetricsProvider.get());
    }

    public static GKEMetricsProviderList_Factory create(Provider<CommonMetricsProviderList> commonMetricsProviderListProvider, Provider<CertMetricsProvider> certMetricsProvider, Provider<K8sCertExpireTimeMetricsProvider> k8sCertExpireTimeMetricsProvider, Provider<K8sVersionMetricsProvider> k8sVersionMetricsProvider, Provider<PodMetricsProvider> podMetricsProvider, Provider<PodResourceMetricsProvider> podResourceMetricsProvider, Provider<NodeResourceMetricsProvider> nodeResourceMetricsProvider, Provider<GCPCloudBuildMetricsProvider> cloudBuildMetricsProvider, Provider<PeakQPSProvider> peakQPSProvider, Provider<GKELoadBalancerMetricsProvider> gkeLoadBalancerMetricsProvider, Provider<HelmMetricsProvider> helmMetricsProvider) {
        return new GKEMetricsProviderList_Factory(commonMetricsProviderListProvider, certMetricsProvider, k8sCertExpireTimeMetricsProvider, k8sVersionMetricsProvider, podMetricsProvider, podResourceMetricsProvider, nodeResourceMetricsProvider, cloudBuildMetricsProvider, peakQPSProvider, gkeLoadBalancerMetricsProvider, helmMetricsProvider);
    }

    public static GKEMetricsProviderList newInstance(CommonMetricsProviderList commonMetricsProviderList, CertMetricsProvider certMetricsProvider, K8sCertExpireTimeMetricsProvider k8sCertExpireTimeMetricsProvider, K8sVersionMetricsProvider k8sVersionMetricsProvider, PodMetricsProvider podMetricsProvider, PodResourceMetricsProvider podResourceMetricsProvider, NodeResourceMetricsProvider nodeResourceMetricsProvider, GCPCloudBuildMetricsProvider cloudBuildMetricsProvider, PeakQPSProvider peakQPSProvider, GKELoadBalancerMetricsProvider gkeLoadBalancerMetricsProvider, HelmMetricsProvider helmMetricsProvider) {
        return new GKEMetricsProviderList(commonMetricsProviderList, certMetricsProvider, k8sCertExpireTimeMetricsProvider, k8sVersionMetricsProvider, podMetricsProvider, podResourceMetricsProvider, nodeResourceMetricsProvider, cloudBuildMetricsProvider, peakQPSProvider, gkeLoadBalancerMetricsProvider, helmMetricsProvider);
    }
}

