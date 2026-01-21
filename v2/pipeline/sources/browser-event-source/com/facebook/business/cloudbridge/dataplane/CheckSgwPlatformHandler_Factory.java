/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.CheckSgwPlatformHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CheckSgwPlatformHandler_Factory
implements Factory<CheckSgwPlatformHandler> {
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public CheckSgwPlatformHandler_Factory(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public CheckSgwPlatformHandler get() {
        return CheckSgwPlatformHandler_Factory.newInstance((AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static CheckSgwPlatformHandler_Factory create(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new CheckSgwPlatformHandler_Factory(ahpConfigFeaturesProvider);
    }

    public static CheckSgwPlatformHandler newInstance(AHPConfigFeatures ahpConfigFeatures) {
        return new CheckSgwPlatformHandler(ahpConfigFeatures);
    }
}

