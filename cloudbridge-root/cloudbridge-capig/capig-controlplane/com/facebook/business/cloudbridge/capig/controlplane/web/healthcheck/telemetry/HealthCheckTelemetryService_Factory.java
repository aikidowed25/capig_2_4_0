/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.DataSourceBasedCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.HealthCheckTelemetryService;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HealthCheckTelemetryService_Factory
implements Factory<HealthCheckTelemetryService> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider;
    private final Provider<List<DataSourceBasedCheck>> dataSourceChecksProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public HealthCheckTelemetryService_Factory(Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider, Provider<List<DataSourceBasedCheck>> dataSourceChecksProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.dataSourceChecksProvider = dataSourceChecksProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public HealthCheckTelemetryService get() {
        return HealthCheckTelemetryService_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get(), (PipelineDbDaoCacheWrapper)this.pipelineDbDaoProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestinationDbDaoProvider.get(), (List)this.dataSourceChecksProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static HealthCheckTelemetryService_Factory create(Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider, Provider<List<DataSourceBasedCheck>> dataSourceChecksProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new HealthCheckTelemetryService_Factory(tenantDbDaoProvider, pipelineDbDaoProvider, dataDestinationDbDaoProvider, dataSourceChecksProvider, dataSourceDbDaoProvider, clusterMetadataProvider);
    }

    public static HealthCheckTelemetryService newInstance(TenantDbDao tenantDbDao, PipelineDbDaoCacheWrapper pipelineDbDao, DataDestinationDbDaoCacheWrapper dataDestinationDbDao, List<DataSourceBasedCheck> dataSourceChecks, DataSourceDbDaoCacheWrapper dataSourceDbDao, ClusterMetadata clusterMetadata) {
        return new HealthCheckTelemetryService(tenantDbDao, pipelineDbDao, dataDestinationDbDao, dataSourceChecks, dataSourceDbDao, clusterMetadata);
    }
}

