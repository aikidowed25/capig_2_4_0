/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.firstPartyMigration;

import com.facebook.business.cloudbridge.capig.controlplane.web.firstPartyMigration.FirstPartyMigrationHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FirstPartyMigrationHandler_Factory
implements Factory<FirstPartyMigrationHandler> {
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public FirstPartyMigrationHandler_Factory(Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
        this.flagsProvider = flagsProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public FirstPartyMigrationHandler get() {
        return FirstPartyMigrationHandler_Factory.newInstance((AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static FirstPartyMigrationHandler_Factory create(Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new FirstPartyMigrationHandler_Factory(asyncJobTriggerServiceProvider, flagsProvider, ahpConfigFeaturesProvider);
    }

    public static FirstPartyMigrationHandler newInstance(AsyncJobTriggerService asyncJobTriggerService, CloudbridgeFlags flags, AHPConfigFeatures ahpConfigFeatures) {
        return new FirstPartyMigrationHandler(asyncJobTriggerService, flags, ahpConfigFeatures);
    }
}

