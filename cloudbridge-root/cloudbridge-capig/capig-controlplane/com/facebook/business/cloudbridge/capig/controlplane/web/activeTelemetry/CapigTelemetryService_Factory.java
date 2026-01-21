/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.CapigTelemetryService;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CapigTelemetryService_Factory
implements Factory<CapigTelemetryService> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<MetricsProviderList> metricProviderListProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider;

    public CapigTelemetryService_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<MetricsProviderList> metricProviderListProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.tenantAwareConfigAccessorProvider = tenantAwareConfigAccessorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.flagsProvider = flagsProvider;
        this.metricProviderListProvider = metricProviderListProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
    }

    public CapigTelemetryService get() {
        return CapigTelemetryService_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (TenantAwareConfigAccessor)this.tenantAwareConfigAccessorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (MetricsProviderList)this.metricProviderListProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestinationDbDaoProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (PipelineDbDaoCacheWrapper)this.pipelineDbDaoProvider.get());
    }

    public static CapigTelemetryService_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<MetricsProviderList> metricProviderListProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider) {
        return new CapigTelemetryService_Factory(metricsAggregatorProvider, tenantAwareConfigAccessorProvider, clusterMetadataProvider, builtinSolutionsManagerProvider, pipelineManagerProvider, flagsProvider, metricProviderListProvider, dataDestinationDbDaoProvider, dataSourceDbDaoProvider, pipelineDbDaoProvider);
    }

    public static CapigTelemetryService newInstance(MetricsAggregator metricsAggregator, TenantAwareConfigAccessor tenantAwareConfigAccessor, ClusterMetadata clusterMetadata, BuiltinSolutionsManager builtinSolutionsManager, PipelineManager pipelineManager, CloudbridgeFlags flags, MetricsProviderList metricProviderList, DataDestinationDbDaoCacheWrapper dataDestinationDbDao, DataSourceDbDaoCacheWrapper dataSourceDbDao, PipelineDbDaoCacheWrapper pipelineDbDao) {
        return new CapigTelemetryService(metricsAggregator, tenantAwareConfigAccessor, clusterMetadata, builtinSolutionsManager, pipelineManager, flags, metricProviderList, dataDestinationDbDao, dataSourceDbDao, pipelineDbDao);
    }
}

