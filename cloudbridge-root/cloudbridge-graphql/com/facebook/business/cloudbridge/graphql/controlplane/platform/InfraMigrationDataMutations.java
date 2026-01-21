/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.BackupTenantsFromHostResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.HandleDuplicateTenantsResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.InfraMigrationInstanceDetailsResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigrateInstanceResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigratePartnerFeaturesResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SelectTenantsAndSettingsToMigrateResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SetIsMigratingInstanceResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.StopDomainManagementCronJobsResultDTO
 *  graphql.schema.DataFetcher
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.BackupTenantsFromHostResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.HandleDuplicateTenantsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.InfraMigrationInstanceDetailsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigrateInstanceResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigratePartnerFeaturesResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SelectTenantsAndSettingsToMigrateResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SetIsMigratingInstanceResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.StopDomainManagementCronJobsResultDTO;
import graphql.schema.DataFetcher;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u00a5\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0003\u0012\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u0003\u0012\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u00a2\u0006\u0002\u0010\u0014R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataMutations;", "", "storeClientCredentials", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/InfraMigrationInstanceDetailsResultDTO;", "selectTenantsAndSettingsToMigrate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/SelectTenantsAndSettingsToMigrateResultDTO;", "handleDuplicateTenants", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/HandleDuplicateTenantsResultDTO;", "migrateInstance", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/MigrateInstanceResultDTO;", "setIsMigratingInstance", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/SetIsMigratingInstanceResultDTO;", "backupFromHostMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/BackupTenantsFromHostResultDTO;", "stopDomainManagementCronJobsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/StopDomainManagementCronJobsResultDTO;", "migratePartnerFeaturesMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/MigratePartnerFeaturesResultDTO;", "(Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;)V", "getBackupFromHostMutations", "()Lgraphql/schema/DataFetcher;", "getHandleDuplicateTenants", "getMigrateInstance", "getMigratePartnerFeaturesMutations", "getSelectTenantsAndSettingsToMigrate", "getSetIsMigratingInstance", "getStopDomainManagementCronJobsMutations", "getStoreClientCredentials", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class InfraMigrationDataMutations {
    @NotNull
    private final DataFetcher<CompletionStage<InfraMigrationInstanceDetailsResultDTO>> storeClientCredentials;
    @NotNull
    private final DataFetcher<CompletionStage<SelectTenantsAndSettingsToMigrateResultDTO>> selectTenantsAndSettingsToMigrate;
    @NotNull
    private final DataFetcher<CompletionStage<HandleDuplicateTenantsResultDTO>> handleDuplicateTenants;
    @NotNull
    private final DataFetcher<CompletionStage<MigrateInstanceResultDTO>> migrateInstance;
    @NotNull
    private final DataFetcher<CompletionStage<SetIsMigratingInstanceResultDTO>> setIsMigratingInstance;
    @NotNull
    private final DataFetcher<CompletionStage<BackupTenantsFromHostResultDTO>> backupFromHostMutations;
    @NotNull
    private final DataFetcher<CompletionStage<StopDomainManagementCronJobsResultDTO>> stopDomainManagementCronJobsMutations;
    @NotNull
    private final DataFetcher<CompletionStage<MigratePartnerFeaturesResultDTO>> migratePartnerFeaturesMutations;

    public InfraMigrationDataMutations(@NotNull DataFetcher<CompletionStage<InfraMigrationInstanceDetailsResultDTO>> storeClientCredentials, @NotNull DataFetcher<CompletionStage<SelectTenantsAndSettingsToMigrateResultDTO>> selectTenantsAndSettingsToMigrate, @NotNull DataFetcher<CompletionStage<HandleDuplicateTenantsResultDTO>> handleDuplicateTenants, @NotNull DataFetcher<CompletionStage<MigrateInstanceResultDTO>> migrateInstance, @NotNull DataFetcher<CompletionStage<SetIsMigratingInstanceResultDTO>> setIsMigratingInstance, @NotNull DataFetcher<CompletionStage<BackupTenantsFromHostResultDTO>> backupFromHostMutations, @NotNull DataFetcher<CompletionStage<StopDomainManagementCronJobsResultDTO>> stopDomainManagementCronJobsMutations, @NotNull DataFetcher<CompletionStage<MigratePartnerFeaturesResultDTO>> migratePartnerFeaturesMutations) {
        Intrinsics.checkNotNullParameter(storeClientCredentials, (String)"storeClientCredentials");
        Intrinsics.checkNotNullParameter(selectTenantsAndSettingsToMigrate, (String)"selectTenantsAndSettingsToMigrate");
        Intrinsics.checkNotNullParameter(handleDuplicateTenants, (String)"handleDuplicateTenants");
        Intrinsics.checkNotNullParameter(migrateInstance, (String)"migrateInstance");
        Intrinsics.checkNotNullParameter(setIsMigratingInstance, (String)"setIsMigratingInstance");
        Intrinsics.checkNotNullParameter(backupFromHostMutations, (String)"backupFromHostMutations");
        Intrinsics.checkNotNullParameter(stopDomainManagementCronJobsMutations, (String)"stopDomainManagementCronJobsMutations");
        Intrinsics.checkNotNullParameter(migratePartnerFeaturesMutations, (String)"migratePartnerFeaturesMutations");
        this.storeClientCredentials = storeClientCredentials;
        this.selectTenantsAndSettingsToMigrate = selectTenantsAndSettingsToMigrate;
        this.handleDuplicateTenants = handleDuplicateTenants;
        this.migrateInstance = migrateInstance;
        this.setIsMigratingInstance = setIsMigratingInstance;
        this.backupFromHostMutations = backupFromHostMutations;
        this.stopDomainManagementCronJobsMutations = stopDomainManagementCronJobsMutations;
        this.migratePartnerFeaturesMutations = migratePartnerFeaturesMutations;
    }

    @NotNull
    public final DataFetcher<CompletionStage<InfraMigrationInstanceDetailsResultDTO>> getStoreClientCredentials() {
        return this.storeClientCredentials;
    }

    @NotNull
    public final DataFetcher<CompletionStage<SelectTenantsAndSettingsToMigrateResultDTO>> getSelectTenantsAndSettingsToMigrate() {
        return this.selectTenantsAndSettingsToMigrate;
    }

    @NotNull
    public final DataFetcher<CompletionStage<HandleDuplicateTenantsResultDTO>> getHandleDuplicateTenants() {
        return this.handleDuplicateTenants;
    }

    @NotNull
    public final DataFetcher<CompletionStage<MigrateInstanceResultDTO>> getMigrateInstance() {
        return this.migrateInstance;
    }

    @NotNull
    public final DataFetcher<CompletionStage<SetIsMigratingInstanceResultDTO>> getSetIsMigratingInstance() {
        return this.setIsMigratingInstance;
    }

    @NotNull
    public final DataFetcher<CompletionStage<BackupTenantsFromHostResultDTO>> getBackupFromHostMutations() {
        return this.backupFromHostMutations;
    }

    @NotNull
    public final DataFetcher<CompletionStage<StopDomainManagementCronJobsResultDTO>> getStopDomainManagementCronJobsMutations() {
        return this.stopDomainManagementCronJobsMutations;
    }

    @NotNull
    public final DataFetcher<CompletionStage<MigratePartnerFeaturesResultDTO>> getMigratePartnerFeaturesMutations() {
        return this.migratePartnerFeaturesMutations;
    }
}

