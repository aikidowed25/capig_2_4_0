/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceLifecycleService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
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
public final class DataSourceLifecycleService_Factory
implements Factory<DataSourceLifecycleService> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<PipelineServiceIdGenerator> idGeneratorProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<AhSdkService> ahSdkManagerProvider;

    public DataSourceLifecycleService_Factory(Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<AhSdkService> ahSdkManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.idGeneratorProvider = idGeneratorProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.ahSdkManagerProvider = ahSdkManagerProvider;
    }

    public DataSourceLifecycleService get() {
        return DataSourceLifecycleService_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (PipelineServiceIdGenerator)this.idGeneratorProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get(), (AhPixelService)this.ahPixelServiceProvider.get(), (AhSdkService)this.ahSdkManagerProvider.get());
    }

    public static DataSourceLifecycleService_Factory create(Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<AhSdkService> ahSdkManagerProvider) {
        return new DataSourceLifecycleService_Factory(configDaoProvider, telemetryLoggerProvider, pipelineManagerProvider, idGeneratorProvider, dataSourceManagerProvider, ahPixelServiceProvider, ahSdkManagerProvider);
    }

    public static DataSourceLifecycleService newInstance(ConfigDao configDao, InfraTelemetryPublisher telemetryLogger, PipelineManager pipelineManager, PipelineServiceIdGenerator idGenerator, DataSourceManager dataSourceManager, AhPixelService ahPixelService, AhSdkService ahSdkManager) {
        return new DataSourceLifecycleService(configDao, telemetryLogger, pipelineManager, idGenerator, dataSourceManager, ahPixelService, ahSdkManager);
    }
}

