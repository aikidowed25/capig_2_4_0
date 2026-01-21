/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics;

import com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics.CloudbridgeQueryMetricsInstrumentation;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeQueryMetricsInstrumentation_Factory
implements Factory<CloudbridgeQueryMetricsInstrumentation> {
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public CloudbridgeQueryMetricsInstrumentation_Factory(Provider<CloudbridgeMetrics> metricsProvider) {
        this.metricsProvider = metricsProvider;
    }

    public CloudbridgeQueryMetricsInstrumentation get() {
        return CloudbridgeQueryMetricsInstrumentation_Factory.newInstance((CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static CloudbridgeQueryMetricsInstrumentation_Factory create(Provider<CloudbridgeMetrics> metricsProvider) {
        return new CloudbridgeQueryMetricsInstrumentation_Factory(metricsProvider);
    }

    public static CloudbridgeQueryMetricsInstrumentation newInstance(CloudbridgeMetrics metrics) {
        return new CloudbridgeQueryMetricsInstrumentation(metrics);
    }
}

