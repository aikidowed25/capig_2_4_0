/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineManager_Factory
implements Factory<PipelineManager> {
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<PipelineServiceIdGenerator> idGeneratorProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<AhPixelService> ahPixelServiceProvider;

    public PipelineManager_Factory(Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhPixelService> ahPixelServiceProvider) {
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.idGeneratorProvider = idGeneratorProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.ahPixelServiceProvider = ahPixelServiceProvider;
    }

    public PipelineManager get() {
        return PipelineManager_Factory.newInstance((PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (PipelineServiceIdGenerator)this.idGeneratorProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (AhPixelService)this.ahPixelServiceProvider.get());
    }

    public static PipelineManager_Factory create(Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhPixelService> ahPixelServiceProvider) {
        return new PipelineManager_Factory(pipelineDbDaoProvider, dataSourceManagerProvider, dataDestinationManagerProvider, idGeneratorProvider, openBridgeClientProvider, telemetryLoggerProvider, clusterMetadataProvider, dataSourceIdHelperProvider, ahpConfigFeaturesProvider, ahPixelServiceProvider);
    }

    public static PipelineManager newInstance(PipelineDbDao pipelineDbDao, DataSourceManager dataSourceManager, DataDestinationManager dataDestinationManager, PipelineServiceIdGenerator idGenerator, OpenBridgeClient openBridgeClient, InfraTelemetryPublisher telemetryLogger, ClusterMetadata clusterMetadata, DataSourceIdHelper dataSourceIdHelper, AHPConfigFeatures ahpConfigFeatures, AhPixelService ahPixelService) {
        return new PipelineManager(pipelineDbDao, dataSourceManager, dataDestinationManager, idGenerator, openBridgeClient, telemetryLogger, clusterMetadata, dataSourceIdHelper, ahpConfigFeatures, ahPixelService);
    }
}

