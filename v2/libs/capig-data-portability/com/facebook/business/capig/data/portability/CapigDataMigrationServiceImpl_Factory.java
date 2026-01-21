/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.capig.data.portability;

import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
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
public final class CapigDataMigrationServiceImpl_Factory
implements Factory<CapigDataMigrationServiceImpl> {
    private final Provider<TenantAwareConfigDao> tenantAwareConfigDaoProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<PipelineServiceIdGenerator> pipelineServiceIdGeneratorProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<AhPixelConfigSgwDbManager> ahPixelConfigSgwDbManagerProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AhPixelService> ahpPixelServiceProvider;

    public CapigDataMigrationServiceImpl_Factory(Provider<TenantAwareConfigDao> tenantAwareConfigDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PipelineServiceIdGenerator> pipelineServiceIdGeneratorProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<DomainHelper> domainHelperProvider, Provider<AhPixelConfigSgwDbManager> ahPixelConfigSgwDbManagerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<ConfigDao> configDaoProvider, Provider<AhPixelService> ahpPixelServiceProvider) {
        this.tenantAwareConfigDaoProvider = tenantAwareConfigDaoProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.pipelineServiceIdGeneratorProvider = pipelineServiceIdGeneratorProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.ahPixelConfigSgwDbManagerProvider = ahPixelConfigSgwDbManagerProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.configDaoProvider = configDaoProvider;
        this.ahpPixelServiceProvider = ahpPixelServiceProvider;
    }

    public CapigDataMigrationServiceImpl get() {
        return CapigDataMigrationServiceImpl_Factory.newInstance((TenantAwareConfigDao)this.tenantAwareConfigDaoProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (PipelineServiceIdGenerator)this.pipelineServiceIdGeneratorProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (AhPixelConfigSgwDbManager)this.ahPixelConfigSgwDbManagerProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AhPixelService)this.ahpPixelServiceProvider.get());
    }

    public static CapigDataMigrationServiceImpl_Factory create(Provider<TenantAwareConfigDao> tenantAwareConfigDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PipelineServiceIdGenerator> pipelineServiceIdGeneratorProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<DomainHelper> domainHelperProvider, Provider<AhPixelConfigSgwDbManager> ahPixelConfigSgwDbManagerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<ConfigDao> configDaoProvider, Provider<AhPixelService> ahpPixelServiceProvider) {
        return new CapigDataMigrationServiceImpl_Factory(tenantAwareConfigDaoProvider, tenantDbDaoProvider, pipelineDbDaoProvider, dataSourceDbDaoProvider, dataDestinationDbDaoProvider, openBridgeClientProvider, clusterMetadataProvider, pipelineServiceIdGeneratorProvider, telemetryLoggerProvider, domainHelperProvider, ahPixelConfigSgwDbManagerProvider, ahpConfigFeaturesProvider, configDaoProvider, ahpPixelServiceProvider);
    }

    public static CapigDataMigrationServiceImpl newInstance(TenantAwareConfigDao tenantAwareConfigDao, TenantDbDao tenantDbDao, PipelineDbDao pipelineDbDao, DataSourceDbDao dataSourceDbDao, DataDestinationDbDao dataDestinationDbDao, OpenBridgeClient openBridgeClient, ClusterMetadata clusterMetadata, PipelineServiceIdGenerator pipelineServiceIdGenerator, InfraTelemetryPublisher telemetryLogger, DomainHelper domainHelper, AhPixelConfigSgwDbManager ahPixelConfigSgwDbManager, AHPConfigFeatures ahpConfigFeatures, ConfigDao configDao, AhPixelService ahpPixelService) {
        return new CapigDataMigrationServiceImpl(tenantAwareConfigDao, tenantDbDao, pipelineDbDao, dataSourceDbDao, dataDestinationDbDao, openBridgeClient, clusterMetadata, pipelineServiceIdGenerator, telemetryLogger, domainHelper, ahPixelConfigSgwDbManager, ahpConfigFeatures, configDao, ahpPixelService);
    }
}

