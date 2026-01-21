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
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SelectTenantsAndSettingsToMigrateMutations;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SelectTenantsAndSettingsToMigrateMutations_Factory
implements Factory<SelectTenantsAndSettingsToMigrateMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider;
    private final Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider;

    public SelectTenantsAndSettingsToMigrateMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.dataMigrationAuthManagerProvider = dataMigrationAuthManagerProvider;
        this.infraTenantPreMigrationServiceProvider = infraTenantPreMigrationServiceProvider;
    }

    public SelectTenantsAndSettingsToMigrateMutations get() {
        return SelectTenantsAndSettingsToMigrateMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataMigrationAuthManager)this.dataMigrationAuthManagerProvider.get(), (InfraTenantPreMigrationService)this.infraTenantPreMigrationServiceProvider.get());
    }

    public static SelectTenantsAndSettingsToMigrateMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider) {
        return new SelectTenantsAndSettingsToMigrateMutations_Factory(scopesProvider, dataMigrationAuthManagerProvider, infraTenantPreMigrationServiceProvider);
    }

    public static SelectTenantsAndSettingsToMigrateMutations newInstance(CloudBridgeScopes scopes, DataMigrationAuthManager dataMigrationAuthManager, InfraTenantPreMigrationService infraTenantPreMigrationService) {
        return new SelectTenantsAndSettingsToMigrateMutations(scopes, dataMigrationAuthManager, infraTenantPreMigrationService);
    }
}

