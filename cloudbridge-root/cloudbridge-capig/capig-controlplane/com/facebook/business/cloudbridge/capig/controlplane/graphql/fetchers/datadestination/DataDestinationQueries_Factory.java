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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationQueries;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationQueries_Factory
implements Factory<DataDestinationQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;

    public DataDestinationQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataDestinationManager> dataDestinationManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
    }

    public DataDestinationQueries get() {
        return DataDestinationQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get());
    }

    public static DataDestinationQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataDestinationManager> dataDestinationManagerProvider) {
        return new DataDestinationQueries_Factory(scopesProvider, dataDestinationManagerProvider);
    }

    public static DataDestinationQueries newInstance(CloudBridgeScopes scopes, DataDestinationManager dataDestinationManager) {
        return new DataDestinationQueries(scopes, dataDestinationManager);
    }
}

