/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigratingTenantDataQuery;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GetAllMigratingTenantDataQuery_Factory
implements Factory<GetAllMigratingTenantDataQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider;
    private final Provider<InfraMigrationJobDetailsService> infraMigrationJobDetailsServiceProvider;

    public GetAllMigratingTenantDataQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<InfraMigrationJobDetailsService> infraMigrationJobDetailsServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.dataMigrationAuthManagerProvider = dataMigrationAuthManagerProvider;
        this.infraMigrationJobDetailsServiceProvider = infraMigrationJobDetailsServiceProvider;
    }

    public GetAllMigratingTenantDataQuery get() {
        return GetAllMigratingTenantDataQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataMigrationAuthManager)this.dataMigrationAuthManagerProvider.get(), (InfraMigrationJobDetailsService)this.infraMigrationJobDetailsServiceProvider.get());
    }

    public static GetAllMigratingTenantDataQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<InfraMigrationJobDetailsService> infraMigrationJobDetailsServiceProvider) {
        return new GetAllMigratingTenantDataQuery_Factory(scopesProvider, dataMigrationAuthManagerProvider, infraMigrationJobDetailsServiceProvider);
    }

    public static GetAllMigratingTenantDataQuery newInstance(CloudBridgeScopes scopes, DataMigrationAuthManager dataMigrationAuthManager, InfraMigrationJobDetailsService infraMigrationJobDetailsService) {
        return new GetAllMigratingTenantDataQuery(scopes, dataMigrationAuthManager, infraMigrationJobDetailsService);
    }
}

