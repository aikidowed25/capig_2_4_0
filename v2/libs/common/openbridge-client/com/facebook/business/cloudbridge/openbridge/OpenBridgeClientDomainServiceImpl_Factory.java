/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainServiceImpl;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OpenBridgeClientDomainServiceImpl_Factory
implements Factory<OpenBridgeClientDomainServiceImpl> {
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public OpenBridgeClientDomainServiceImpl_Factory(Provider<OpenBridgeClient> openBridgeClientProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public OpenBridgeClientDomainServiceImpl get() {
        return OpenBridgeClientDomainServiceImpl_Factory.newInstance((OpenBridgeClient)this.openBridgeClientProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static OpenBridgeClientDomainServiceImpl_Factory create(Provider<OpenBridgeClient> openBridgeClientProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new OpenBridgeClientDomainServiceImpl_Factory(openBridgeClientProvider, ahpConfigFeaturesProvider, dataSourceDbDaoProvider, pipelineDbDaoProvider, dataDestinationDbDaoProvider, telemetryLoggerProvider, configDaoProvider, clusterMetadataProvider);
    }

    public static OpenBridgeClientDomainServiceImpl newInstance(OpenBridgeClient openBridgeClient, AHPConfigFeatures ahpConfigFeatures, DataSourceDbDao dataSourceDbDao, PipelineDbDao pipelineDbDao, DataDestinationDbDao dataDestinationDbDao, InfraTelemetryPublisher telemetryLogger, ConfigDao configDao, ClusterMetadata clusterMetadata) {
        return new OpenBridgeClientDomainServiceImpl(openBridgeClient, ahpConfigFeatures, dataSourceDbDao, pipelineDbDao, dataDestinationDbDao, telemetryLogger, configDao, clusterMetadata);
    }
}

