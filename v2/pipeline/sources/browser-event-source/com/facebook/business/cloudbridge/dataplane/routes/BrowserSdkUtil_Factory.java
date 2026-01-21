/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserSdkUtil_Factory
implements Factory<BrowserSdkUtil> {
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<AHPixelFeatureFlagUtil> flagUtilProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public BrowserSdkUtil_Factory(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPixelFeatureFlagUtil> flagUtilProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.flagUtilProvider = flagUtilProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public BrowserSdkUtil get() {
        return BrowserSdkUtil_Factory.newInstance((AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (AHPixelFeatureFlagUtil)this.flagUtilProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static BrowserSdkUtil_Factory create(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPixelFeatureFlagUtil> flagUtilProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new BrowserSdkUtil_Factory(ahPixelServiceProvider, dataSourceIdHelperProvider, flagUtilProvider, ahpConfigFeaturesProvider);
    }

    public static BrowserSdkUtil newInstance(AhPixelService ahPixelService, DataSourceIdHelper dataSourceIdHelper, AHPixelFeatureFlagUtil flagUtil, AHPConfigFeatures ahpConfigFeatures) {
        return new BrowserSdkUtil(ahPixelService, dataSourceIdHelper, flagUtil, ahpConfigFeatures);
    }
}

