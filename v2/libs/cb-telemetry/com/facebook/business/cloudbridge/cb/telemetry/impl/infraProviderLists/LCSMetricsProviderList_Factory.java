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
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.LCSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.PeakQPSProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.lcs.ServiceResouceMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSMetricsProviderList_Factory
implements Factory<LCSMetricsProviderList> {
    private final Provider<ServiceResouceMetricsProvider> serviceResouceMetricsProvider;
    private final Provider<CommonMetricsProviderList> commonMetricsProviderListProvider;
    private final Provider<PeakQPSProvider> peakQPSProvider;

    public LCSMetricsProviderList_Factory(Provider<ServiceResouceMetricsProvider> serviceResouceMetricsProvider, Provider<CommonMetricsProviderList> commonMetricsProviderListProvider, Provider<PeakQPSProvider> peakQPSProvider) {
        this.serviceResouceMetricsProvider = serviceResouceMetricsProvider;
        this.commonMetricsProviderListProvider = commonMetricsProviderListProvider;
        this.peakQPSProvider = peakQPSProvider;
    }

    public LCSMetricsProviderList get() {
        return LCSMetricsProviderList_Factory.newInstance((ServiceResouceMetricsProvider)this.serviceResouceMetricsProvider.get(), (CommonMetricsProviderList)this.commonMetricsProviderListProvider.get(), (PeakQPSProvider)this.peakQPSProvider.get());
    }

    public static LCSMetricsProviderList_Factory create(Provider<ServiceResouceMetricsProvider> serviceResouceMetricsProvider, Provider<CommonMetricsProviderList> commonMetricsProviderListProvider, Provider<PeakQPSProvider> peakQPSProvider) {
        return new LCSMetricsProviderList_Factory(serviceResouceMetricsProvider, commonMetricsProviderListProvider, peakQPSProvider);
    }

    public static LCSMetricsProviderList newInstance(ServiceResouceMetricsProvider serviceResouceMetricsProvider, CommonMetricsProviderList commonMetricsProviderList, PeakQPSProvider peakQPSProvider) {
        return new LCSMetricsProviderList(serviceResouceMetricsProvider, commonMetricsProviderList, peakQPSProvider);
    }
}

