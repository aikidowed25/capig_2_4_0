/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.HandleDuplicateTenantsMutations;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HandleDuplicateTenantsMutations_Factory
implements Factory<HandleDuplicateTenantsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider;

    public HandleDuplicateTenantsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.authManagerProvider = authManagerProvider;
        this.infraTenantPreMigrationServiceProvider = infraTenantPreMigrationServiceProvider;
    }

    public HandleDuplicateTenantsMutations get() {
        return HandleDuplicateTenantsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthManager)this.authManagerProvider.get(), (InfraTenantPreMigrationService)this.infraTenantPreMigrationServiceProvider.get());
    }

    public static HandleDuplicateTenantsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        return new HandleDuplicateTenantsMutations_Factory(scopesProvider, authManagerProvider, infraTenantPreMigrationServiceProvider);
    }

    public static HandleDuplicateTenantsMutations newInstance(CloudBridgeScopes scopes, AuthManager authManager, InfraTenantPreMigrationService infraTenantPreMigrationService) {
        return new HandleDuplicateTenantsMutations(scopes, authManager, infraTenantPreMigrationService);
    }
}

