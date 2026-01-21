/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateEventFilterMutation;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UpdateEventFilterMutation_Factory
implements Factory<UpdateEventFilterMutation> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<PipelineFilterManager> pipelineFilterManagerProvider;

    public UpdateEventFilterMutation_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineFilterManager> pipelineFilterManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.pipelineFilterManagerProvider = pipelineFilterManagerProvider;
    }

    public UpdateEventFilterMutation get() {
        return UpdateEventFilterMutation_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (PipelineFilterManager)this.pipelineFilterManagerProvider.get());
    }

    public static UpdateEventFilterMutation_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineFilterManager> pipelineFilterManagerProvider) {
        return new UpdateEventFilterMutation_Factory(scopesProvider, pipelineDbDaoProvider, dataSourceDbDaoProvider, pipelineFilterManagerProvider);
    }

    public static UpdateEventFilterMutation newInstance(CloudBridgeScopes scopes, PipelineDbDao pipelineDbDao, DataSourceDbDao dataSourceDbDao, PipelineFilterManager pipelineFilterManager) {
        return new UpdateEventFilterMutation(scopes, pipelineDbDao, dataSourceDbDao, pipelineFilterManager);
    }
}

