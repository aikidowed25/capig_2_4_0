/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourcesQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourcesQuery_Factory
implements Factory<DataSourcesQuery> {
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public DataSourcesQuery_Factory(Provider<DataSourceManager> dataSourceManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.scopesProvider = scopesProvider;
    }

    public DataSourcesQuery get() {
        return DataSourcesQuery_Factory.newInstance((DataSourceManager)this.dataSourceManagerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static DataSourcesQuery_Factory create(Provider<DataSourceManager> dataSourceManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new DataSourcesQuery_Factory(dataSourceManagerProvider, scopesProvider);
    }

    public static DataSourcesQuery newInstance(DataSourceManager dataSourceManager, CloudBridgeScopes scopes) {
        return new DataSourcesQuery(dataSourceManager, scopes);
    }
}

