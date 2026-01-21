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
package com.facebook.business.cloudbridge.dataplane.gatewaypixel;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AHPixelFeatureFlagUtil_Factory
implements Factory<AHPixelFeatureFlagUtil> {
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public AHPixelFeatureFlagUtil_Factory(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public AHPixelFeatureFlagUtil get() {
        return AHPixelFeatureFlagUtil_Factory.newInstance((AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static AHPixelFeatureFlagUtil_Factory create(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new AHPixelFeatureFlagUtil_Factory(ahpConfigFeaturesProvider);
    }

    public static AHPixelFeatureFlagUtil newInstance(AHPConfigFeatures ahpConfigFeatures) {
        return new AHPixelFeatureFlagUtil(ahpConfigFeatures);
    }
}

