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

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersHandler;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserIWLParametersTransformer;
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
public final class BrowserIWLParametersHandler_Factory
implements Factory<BrowserIWLParametersHandler> {
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<BrowserIWLParametersTransformer> transformerProvider;

    public BrowserIWLParametersHandler_Factory(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserIWLParametersTransformer> transformerProvider) {
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.transformerProvider = transformerProvider;
    }

    public BrowserIWLParametersHandler get() {
        return BrowserIWLParametersHandler_Factory.newInstance((AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (BrowserIWLParametersTransformer)this.transformerProvider.get());
    }

    public static BrowserIWLParametersHandler_Factory create(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserIWLParametersTransformer> transformerProvider) {
        return new BrowserIWLParametersHandler_Factory(ahPixelServiceProvider, dataSourceIdHelperProvider, transformerProvider);
    }

    public static BrowserIWLParametersHandler newInstance(AhPixelService ahPixelService, DataSourceIdHelper dataSourceIdHelper, BrowserIWLParametersTransformer transformer) {
        return new BrowserIWLParametersHandler(ahPixelService, dataSourceIdHelper, transformer);
    }
}

