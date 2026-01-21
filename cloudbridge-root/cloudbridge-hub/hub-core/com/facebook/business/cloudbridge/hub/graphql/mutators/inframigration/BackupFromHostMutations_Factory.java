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
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.BackupFromHostMutations;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupFromHostMutations_Factory
implements Factory<BackupFromHostMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider;
    private final Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider;
    private final Provider<InfraMigrationService> infraMigrationServiceProvider;

    public BackupFromHostMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<InfraMigrationService> infraMigrationServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.dataMigrationAuthManagerProvider = dataMigrationAuthManagerProvider;
        this.infraMigrationBackupServiceProvider = infraMigrationBackupServiceProvider;
        this.infraMigrationServiceProvider = infraMigrationServiceProvider;
    }

    public BackupFromHostMutations get() {
        return BackupFromHostMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataMigrationAuthManager)this.dataMigrationAuthManagerProvider.get(), (InfraMigrationBackupService)this.infraMigrationBackupServiceProvider.get(), (InfraMigrationService)this.infraMigrationServiceProvider.get());
    }

    public static BackupFromHostMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<InfraMigrationService> infraMigrationServiceProvider) {
        return new BackupFromHostMutations_Factory(scopesProvider, dataMigrationAuthManagerProvider, infraMigrationBackupServiceProvider, infraMigrationServiceProvider);
    }

    public static BackupFromHostMutations newInstance(CloudBridgeScopes scopes, DataMigrationAuthManager dataMigrationAuthManager, InfraMigrationBackupService infraMigrationBackupService, InfraMigrationService infraMigrationService) {
        return new BackupFromHostMutations(scopes, dataMigrationAuthManager, infraMigrationBackupService, infraMigrationService);
    }
}

