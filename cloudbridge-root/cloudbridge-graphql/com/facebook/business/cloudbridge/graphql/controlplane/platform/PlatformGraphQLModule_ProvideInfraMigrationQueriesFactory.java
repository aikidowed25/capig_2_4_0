/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.AutomaticMigrationQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.CheckOnLatestVersionQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.DomainMigrationConfigQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.FetchInstallationLinkQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigratingTenantDataQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigrationsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllTenantQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetDuplicateTenantsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetMigrationStatusQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetMigrationTenantsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetTenantMigrationStatusQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.MigratingInstanceFlagQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.PartnerFeaturesAvailabilityQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.TenantBackupsQuery
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.AutomaticMigrationQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.CheckOnLatestVersionQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.DomainMigrationConfigQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.FetchInstallationLinkQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigratingTenantDataQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigrationsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllTenantQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetDuplicateTenantsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetMigrationStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetMigrationTenantsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetTenantMigrationStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.MigratingInstanceFlagQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.PartnerFeaturesAvailabilityQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.TenantBackupsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideInfraMigrationQueriesFactory
implements Factory<InfraMigrationDataQueries> {
    private final Provider<GetAllTenantQuery> getAllTenantQueryProvider;
    private final Provider<GetAllMigratingTenantDataQuery> getAllMigratingTenantDataQueryProvider;
    private final Provider<GetDuplicateTenantsQuery> getDuplicateTenantsQueryProvider;
    private final Provider<GetMigrationStatusQuery> getMigrationStatusQueryProvider;
    private final Provider<GetTenantMigrationStatusQuery> getTenantMigrationStatusQueryProvider;
    private final Provider<GetAllMigrationsQuery> getAllMigrationsQueryProvider;
    private final Provider<MigratingInstanceFlagQuery> migratingInstanceFlagQueryProvider;
    private final Provider<TenantBackupsQuery> tenantBackupsQueryProvider;
    private final Provider<GetMigrationTenantsQuery> getMigrationTenantsQueryProvider;
    private final Provider<PartnerFeaturesAvailabilityQuery> partnerFeaturesAvailabilityQueryProvider;
    private final Provider<FetchInstallationLinkQuery> fetchInstallationLinkQueryProvider;
    private final Provider<CheckOnLatestVersionQuery> checkOnLatestVersionQueryProvider;
    private final Provider<DomainMigrationConfigQuery> domainMigrationConfigQueryProvider;
    private final Provider<AutomaticMigrationQuery> automaticMigrationQueryProvider;

    public PlatformGraphQLModule_ProvideInfraMigrationQueriesFactory(Provider<GetAllTenantQuery> getAllTenantQueryProvider, Provider<GetAllMigratingTenantDataQuery> getAllMigratingTenantDataQueryProvider, Provider<GetDuplicateTenantsQuery> getDuplicateTenantsQueryProvider, Provider<GetMigrationStatusQuery> getMigrationStatusQueryProvider, Provider<GetTenantMigrationStatusQuery> getTenantMigrationStatusQueryProvider, Provider<GetAllMigrationsQuery> getAllMigrationsQueryProvider, Provider<MigratingInstanceFlagQuery> migratingInstanceFlagQueryProvider, Provider<TenantBackupsQuery> tenantBackupsQueryProvider, Provider<GetMigrationTenantsQuery> getMigrationTenantsQueryProvider, Provider<PartnerFeaturesAvailabilityQuery> partnerFeaturesAvailabilityQueryProvider, Provider<FetchInstallationLinkQuery> fetchInstallationLinkQueryProvider, Provider<CheckOnLatestVersionQuery> checkOnLatestVersionQueryProvider, Provider<DomainMigrationConfigQuery> domainMigrationConfigQueryProvider, Provider<AutomaticMigrationQuery> automaticMigrationQueryProvider) {
        this.getAllTenantQueryProvider = getAllTenantQueryProvider;
        this.getAllMigratingTenantDataQueryProvider = getAllMigratingTenantDataQueryProvider;
        this.getDuplicateTenantsQueryProvider = getDuplicateTenantsQueryProvider;
        this.getMigrationStatusQueryProvider = getMigrationStatusQueryProvider;
        this.getTenantMigrationStatusQueryProvider = getTenantMigrationStatusQueryProvider;
        this.getAllMigrationsQueryProvider = getAllMigrationsQueryProvider;
        this.migratingInstanceFlagQueryProvider = migratingInstanceFlagQueryProvider;
        this.tenantBackupsQueryProvider = tenantBackupsQueryProvider;
        this.getMigrationTenantsQueryProvider = getMigrationTenantsQueryProvider;
        this.partnerFeaturesAvailabilityQueryProvider = partnerFeaturesAvailabilityQueryProvider;
        this.fetchInstallationLinkQueryProvider = fetchInstallationLinkQueryProvider;
        this.checkOnLatestVersionQueryProvider = checkOnLatestVersionQueryProvider;
        this.domainMigrationConfigQueryProvider = domainMigrationConfigQueryProvider;
        this.automaticMigrationQueryProvider = automaticMigrationQueryProvider;
    }

    public InfraMigrationDataQueries get() {
        return PlatformGraphQLModule_ProvideInfraMigrationQueriesFactory.provideInfraMigrationQueries((GetAllTenantQuery)this.getAllTenantQueryProvider.get(), (GetAllMigratingTenantDataQuery)this.getAllMigratingTenantDataQueryProvider.get(), (GetDuplicateTenantsQuery)this.getDuplicateTenantsQueryProvider.get(), (GetMigrationStatusQuery)this.getMigrationStatusQueryProvider.get(), (GetTenantMigrationStatusQuery)this.getTenantMigrationStatusQueryProvider.get(), (GetAllMigrationsQuery)this.getAllMigrationsQueryProvider.get(), (MigratingInstanceFlagQuery)this.migratingInstanceFlagQueryProvider.get(), (TenantBackupsQuery)this.tenantBackupsQueryProvider.get(), (GetMigrationTenantsQuery)this.getMigrationTenantsQueryProvider.get(), (PartnerFeaturesAvailabilityQuery)this.partnerFeaturesAvailabilityQueryProvider.get(), (FetchInstallationLinkQuery)this.fetchInstallationLinkQueryProvider.get(), (CheckOnLatestVersionQuery)this.checkOnLatestVersionQueryProvider.get(), (DomainMigrationConfigQuery)this.domainMigrationConfigQueryProvider.get(), (AutomaticMigrationQuery)this.automaticMigrationQueryProvider.get());
    }

    public static PlatformGraphQLModule_ProvideInfraMigrationQueriesFactory create(Provider<GetAllTenantQuery> getAllTenantQueryProvider, Provider<GetAllMigratingTenantDataQuery> getAllMigratingTenantDataQueryProvider, Provider<GetDuplicateTenantsQuery> getDuplicateTenantsQueryProvider, Provider<GetMigrationStatusQuery> getMigrationStatusQueryProvider, Provider<GetTenantMigrationStatusQuery> getTenantMigrationStatusQueryProvider, Provider<GetAllMigrationsQuery> getAllMigrationsQueryProvider, Provider<MigratingInstanceFlagQuery> migratingInstanceFlagQueryProvider, Provider<TenantBackupsQuery> tenantBackupsQueryProvider, Provider<GetMigrationTenantsQuery> getMigrationTenantsQueryProvider, Provider<PartnerFeaturesAvailabilityQuery> partnerFeaturesAvailabilityQueryProvider, Provider<FetchInstallationLinkQuery> fetchInstallationLinkQueryProvider, Provider<CheckOnLatestVersionQuery> checkOnLatestVersionQueryProvider, Provider<DomainMigrationConfigQuery> domainMigrationConfigQueryProvider, Provider<AutomaticMigrationQuery> automaticMigrationQueryProvider) {
        return new PlatformGraphQLModule_ProvideInfraMigrationQueriesFactory(getAllTenantQueryProvider, getAllMigratingTenantDataQueryProvider, getDuplicateTenantsQueryProvider, getMigrationStatusQueryProvider, getTenantMigrationStatusQueryProvider, getAllMigrationsQueryProvider, migratingInstanceFlagQueryProvider, tenantBackupsQueryProvider, getMigrationTenantsQueryProvider, partnerFeaturesAvailabilityQueryProvider, fetchInstallationLinkQueryProvider, checkOnLatestVersionQueryProvider, domainMigrationConfigQueryProvider, automaticMigrationQueryProvider);
    }

    public static InfraMigrationDataQueries provideInfraMigrationQueries(GetAllTenantQuery getAllTenantQuery, GetAllMigratingTenantDataQuery getAllMigratingTenantDataQuery, GetDuplicateTenantsQuery getDuplicateTenantsQuery, GetMigrationStatusQuery getMigrationStatusQuery, GetTenantMigrationStatusQuery getTenantMigrationStatusQuery, GetAllMigrationsQuery getAllMigrationsQuery, MigratingInstanceFlagQuery migratingInstanceFlagQuery, TenantBackupsQuery tenantBackupsQuery, GetMigrationTenantsQuery getMigrationTenantsQuery, PartnerFeaturesAvailabilityQuery partnerFeaturesAvailabilityQuery, FetchInstallationLinkQuery fetchInstallationLinkQuery, CheckOnLatestVersionQuery checkOnLatestVersionQuery, DomainMigrationConfigQuery domainMigrationConfigQuery, AutomaticMigrationQuery automaticMigrationQuery) {
        return (InfraMigrationDataQueries)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideInfraMigrationQueries(getAllTenantQuery, getAllMigratingTenantDataQuery, getDuplicateTenantsQuery, getMigrationStatusQuery, getTenantMigrationStatusQuery, getAllMigrationsQuery, migratingInstanceFlagQuery, tenantBackupsQuery, getMigrationTenantsQuery, partnerFeaturesAvailabilityQuery, fetchInstallationLinkQuery, checkOnLatestVersionQuery, domainMigrationConfigQuery, automaticMigrationQuery));
    }
}

