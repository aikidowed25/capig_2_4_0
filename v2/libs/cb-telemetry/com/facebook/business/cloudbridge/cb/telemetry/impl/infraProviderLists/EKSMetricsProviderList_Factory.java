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

import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.EKSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.OneboxMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.eks.ALBHostMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.HelmMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSMetricsProviderList_Factory
implements Factory<EKSMetricsProviderList> {
    private final Provider<OneboxMetricsProviderList> oneboxMetricsProviderListProvider;
    private final Provider<ALBHostMetricsProvider> albHostMetricsProvider;
    private final Provider<HelmMetricsProvider> helmMetricsProvider;

    public EKSMetricsProviderList_Factory(Provider<OneboxMetricsProviderList> oneboxMetricsProviderListProvider, Provider<ALBHostMetricsProvider> albHostMetricsProvider, Provider<HelmMetricsProvider> helmMetricsProvider) {
        this.oneboxMetricsProviderListProvider = oneboxMetricsProviderListProvider;
        this.albHostMetricsProvider = albHostMetricsProvider;
        this.helmMetricsProvider = helmMetricsProvider;
    }

    public EKSMetricsProviderList get() {
        return EKSMetricsProviderList_Factory.newInstance((OneboxMetricsProviderList)this.oneboxMetricsProviderListProvider.get(), (ALBHostMetricsProvider)this.albHostMetricsProvider.get(), (HelmMetricsProvider)this.helmMetricsProvider.get());
    }

    public static EKSMetricsProviderList_Factory create(Provider<OneboxMetricsProviderList> oneboxMetricsProviderListProvider, Provider<ALBHostMetricsProvider> albHostMetricsProvider, Provider<HelmMetricsProvider> helmMetricsProvider) {
        return new EKSMetricsProviderList_Factory(oneboxMetricsProviderListProvider, albHostMetricsProvider, helmMetricsProvider);
    }

    public static EKSMetricsProviderList newInstance(OneboxMetricsProviderList oneboxMetricsProviderList, ALBHostMetricsProvider albHostMetricsProvider, HelmMetricsProvider helmMetricsProvider) {
        return new EKSMetricsProviderList(oneboxMetricsProviderList, albHostMetricsProvider, helmMetricsProvider);
    }
}

