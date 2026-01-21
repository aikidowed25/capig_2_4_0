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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourcePixelConfigQuery;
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
public final class DataSourcePixelConfigQuery_Factory
implements Factory<DataSourcePixelConfigQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;

    public DataSourcePixelConfigQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataSourceManager> dataSourceManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
    }

    public DataSourcePixelConfigQuery get() {
        return DataSourcePixelConfigQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get());
    }

    public static DataSourcePixelConfigQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataSourceManager> dataSourceManagerProvider) {
        return new DataSourcePixelConfigQuery_Factory(scopesProvider, dataSourceManagerProvider);
    }

    public static DataSourcePixelConfigQuery newInstance(CloudBridgeScopes scopes, DataSourceManager dataSourceManager) {
        return new DataSourcePixelConfigQuery(scopes, dataSourceManager);
    }
}

