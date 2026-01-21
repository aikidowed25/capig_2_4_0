/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.BackupFromHostMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.HandleDuplicateTenantsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigrateInstanceMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigratePartnerFeaturesMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SelectTenantsAndSettingsToMigrateMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SetIsMigratingInstanceMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StopDomainManagementCronJobsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StoreClientCredentialsMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.BackupFromHostMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.HandleDuplicateTenantsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigrateInstanceMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigratePartnerFeaturesMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SelectTenantsAndSettingsToMigrateMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SetIsMigratingInstanceMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StopDomainManagementCronJobsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StoreClientCredentialsMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideInfraMigrationMutationFactory
implements Factory<InfraMigrationDataMutations> {
    private final Provider<HandleDuplicateTenantsMutations> handleDuplicateTenantsMutationsProvider;
    private final Provider<StoreClientCredentialsMutations> storeClientCredentialsMutationsProvider;
    private final Provider<SelectTenantsAndSettingsToMigrateMutations> selectTenantsAndSettingsToMigrateMutationsProvider;
    private final Provider<MigrateInstanceMutations> migrateInstanceMutationsProvider;
    private final Provider<SetIsMigratingInstanceMutations> setIsMigratingInstanceMutationsProvider;
    private final Provider<BackupFromHostMutations> backupFromHostMutationsProvider;
    private final Provider<StopDomainManagementCronJobsMutations> stopDomainManagementCronJobsMutationsProvider;
    private final Provider<MigratePartnerFeaturesMutations> migratePartnerFeaturesMutationsProvider;

    public PlatformGraphQLModule_ProvideInfraMigrationMutationFactory(Provider<HandleDuplicateTenantsMutations> handleDuplicateTenantsMutationsProvider, Provider<StoreClientCredentialsMutations> storeClientCredentialsMutationsProvider, Provider<SelectTenantsAndSettingsToMigrateMutations> selectTenantsAndSettingsToMigrateMutationsProvider, Provider<MigrateInstanceMutations> migrateInstanceMutationsProvider, Provider<SetIsMigratingInstanceMutations> setIsMigratingInstanceMutationsProvider, Provider<BackupFromHostMutations> backupFromHostMutationsProvider, Provider<StopDomainManagementCronJobsMutations> stopDomainManagementCronJobsMutationsProvider, Provider<MigratePartnerFeaturesMutations> migratePartnerFeaturesMutationsProvider) {
        this.handleDuplicateTenantsMutationsProvider = handleDuplicateTenantsMutationsProvider;
        this.storeClientCredentialsMutationsProvider = storeClientCredentialsMutationsProvider;
        this.selectTenantsAndSettingsToMigrateMutationsProvider = selectTenantsAndSettingsToMigrateMutationsProvider;
        this.migrateInstanceMutationsProvider = migrateInstanceMutationsProvider;
        this.setIsMigratingInstanceMutationsProvider = setIsMigratingInstanceMutationsProvider;
        this.backupFromHostMutationsProvider = backupFromHostMutationsProvider;
        this.stopDomainManagementCronJobsMutationsProvider = stopDomainManagementCronJobsMutationsProvider;
        this.migratePartnerFeaturesMutationsProvider = migratePartnerFeaturesMutationsProvider;
    }

    public InfraMigrationDataMutations get() {
        return PlatformGraphQLModule_ProvideInfraMigrationMutationFactory.provideInfraMigrationMutation((HandleDuplicateTenantsMutations)this.handleDuplicateTenantsMutationsProvider.get(), (StoreClientCredentialsMutations)this.storeClientCredentialsMutationsProvider.get(), (SelectTenantsAndSettingsToMigrateMutations)this.selectTenantsAndSettingsToMigrateMutationsProvider.get(), (MigrateInstanceMutations)this.migrateInstanceMutationsProvider.get(), (SetIsMigratingInstanceMutations)this.setIsMigratingInstanceMutationsProvider.get(), (BackupFromHostMutations)this.backupFromHostMutationsProvider.get(), (StopDomainManagementCronJobsMutations)this.stopDomainManagementCronJobsMutationsProvider.get(), (MigratePartnerFeaturesMutations)this.migratePartnerFeaturesMutationsProvider.get());
    }

    public static PlatformGraphQLModule_ProvideInfraMigrationMutationFactory create(Provider<HandleDuplicateTenantsMutations> handleDuplicateTenantsMutationsProvider, Provider<StoreClientCredentialsMutations> storeClientCredentialsMutationsProvider, Provider<SelectTenantsAndSettingsToMigrateMutations> selectTenantsAndSettingsToMigrateMutationsProvider, Provider<MigrateInstanceMutations> migrateInstanceMutationsProvider, Provider<SetIsMigratingInstanceMutations> setIsMigratingInstanceMutationsProvider, Provider<BackupFromHostMutations> backupFromHostMutationsProvider, Provider<StopDomainManagementCronJobsMutations> stopDomainManagementCronJobsMutationsProvider, Provider<MigratePartnerFeaturesMutations> migratePartnerFeaturesMutationsProvider) {
        return new PlatformGraphQLModule_ProvideInfraMigrationMutationFactory(handleDuplicateTenantsMutationsProvider, storeClientCredentialsMutationsProvider, selectTenantsAndSettingsToMigrateMutationsProvider, migrateInstanceMutationsProvider, setIsMigratingInstanceMutationsProvider, backupFromHostMutationsProvider, stopDomainManagementCronJobsMutationsProvider, migratePartnerFeaturesMutationsProvider);
    }

    public static InfraMigrationDataMutations provideInfraMigrationMutation(HandleDuplicateTenantsMutations handleDuplicateTenantsMutations, StoreClientCredentialsMutations storeClientCredentialsMutations, SelectTenantsAndSettingsToMigrateMutations selectTenantsAndSettingsToMigrateMutations, MigrateInstanceMutations migrateInstanceMutations, SetIsMigratingInstanceMutations setIsMigratingInstanceMutations, BackupFromHostMutations backupFromHostMutations, StopDomainManagementCronJobsMutations stopDomainManagementCronJobsMutations, MigratePartnerFeaturesMutations migratePartnerFeaturesMutations) {
        return (InfraMigrationDataMutations)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideInfraMigrationMutation(handleDuplicateTenantsMutations, storeClientCredentialsMutations, selectTenantsAndSettingsToMigrateMutations, migrateInstanceMutations, setIsMigratingInstanceMutations, backupFromHostMutations, stopDomainManagementCronJobsMutations, migratePartnerFeaturesMutations));
    }
}

