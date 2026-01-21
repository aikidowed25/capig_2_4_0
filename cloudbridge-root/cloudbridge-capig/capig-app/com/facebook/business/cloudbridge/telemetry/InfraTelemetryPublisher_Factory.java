/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.telemetry;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraTelemetryPublisher_Factory
implements Factory<InfraTelemetryPublisher> {
    private final Provider<TelemetryPublisher> telemetryPublisherProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraTelemetryPublisher_Factory(Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public InfraTelemetryPublisher get() {
        return InfraTelemetryPublisher_Factory.newInstance((TelemetryPublisher)this.telemetryPublisherProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraTelemetryPublisher_Factory create(Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraTelemetryPublisher_Factory(telemetryPublisherProvider, configAccessorProvider, clusterMetadataProvider);
    }

    public static InfraTelemetryPublisher newInstance(TelemetryPublisher telemetryPublisher, ConfigAccessor configAccessor, ClusterMetadata clusterMetadata) {
        return new InfraTelemetryPublisher(telemetryPublisher, configAccessor, clusterMetadata);
    }
}

