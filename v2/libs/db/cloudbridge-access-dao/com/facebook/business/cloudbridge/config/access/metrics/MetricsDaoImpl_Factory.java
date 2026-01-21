/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.MetricsConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.metrics;

import com.facebook.business.cloudbridge.config.access.MetricsConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetricsDaoImpl_Factory
implements Factory<MetricsDaoImpl> {
    private final Provider<MetricsConfigAccessPatterns> metricsConfigAccessPatternsProvider;

    public MetricsDaoImpl_Factory(Provider<MetricsConfigAccessPatterns> metricsConfigAccessPatternsProvider) {
        this.metricsConfigAccessPatternsProvider = metricsConfigAccessPatternsProvider;
    }

    public MetricsDaoImpl get() {
        return MetricsDaoImpl_Factory.newInstance((MetricsConfigAccessPatterns)this.metricsConfigAccessPatternsProvider.get());
    }

    public static MetricsDaoImpl_Factory create(Provider<MetricsConfigAccessPatterns> metricsConfigAccessPatternsProvider) {
        return new MetricsDaoImpl_Factory(metricsConfigAccessPatternsProvider);
    }

    public static MetricsDaoImpl newInstance(MetricsConfigAccessPatterns metricsConfigAccessPatterns) {
        return new MetricsDaoImpl(metricsConfigAccessPatterns);
    }
}

