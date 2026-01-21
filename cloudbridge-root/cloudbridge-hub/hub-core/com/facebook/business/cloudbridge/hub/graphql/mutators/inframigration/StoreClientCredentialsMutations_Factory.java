/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StoreClientCredentialsMutations;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class StoreClientCredentialsMutations_Factory
implements Factory<StoreClientCredentialsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider;
    private final Provider<InfraMigrationCredentialService> infraMigrationCredentialServiceProvider;
    private final Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider;

    public StoreClientCredentialsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider, Provider<InfraMigrationCredentialService> infraMigrationCredentialServiceProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.dataMigrationAuthServiceProvider = dataMigrationAuthServiceProvider;
        this.infraMigrationCredentialServiceProvider = infraMigrationCredentialServiceProvider;
        this.infraTenantPreMigrationServiceProvider = infraTenantPreMigrationServiceProvider;
    }

    public StoreClientCredentialsMutations get() {
        return StoreClientCredentialsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataMigrationAuthService)this.dataMigrationAuthServiceProvider.get(), (InfraMigrationCredentialService)this.infraMigrationCredentialServiceProvider.get(), (InfraTenantPreMigrationService)this.infraTenantPreMigrationServiceProvider.get());
    }

    public static StoreClientCredentialsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider, Provider<InfraMigrationCredentialService> infraMigrationCredentialServiceProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        return new StoreClientCredentialsMutations_Factory(scopesProvider, dataMigrationAuthServiceProvider, infraMigrationCredentialServiceProvider, infraTenantPreMigrationServiceProvider);
    }

    public static StoreClientCredentialsMutations newInstance(CloudBridgeScopes scopes, DataMigrationAuthService dataMigrationAuthService, InfraMigrationCredentialService infraMigrationCredentialService, InfraTenantPreMigrationService infraTenantPreMigrationService) {
        return new StoreClientCredentialsMutations(scopes, dataMigrationAuthService, infraMigrationCredentialService, infraTenantPreMigrationService);
    }
}

