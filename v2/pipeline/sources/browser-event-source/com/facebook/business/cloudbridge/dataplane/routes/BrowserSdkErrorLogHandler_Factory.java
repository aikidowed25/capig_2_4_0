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

import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkErrorLogHandler;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserSdkErrorLogHandler_Factory
implements Factory<BrowserSdkErrorLogHandler> {
    private final Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider;

    public BrowserSdkErrorLogHandler_Factory(Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
    }

    public BrowserSdkErrorLogHandler get() {
        return BrowserSdkErrorLogHandler_Factory.newInstance((PixelSdkProflingTelemetryPublisher)this.telemetryPublisherProvider.get());
    }

    public static BrowserSdkErrorLogHandler_Factory create(Provider<PixelSdkProflingTelemetryPublisher> telemetryPublisherProvider) {
        return new BrowserSdkErrorLogHandler_Factory(telemetryPublisherProvider);
    }

    public static BrowserSdkErrorLogHandler newInstance(PixelSdkProflingTelemetryPublisher telemetryPublisher) {
        return new BrowserSdkErrorLogHandler(telemetryPublisher);
    }
}

