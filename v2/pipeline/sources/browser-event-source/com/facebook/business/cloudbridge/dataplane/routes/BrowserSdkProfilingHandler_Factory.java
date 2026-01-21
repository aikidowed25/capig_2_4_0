/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkProfilingHandler;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserSdkProfilingHandler_Factory
implements Factory<BrowserSdkProfilingHandler> {
    private final Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider;

    public BrowserSdkProfilingHandler_Factory(Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
    }

    public BrowserSdkProfilingHandler get() {
        return BrowserSdkProfilingHandler_Factory.newInstance((PixelSdkProflingTelemetryPublisher)this.telemetryPublisherProvider.get());
    }

    public static BrowserSdkProfilingHandler_Factory create(Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider) {
        return new BrowserSdkProfilingHandler_Factory(telemetryPublisherProvider);
    }

    public static BrowserSdkProfilingHandler newInstance(PixelSdkProflingTelemetryPublisher telemetryPublisher) {
        return new BrowserSdkProfilingHandler(telemetryPublisher);
    }
}

