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

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupUpdateHandler;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserESTRuleGroupsTransformer;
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
public final class BrowserESTRuleGroupUpdateHandler_Factory
implements Factory<BrowserESTRuleGroupUpdateHandler> {
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<BrowserESTRuleGroupsTransformer> transformerProvider;

    public BrowserESTRuleGroupUpdateHandler_Factory(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserESTRuleGroupsTransformer> transformerProvider) {
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.transformerProvider = transformerProvider;
    }

    public BrowserESTRuleGroupUpdateHandler get() {
        return BrowserESTRuleGroupUpdateHandler_Factory.newInstance((AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (BrowserESTRuleGroupsTransformer)this.transformerProvider.get());
    }

    public static BrowserESTRuleGroupUpdateHandler_Factory create(Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<BrowserESTRuleGroupsTransformer> transformerProvider) {
        return new BrowserESTRuleGroupUpdateHandler_Factory(ahPixelServiceProvider, dataSourceIdHelperProvider, transformerProvider);
    }

    public static BrowserESTRuleGroupUpdateHandler newInstance(AhPixelService ahPixelService, DataSourceIdHelper dataSourceIdHelper, BrowserESTRuleGroupsTransformer transformer) {
        return new BrowserESTRuleGroupUpdateHandler(ahPixelService, dataSourceIdHelper, transformer);
    }
}

