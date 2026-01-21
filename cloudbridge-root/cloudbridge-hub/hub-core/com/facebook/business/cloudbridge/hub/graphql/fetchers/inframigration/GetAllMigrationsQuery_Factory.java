/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigrationsQuery;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GetAllMigrationsQuery_Factory
implements Factory<GetAllMigrationsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<InfraMigrationService> infraMigrationServiceProvider;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthServiceProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<UserManager> userManagerProvider;

    public GetAllMigrationsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<DataMigrationAuthManager> dataMigrationAuthServiceProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.infraMigrationServiceProvider = infraMigrationServiceProvider;
        this.dataMigrationAuthServiceProvider = dataMigrationAuthServiceProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.userManagerProvider = userManagerProvider;
    }

    public GetAllMigrationsQuery get() {
        return GetAllMigrationsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (InfraMigrationService)this.infraMigrationServiceProvider.get(), (DataMigrationAuthManager)this.dataMigrationAuthServiceProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (UserManager)this.userManagerProvider.get());
    }

    public static GetAllMigrationsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<DataMigrationAuthManager> dataMigrationAuthServiceProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider) {
        return new GetAllMigrationsQuery_Factory(scopesProvider, infraMigrationServiceProvider, dataMigrationAuthServiceProvider, tenantManagerProvider, userManagerProvider);
    }

    public static GetAllMigrationsQuery newInstance(CloudBridgeScopes scopes, InfraMigrationService infraMigrationService, DataMigrationAuthManager dataMigrationAuthService, TenantManager tenantManager, UserManager userManager) {
        return new GetAllMigrationsQuery(scopes, infraMigrationService, dataMigrationAuthService, tenantManager, userManager);
    }
}

