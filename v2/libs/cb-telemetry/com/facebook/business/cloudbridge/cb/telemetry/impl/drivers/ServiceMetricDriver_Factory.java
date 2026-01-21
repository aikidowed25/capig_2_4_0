/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClient
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.ServiceMetricDriver;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ServiceMetricDriver_Factory
implements Factory<ServiceMetricDriver> {
    private final Provider<CloudWatchClient> cloudwatchClientProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;

    public ServiceMetricDriver_Factory(Provider<CloudWatchClient> cloudwatchClientProvider, Provider<ClusterDataService> clusterDataServiceProvider) {
        this.cloudwatchClientProvider = cloudwatchClientProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
    }

    public ServiceMetricDriver get() {
        return ServiceMetricDriver_Factory.newInstance((CloudWatchClient)this.cloudwatchClientProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get());
    }

    public static ServiceMetricDriver_Factory create(Provider<CloudWatchClient> cloudwatchClientProvider, Provider<ClusterDataService> clusterDataServiceProvider) {
        return new ServiceMetricDriver_Factory(cloudwatchClientProvider, clusterDataServiceProvider);
    }

    public static ServiceMetricDriver newInstance(CloudWatchClient cloudwatchClient, ClusterDataService clusterDataService) {
        return new ServiceMetricDriver(cloudwatchClient, clusterDataService);
    }
}

