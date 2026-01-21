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
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.AppInstrumentHandler;
import com.facebook.business.cloudbridge.telemetry.AppInstrumentTelemetryPublisher;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppInstrumentHandler_Factory
implements Factory<AppInstrumentHandler> {
    private final Provider<AppInstrumentTelemetryPublisher> telemetryPublisherProvider;
    private final Provider<AhSdkApiVersioningHelper> versioningHelperProvider;

    public AppInstrumentHandler_Factory(Provider<AppInstrumentTelemetryPublisher> telemetryPublisherProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.versioningHelperProvider = versioningHelperProvider;
    }

    public AppInstrumentHandler get() {
        return AppInstrumentHandler_Factory.newInstance((AppInstrumentTelemetryPublisher)this.telemetryPublisherProvider.get(), (AhSdkApiVersioningHelper)this.versioningHelperProvider.get());
    }

    public static AppInstrumentHandler_Factory create(Provider<AppInstrumentTelemetryPublisher> telemetryPublisherProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider) {
        return new AppInstrumentHandler_Factory(telemetryPublisherProvider, versioningHelperProvider);
    }

    public static AppInstrumentHandler newInstance(AppInstrumentTelemetryPublisher telemetryPublisher, AhSdkApiVersioningHelper versioningHelper) {
        return new AppInstrumentHandler(telemetryPublisher, versioningHelper);
    }
}

