/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PixelSdkProfilingDataObserver_Factory
implements Factory<PixelSdkProfilingDataObserver> {
    private final Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public PixelSdkProfilingDataObserver_Factory(Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.flagsProvider = flagsProvider;
    }

    public PixelSdkProfilingDataObserver get() {
        return PixelSdkProfilingDataObserver_Factory.newInstance((PixelSdkProflingTelemetryPublisher)this.telemetryPublisherProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static PixelSdkProfilingDataObserver_Factory create(Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new PixelSdkProfilingDataObserver_Factory(telemetryPublisherProvider, flagsProvider);
    }

    public static PixelSdkProfilingDataObserver newInstance(PixelSdkProflingTelemetryPublisher telemetryPublisher, CloudbridgeFlags flags) {
        return new PixelSdkProfilingDataObserver(telemetryPublisher, flags);
    }
}

