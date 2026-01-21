/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.telemetry;

import com.facebook.business.cloudbridge.telemetry.AppInstrumentTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppInstrumentTelemetryPublisher_Factory
implements Factory<AppInstrumentTelemetryPublisher> {
    private final Provider<AppInstrumentTelemetryProcessor> appInstrumentTelemetryProcessorProvider;

    public AppInstrumentTelemetryPublisher_Factory(Provider<AppInstrumentTelemetryProcessor> appInstrumentTelemetryProcessorProvider) {
        this.appInstrumentTelemetryProcessorProvider = appInstrumentTelemetryProcessorProvider;
    }

    public AppInstrumentTelemetryPublisher get() {
        return AppInstrumentTelemetryPublisher_Factory.newInstance((AppInstrumentTelemetryProcessor)this.appInstrumentTelemetryProcessorProvider.get());
    }

    public static AppInstrumentTelemetryPublisher_Factory create(Provider<AppInstrumentTelemetryProcessor> appInstrumentTelemetryProcessorProvider) {
        return new AppInstrumentTelemetryPublisher_Factory(appInstrumentTelemetryProcessorProvider);
    }

    public static AppInstrumentTelemetryPublisher newInstance(AppInstrumentTelemetryProcessor appInstrumentTelemetryProcessor) {
        return new AppInstrumentTelemetryPublisher(appInstrumentTelemetryProcessor);
    }
}

