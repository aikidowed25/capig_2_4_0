/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceManager_Factory
implements Factory<DataSourceManager> {
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<AhPixelService> ahPixelServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public DataSourceManager_Factory(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<DomainHelper> domainHelperProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.ahPixelServiceProvider = ahPixelServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public DataSourceManager get() {
        return DataSourceManager_Factory.newInstance((DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get(), (AhPixelService)this.ahPixelServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static DataSourceManager_Factory create(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<DomainHelper> domainHelperProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<AhPixelService> ahPixelServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new DataSourceManager_Factory(dataSourceDbDaoProvider, pipelineDbDaoProvider, tenantDbDaoProvider, ahpConfigFeaturesProvider, domainHelperProvider, openBridgeClientProvider, ahPixelServiceProvider, clusterMetadataProvider);
    }

    public static DataSourceManager newInstance(DataSourceDbDao dataSourceDbDao, PipelineDbDao pipelineDbDao, TenantDbDao tenantDbDao, AHPConfigFeatures ahpConfigFeatures, DomainHelper domainHelper, OpenBridgeClient openBridgeClient, AhPixelService ahPixelService, ClusterMetadata clusterMetadata) {
        return new DataSourceManager(dataSourceDbDao, pipelineDbDao, tenantDbDao, ahpConfigFeatures, domainHelper, openBridgeClient, ahPixelService, clusterMetadata);
    }
}

