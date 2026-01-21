/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.AutomaticMigrationResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.CheckOnLatestVersionResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetAllMigratingTenantDataResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetDuplicateTenantsResultDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.InstallationDetailsDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.PartnerFeaturesAvailabilityDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO
 *  graphql.schema.DataFetcher
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.AutomaticMigrationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.CheckOnLatestVersionResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetAllMigratingTenantDataResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetDuplicateTenantsResultDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InstallationDetailsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.PartnerFeaturesAvailabilityDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import graphql.schema.DataFetcher;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u00a9\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f0\u00040\u0003\u0012\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u0003\u0012\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u0012\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\u00040\u0003\u0012\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u0003\u0012\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00040\u0003\u0012\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u0003\u0012\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00040\u0003\u0012\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00040\u0003\u00a2\u0006\u0002\u0010\u001fR\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010!R#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010!R#\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010!R\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010!R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010!\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataQueries;", "", "getAllTenants", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsDTO;", "getAllMigratingTenantData", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/GetAllMigratingTenantDataResultDTO;", "getDuplicateTenants", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/GetDuplicateTenantsResultDTO;", "getMigrationStatus", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InfraMigrationStatusDTO;", "getTenantMigrationStatus", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantMigrationStatusDTO;", "getAllMigrations", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "isMigratingInstance", "", "tenantBackups", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupsDTO;", "getMigrationTenants", "fetchInstallationLink", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InstallationDetailsDTO;", "partnerFeaturesAvailability", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/PartnerFeaturesAvailabilityDTO;", "checkOnLatestVersionResult", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/CheckOnLatestVersionResultDTO;", "domainMigrationConfigQuery", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DomainMigrationConfigDTO;", "isAutomaticMigration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/AutomaticMigrationResultDTO;", "(Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;Lgraphql/schema/DataFetcher;)V", "getCheckOnLatestVersionResult", "()Lgraphql/schema/DataFetcher;", "getDomainMigrationConfigQuery", "getFetchInstallationLink", "getGetAllMigratingTenantData", "getGetAllMigrations", "getGetAllTenants", "getGetDuplicateTenants", "getGetMigrationStatus", "getGetMigrationTenants", "getGetTenantMigrationStatus", "getPartnerFeaturesAvailability", "getTenantBackups", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class InfraMigrationDataQueries {
    @NotNull
    private final DataFetcher<CompletionStage<TenantsDTO>> getAllTenants;
    @NotNull
    private final DataFetcher<CompletionStage<GetAllMigratingTenantDataResultDTO>> getAllMigratingTenantData;
    @NotNull
    private final DataFetcher<CompletionStage<GetDuplicateTenantsResultDTO>> getDuplicateTenants;
    @NotNull
    private final DataFetcher<CompletionStage<InfraMigrationStatusDTO>> getMigrationStatus;
    @NotNull
    private final DataFetcher<CompletionStage<TenantMigrationStatusDTO>> getTenantMigrationStatus;
    @NotNull
    private final DataFetcher<CompletionStage<ConnectionDTO<InfraMigrationStatusDTO>>> getAllMigrations;
    @NotNull
    private final DataFetcher<CompletionStage<Boolean>> isMigratingInstance;
    @NotNull
    private final DataFetcher<CompletionStage<TenantBackupsDTO>> tenantBackups;
    @NotNull
    private final DataFetcher<CompletionStage<ConnectionDTO<TenantMigrationStatusDTO>>> getMigrationTenants;
    @NotNull
    private final DataFetcher<CompletionStage<InstallationDetailsDTO>> fetchInstallationLink;
    @NotNull
    private final DataFetcher<CompletionStage<PartnerFeaturesAvailabilityDTO>> partnerFeaturesAvailability;
    @NotNull
    private final DataFetcher<CompletionStage<CheckOnLatestVersionResultDTO>> checkOnLatestVersionResult;
    @NotNull
    private final DataFetcher<CompletionStage<DomainMigrationConfigDTO>> domainMigrationConfigQuery;
    @NotNull
    private final DataFetcher<CompletionStage<AutomaticMigrationResultDTO>> isAutomaticMigration;

    public InfraMigrationDataQueries(@NotNull DataFetcher<CompletionStage<TenantsDTO>> getAllTenants, @NotNull DataFetcher<CompletionStage<GetAllMigratingTenantDataResultDTO>> getAllMigratingTenantData, @NotNull DataFetcher<CompletionStage<GetDuplicateTenantsResultDTO>> getDuplicateTenants, @NotNull DataFetcher<CompletionStage<InfraMigrationStatusDTO>> getMigrationStatus, @NotNull DataFetcher<CompletionStage<TenantMigrationStatusDTO>> getTenantMigrationStatus, @NotNull DataFetcher<CompletionStage<ConnectionDTO<InfraMigrationStatusDTO>>> getAllMigrations, @NotNull DataFetcher<CompletionStage<Boolean>> isMigratingInstance, @NotNull DataFetcher<CompletionStage<TenantBackupsDTO>> tenantBackups, @NotNull DataFetcher<CompletionStage<ConnectionDTO<TenantMigrationStatusDTO>>> getMigrationTenants, @NotNull DataFetcher<CompletionStage<InstallationDetailsDTO>> fetchInstallationLink, @NotNull DataFetcher<CompletionStage<PartnerFeaturesAvailabilityDTO>> partnerFeaturesAvailability, @NotNull DataFetcher<CompletionStage<CheckOnLatestVersionResultDTO>> checkOnLatestVersionResult, @NotNull DataFetcher<CompletionStage<DomainMigrationConfigDTO>> domainMigrationConfigQuery, @NotNull DataFetcher<CompletionStage<AutomaticMigrationResultDTO>> isAutomaticMigration) {
        Intrinsics.checkNotNullParameter(getAllTenants, (String)"getAllTenants");
        Intrinsics.checkNotNullParameter(getAllMigratingTenantData, (String)"getAllMigratingTenantData");
        Intrinsics.checkNotNullParameter(getDuplicateTenants, (String)"getDuplicateTenants");
        Intrinsics.checkNotNullParameter(getMigrationStatus, (String)"getMigrationStatus");
        Intrinsics.checkNotNullParameter(getTenantMigrationStatus, (String)"getTenantMigrationStatus");
        Intrinsics.checkNotNullParameter(getAllMigrations, (String)"getAllMigrations");
        Intrinsics.checkNotNullParameter(isMigratingInstance, (String)"isMigratingInstance");
        Intrinsics.checkNotNullParameter(tenantBackups, (String)"tenantBackups");
        Intrinsics.checkNotNullParameter(getMigrationTenants, (String)"getMigrationTenants");
        Intrinsics.checkNotNullParameter(fetchInstallationLink, (String)"fetchInstallationLink");
        Intrinsics.checkNotNullParameter(partnerFeaturesAvailability, (String)"partnerFeaturesAvailability");
        Intrinsics.checkNotNullParameter(checkOnLatestVersionResult, (String)"checkOnLatestVersionResult");
        Intrinsics.checkNotNullParameter(domainMigrationConfigQuery, (String)"domainMigrationConfigQuery");
        Intrinsics.checkNotNullParameter(isAutomaticMigration, (String)"isAutomaticMigration");
        this.getAllTenants = getAllTenants;
        this.getAllMigratingTenantData = getAllMigratingTenantData;
        this.getDuplicateTenants = getDuplicateTenants;
        this.getMigrationStatus = getMigrationStatus;
        this.getTenantMigrationStatus = getTenantMigrationStatus;
        this.getAllMigrations = getAllMigrations;
        this.isMigratingInstance = isMigratingInstance;
        this.tenantBackups = tenantBackups;
        this.getMigrationTenants = getMigrationTenants;
        this.fetchInstallationLink = fetchInstallationLink;
        this.partnerFeaturesAvailability = partnerFeaturesAvailability;
        this.checkOnLatestVersionResult = checkOnLatestVersionResult;
        this.domainMigrationConfigQuery = domainMigrationConfigQuery;
        this.isAutomaticMigration = isAutomaticMigration;
    }

    @NotNull
    public final DataFetcher<CompletionStage<TenantsDTO>> getGetAllTenants() {
        return this.getAllTenants;
    }

    @NotNull
    public final DataFetcher<CompletionStage<GetAllMigratingTenantDataResultDTO>> getGetAllMigratingTenantData() {
        return this.getAllMigratingTenantData;
    }

    @NotNull
    public final DataFetcher<CompletionStage<GetDuplicateTenantsResultDTO>> getGetDuplicateTenants() {
        return this.getDuplicateTenants;
    }

    @NotNull
    public final DataFetcher<CompletionStage<InfraMigrationStatusDTO>> getGetMigrationStatus() {
        return this.getMigrationStatus;
    }

    @NotNull
    public final DataFetcher<CompletionStage<TenantMigrationStatusDTO>> getGetTenantMigrationStatus() {
        return this.getTenantMigrationStatus;
    }

    @NotNull
    public final DataFetcher<CompletionStage<ConnectionDTO<InfraMigrationStatusDTO>>> getGetAllMigrations() {
        return this.getAllMigrations;
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> isMigratingInstance() {
        return this.isMigratingInstance;
    }

    @NotNull
    public final DataFetcher<CompletionStage<TenantBackupsDTO>> getTenantBackups() {
        return this.tenantBackups;
    }

    @NotNull
    public final DataFetcher<CompletionStage<ConnectionDTO<TenantMigrationStatusDTO>>> getGetMigrationTenants() {
        return this.getMigrationTenants;
    }

    @NotNull
    public final DataFetcher<CompletionStage<InstallationDetailsDTO>> getFetchInstallationLink() {
        return this.fetchInstallationLink;
    }

    @NotNull
    public final DataFetcher<CompletionStage<PartnerFeaturesAvailabilityDTO>> getPartnerFeaturesAvailability() {
        return this.partnerFeaturesAvailability;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CheckOnLatestVersionResultDTO>> getCheckOnLatestVersionResult() {
        return this.checkOnLatestVersionResult;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DomainMigrationConfigDTO>> getDomainMigrationConfigQuery() {
        return this.domainMigrationConfigQuery;
    }

    @NotNull
    public final DataFetcher<CompletionStage<AutomaticMigrationResultDTO>> isAutomaticMigration() {
        return this.isAutomaticMigration;
    }
}

