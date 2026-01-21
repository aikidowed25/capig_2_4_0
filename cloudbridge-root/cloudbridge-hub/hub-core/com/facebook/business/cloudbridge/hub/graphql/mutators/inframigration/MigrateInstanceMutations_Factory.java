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
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigrateInstanceMutations;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MigrateInstanceMutations_Factory
implements Factory<MigrateInstanceMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<InfraMigrationService> infraMigrationServiceProvider;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider;

    public MigrateInstanceMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.infraMigrationServiceProvider = infraMigrationServiceProvider;
        this.dataMigrationAuthManagerProvider = dataMigrationAuthManagerProvider;
    }

    public MigrateInstanceMutations get() {
        return MigrateInstanceMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (InfraMigrationService)this.infraMigrationServiceProvider.get(), (DataMigrationAuthManager)this.dataMigrationAuthManagerProvider.get());
    }

    public static MigrateInstanceMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider) {
        return new MigrateInstanceMutations_Factory(scopesProvider, infraMigrationServiceProvider, dataMigrationAuthManagerProvider);
    }

    public static MigrateInstanceMutations newInstance(CloudBridgeScopes scopes, InfraMigrationService infraMigrationService, DataMigrationAuthManager dataMigrationAuthManager) {
        return new MigrateInstanceMutations(scopes, infraMigrationService, dataMigrationAuthManager);
    }
}

