/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhPixelConfigSgwDbManager_Factory
implements Factory<AhPixelConfigSgwDbManager> {
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;

    public AhPixelConfigSgwDbManager_Factory(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
    }

    public AhPixelConfigSgwDbManager get() {
        return AhPixelConfigSgwDbManager_Factory.newInstance((DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get());
    }

    public static AhPixelConfigSgwDbManager_Factory create(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        return new AhPixelConfigSgwDbManager_Factory(dataSourceDbDaoProvider, ahpConfigFeaturesProvider, pipelineDbDaoProvider, dataDestinationDbDaoProvider);
    }

    public static AhPixelConfigSgwDbManager newInstance(DataSourceDbDao dataSourceDbDao, AHPConfigFeatures ahpConfigFeatures, PipelineDbDao pipelineDbDao, DataDestinationDbDao dataDestinationDbDao) {
        return new AhPixelConfigSgwDbManager(dataSourceDbDao, ahpConfigFeatures, pipelineDbDao, dataDestinationDbDao);
    }
}

