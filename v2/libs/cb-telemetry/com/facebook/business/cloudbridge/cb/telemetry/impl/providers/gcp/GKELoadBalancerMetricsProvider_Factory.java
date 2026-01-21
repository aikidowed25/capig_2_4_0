/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp;

import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp.GKELoadBalancerMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GKELoadBalancerMetricsProvider_Factory
implements Factory<GKELoadBalancerMetricsProvider> {
    private final Provider<QPSService> qpsServiceProvider;

    public GKELoadBalancerMetricsProvider_Factory(Provider<QPSService> qpsServiceProvider) {
        this.qpsServiceProvider = qpsServiceProvider;
    }

    public GKELoadBalancerMetricsProvider get() {
        return GKELoadBalancerMetricsProvider_Factory.newInstance((QPSService)this.qpsServiceProvider.get());
    }

    public static GKELoadBalancerMetricsProvider_Factory create(Provider<QPSService> qpsServiceProvider) {
        return new GKELoadBalancerMetricsProvider_Factory(qpsServiceProvider);
    }

    public static GKELoadBalancerMetricsProvider newInstance(QPSService qpsService) {
        return new GKELoadBalancerMetricsProvider(qpsService);
    }
}

