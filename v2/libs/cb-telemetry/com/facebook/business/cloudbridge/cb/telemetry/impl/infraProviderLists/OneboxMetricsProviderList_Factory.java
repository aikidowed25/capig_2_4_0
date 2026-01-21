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
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.OneboxMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.CertMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sCertExpireTimeMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sVersionMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodResourceMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.HostTypeMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.NodeResourceMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OneboxMetricsProviderList_Factory
implements Factory<OneboxMetricsProviderList> {
    private final Provider<CommonMetricsProviderList> commonMetricsProviderListProvider;
    private final Provider<CertMetricsProvider> certMetricsProvider;
    private final Provider<K8sCertExpireTimeMetricsProvider> k8sCertExpireTimeMetricsProvider;
    private final Provider<K8sVersionMetricsProvider> k8sVersionMetricsProvider;
    private final Provider<PodMetricsProvider> podMetricsProvider;
    private final Provider<PodResourceMetricsProvider> podResourceMetricsProvider;
    private final Provider<NodeResourceMetricsProvider> nodeResourceMetricsProvider;
    private final Provider<HostTypeMetricsProvider> hostTypeMetricsProvider;

    public OneboxMetricsProviderList_Factory(Provider<CommonMetricsProviderList> commonMetricsProviderListProvider, Provider<CertMetricsProvider> certMetricsProvider, Provider<K8sCertExpireTimeMetricsProvider> k8sCertExpireTimeMetricsProvider, Provider<K8sVersionMetricsProvider> k8sVersionMetricsProvider, Provider<PodMetricsProvider> podMetricsProvider, Provider<PodResourceMetricsProvider> podResourceMetricsProvider, Provider<NodeResourceMetricsProvider> nodeResourceMetricsProvider, Provider<HostTypeMetricsProvider> hostTypeMetricsProvider) {
        this.commonMetricsProviderListProvider = commonMetricsProviderListProvider;
        this.certMetricsProvider = certMetricsProvider;
        this.k8sCertExpireTimeMetricsProvider = k8sCertExpireTimeMetricsProvider;
        this.k8sVersionMetricsProvider = k8sVersionMetricsProvider;
        this.podMetricsProvider = podMetricsProvider;
        this.podResourceMetricsProvider = podResourceMetricsProvider;
        this.nodeResourceMetricsProvider = nodeResourceMetricsProvider;
        this.hostTypeMetricsProvider = hostTypeMetricsProvider;
    }

    public OneboxMetricsProviderList get() {
        return OneboxMetricsProviderList_Factory.newInstance((CommonMetricsProviderList)this.commonMetricsProviderListProvider.get(), (CertMetricsProvider)this.certMetricsProvider.get(), (K8sCertExpireTimeMetricsProvider)this.k8sCertExpireTimeMetricsProvider.get(), (K8sVersionMetricsProvider)this.k8sVersionMetricsProvider.get(), (PodMetricsProvider)this.podMetricsProvider.get(), (PodResourceMetricsProvider)this.podResourceMetricsProvider.get(), (NodeResourceMetricsProvider)this.nodeResourceMetricsProvider.get(), (HostTypeMetricsProvider)this.hostTypeMetricsProvider.get());
    }

    public static OneboxMetricsProviderList_Factory create(Provider<CommonMetricsProviderList> commonMetricsProviderListProvider, Provider<CertMetricsProvider> certMetricsProvider, Provider<K8sCertExpireTimeMetricsProvider> k8sCertExpireTimeMetricsProvider, Provider<K8sVersionMetricsProvider> k8sVersionMetricsProvider, Provider<PodMetricsProvider> podMetricsProvider, Provider<PodResourceMetricsProvider> podResourceMetricsProvider, Provider<NodeResourceMetricsProvider> nodeResourceMetricsProvider, Provider<HostTypeMetricsProvider> hostTypeMetricsProvider) {
        return new OneboxMetricsProviderList_Factory(commonMetricsProviderListProvider, certMetricsProvider, k8sCertExpireTimeMetricsProvider, k8sVersionMetricsProvider, podMetricsProvider, podResourceMetricsProvider, nodeResourceMetricsProvider, hostTypeMetricsProvider);
    }

    public static OneboxMetricsProviderList newInstance(CommonMetricsProviderList commonMetricsProviderList, CertMetricsProvider certMetricsProvider, K8sCertExpireTimeMetricsProvider k8sCertExpireTimeMetricsProvider, K8sVersionMetricsProvider k8sVersionMetricsProvider, PodMetricsProvider podMetricsProvider, PodResourceMetricsProvider podResourceMetricsProvider, NodeResourceMetricsProvider nodeResourceMetricsProvider, HostTypeMetricsProvider hostTypeMetricsProvider) {
        return new OneboxMetricsProviderList(commonMetricsProviderList, certMetricsProvider, k8sCertExpireTimeMetricsProvider, k8sVersionMetricsProvider, podMetricsProvider, podResourceMetricsProvider, nodeResourceMetricsProvider, hostTypeMetricsProvider);
    }
}

