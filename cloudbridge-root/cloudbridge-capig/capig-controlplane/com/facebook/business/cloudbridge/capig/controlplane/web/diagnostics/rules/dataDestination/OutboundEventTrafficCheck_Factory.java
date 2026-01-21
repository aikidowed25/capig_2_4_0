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
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.OutboundEventTrafficCheck;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OutboundEventTrafficCheck_Factory
implements Factory<OutboundEventTrafficCheck> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public OutboundEventTrafficCheck_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public OutboundEventTrafficCheck get() {
        return OutboundEventTrafficCheck_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static OutboundEventTrafficCheck_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new OutboundEventTrafficCheck_Factory(metricsAggregatorProvider);
    }

    public static OutboundEventTrafficCheck newInstance(MetricsAggregator metricsAggregator) {
        return new OutboundEventTrafficCheck(metricsAggregator);
    }
}

