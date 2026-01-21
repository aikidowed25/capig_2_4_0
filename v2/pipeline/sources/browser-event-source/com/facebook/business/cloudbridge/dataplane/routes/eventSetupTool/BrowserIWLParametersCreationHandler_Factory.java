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

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersCreationHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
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
public final class BrowserIWLParametersCreationHandler_Factory
implements Factory<BrowserIWLParametersCreationHandler> {
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<BrowserIWLParametersTransformer> transformerProvider;
    private final Provider<ESTUtils> estUtilsProvider;

    public BrowserIWLParametersCreationHandler_Factory(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserIWLParametersTransformer> transformerProvider, Provider<ESTUtils> estUtilsProvider) {
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.transformerProvider = transformerProvider;
        this.estUtilsProvider = estUtilsProvider;
    }

    public BrowserIWLParametersCreationHandler get() {
        return BrowserIWLParametersCreationHandler_Factory.newInstance((AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (BrowserIWLParametersTransformer)this.transformerProvider.get(), (ESTUtils)this.estUtilsProvider.get());
    }

    public static BrowserIWLParametersCreationHandler_Factory create(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserIWLParametersTransformer> transformerProvider, Provider<ESTUtils> estUtilsProvider) {
        return new BrowserIWLParametersCreationHandler_Factory(ahPixelServiceProvider, dataSourceIdHelperProvider, transformerProvider, estUtilsProvider);
    }

    public static BrowserIWLParametersCreationHandler newInstance(AhPixelService ahPixelService, DataSourceIdHelper dataSourceIdHelper, BrowserIWLParametersTransformer transformer, ESTUtils estUtils) {
        return new BrowserIWLParametersCreationHandler(ahPixelService, dataSourceIdHelper, transformer, estUtils);
    }
}

