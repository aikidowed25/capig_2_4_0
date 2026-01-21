/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.telemetry.pixel;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PixelSdkProfilingTelemetryProcessor_Factory
implements Factory<PixelSdkProfilingTelemetryProcessor> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TelemetryPublisher> telemetryPublisherProvider;
    private final Provider<Clock> clockProvider;

    public PixelSdkProfilingTelemetryProcessor_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<Clock> clockProvider) {
        this.scopesProvider = scopesProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.clockProvider = clockProvider;
    }

    public PixelSdkProfilingTelemetryProcessor get() {
        return PixelSdkProfilingTelemetryProcessor_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TelemetryPublisher)this.telemetryPublisherProvider.get(), (Clock)this.clockProvider.get());
    }

    public static PixelSdkProfilingTelemetryProcessor_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<Clock> clockProvider) {
        return new PixelSdkProfilingTelemetryProcessor_Factory(scopesProvider, telemetryPublisherProvider, clockProvider);
    }

    public static PixelSdkProfilingTelemetryProcessor newInstance(CloudBridgeScopes scopes, TelemetryPublisher telemetryPublisher, Clock clock) {
        return new PixelSdkProfilingTelemetryProcessor(scopes, telemetryPublisher, clock);
    }
}

