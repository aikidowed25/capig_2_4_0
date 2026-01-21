/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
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
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SignalStatusManager_Factory
implements Factory<SignalStatusManager> {
    private final Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public SignalStatusManager_Factory(Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.dataSetHealthCheckDbDaoProvider = dataSetHealthCheckDbDaoProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.flagsProvider = flagsProvider;
        this.scopesProvider = scopesProvider;
    }

    public SignalStatusManager get() {
        return SignalStatusManager_Factory.newInstance((DataSetHealthCheckDbDao)this.dataSetHealthCheckDbDaoProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static SignalStatusManager_Factory create(Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new SignalStatusManager_Factory(dataSetHealthCheckDbDaoProvider, metricsAggregatorProvider, pipelineManagerProvider, dataDestinationManagerProvider, dataSourceManagerProvider, flagsProvider, scopesProvider);
    }

    public static SignalStatusManager newInstance(DataSetHealthCheckDbDao dataSetHealthCheckDbDao, MetricsAggregator metricsAggregator, PipelineManager pipelineManager, DataDestinationManager dataDestinationManager, DataSourceManager dataSourceManager, CloudbridgeFlags flags, CloudBridgeScopes scopes) {
        return new SignalStatusManager(dataSetHealthCheckDbDao, metricsAggregator, pipelineManager, dataDestinationManager, dataSourceManager, flags, scopes);
    }
}

