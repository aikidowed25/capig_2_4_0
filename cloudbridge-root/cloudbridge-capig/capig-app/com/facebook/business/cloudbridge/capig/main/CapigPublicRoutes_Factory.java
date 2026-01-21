/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.CapigHealthCheckTelemetryHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.CapigHealthCheckTelemetryHandler;
import com.facebook.business.cloudbridge.capig.main.CapigPublicRoutes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigPublicRoutes_Factory
implements Factory<CapigPublicRoutes> {
    private final Provider<CapigHealthCheckTelemetryHandler> capigHealthCheckTelemetryHandlerProvider;
    private final Provider<CapigBlockedEventTypesHandler> capigBlockedEventTypesHandlerProvider;

    public CapigPublicRoutes_Factory(Provider<CapigHealthCheckTelemetryHandler> capigHealthCheckTelemetryHandlerProvider, Provider<CapigBlockedEventTypesHandler> capigBlockedEventTypesHandlerProvider) {
        this.capigHealthCheckTelemetryHandlerProvider = capigHealthCheckTelemetryHandlerProvider;
        this.capigBlockedEventTypesHandlerProvider = capigBlockedEventTypesHandlerProvider;
    }

    public CapigPublicRoutes get() {
        return CapigPublicRoutes_Factory.newInstance((CapigHealthCheckTelemetryHandler)this.capigHealthCheckTelemetryHandlerProvider.get(), (CapigBlockedEventTypesHandler)this.capigBlockedEventTypesHandlerProvider.get());
    }

    public static CapigPublicRoutes_Factory create(Provider<CapigHealthCheckTelemetryHandler> capigHealthCheckTelemetryHandlerProvider, Provider<CapigBlockedEventTypesHandler> capigBlockedEventTypesHandlerProvider) {
        return new CapigPublicRoutes_Factory(capigHealthCheckTelemetryHandlerProvider, capigBlockedEventTypesHandlerProvider);
    }

    public static CapigPublicRoutes newInstance(CapigHealthCheckTelemetryHandler capigHealthCheckTelemetryHandler, CapigBlockedEventTypesHandler capigBlockedEventTypesHandler) {
        return new CapigPublicRoutes(capigHealthCheckTelemetryHandler, capigBlockedEventTypesHandler);
    }
}

