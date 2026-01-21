/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.telemetry.pixel;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PixelSdkProflingTelemetryPublisher_Factory
implements Factory<PixelSdkProflingTelemetryPublisher> {
    private final Provider<TenantAwareConfigAccessor> configAccessorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<Clock> clockProvider;
    private final Provider<PixelSdkProfilingTelemetryProcessor> telemetryProcessorProvider;

    public PixelSdkProflingTelemetryPublisher_Factory(Provider<TenantAwareConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<Clock> clockProvider, Provider<PixelSdkProfilingTelemetryProcessor> telemetryProcessorProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.clockProvider = clockProvider;
        this.telemetryProcessorProvider = telemetryProcessorProvider;
    }

    public PixelSdkProflingTelemetryPublisher get() {
        return PixelSdkProflingTelemetryPublisher_Factory.newInstance((TenantAwareConfigAccessor)this.configAccessorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (Clock)this.clockProvider.get(), (PixelSdkProfilingTelemetryProcessor)this.telemetryProcessorProvider.get());
    }

    public static PixelSdkProflingTelemetryPublisher_Factory create(Provider<TenantAwareConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<Clock> clockProvider, Provider<PixelSdkProfilingTelemetryProcessor> telemetryProcessorProvider) {
        return new PixelSdkProflingTelemetryPublisher_Factory(configAccessorProvider, clusterMetadataProvider, clockProvider, telemetryProcessorProvider);
    }

    public static PixelSdkProflingTelemetryPublisher newInstance(TenantAwareConfigAccessor configAccessor, ClusterMetadata clusterMetadata, Clock clock, PixelSdkProfilingTelemetryProcessor telemetryProcessor) {
        return new PixelSdkProflingTelemetryPublisher(configAccessor, clusterMetadata, clock, telemetryProcessor);
    }
}

