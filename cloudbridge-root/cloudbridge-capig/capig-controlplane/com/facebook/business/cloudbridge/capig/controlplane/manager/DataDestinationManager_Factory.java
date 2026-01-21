/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationManager_Factory
implements Factory<DataDestinationManager> {
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<ClusterSecretService> secretServiceProvider;
    private final Provider<AudienceStoreService> audienceStoreServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<WebRequestScreener> webRequestScreenerProvider;

    public DataDestinationManager_Factory(Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<DomainHelper> domainHelperProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<ClusterSecretService> secretServiceProvider, Provider<AudienceStoreService> audienceStoreServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.secretServiceProvider = secretServiceProvider;
        this.audienceStoreServiceProvider = audienceStoreServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
    }

    public DataDestinationManager get() {
        return DataDestinationManager_Factory.newInstance((DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (ClusterSecretService)this.secretServiceProvider.get(), (AudienceStoreService)this.audienceStoreServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (WebRequestScreener)this.webRequestScreenerProvider.get());
    }

    public static DataDestinationManager_Factory create(Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<DomainHelper> domainHelperProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<ClusterSecretService> secretServiceProvider, Provider<AudienceStoreService> audienceStoreServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        return new DataDestinationManager_Factory(dataDestinationDbDaoProvider, openBridgeClientProvider, domainHelperProvider, pipelineDbDaoProvider, secretServiceProvider, audienceStoreServiceProvider, clusterMetadataProvider, tenantDbDaoProvider, ahpConfigFeaturesProvider, webRequestScreenerProvider);
    }

    public static DataDestinationManager newInstance(DataDestinationDbDao dataDestinationDbDao, OpenBridgeClient openBridgeClient, DomainHelper domainHelper, PipelineDbDao pipelineDbDao, ClusterSecretService secretService, AudienceStoreService audienceStoreService, ClusterMetadata clusterMetadata, TenantDbDao tenantDbDao, AHPConfigFeatures ahpConfigFeatures, WebRequestScreener webRequestScreener) {
        return new DataDestinationManager(dataDestinationDbDao, openBridgeClient, domainHelper, pipelineDbDao, secretService, audienceStoreService, clusterMetadata, tenantDbDao, ahpConfigFeatures, webRequestScreener);
    }
}

