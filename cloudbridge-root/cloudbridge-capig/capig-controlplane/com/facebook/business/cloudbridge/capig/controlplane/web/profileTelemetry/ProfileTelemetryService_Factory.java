/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProfileTelemetryService_Factory
implements Factory<ProfileTelemetryService> {
    private final Provider<TelemetryPublisher> telemetryPublisherProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public ProfileTelemetryService_Factory(Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ProfileTelemetryService get() {
        return ProfileTelemetryService_Factory.newInstance((TelemetryPublisher)this.telemetryPublisherProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static ProfileTelemetryService_Factory create(Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new ProfileTelemetryService_Factory(telemetryPublisherProvider, clusterMetadataProvider);
    }

    public static ProfileTelemetryService newInstance(TelemetryPublisher telemetryPublisher, ClusterMetadata clusterMetadata) {
        return new ProfileTelemetryService(telemetryPublisher, clusterMetadata);
    }
}

