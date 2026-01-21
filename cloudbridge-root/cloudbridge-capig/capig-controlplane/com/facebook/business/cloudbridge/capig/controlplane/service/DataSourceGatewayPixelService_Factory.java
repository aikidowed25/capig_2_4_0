/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceGatewayPixelService;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceGatewayPixelService_Factory
implements Factory<DataSourceGatewayPixelService> {
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;

    public DataSourceGatewayPixelService_Factory(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceManager> dataSourceManagerProvider) {
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
    }

    public DataSourceGatewayPixelService get() {
        return DataSourceGatewayPixelService_Factory.newInstance((AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (AhPixelService)this.ahPixelServiceProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get());
    }

    public static DataSourceGatewayPixelService_Factory create(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<DataSourceManager> dataSourceManagerProvider) {
        return new DataSourceGatewayPixelService_Factory(ahpConfigFeaturesProvider, ahPixelServiceProvider, dataSourceManagerProvider);
    }

    public static DataSourceGatewayPixelService newInstance(AHPConfigFeatures ahpConfigFeatures, AhPixelService ahPixelService, DataSourceManager dataSourceManager) {
        return new DataSourceGatewayPixelService(ahpConfigFeatures, ahPixelService, dataSourceManager);
    }
}

