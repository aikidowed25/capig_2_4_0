/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.ClusterRegionSupportedQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.FileEventSourceQueries
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.IngressDomainQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.PartnerDomainNameQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AutomaticSystemOptimizationsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.account.UserQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.costmanagement.CostManagementQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ALBUsageQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainDNSQueries
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainManagementQueries
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SetupDomainStatusQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SuggestedDomainsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementStatusQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.SkipCloudflareQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.plugins.PartnerIntegrationPluginQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.scheduler.GetAllScheduledTaskQuery
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.AccountQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.AutoscaleLimitsQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.SolutionsQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.ClusterRegionSupportedQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.FileEventSourceQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.IngressDomainQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.PartnerDomainNameQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AutomaticSystemOptimizationsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.UserQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.costmanagement.CostManagementQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ALBUsageQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainDNSQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainManagementQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SetupDomainStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SuggestedDomainsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.SkipCloudflareQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.plugins.PartnerIntegrationPluginQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.scheduler.GetAllScheduledTaskQuery;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00a7\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u00a2\u0006\u0002\u0010*J\t\u0010S\u001a\u00020\u0003H\u00c6\u0003J\t\u0010T\u001a\u00020\u0015H\u00c6\u0003J\t\u0010U\u001a\u00020\u0017H\u00c6\u0003J\t\u0010V\u001a\u00020\u0019H\u00c6\u0003J\t\u0010W\u001a\u00020\u001bH\u00c6\u0003J\t\u0010X\u001a\u00020\u001dH\u00c6\u0003J\t\u0010Y\u001a\u00020\u001fH\u00c6\u0003J\t\u0010Z\u001a\u00020!H\u00c6\u0003J\t\u0010[\u001a\u00020#H\u00c6\u0003J\t\u0010\\\u001a\u00020%H\u00c6\u0003J\t\u0010]\u001a\u00020'H\u00c6\u0003J\t\u0010^\u001a\u00020\u0005H\u00c6\u0003J\t\u0010_\u001a\u00020)H\u00c6\u0003J\t\u0010`\u001a\u00020\u0007H\u00c6\u0003J\t\u0010a\u001a\u00020\tH\u00c6\u0003J\t\u0010b\u001a\u00020\u000bH\u00c6\u0003J\t\u0010c\u001a\u00020\rH\u00c6\u0003J\t\u0010d\u001a\u00020\u000fH\u00c6\u0003J\t\u0010e\u001a\u00020\u0011H\u00c6\u0003J\t\u0010f\u001a\u00020\u0013H\u00c6\u0003J\u00d1\u0001\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)H\u00c6\u0001J\u0013\u0010h\u001a\u00020i2\b\u0010j\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010k\u001a\u00020lH\u00d6\u0001J\t\u0010m\u001a\u00020nH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010&\u001a\u00020'\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010$\u001a\u00020%\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010 \u001a\u00020!\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\"\u001a\u00020#\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010(\u001a\u00020)\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010R\u00a8\u0006o"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/Queries;", "", "solutionsQueries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/SolutionsQueries;", "accountQueries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AccountQueries;", "autoscaleLimitsQueries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AutoscaleLimitsQueries;", "automaticSystemOptimizationsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AutomaticSystemOptimizationsQuery;", "domainDNSQueries", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/DomainDNSQueries;", "domainManagementStatusQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementStatusQuery;", "suggestedDomainsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery;", "setupDomainStatusQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery;", "userQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery;", "skipCloudflareQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/SkipCloudflareQuery;", "albUsageQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ALBUsageQuery;", "infraMigrationQueries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataQueries;", "ingressDomainsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/IngressDomainQuery;", "fileEventSourceQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/FileEventSourceQueries;", "partnerDomainNameQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/PartnerDomainNameQuery;", "domainManagementQueries", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/DomainManagementQueries;", "getAllScheduledTaskQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/scheduler/GetAllScheduledTaskQuery;", "costManagementQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/costmanagement/CostManagementQuery;", "clusterRegionSupportedQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/ClusterRegionSupportedQuery;", "partnerIntegrationPluginQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/plugins/PartnerIntegrationPluginQuery;", "(Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/SolutionsQueries;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AccountQueries;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AutoscaleLimitsQueries;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AutomaticSystemOptimizationsQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/DomainDNSQueries;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementStatusQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/SkipCloudflareQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ALBUsageQuery;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataQueries;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/IngressDomainQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/FileEventSourceQueries;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/PartnerDomainNameQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/DomainManagementQueries;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/scheduler/GetAllScheduledTaskQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/costmanagement/CostManagementQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/ClusterRegionSupportedQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/plugins/PartnerIntegrationPluginQuery;)V", "getAccountQueries", "()Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AccountQueries;", "getAlbUsageQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ALBUsageQuery;", "getAutomaticSystemOptimizationsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AutomaticSystemOptimizationsQuery;", "getAutoscaleLimitsQueries", "()Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AutoscaleLimitsQueries;", "getClusterRegionSupportedQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/ClusterRegionSupportedQuery;", "getCostManagementQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/costmanagement/CostManagementQuery;", "getDomainDNSQueries", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/DomainDNSQueries;", "getDomainManagementQueries", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/DomainManagementQueries;", "getDomainManagementStatusQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementStatusQuery;", "getFileEventSourceQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/FileEventSourceQueries;", "getGetAllScheduledTaskQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/scheduler/GetAllScheduledTaskQuery;", "getInfraMigrationQueries", "()Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataQueries;", "getIngressDomainsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/IngressDomainQuery;", "getPartnerDomainNameQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/PartnerDomainNameQuery;", "getPartnerIntegrationPluginQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/plugins/PartnerIntegrationPluginQuery;", "getSetupDomainStatusQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery;", "getSkipCloudflareQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/SkipCloudflareQuery;", "getSolutionsQueries", "()Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/SolutionsQueries;", "getSuggestedDomainsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery;", "getUserQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class Queries {
    @NotNull
    private final SolutionsQueries solutionsQueries;
    @NotNull
    private final AccountQueries accountQueries;
    @NotNull
    private final AutoscaleLimitsQueries autoscaleLimitsQueries;
    @NotNull
    private final AutomaticSystemOptimizationsQuery automaticSystemOptimizationsQuery;
    @NotNull
    private final DomainDNSQueries domainDNSQueries;
    @NotNull
    private final DomainManagementStatusQuery domainManagementStatusQuery;
    @NotNull
    private final SuggestedDomainsQuery suggestedDomainsQuery;
    @NotNull
    private final SetupDomainStatusQuery setupDomainStatusQuery;
    @NotNull
    private final UserQuery userQuery;
    @NotNull
    private final SkipCloudflareQuery skipCloudflareQuery;
    @NotNull
    private final ALBUsageQuery albUsageQuery;
    @NotNull
    private final InfraMigrationDataQueries infraMigrationQueries;
    @NotNull
    private final IngressDomainQuery ingressDomainsQuery;
    @NotNull
    private final FileEventSourceQueries fileEventSourceQuery;
    @NotNull
    private final PartnerDomainNameQuery partnerDomainNameQuery;
    @NotNull
    private final DomainManagementQueries domainManagementQueries;
    @NotNull
    private final GetAllScheduledTaskQuery getAllScheduledTaskQuery;
    @NotNull
    private final CostManagementQuery costManagementQuery;
    @NotNull
    private final ClusterRegionSupportedQuery clusterRegionSupportedQuery;
    @NotNull
    private final PartnerIntegrationPluginQuery partnerIntegrationPluginQuery;

    @Inject
    public Queries(@NotNull SolutionsQueries solutionsQueries, @NotNull AccountQueries accountQueries, @NotNull AutoscaleLimitsQueries autoscaleLimitsQueries, @NotNull AutomaticSystemOptimizationsQuery automaticSystemOptimizationsQuery, @NotNull DomainDNSQueries domainDNSQueries, @NotNull DomainManagementStatusQuery domainManagementStatusQuery, @NotNull SuggestedDomainsQuery suggestedDomainsQuery, @NotNull SetupDomainStatusQuery setupDomainStatusQuery, @NotNull UserQuery userQuery, @NotNull SkipCloudflareQuery skipCloudflareQuery, @NotNull ALBUsageQuery albUsageQuery, @NotNull InfraMigrationDataQueries infraMigrationQueries, @NotNull IngressDomainQuery ingressDomainsQuery, @NotNull FileEventSourceQueries fileEventSourceQuery, @NotNull PartnerDomainNameQuery partnerDomainNameQuery, @NotNull DomainManagementQueries domainManagementQueries, @NotNull GetAllScheduledTaskQuery getAllScheduledTaskQuery, @NotNull CostManagementQuery costManagementQuery, @NotNull ClusterRegionSupportedQuery clusterRegionSupportedQuery, @NotNull PartnerIntegrationPluginQuery partnerIntegrationPluginQuery) {
        Intrinsics.checkNotNullParameter((Object)solutionsQueries, (String)"solutionsQueries");
        Intrinsics.checkNotNullParameter((Object)accountQueries, (String)"accountQueries");
        Intrinsics.checkNotNullParameter((Object)autoscaleLimitsQueries, (String)"autoscaleLimitsQueries");
        Intrinsics.checkNotNullParameter((Object)automaticSystemOptimizationsQuery, (String)"automaticSystemOptimizationsQuery");
        Intrinsics.checkNotNullParameter((Object)domainDNSQueries, (String)"domainDNSQueries");
        Intrinsics.checkNotNullParameter((Object)domainManagementStatusQuery, (String)"domainManagementStatusQuery");
        Intrinsics.checkNotNullParameter((Object)suggestedDomainsQuery, (String)"suggestedDomainsQuery");
        Intrinsics.checkNotNullParameter((Object)setupDomainStatusQuery, (String)"setupDomainStatusQuery");
        Intrinsics.checkNotNullParameter((Object)userQuery, (String)"userQuery");
        Intrinsics.checkNotNullParameter((Object)skipCloudflareQuery, (String)"skipCloudflareQuery");
        Intrinsics.checkNotNullParameter((Object)albUsageQuery, (String)"albUsageQuery");
        Intrinsics.checkNotNullParameter((Object)infraMigrationQueries, (String)"infraMigrationQueries");
        Intrinsics.checkNotNullParameter((Object)ingressDomainsQuery, (String)"ingressDomainsQuery");
        Intrinsics.checkNotNullParameter((Object)fileEventSourceQuery, (String)"fileEventSourceQuery");
        Intrinsics.checkNotNullParameter((Object)partnerDomainNameQuery, (String)"partnerDomainNameQuery");
        Intrinsics.checkNotNullParameter((Object)domainManagementQueries, (String)"domainManagementQueries");
        Intrinsics.checkNotNullParameter((Object)getAllScheduledTaskQuery, (String)"getAllScheduledTaskQuery");
        Intrinsics.checkNotNullParameter((Object)costManagementQuery, (String)"costManagementQuery");
        Intrinsics.checkNotNullParameter((Object)clusterRegionSupportedQuery, (String)"clusterRegionSupportedQuery");
        Intrinsics.checkNotNullParameter((Object)partnerIntegrationPluginQuery, (String)"partnerIntegrationPluginQuery");
        this.solutionsQueries = solutionsQueries;
        this.accountQueries = accountQueries;
        this.autoscaleLimitsQueries = autoscaleLimitsQueries;
        this.automaticSystemOptimizationsQuery = automaticSystemOptimizationsQuery;
        this.domainDNSQueries = domainDNSQueries;
        this.domainManagementStatusQuery = domainManagementStatusQuery;
        this.suggestedDomainsQuery = suggestedDomainsQuery;
        this.setupDomainStatusQuery = setupDomainStatusQuery;
        this.userQuery = userQuery;
        this.skipCloudflareQuery = skipCloudflareQuery;
        this.albUsageQuery = albUsageQuery;
        this.infraMigrationQueries = infraMigrationQueries;
        this.ingressDomainsQuery = ingressDomainsQuery;
        this.fileEventSourceQuery = fileEventSourceQuery;
        this.partnerDomainNameQuery = partnerDomainNameQuery;
        this.domainManagementQueries = domainManagementQueries;
        this.getAllScheduledTaskQuery = getAllScheduledTaskQuery;
        this.costManagementQuery = costManagementQuery;
        this.clusterRegionSupportedQuery = clusterRegionSupportedQuery;
        this.partnerIntegrationPluginQuery = partnerIntegrationPluginQuery;
    }

    @NotNull
    public final SolutionsQueries getSolutionsQueries() {
        return this.solutionsQueries;
    }

    @NotNull
    public final AccountQueries getAccountQueries() {
        return this.accountQueries;
    }

    @NotNull
    public final AutoscaleLimitsQueries getAutoscaleLimitsQueries() {
        return this.autoscaleLimitsQueries;
    }

    @NotNull
    public final AutomaticSystemOptimizationsQuery getAutomaticSystemOptimizationsQuery() {
        return this.automaticSystemOptimizationsQuery;
    }

    @NotNull
    public final DomainDNSQueries getDomainDNSQueries() {
        return this.domainDNSQueries;
    }

    @NotNull
    public final DomainManagementStatusQuery getDomainManagementStatusQuery() {
        return this.domainManagementStatusQuery;
    }

    @NotNull
    public final SuggestedDomainsQuery getSuggestedDomainsQuery() {
        return this.suggestedDomainsQuery;
    }

    @NotNull
    public final SetupDomainStatusQuery getSetupDomainStatusQuery() {
        return this.setupDomainStatusQuery;
    }

    @NotNull
    public final UserQuery getUserQuery() {
        return this.userQuery;
    }

    @NotNull
    public final SkipCloudflareQuery getSkipCloudflareQuery() {
        return this.skipCloudflareQuery;
    }

    @NotNull
    public final ALBUsageQuery getAlbUsageQuery() {
        return this.albUsageQuery;
    }

    @NotNull
    public final InfraMigrationDataQueries getInfraMigrationQueries() {
        return this.infraMigrationQueries;
    }

    @NotNull
    public final IngressDomainQuery getIngressDomainsQuery() {
        return this.ingressDomainsQuery;
    }

    @NotNull
    public final FileEventSourceQueries getFileEventSourceQuery() {
        return this.fileEventSourceQuery;
    }

    @NotNull
    public final PartnerDomainNameQuery getPartnerDomainNameQuery() {
        return this.partnerDomainNameQuery;
    }

    @NotNull
    public final DomainManagementQueries getDomainManagementQueries() {
        return this.domainManagementQueries;
    }

    @NotNull
    public final GetAllScheduledTaskQuery getGetAllScheduledTaskQuery() {
        return this.getAllScheduledTaskQuery;
    }

    @NotNull
    public final CostManagementQuery getCostManagementQuery() {
        return this.costManagementQuery;
    }

    @NotNull
    public final ClusterRegionSupportedQuery getClusterRegionSupportedQuery() {
        return this.clusterRegionSupportedQuery;
    }

    @NotNull
    public final PartnerIntegrationPluginQuery getPartnerIntegrationPluginQuery() {
        return this.partnerIntegrationPluginQuery;
    }

    @NotNull
    public final SolutionsQueries component1() {
        return this.solutionsQueries;
    }

    @NotNull
    public final AccountQueries component2() {
        return this.accountQueries;
    }

    @NotNull
    public final AutoscaleLimitsQueries component3() {
        return this.autoscaleLimitsQueries;
    }

    @NotNull
    public final AutomaticSystemOptimizationsQuery component4() {
        return this.automaticSystemOptimizationsQuery;
    }

    @NotNull
    public final DomainDNSQueries component5() {
        return this.domainDNSQueries;
    }

    @NotNull
    public final DomainManagementStatusQuery component6() {
        return this.domainManagementStatusQuery;
    }

    @NotNull
    public final SuggestedDomainsQuery component7() {
        return this.suggestedDomainsQuery;
    }

    @NotNull
    public final SetupDomainStatusQuery component8() {
        return this.setupDomainStatusQuery;
    }

    @NotNull
    public final UserQuery component9() {
        return this.userQuery;
    }

    @NotNull
    public final SkipCloudflareQuery component10() {
        return this.skipCloudflareQuery;
    }

    @NotNull
    public final ALBUsageQuery component11() {
        return this.albUsageQuery;
    }

    @NotNull
    public final InfraMigrationDataQueries component12() {
        return this.infraMigrationQueries;
    }

    @NotNull
    public final IngressDomainQuery component13() {
        return this.ingressDomainsQuery;
    }

    @NotNull
    public final FileEventSourceQueries component14() {
        return this.fileEventSourceQuery;
    }

    @NotNull
    public final PartnerDomainNameQuery component15() {
        return this.partnerDomainNameQuery;
    }

    @NotNull
    public final DomainManagementQueries component16() {
        return this.domainManagementQueries;
    }

    @NotNull
    public final GetAllScheduledTaskQuery component17() {
        return this.getAllScheduledTaskQuery;
    }

    @NotNull
    public final CostManagementQuery component18() {
        return this.costManagementQuery;
    }

    @NotNull
    public final ClusterRegionSupportedQuery component19() {
        return this.clusterRegionSupportedQuery;
    }

    @NotNull
    public final PartnerIntegrationPluginQuery component20() {
        return this.partnerIntegrationPluginQuery;
    }

    @NotNull
    public final Queries copy(@NotNull SolutionsQueries solutionsQueries, @NotNull AccountQueries accountQueries, @NotNull AutoscaleLimitsQueries autoscaleLimitsQueries, @NotNull AutomaticSystemOptimizationsQuery automaticSystemOptimizationsQuery, @NotNull DomainDNSQueries domainDNSQueries, @NotNull DomainManagementStatusQuery domainManagementStatusQuery, @NotNull SuggestedDomainsQuery suggestedDomainsQuery, @NotNull SetupDomainStatusQuery setupDomainStatusQuery, @NotNull UserQuery userQuery, @NotNull SkipCloudflareQuery skipCloudflareQuery, @NotNull ALBUsageQuery albUsageQuery, @NotNull InfraMigrationDataQueries infraMigrationQueries, @NotNull IngressDomainQuery ingressDomainsQuery, @NotNull FileEventSourceQueries fileEventSourceQuery, @NotNull PartnerDomainNameQuery partnerDomainNameQuery, @NotNull DomainManagementQueries domainManagementQueries, @NotNull GetAllScheduledTaskQuery getAllScheduledTaskQuery, @NotNull CostManagementQuery costManagementQuery, @NotNull ClusterRegionSupportedQuery clusterRegionSupportedQuery, @NotNull PartnerIntegrationPluginQuery partnerIntegrationPluginQuery) {
        Intrinsics.checkNotNullParameter((Object)solutionsQueries, (String)"solutionsQueries");
        Intrinsics.checkNotNullParameter((Object)accountQueries, (String)"accountQueries");
        Intrinsics.checkNotNullParameter((Object)autoscaleLimitsQueries, (String)"autoscaleLimitsQueries");
        Intrinsics.checkNotNullParameter((Object)automaticSystemOptimizationsQuery, (String)"automaticSystemOptimizationsQuery");
        Intrinsics.checkNotNullParameter((Object)domainDNSQueries, (String)"domainDNSQueries");
        Intrinsics.checkNotNullParameter((Object)domainManagementStatusQuery, (String)"domainManagementStatusQuery");
        Intrinsics.checkNotNullParameter((Object)suggestedDomainsQuery, (String)"suggestedDomainsQuery");
        Intrinsics.checkNotNullParameter((Object)setupDomainStatusQuery, (String)"setupDomainStatusQuery");
        Intrinsics.checkNotNullParameter((Object)userQuery, (String)"userQuery");
        Intrinsics.checkNotNullParameter((Object)skipCloudflareQuery, (String)"skipCloudflareQuery");
        Intrinsics.checkNotNullParameter((Object)albUsageQuery, (String)"albUsageQuery");
        Intrinsics.checkNotNullParameter((Object)infraMigrationQueries, (String)"infraMigrationQueries");
        Intrinsics.checkNotNullParameter((Object)ingressDomainsQuery, (String)"ingressDomainsQuery");
        Intrinsics.checkNotNullParameter((Object)fileEventSourceQuery, (String)"fileEventSourceQuery");
        Intrinsics.checkNotNullParameter((Object)partnerDomainNameQuery, (String)"partnerDomainNameQuery");
        Intrinsics.checkNotNullParameter((Object)domainManagementQueries, (String)"domainManagementQueries");
        Intrinsics.checkNotNullParameter((Object)getAllScheduledTaskQuery, (String)"getAllScheduledTaskQuery");
        Intrinsics.checkNotNullParameter((Object)costManagementQuery, (String)"costManagementQuery");
        Intrinsics.checkNotNullParameter((Object)clusterRegionSupportedQuery, (String)"clusterRegionSupportedQuery");
        Intrinsics.checkNotNullParameter((Object)partnerIntegrationPluginQuery, (String)"partnerIntegrationPluginQuery");
        return new Queries(solutionsQueries, accountQueries, autoscaleLimitsQueries, automaticSystemOptimizationsQuery, domainDNSQueries, domainManagementStatusQuery, suggestedDomainsQuery, setupDomainStatusQuery, userQuery, skipCloudflareQuery, albUsageQuery, infraMigrationQueries, ingressDomainsQuery, fileEventSourceQuery, partnerDomainNameQuery, domainManagementQueries, getAllScheduledTaskQuery, costManagementQuery, clusterRegionSupportedQuery, partnerIntegrationPluginQuery);
    }

    public static /* synthetic */ Queries copy$default(Queries queries, SolutionsQueries solutionsQueries, AccountQueries accountQueries, AutoscaleLimitsQueries autoscaleLimitsQueries, AutomaticSystemOptimizationsQuery automaticSystemOptimizationsQuery, DomainDNSQueries domainDNSQueries, DomainManagementStatusQuery domainManagementStatusQuery, SuggestedDomainsQuery suggestedDomainsQuery, SetupDomainStatusQuery setupDomainStatusQuery, UserQuery userQuery, SkipCloudflareQuery skipCloudflareQuery, ALBUsageQuery aLBUsageQuery, InfraMigrationDataQueries infraMigrationDataQueries, IngressDomainQuery ingressDomainQuery, FileEventSourceQueries fileEventSourceQueries, PartnerDomainNameQuery partnerDomainNameQuery, DomainManagementQueries domainManagementQueries, GetAllScheduledTaskQuery getAllScheduledTaskQuery, CostManagementQuery costManagementQuery, ClusterRegionSupportedQuery clusterRegionSupportedQuery, PartnerIntegrationPluginQuery partnerIntegrationPluginQuery, int n, Object object) {
        if ((n & 1) != 0) {
            solutionsQueries = queries.solutionsQueries;
        }
        if ((n & 2) != 0) {
            accountQueries = queries.accountQueries;
        }
        if ((n & 4) != 0) {
            autoscaleLimitsQueries = queries.autoscaleLimitsQueries;
        }
        if ((n & 8) != 0) {
            automaticSystemOptimizationsQuery = queries.automaticSystemOptimizationsQuery;
        }
        if ((n & 0x10) != 0) {
            domainDNSQueries = queries.domainDNSQueries;
        }
        if ((n & 0x20) != 0) {
            domainManagementStatusQuery = queries.domainManagementStatusQuery;
        }
        if ((n & 0x40) != 0) {
            suggestedDomainsQuery = queries.suggestedDomainsQuery;
        }
        if ((n & 0x80) != 0) {
            setupDomainStatusQuery = queries.setupDomainStatusQuery;
        }
        if ((n & 0x100) != 0) {
            userQuery = queries.userQuery;
        }
        if ((n & 0x200) != 0) {
            skipCloudflareQuery = queries.skipCloudflareQuery;
        }
        if ((n & 0x400) != 0) {
            aLBUsageQuery = queries.albUsageQuery;
        }
        if ((n & 0x800) != 0) {
            infraMigrationDataQueries = queries.infraMigrationQueries;
        }
        if ((n & 0x1000) != 0) {
            ingressDomainQuery = queries.ingressDomainsQuery;
        }
        if ((n & 0x2000) != 0) {
            fileEventSourceQueries = queries.fileEventSourceQuery;
        }
        if ((n & 0x4000) != 0) {
            partnerDomainNameQuery = queries.partnerDomainNameQuery;
        }
        if ((n & 0x8000) != 0) {
            domainManagementQueries = queries.domainManagementQueries;
        }
        if ((n & 0x10000) != 0) {
            getAllScheduledTaskQuery = queries.getAllScheduledTaskQuery;
        }
        if ((n & 0x20000) != 0) {
            costManagementQuery = queries.costManagementQuery;
        }
        if ((n & 0x40000) != 0) {
            clusterRegionSupportedQuery = queries.clusterRegionSupportedQuery;
        }
        if ((n & 0x80000) != 0) {
            partnerIntegrationPluginQuery = queries.partnerIntegrationPluginQuery;
        }
        return queries.copy(solutionsQueries, accountQueries, autoscaleLimitsQueries, automaticSystemOptimizationsQuery, domainDNSQueries, domainManagementStatusQuery, suggestedDomainsQuery, setupDomainStatusQuery, userQuery, skipCloudflareQuery, aLBUsageQuery, infraMigrationDataQueries, ingressDomainQuery, fileEventSourceQueries, partnerDomainNameQuery, domainManagementQueries, getAllScheduledTaskQuery, costManagementQuery, clusterRegionSupportedQuery, partnerIntegrationPluginQuery);
    }

    @NotNull
    public String toString() {
        return "Queries(solutionsQueries=" + this.solutionsQueries + ", accountQueries=" + this.accountQueries + ", autoscaleLimitsQueries=" + this.autoscaleLimitsQueries + ", automaticSystemOptimizationsQuery=" + this.automaticSystemOptimizationsQuery + ", domainDNSQueries=" + this.domainDNSQueries + ", domainManagementStatusQuery=" + this.domainManagementStatusQuery + ", suggestedDomainsQuery=" + this.suggestedDomainsQuery + ", setupDomainStatusQuery=" + this.setupDomainStatusQuery + ", userQuery=" + this.userQuery + ", skipCloudflareQuery=" + this.skipCloudflareQuery + ", albUsageQuery=" + this.albUsageQuery + ", infraMigrationQueries=" + this.infraMigrationQueries + ", ingressDomainsQuery=" + this.ingressDomainsQuery + ", fileEventSourceQuery=" + this.fileEventSourceQuery + ", partnerDomainNameQuery=" + this.partnerDomainNameQuery + ", domainManagementQueries=" + this.domainManagementQueries + ", getAllScheduledTaskQuery=" + this.getAllScheduledTaskQuery + ", costManagementQuery=" + this.costManagementQuery + ", clusterRegionSupportedQuery=" + this.clusterRegionSupportedQuery + ", partnerIntegrationPluginQuery=" + this.partnerIntegrationPluginQuery + ")";
    }

    public int hashCode() {
        int result = this.solutionsQueries.hashCode();
        result = result * 31 + this.accountQueries.hashCode();
        result = result * 31 + this.autoscaleLimitsQueries.hashCode();
        result = result * 31 + this.automaticSystemOptimizationsQuery.hashCode();
        result = result * 31 + this.domainDNSQueries.hashCode();
        result = result * 31 + this.domainManagementStatusQuery.hashCode();
        result = result * 31 + this.suggestedDomainsQuery.hashCode();
        result = result * 31 + this.setupDomainStatusQuery.hashCode();
        result = result * 31 + this.userQuery.hashCode();
        result = result * 31 + this.skipCloudflareQuery.hashCode();
        result = result * 31 + this.albUsageQuery.hashCode();
        result = result * 31 + this.infraMigrationQueries.hashCode();
        result = result * 31 + this.ingressDomainsQuery.hashCode();
        result = result * 31 + this.fileEventSourceQuery.hashCode();
        result = result * 31 + this.partnerDomainNameQuery.hashCode();
        result = result * 31 + this.domainManagementQueries.hashCode();
        result = result * 31 + this.getAllScheduledTaskQuery.hashCode();
        result = result * 31 + this.costManagementQuery.hashCode();
        result = result * 31 + this.clusterRegionSupportedQuery.hashCode();
        result = result * 31 + this.partnerIntegrationPluginQuery.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Queries)) {
            return false;
        }
        Queries queries = (Queries)other;
        if (!Intrinsics.areEqual((Object)this.solutionsQueries, (Object)queries.solutionsQueries)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accountQueries, (Object)queries.accountQueries)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.autoscaleLimitsQueries, (Object)queries.autoscaleLimitsQueries)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.automaticSystemOptimizationsQuery, (Object)queries.automaticSystemOptimizationsQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainDNSQueries, (Object)queries.domainDNSQueries)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainManagementStatusQuery, (Object)queries.domainManagementStatusQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.suggestedDomainsQuery, (Object)queries.suggestedDomainsQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.setupDomainStatusQuery, (Object)queries.setupDomainStatusQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userQuery, (Object)queries.userQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.skipCloudflareQuery, (Object)queries.skipCloudflareQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.albUsageQuery, (Object)queries.albUsageQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.infraMigrationQueries, (Object)queries.infraMigrationQueries)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ingressDomainsQuery, (Object)queries.ingressDomainsQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fileEventSourceQuery, (Object)queries.fileEventSourceQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerDomainNameQuery, (Object)queries.partnerDomainNameQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainManagementQueries, (Object)queries.domainManagementQueries)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getAllScheduledTaskQuery, (Object)queries.getAllScheduledTaskQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.costManagementQuery, (Object)queries.costManagementQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterRegionSupportedQuery, (Object)queries.clusterRegionSupportedQuery)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.partnerIntegrationPluginQuery, (Object)queries.partnerIntegrationPluginQuery);
    }
}

