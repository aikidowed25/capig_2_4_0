/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkConfigHandler;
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
public final class BrowserSdkConfigHandler_Factory
implements Factory<BrowserSdkConfigHandler> {
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<AHPixelFeatureFlagUtil> flagUtilProvider;
    private final Provider<BrowserSdkUtil> browserSdkUtilProvider;

    public BrowserSdkConfigHandler_Factory(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPixelFeatureFlagUtil> flagUtilProvider, Provider<BrowserSdkUtil> browserSdkUtilProvider) {
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.flagUtilProvider = flagUtilProvider;
        this.browserSdkUtilProvider = browserSdkUtilProvider;
    }

    public BrowserSdkConfigHandler get() {
        return BrowserSdkConfigHandler_Factory.newInstance((AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (AHPixelFeatureFlagUtil)this.flagUtilProvider.get(), (BrowserSdkUtil)this.browserSdkUtilProvider.get());
    }

    public static BrowserSdkConfigHandler_Factory create(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPixelFeatureFlagUtil> flagUtilProvider, Provider<BrowserSdkUtil> browserSdkUtilProvider) {
        return new BrowserSdkConfigHandler_Factory(ahPixelServiceProvider, dataSourceIdHelperProvider, flagUtilProvider, browserSdkUtilProvider);
    }

    public static BrowserSdkConfigHandler newInstance(AhPixelService ahPixelService, DataSourceIdHelper dataSourceIdHelper, AHPixelFeatureFlagUtil flagUtil, BrowserSdkUtil browserSdkUtil) {
        return new BrowserSdkConfigHandler(ahPixelService, dataSourceIdHelper, flagUtil, browserSdkUtil);
    }
}

