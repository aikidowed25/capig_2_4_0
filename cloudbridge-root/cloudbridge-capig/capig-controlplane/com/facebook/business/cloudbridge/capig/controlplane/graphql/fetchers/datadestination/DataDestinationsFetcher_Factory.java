/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationsFetcher;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationsFetcher_Factory
implements Factory<DataDestinationsFetcher> {
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public DataDestinationsFetcher_Factory(Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.scopesProvider = scopesProvider;
    }

    public DataDestinationsFetcher get() {
        return DataDestinationsFetcher_Factory.newInstance((DataDestinationManager)this.dataDestinationManagerProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static DataDestinationsFetcher_Factory create(Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new DataDestinationsFetcher_Factory(dataDestinationManagerProvider, pipelineDbDaoProvider, scopesProvider);
    }

    public static DataDestinationsFetcher newInstance(DataDestinationManager dataDestinationManager, PipelineDbDao pipelineDbDao, CloudBridgeScopes scopes) {
        return new DataDestinationsFetcher(dataDestinationManager, pipelineDbDao, scopes);
    }
}

