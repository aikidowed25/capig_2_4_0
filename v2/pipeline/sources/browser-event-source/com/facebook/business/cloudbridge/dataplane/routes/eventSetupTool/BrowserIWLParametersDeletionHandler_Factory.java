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
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersDeletionHandler;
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
public final class BrowserIWLParametersDeletionHandler_Factory
implements Factory<BrowserIWLParametersDeletionHandler> {
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;

    public BrowserIWLParametersDeletionHandler_Factory(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider) {
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
    }

    public BrowserIWLParametersDeletionHandler get() {
        return BrowserIWLParametersDeletionHandler_Factory.newInstance((AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get());
    }

    public static BrowserIWLParametersDeletionHandler_Factory create(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider) {
        return new BrowserIWLParametersDeletionHandler_Factory(ahPixelServiceProvider, dataSourceIdHelperProvider);
    }

    public static BrowserIWLParametersDeletionHandler newInstance(AhPixelService ahPixelService, DataSourceIdHelper dataSourceIdHelper) {
        return new BrowserIWLParametersDeletionHandler(ahPixelService, dataSourceIdHelper);
    }
}

