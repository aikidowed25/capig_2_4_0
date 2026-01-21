/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SelectedEventTrafficCheck;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SelectedEventTrafficCheck_Factory
implements Factory<SelectedEventTrafficCheck> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<AhSdkService> ahSdkServiceProvider;

    public SelectedEventTrafficCheck_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<AhSdkService> ahSdkServiceProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.ahSdkServiceProvider = ahSdkServiceProvider;
    }

    public SelectedEventTrafficCheck get() {
        return SelectedEventTrafficCheck_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (AhSdkService)this.ahSdkServiceProvider.get());
    }

    public static SelectedEventTrafficCheck_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<AhSdkService> ahSdkServiceProvider) {
        return new SelectedEventTrafficCheck_Factory(metricsAggregatorProvider, ahSdkServiceProvider);
    }

    public static SelectedEventTrafficCheck newInstance(MetricsAggregator metricsAggregator, AhSdkService ahSdkService) {
        return new SelectedEventTrafficCheck(metricsAggregator, ahSdkService);
    }
}

