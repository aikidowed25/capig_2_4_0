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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.ProducerEventCountProvider;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerEventCountProvider_Factory
implements Factory<ProducerEventCountProvider> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public ProducerEventCountProvider_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public ProducerEventCountProvider get() {
        return ProducerEventCountProvider_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static ProducerEventCountProvider_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new ProducerEventCountProvider_Factory(metricsAggregatorProvider);
    }

    public static ProducerEventCountProvider newInstance(MetricsAggregator metricsAggregator) {
        return new ProducerEventCountProvider(metricsAggregator);
    }
}

