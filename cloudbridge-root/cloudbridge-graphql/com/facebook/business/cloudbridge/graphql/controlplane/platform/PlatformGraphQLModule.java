/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  com.facebook.business.cloudbridge.hub.graphql.data.RoutesDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.SolutionVersionsDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.AutomaticMigrationResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.BackupTenantsFromHostResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.CheckOnLatestVersionResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetAllMigratingTenantDataResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetDuplicateTenantsResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.HandleDuplicateTenantsResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.InfraMigrationInstanceDetailsResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigrateInstanceResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigratePartnerFeaturesResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SelectTenantsAndSettingsToMigrateResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SetIsMigratingInstanceResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.inframigration.StopDomainManagementCronJobsResultDTO
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.CombinedSolutionVersionsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.RoutesQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.SolutionVersionsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.NoOpCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareApprunnerCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareAwsCertificateHandler
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp.CloudflareGcpCertificateHandler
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
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.CertificateMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.BackupFromHostMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.HandleDuplicateTenantsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigrateInstanceMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigratePartnerFeaturesMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SelectTenantsAndSettingsToMigrateMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SetIsMigratingInstanceMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StopDomainManagementCronJobsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StoreClientCredentialsMutations
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpNativelySupportedDomainsService
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSNativelySupportedDomainsService
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.aws.NoOpDomainHandler
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager
 *  com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPDomainHandler
 *  com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper
 *  com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.InstallationDetailsDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.PartnerFeaturesAvailabilityDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO
 *  com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.fasterxml.jackson.databind.DeserializationFeature
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.Module
 *  dagger.Provides
 *  graphql.schema.DataFetcher
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.KubernetesClientBuilder
 *  javax.inject.Named
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  okhttp3.OkHttpClient
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.CertMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLBindsModule;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.SolutionsQueries;
import com.facebook.business.cloudbridge.hub.graphql.data.RoutesDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.SolutionVersionsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.AutomaticMigrationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.BackupTenantsFromHostResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.CheckOnLatestVersionResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetAllMigratingTenantDataResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetDuplicateTenantsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.HandleDuplicateTenantsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.InfraMigrationInstanceDetailsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigrateInstanceResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigratePartnerFeaturesResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SelectTenantsAndSettingsToMigrateResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.SetIsMigratingInstanceResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.StopDomainManagementCronJobsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.CombinedSolutionVersionsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.RoutesQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.SolutionVersionsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.NoOpCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareApprunnerCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.aws.CloudflareAwsCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.gcp.CloudflareGcpCertificateHandler;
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
import com.facebook.business.cloudbridge.hub.graphql.mutators.CertificateMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.BackupFromHostMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.HandleDuplicateTenantsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigrateInstanceMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigratePartnerFeaturesMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SelectTenantsAndSettingsToMigrateMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SetIsMigratingInstanceMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StopDomainManagementCronJobsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StoreClientCredentialsMutations;
import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpNativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AWSCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.AppRunnerDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSNativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.NoOpDomainHandler;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCertificateManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPDomainHandler;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InstallationDetailsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.PartnerFeaturesAvailabilityDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.Module;
import dagger.Provides;
import graphql.schema.DataFetcher;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientBuilder;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Module(includes={PlatformGraphQLBindsModule.class, MeterRegistryModule.class})
@CoverageIgnore(reason="Ignoring module for unit testing")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00e2\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JH\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0007JH\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JH\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JH\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0007Jx\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0007J\b\u0010^\u001a\u00020_H\u0007J,\u0010`\u001a\u00020a2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u00062\f\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u00062\u0006\u0010f\u001a\u00020gH\u0007J\b\u0010h\u001a\u00020\u0017H\u0007J\u0010\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020lH\u0007J \u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020tH\u0007\u00a8\u0006u"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/PlatformGraphQLModule;", "", "()V", "provideCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateManager;", "awsCertificateManager", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AWSCertificateManager;", "appRunnerCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerCertificateManager;", "gcpCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCertificateManager;", "noOpCertificateManager", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NoOpCertificateManager;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideCertificateMutations", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/CertMutations;", "certificateMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/CertificateMutations;", "provideCloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "okHttpClient", "Lokhttp3/OkHttpClient;", "provideConfiguredObjectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "provideDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "eksDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSDomainHandler;", "appRunnerDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/AppRunnerDomainHandler;", "gcpDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPDomainHandler;", "noOpDomainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/NoOpDomainHandler;", "provideExternalCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "cloudflareAwsCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareAwsCertificateHandler;", "cloudflareApprunnerCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/aws/CloudflareApprunnerCertificateHandler;", "cloudflareGcpCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/gcp/CloudflareGcpCertificateHandler;", "noOpCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/NoOpCertificateHandler;", "provideInfraMigrationMutation", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataMutations;", "handleDuplicateTenantsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/HandleDuplicateTenantsMutations;", "storeClientCredentialsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/StoreClientCredentialsMutations;", "selectTenantsAndSettingsToMigrateMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/SelectTenantsAndSettingsToMigrateMutations;", "migrateInstanceMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/MigrateInstanceMutations;", "setIsMigratingInstanceMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/SetIsMigratingInstanceMutations;", "backupFromHostMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/BackupFromHostMutations;", "stopDomainManagementCronJobsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/StopDomainManagementCronJobsMutations;", "migratePartnerFeaturesMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/MigratePartnerFeaturesMutations;", "provideInfraMigrationQueries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataQueries;", "getAllTenantQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetAllTenantQuery;", "getAllMigratingTenantDataQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetAllMigratingTenantDataQuery;", "getDuplicateTenantsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetDuplicateTenantsQuery;", "getMigrationStatusQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetMigrationStatusQuery;", "getTenantMigrationStatusQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetTenantMigrationStatusQuery;", "getAllMigrationsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetAllMigrationsQuery;", "migratingInstanceFlagQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/MigratingInstanceFlagQuery;", "tenantBackupsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/TenantBackupsQuery;", "getMigrationTenantsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetMigrationTenantsQuery;", "partnerFeaturesAvailabilityQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/PartnerFeaturesAvailabilityQuery;", "fetchInstallationLinkQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/FetchInstallationLinkQuery;", "checkOnLatestVersionQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/CheckOnLatestVersionQuery;", "domainMigrationConfigQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/DomainMigrationConfigQuery;", "automaticMigrationQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/AutomaticMigrationQuery;", "provideKubernetesClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "provideNativelySupportedDomainsService", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NativelySupportedDomainsService;", "eksNativelySupportedDomainsService", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSNativelySupportedDomainsService;", "noOpNativelySupportedDomainsService", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NoOpNativelySupportedDomainsService;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "provideOkHttpClient", "provideRolloutConfigCacheWrapper", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigCacheWrapper;", "rolloutConfigReadManager", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigReadManager;", "provideSolutionsFetchers", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/SolutionsQueries;", "combinedSolutionVersionsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/CombinedSolutionVersionsQuery;", "solutionVersionsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/SolutionVersionsQuery;", "routesQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/RoutesQuery;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class PlatformGraphQLModule {
    @NotNull
    public static final PlatformGraphQLModule INSTANCE = new PlatformGraphQLModule();

    private PlatformGraphQLModule() {
    }

    @Provides
    @Singleton
    @NotNull
    public final SolutionsQueries provideSolutionsFetchers(@NotNull CombinedSolutionVersionsQuery combinedSolutionVersionsQuery, @NotNull SolutionVersionsQuery solutionVersionsQuery, @NotNull RoutesQuery routesQuery) {
        Intrinsics.checkNotNullParameter((Object)combinedSolutionVersionsQuery, (String)"combinedSolutionVersionsQuery");
        Intrinsics.checkNotNullParameter((Object)solutionVersionsQuery, (String)"solutionVersionsQuery");
        Intrinsics.checkNotNullParameter((Object)routesQuery, (String)"routesQuery");
        return new SolutionsQueries((DataFetcher<CompletionStage<RoutesDTO>>)routesQuery.get(), (DataFetcher<CompletionStage<SolutionVersionsDTO>>)solutionVersionsQuery.get(), (DataFetcher<CompletionStage<List<SolutionVersionsDTO>>>)combinedSolutionVersionsQuery.get());
    }

    @Provides
    @Singleton
    @NotNull
    public final CertMutations provideCertificateMutations(@NotNull CertificateMutations certificateMutations) {
        Intrinsics.checkNotNullParameter((Object)certificateMutations, (String)"certificateMutations");
        return new CertMutations((DataFetcher<CompletionStage<CertificateCreationResultDTO>>)certificateMutations.requestNativeCertificate(), (DataFetcher<CompletionStage<CertificateCreationResultDTO>>)certificateMutations.requestWildcardCertificate(), (DataFetcher<CompletionStage<CertificateStatusTypeDTO>>)certificateMutations.deleteTenantCertificate(), (DataFetcher<CompletionStage<CertificateStatusTypeDTO>>)certificateMutations.deletePartnerCertificate(), (DataFetcher<CompletionStage<DomainSetupTypeDTO>>)certificateMutations.changeDomainSetupOptions(), (DataFetcher<CompletionStage<CertificateCreationResultDTO>>)certificateMutations.requestTenantNativeCertificate(), (DataFetcher<CompletionStage<CertificateCreationResultDTO>>)certificateMutations.requestHubCertificate(), (DataFetcher<CompletionStage<Boolean>>)certificateMutations.setIs1PCDNDomainNeededMutation());
    }

    @Provides
    @Singleton
    @NotNull
    public final RolloutConfigCacheWrapper provideRolloutConfigCacheWrapper(@NotNull RolloutConfigReadManager rolloutConfigReadManager) {
        Intrinsics.checkNotNullParameter((Object)rolloutConfigReadManager, (String)"rolloutConfigReadManager");
        return new RolloutConfigCacheWrapper(rolloutConfigReadManager, null, null, null, 14, null);
    }

    @Provides
    @Singleton
    @NotNull
    public final OkHttpClient provideOkHttpClient() {
        return new OkHttpClient();
    }

    @Provides
    @Singleton
    @Named(value="ConfiguredObjectMapper")
    @NotNull
    public final ObjectMapper provideConfiguredObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return objectMapper;
    }

    @Provides
    @Singleton
    @NotNull
    public final DomainHandler provideDomainHandler(@NotNull Provider<EKSDomainHandler> eksDomainHandler, @NotNull Provider<AppRunnerDomainHandler> appRunnerDomainHandler, @NotNull Provider<GCPDomainHandler> gcpDomainHandler, @NotNull Provider<NoOpDomainHandler> noOpDomainHandler, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(eksDomainHandler, (String)"eksDomainHandler");
        Intrinsics.checkNotNullParameter(appRunnerDomainHandler, (String)"appRunnerDomainHandler");
        Intrinsics.checkNotNullParameter(gcpDomainHandler, (String)"gcpDomainHandler");
        Intrinsics.checkNotNullParameter(noOpDomainHandler, (String)"noOpDomainHandler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = eksDomainHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (DomainHandler)v0;
            }
            case 2 -> {
                Object v2 = appRunnerDomainHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (DomainHandler)v2;
            }
            case 3 -> {
                Object v3 = gcpDomainHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (DomainHandler)v3;
            }
            default -> {
                Object v4 = noOpDomainHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"get(...)");
                yield (DomainHandler)v4;
            }
        };
    }

    @Provides
    @Singleton
    @NotNull
    public final NativelySupportedDomainsService provideNativelySupportedDomainsService(@NotNull Provider<EKSNativelySupportedDomainsService> eksNativelySupportedDomainsService, @NotNull Provider<NoOpNativelySupportedDomainsService> noOpNativelySupportedDomainsService, @NotNull IngressDomainService ingressDomainService) {
        NativelySupportedDomainsService nativelySupportedDomainsService;
        Intrinsics.checkNotNullParameter(eksNativelySupportedDomainsService, (String)"eksNativelySupportedDomainsService");
        Intrinsics.checkNotNullParameter(noOpNativelySupportedDomainsService, (String)"noOpNativelySupportedDomainsService");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        boolean isALBInUse = ingressDomainService.isALBInUse();
        if (isALBInUse) {
            Object object = eksNativelySupportedDomainsService.get();
            Intrinsics.checkNotNull((Object)object);
            nativelySupportedDomainsService = (NativelySupportedDomainsService)object;
        } else {
            Object object = noOpNativelySupportedDomainsService.get();
            Intrinsics.checkNotNull((Object)object);
            nativelySupportedDomainsService = (NativelySupportedDomainsService)object;
        }
        return nativelySupportedDomainsService;
    }

    @Provides
    @Singleton
    @NotNull
    public final CloudflareClient provideCloudflareClient(@NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter((Object)okHttpClient, (String)"okHttpClient");
        return new CloudflareClient(okHttpClient);
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationDataMutations provideInfraMigrationMutation(@NotNull HandleDuplicateTenantsMutations handleDuplicateTenantsMutations, @NotNull StoreClientCredentialsMutations storeClientCredentialsMutations, @NotNull SelectTenantsAndSettingsToMigrateMutations selectTenantsAndSettingsToMigrateMutations, @NotNull MigrateInstanceMutations migrateInstanceMutations, @NotNull SetIsMigratingInstanceMutations setIsMigratingInstanceMutations, @NotNull BackupFromHostMutations backupFromHostMutations, @NotNull StopDomainManagementCronJobsMutations stopDomainManagementCronJobsMutations, @NotNull MigratePartnerFeaturesMutations migratePartnerFeaturesMutations) {
        Intrinsics.checkNotNullParameter((Object)handleDuplicateTenantsMutations, (String)"handleDuplicateTenantsMutations");
        Intrinsics.checkNotNullParameter((Object)storeClientCredentialsMutations, (String)"storeClientCredentialsMutations");
        Intrinsics.checkNotNullParameter((Object)selectTenantsAndSettingsToMigrateMutations, (String)"selectTenantsAndSettingsToMigrateMutations");
        Intrinsics.checkNotNullParameter((Object)migrateInstanceMutations, (String)"migrateInstanceMutations");
        Intrinsics.checkNotNullParameter((Object)setIsMigratingInstanceMutations, (String)"setIsMigratingInstanceMutations");
        Intrinsics.checkNotNullParameter((Object)backupFromHostMutations, (String)"backupFromHostMutations");
        Intrinsics.checkNotNullParameter((Object)stopDomainManagementCronJobsMutations, (String)"stopDomainManagementCronJobsMutations");
        Intrinsics.checkNotNullParameter((Object)migratePartnerFeaturesMutations, (String)"migratePartnerFeaturesMutations");
        return new InfraMigrationDataMutations((DataFetcher<CompletionStage<InfraMigrationInstanceDetailsResultDTO>>)storeClientCredentialsMutations.storeClientCredentials(), (DataFetcher<CompletionStage<SelectTenantsAndSettingsToMigrateResultDTO>>)selectTenantsAndSettingsToMigrateMutations.selectTenantsAndSettingsToMigrate(), (DataFetcher<CompletionStage<HandleDuplicateTenantsResultDTO>>)handleDuplicateTenantsMutations.handleDuplicateTenants(), (DataFetcher<CompletionStage<MigrateInstanceResultDTO>>)migrateInstanceMutations.migrateInstance(), (DataFetcher<CompletionStage<SetIsMigratingInstanceResultDTO>>)setIsMigratingInstanceMutations.set(), (DataFetcher<CompletionStage<BackupTenantsFromHostResultDTO>>)backupFromHostMutations.backupFromHostMutations(), (DataFetcher<CompletionStage<StopDomainManagementCronJobsResultDTO>>)stopDomainManagementCronJobsMutations.stop(), (DataFetcher<CompletionStage<MigratePartnerFeaturesResultDTO>>)migratePartnerFeaturesMutations.migrate());
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationDataQueries provideInfraMigrationQueries(@NotNull GetAllTenantQuery getAllTenantQuery, @NotNull GetAllMigratingTenantDataQuery getAllMigratingTenantDataQuery, @NotNull GetDuplicateTenantsQuery getDuplicateTenantsQuery, @NotNull GetMigrationStatusQuery getMigrationStatusQuery, @NotNull GetTenantMigrationStatusQuery getTenantMigrationStatusQuery, @NotNull GetAllMigrationsQuery getAllMigrationsQuery, @NotNull MigratingInstanceFlagQuery migratingInstanceFlagQuery, @NotNull TenantBackupsQuery tenantBackupsQuery, @NotNull GetMigrationTenantsQuery getMigrationTenantsQuery, @NotNull PartnerFeaturesAvailabilityQuery partnerFeaturesAvailabilityQuery, @NotNull FetchInstallationLinkQuery fetchInstallationLinkQuery, @NotNull CheckOnLatestVersionQuery checkOnLatestVersionQuery, @NotNull DomainMigrationConfigQuery domainMigrationConfigQuery, @NotNull AutomaticMigrationQuery automaticMigrationQuery) {
        Intrinsics.checkNotNullParameter((Object)getAllTenantQuery, (String)"getAllTenantQuery");
        Intrinsics.checkNotNullParameter((Object)getAllMigratingTenantDataQuery, (String)"getAllMigratingTenantDataQuery");
        Intrinsics.checkNotNullParameter((Object)getDuplicateTenantsQuery, (String)"getDuplicateTenantsQuery");
        Intrinsics.checkNotNullParameter((Object)getMigrationStatusQuery, (String)"getMigrationStatusQuery");
        Intrinsics.checkNotNullParameter((Object)getTenantMigrationStatusQuery, (String)"getTenantMigrationStatusQuery");
        Intrinsics.checkNotNullParameter((Object)getAllMigrationsQuery, (String)"getAllMigrationsQuery");
        Intrinsics.checkNotNullParameter((Object)migratingInstanceFlagQuery, (String)"migratingInstanceFlagQuery");
        Intrinsics.checkNotNullParameter((Object)tenantBackupsQuery, (String)"tenantBackupsQuery");
        Intrinsics.checkNotNullParameter((Object)getMigrationTenantsQuery, (String)"getMigrationTenantsQuery");
        Intrinsics.checkNotNullParameter((Object)partnerFeaturesAvailabilityQuery, (String)"partnerFeaturesAvailabilityQuery");
        Intrinsics.checkNotNullParameter((Object)fetchInstallationLinkQuery, (String)"fetchInstallationLinkQuery");
        Intrinsics.checkNotNullParameter((Object)checkOnLatestVersionQuery, (String)"checkOnLatestVersionQuery");
        Intrinsics.checkNotNullParameter((Object)domainMigrationConfigQuery, (String)"domainMigrationConfigQuery");
        Intrinsics.checkNotNullParameter((Object)automaticMigrationQuery, (String)"automaticMigrationQuery");
        return new InfraMigrationDataQueries((DataFetcher<CompletionStage<TenantsDTO>>)getAllTenantQuery.get(), (DataFetcher<CompletionStage<GetAllMigratingTenantDataResultDTO>>)getAllMigratingTenantDataQuery.get(), (DataFetcher<CompletionStage<GetDuplicateTenantsResultDTO>>)getDuplicateTenantsQuery.get(), (DataFetcher<CompletionStage<InfraMigrationStatusDTO>>)getMigrationStatusQuery.get(), (DataFetcher<CompletionStage<TenantMigrationStatusDTO>>)getTenantMigrationStatusQuery.get(), (DataFetcher<CompletionStage<ConnectionDTO<InfraMigrationStatusDTO>>>)getAllMigrationsQuery.get(), (DataFetcher<CompletionStage<Boolean>>)migratingInstanceFlagQuery.get(), (DataFetcher<CompletionStage<TenantBackupsDTO>>)tenantBackupsQuery.get(), (DataFetcher<CompletionStage<ConnectionDTO<TenantMigrationStatusDTO>>>)getMigrationTenantsQuery.get(), (DataFetcher<CompletionStage<InstallationDetailsDTO>>)fetchInstallationLinkQuery.get(), (DataFetcher<CompletionStage<PartnerFeaturesAvailabilityDTO>>)partnerFeaturesAvailabilityQuery.get(), (DataFetcher<CompletionStage<CheckOnLatestVersionResultDTO>>)checkOnLatestVersionQuery.get(), (DataFetcher<CompletionStage<DomainMigrationConfigDTO>>)domainMigrationConfigQuery.get(), (DataFetcher<CompletionStage<AutomaticMigrationResultDTO>>)automaticMigrationQuery.get());
    }

    @Provides
    @Singleton
    @NotNull
    public final ExternalCertificateHandler provideExternalCertificateHandler(@NotNull Provider<CloudflareAwsCertificateHandler> cloudflareAwsCertificateHandler, @NotNull Provider<CloudflareApprunnerCertificateHandler> cloudflareApprunnerCertificateHandler, @NotNull Provider<CloudflareGcpCertificateHandler> cloudflareGcpCertificateHandler, @NotNull Provider<NoOpCertificateHandler> noOpCertificateHandler, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(cloudflareAwsCertificateHandler, (String)"cloudflareAwsCertificateHandler");
        Intrinsics.checkNotNullParameter(cloudflareApprunnerCertificateHandler, (String)"cloudflareApprunnerCertificateHandler");
        Intrinsics.checkNotNullParameter(cloudflareGcpCertificateHandler, (String)"cloudflareGcpCertificateHandler");
        Intrinsics.checkNotNullParameter(noOpCertificateHandler, (String)"noOpCertificateHandler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = cloudflareAwsCertificateHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (ExternalCertificateHandler)v0;
            }
            case 3 -> {
                Object v2 = cloudflareGcpCertificateHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (ExternalCertificateHandler)v2;
            }
            case 2 -> {
                Object v3 = cloudflareApprunnerCertificateHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (ExternalCertificateHandler)v3;
            }
            default -> {
                Object v4 = noOpCertificateHandler.get();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"get(...)");
                yield (ExternalCertificateHandler)v4;
            }
        };
    }

    @Provides
    @Singleton
    @NotNull
    public final KubernetesClient provideKubernetesClient() {
        KubernetesClient kubernetesClient = new KubernetesClientBuilder().build();
        Intrinsics.checkNotNullExpressionValue((Object)kubernetesClient, (String)"build(...)");
        return kubernetesClient;
    }

    @Provides
    @Singleton
    @NotNull
    public final CertificateManager provideCertificateManager(@NotNull Provider<AWSCertificateManager> awsCertificateManager, @NotNull Provider<AppRunnerCertificateManager> appRunnerCertificateManager, @NotNull Provider<GCPCertificateManager> gcpCertificateManager, @NotNull Provider<NoOpCertificateManager> noOpCertificateManager, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(awsCertificateManager, (String)"awsCertificateManager");
        Intrinsics.checkNotNullParameter(appRunnerCertificateManager, (String)"appRunnerCertificateManager");
        Intrinsics.checkNotNullParameter(gcpCertificateManager, (String)"gcpCertificateManager");
        Intrinsics.checkNotNullParameter(noOpCertificateManager, (String)"noOpCertificateManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = awsCertificateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (CertificateManager)v0;
            }
            case 2 -> {
                Object v2 = appRunnerCertificateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (CertificateManager)v2;
            }
            case 3 -> {
                Object v3 = gcpCertificateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (CertificateManager)v3;
            }
            default -> {
                Object v4 = noOpCertificateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"get(...)");
                yield (CertificateManager)v4;
            }
        };
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

