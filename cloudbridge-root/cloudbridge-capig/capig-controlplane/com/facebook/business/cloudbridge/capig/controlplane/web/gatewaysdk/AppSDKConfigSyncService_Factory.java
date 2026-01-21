/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations;
import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppSDKConfigSyncService_Factory
implements Factory<AppSDKConfigSyncService> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataDestinationMutations> dataDestinationMutationsProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public AppSDKConfigSyncService_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationMutations> dataDestinationMutationsProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataDestinationMutationsProvider = dataDestinationMutationsProvider;
        this.metricsProvider = metricsProvider;
    }

    public AppSDKConfigSyncService get() {
        return AppSDKConfigSyncService_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataDestinationMutations)this.dataDestinationMutationsProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static AppSDKConfigSyncService_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationMutations> dataDestinationMutationsProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new AppSDKConfigSyncService_Factory(scopesProvider, tenantDbDaoProvider, ahpConfigFeaturesProvider, pipelineDbDaoProvider, dataDestinationMutationsProvider, metricsProvider);
    }

    public static AppSDKConfigSyncService newInstance(CloudBridgeScopes scopes, TenantDbDao tenantDbDao, AHPConfigFeatures ahpConfigFeatures, PipelineDbDao pipelineDbDao, DataDestinationMutations dataDestinationMutations, CloudbridgeMetrics metrics2) {
        return new AppSDKConfigSyncService(scopes, tenantDbDao, ahpConfigFeatures, pipelineDbDao, dataDestinationMutations, metrics2);
    }
}

