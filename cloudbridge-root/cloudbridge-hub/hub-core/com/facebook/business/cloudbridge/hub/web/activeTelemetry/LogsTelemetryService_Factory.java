/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.LogsTelemetryService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LogsTelemetryService_Factory
implements Factory<LogsTelemetryService> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ContainerLogService> containerLogServiceProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;

    public LogsTelemetryService_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<ContainerLogService> containerLogServiceProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.containerLogServiceProvider = containerLogServiceProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
    }

    public LogsTelemetryService get() {
        return LogsTelemetryService_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (ContainerLogService)this.containerLogServiceProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get());
    }

    public static LogsTelemetryService_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<ContainerLogService> containerLogServiceProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider) {
        return new LogsTelemetryService_Factory(clusterMetadataProvider, containerLogServiceProvider, dataSourceDbDaoProvider);
    }

    public static LogsTelemetryService newInstance(ClusterMetadata clusterMetadata, ContainerLogService containerLogService, DataSourceDbDaoCacheWrapper dataSourceDbDao) {
        return new LogsTelemetryService(clusterMetadata, containerLogService, dataSourceDbDao);
    }
}

