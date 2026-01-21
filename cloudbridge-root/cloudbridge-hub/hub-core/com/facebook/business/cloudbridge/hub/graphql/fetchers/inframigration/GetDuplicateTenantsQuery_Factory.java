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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetDuplicateTenantsQuery;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GetDuplicateTenantsQuery_Factory
implements Factory<GetDuplicateTenantsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider;

    public GetDuplicateTenantsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.infraTenantPreMigrationServiceProvider = infraTenantPreMigrationServiceProvider;
    }

    public GetDuplicateTenantsQuery get() {
        return GetDuplicateTenantsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (InfraTenantPreMigrationService)this.infraTenantPreMigrationServiceProvider.get());
    }

    public static GetDuplicateTenantsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        return new GetDuplicateTenantsQuery_Factory(scopesProvider, infraTenantPreMigrationServiceProvider);
    }

    public static GetDuplicateTenantsQuery newInstance(CloudBridgeScopes scopes, InfraTenantPreMigrationService infraTenantPreMigrationService) {
        return new GetDuplicateTenantsQuery(scopes, infraTenantPreMigrationService);
    }
}

