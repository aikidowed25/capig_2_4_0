/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryService
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.profileTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryService;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.profileTelemetry.ProfileTelemetryHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProfileTelemetryHandler_Factory
implements Factory<ProfileTelemetryHandler> {
    private final Provider<ProfileTelemetryService> profileTelemetryServiceProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public ProfileTelemetryHandler_Factory(Provider<ProfileTelemetryService> profileTelemetryServiceProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.profileTelemetryServiceProvider = profileTelemetryServiceProvider;
        this.flagsProvider = flagsProvider;
    }

    public ProfileTelemetryHandler get() {
        return ProfileTelemetryHandler_Factory.newInstance((ProfileTelemetryService)this.profileTelemetryServiceProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static ProfileTelemetryHandler_Factory create(Provider<ProfileTelemetryService> profileTelemetryServiceProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new ProfileTelemetryHandler_Factory(profileTelemetryServiceProvider, flagsProvider);
    }

    public static ProfileTelemetryHandler newInstance(ProfileTelemetryService profileTelemetryService, CloudbridgeFlags flags) {
        return new ProfileTelemetryHandler(profileTelemetryService, flags);
    }
}

