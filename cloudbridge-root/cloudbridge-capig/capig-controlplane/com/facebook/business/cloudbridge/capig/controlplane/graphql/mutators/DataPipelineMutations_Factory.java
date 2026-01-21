/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataPipelineMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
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
public final class DataPipelineMutations_Factory
implements Factory<DataPipelineMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<PipelineFilterManager> pipelineFilterManagerProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public DataPipelineMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineFilterManager> pipelineFilterManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.pipelineFilterManagerProvider = pipelineFilterManagerProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.configDaoProvider = configDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.flagsProvider = flagsProvider;
    }

    public DataPipelineMutations get() {
        return DataPipelineMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (PipelineFilterManager)this.pipelineFilterManagerProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (ConfigDao)this.configDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static DataPipelineMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineFilterManager> pipelineFilterManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new DataPipelineMutations_Factory(scopesProvider, pipelineManagerProvider, pipelineFilterManagerProvider, tenantDbDaoProvider, dataSourceDbDaoProvider, configDaoProvider, telemetryLoggerProvider, flagsProvider);
    }

    public static DataPipelineMutations newInstance(CloudBridgeScopes scopes, PipelineManager pipelineManager, PipelineFilterManager pipelineFilterManager, TenantDbDao tenantDbDao, DataSourceDbDao dataSourceDbDao, ConfigDao configDao, InfraTelemetryPublisher telemetryLogger, CloudbridgeFlags flags) {
        return new DataPipelineMutations(scopes, pipelineManager, pipelineFilterManager, tenantDbDao, dataSourceDbDao, configDao, telemetryLogger, flags);
    }
}

