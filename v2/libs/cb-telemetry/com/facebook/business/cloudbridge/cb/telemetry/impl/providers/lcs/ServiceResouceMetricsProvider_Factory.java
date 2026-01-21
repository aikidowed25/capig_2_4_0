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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.lcs;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.ServiceMetricDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.lcs.ServiceResouceMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ServiceResouceMetricsProvider_Factory
implements Factory<ServiceResouceMetricsProvider> {
    private final Provider<ServiceMetricDriver> serviceMetricDriverProvider;

    public ServiceResouceMetricsProvider_Factory(Provider<ServiceMetricDriver> serviceMetricDriverProvider) {
        this.serviceMetricDriverProvider = serviceMetricDriverProvider;
    }

    public ServiceResouceMetricsProvider get() {
        return ServiceResouceMetricsProvider_Factory.newInstance((ServiceMetricDriver)this.serviceMetricDriverProvider.get());
    }

    public static ServiceResouceMetricsProvider_Factory create(Provider<ServiceMetricDriver> serviceMetricDriverProvider) {
        return new ServiceResouceMetricsProvider_Factory(serviceMetricDriverProvider);
    }

    public static ServiceResouceMetricsProvider newInstance(ServiceMetricDriver serviceMetricDriver) {
        return new ServiceResouceMetricsProvider(serviceMetricDriver);
    }
}

