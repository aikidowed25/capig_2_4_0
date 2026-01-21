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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventFiltersQuery;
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
public final class EventFiltersQuery_Factory
implements Factory<EventFiltersQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;

    public EventFiltersQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
    }

    public EventFiltersQuery get() {
        return EventFiltersQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get());
    }

    public static EventFiltersQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider) {
        return new EventFiltersQuery_Factory(scopesProvider, pipelineDbDaoProvider, dataSourceDbDaoProvider);
    }

    public static EventFiltersQuery newInstance(CloudBridgeScopes scopes, PipelineDbDao pipelineDbDao, DataSourceDbDao dataSourceDbDao) {
        return new EventFiltersQuery(scopes, pipelineDbDao, dataSourceDbDao);
    }
}

