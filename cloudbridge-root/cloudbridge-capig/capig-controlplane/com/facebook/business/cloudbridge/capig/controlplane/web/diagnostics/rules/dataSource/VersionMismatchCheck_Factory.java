/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.VersionMismatchCheck;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class VersionMismatchCheck_Factory
implements Factory<VersionMismatchCheck> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public VersionMismatchCheck_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public VersionMismatchCheck get() {
        return VersionMismatchCheck_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static VersionMismatchCheck_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new VersionMismatchCheck_Factory(metricsAggregatorProvider);
    }

    public static VersionMismatchCheck newInstance(MetricsAggregator metricsAggregator) {
        return new VersionMismatchCheck(metricsAggregator);
    }
}

