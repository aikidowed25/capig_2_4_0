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
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.AccountQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.AutoscaleLimitsQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.Queries;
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
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class Queries_Factory
implements Factory<Queries> {
    private final Provider<SolutionsQueries> solutionsQueriesProvider;
    private final Provider<AccountQueries> accountQueriesProvider;
    private final Provider<AutoscaleLimitsQueries> autoscaleLimitsQueriesProvider;
    private final Provider<AutomaticSystemOptimizationsQuery> automaticSystemOptimizationsQueryProvider;
    private final Provider<DomainDNSQueries> domainDNSQueriesProvider;
    private final Provider<DomainManagementStatusQuery> domainManagementStatusQueryProvider;
    private final Provider<SuggestedDomainsQuery> suggestedDomainsQueryProvider;
    private final Provider<SetupDomainStatusQuery> setupDomainStatusQueryProvider;
    private final Provider<UserQuery> userQueryProvider;
    private final Provider<SkipCloudflareQuery> skipCloudflareQueryProvider;
    private final Provider<ALBUsageQuery> albUsageQueryProvider;
    private final Provider<InfraMigrationDataQueries> infraMigrationQueriesProvider;
    private final Provider<IngressDomainQuery> ingressDomainsQueryProvider;
    private final Provider<FileEventSourceQueries> fileEventSourceQueryProvider;
    private final Provider<PartnerDomainNameQuery> partnerDomainNameQueryProvider;
    private final Provider<DomainManagementQueries> domainManagementQueriesProvider;
    private final Provider<GetAllScheduledTaskQuery> getAllScheduledTaskQueryProvider;
    private final Provider<CostManagementQuery> costManagementQueryProvider;
    private final Provider<ClusterRegionSupportedQuery> clusterRegionSupportedQueryProvider;
    private final Provider<PartnerIntegrationPluginQuery> partnerIntegrationPluginQueryProvider;

    public Queries_Factory(Provider<SolutionsQueries> solutionsQueriesProvider, Provider<AccountQueries> accountQueriesProvider, Provider<AutoscaleLimitsQueries> autoscaleLimitsQueriesProvider, Provider<AutomaticSystemOptimizationsQuery> automaticSystemOptimizationsQueryProvider, Provider<DomainDNSQueries> domainDNSQueriesProvider, Provider<DomainManagementStatusQuery> domainManagementStatusQueryProvider, Provider<SuggestedDomainsQuery> suggestedDomainsQueryProvider, Provider<SetupDomainStatusQuery> setupDomainStatusQueryProvider, Provider<UserQuery> userQueryProvider, Provider<SkipCloudflareQuery> skipCloudflareQueryProvider, Provider<ALBUsageQuery> albUsageQueryProvider, Provider<InfraMigrationDataQueries> infraMigrationQueriesProvider, Provider<IngressDomainQuery> ingressDomainsQueryProvider, Provider<FileEventSourceQueries> fileEventSourceQueryProvider, Provider<PartnerDomainNameQuery> partnerDomainNameQueryProvider, Provider<DomainManagementQueries> domainManagementQueriesProvider, Provider<GetAllScheduledTaskQuery> getAllScheduledTaskQueryProvider, Provider<CostManagementQuery> costManagementQueryProvider, Provider<ClusterRegionSupportedQuery> clusterRegionSupportedQueryProvider, Provider<PartnerIntegrationPluginQuery> partnerIntegrationPluginQueryProvider) {
        this.solutionsQueriesProvider = solutionsQueriesProvider;
        this.accountQueriesProvider = accountQueriesProvider;
        this.autoscaleLimitsQueriesProvider = autoscaleLimitsQueriesProvider;
        this.automaticSystemOptimizationsQueryProvider = automaticSystemOptimizationsQueryProvider;
        this.domainDNSQueriesProvider = domainDNSQueriesProvider;
        this.domainManagementStatusQueryProvider = domainManagementStatusQueryProvider;
        this.suggestedDomainsQueryProvider = suggestedDomainsQueryProvider;
        this.setupDomainStatusQueryProvider = setupDomainStatusQueryProvider;
        this.userQueryProvider = userQueryProvider;
        this.skipCloudflareQueryProvider = skipCloudflareQueryProvider;
        this.albUsageQueryProvider = albUsageQueryProvider;
        this.infraMigrationQueriesProvider = infraMigrationQueriesProvider;
        this.ingressDomainsQueryProvider = ingressDomainsQueryProvider;
        this.fileEventSourceQueryProvider = fileEventSourceQueryProvider;
        this.partnerDomainNameQueryProvider = partnerDomainNameQueryProvider;
        this.domainManagementQueriesProvider = domainManagementQueriesProvider;
        this.getAllScheduledTaskQueryProvider = getAllScheduledTaskQueryProvider;
        this.costManagementQueryProvider = costManagementQueryProvider;
        this.clusterRegionSupportedQueryProvider = clusterRegionSupportedQueryProvider;
        this.partnerIntegrationPluginQueryProvider = partnerIntegrationPluginQueryProvider;
    }

    public Queries get() {
        return Queries_Factory.newInstance((SolutionsQueries)this.solutionsQueriesProvider.get(), (AccountQueries)this.accountQueriesProvider.get(), (AutoscaleLimitsQueries)this.autoscaleLimitsQueriesProvider.get(), (AutomaticSystemOptimizationsQuery)this.automaticSystemOptimizationsQueryProvider.get(), (DomainDNSQueries)this.domainDNSQueriesProvider.get(), (DomainManagementStatusQuery)this.domainManagementStatusQueryProvider.get(), (SuggestedDomainsQuery)this.suggestedDomainsQueryProvider.get(), (SetupDomainStatusQuery)this.setupDomainStatusQueryProvider.get(), (UserQuery)this.userQueryProvider.get(), (SkipCloudflareQuery)this.skipCloudflareQueryProvider.get(), (ALBUsageQuery)this.albUsageQueryProvider.get(), (InfraMigrationDataQueries)this.infraMigrationQueriesProvider.get(), (IngressDomainQuery)this.ingressDomainsQueryProvider.get(), (FileEventSourceQueries)this.fileEventSourceQueryProvider.get(), (PartnerDomainNameQuery)this.partnerDomainNameQueryProvider.get(), (DomainManagementQueries)this.domainManagementQueriesProvider.get(), (GetAllScheduledTaskQuery)this.getAllScheduledTaskQueryProvider.get(), (CostManagementQuery)this.costManagementQueryProvider.get(), (ClusterRegionSupportedQuery)this.clusterRegionSupportedQueryProvider.get(), (PartnerIntegrationPluginQuery)this.partnerIntegrationPluginQueryProvider.get());
    }

    public static Queries_Factory create(Provider<SolutionsQueries> solutionsQueriesProvider, Provider<AccountQueries> accountQueriesProvider, Provider<AutoscaleLimitsQueries> autoscaleLimitsQueriesProvider, Provider<AutomaticSystemOptimizationsQuery> automaticSystemOptimizationsQueryProvider, Provider<DomainDNSQueries> domainDNSQueriesProvider, Provider<DomainManagementStatusQuery> domainManagementStatusQueryProvider, Provider<SuggestedDomainsQuery> suggestedDomainsQueryProvider, Provider<SetupDomainStatusQuery> setupDomainStatusQueryProvider, Provider<UserQuery> userQueryProvider, Provider<SkipCloudflareQuery> skipCloudflareQueryProvider, Provider<ALBUsageQuery> albUsageQueryProvider, Provider<InfraMigrationDataQueries> infraMigrationQueriesProvider, Provider<IngressDomainQuery> ingressDomainsQueryProvider, Provider<FileEventSourceQueries> fileEventSourceQueryProvider, Provider<PartnerDomainNameQuery> partnerDomainNameQueryProvider, Provider<DomainManagementQueries> domainManagementQueriesProvider, Provider<GetAllScheduledTaskQuery> getAllScheduledTaskQueryProvider, Provider<CostManagementQuery> costManagementQueryProvider, Provider<ClusterRegionSupportedQuery> clusterRegionSupportedQueryProvider, Provider<PartnerIntegrationPluginQuery> partnerIntegrationPluginQueryProvider) {
        return new Queries_Factory(solutionsQueriesProvider, accountQueriesProvider, autoscaleLimitsQueriesProvider, automaticSystemOptimizationsQueryProvider, domainDNSQueriesProvider, domainManagementStatusQueryProvider, suggestedDomainsQueryProvider, setupDomainStatusQueryProvider, userQueryProvider, skipCloudflareQueryProvider, albUsageQueryProvider, infraMigrationQueriesProvider, ingressDomainsQueryProvider, fileEventSourceQueryProvider, partnerDomainNameQueryProvider, domainManagementQueriesProvider, getAllScheduledTaskQueryProvider, costManagementQueryProvider, clusterRegionSupportedQueryProvider, partnerIntegrationPluginQueryProvider);
    }

    public static Queries newInstance(SolutionsQueries solutionsQueries, AccountQueries accountQueries, AutoscaleLimitsQueries autoscaleLimitsQueries, AutomaticSystemOptimizationsQuery automaticSystemOptimizationsQuery, DomainDNSQueries domainDNSQueries, DomainManagementStatusQuery domainManagementStatusQuery, SuggestedDomainsQuery suggestedDomainsQuery, SetupDomainStatusQuery setupDomainStatusQuery, UserQuery userQuery, SkipCloudflareQuery skipCloudflareQuery, ALBUsageQuery albUsageQuery, InfraMigrationDataQueries infraMigrationQueries, IngressDomainQuery ingressDomainsQuery, FileEventSourceQueries fileEventSourceQuery, PartnerDomainNameQuery partnerDomainNameQuery, DomainManagementQueries domainManagementQueries, GetAllScheduledTaskQuery getAllScheduledTaskQuery, CostManagementQuery costManagementQuery, ClusterRegionSupportedQuery clusterRegionSupportedQuery, PartnerIntegrationPluginQuery partnerIntegrationPluginQuery) {
        return new Queries(solutionsQueries, accountQueries, autoscaleLimitsQueries, automaticSystemOptimizationsQuery, domainDNSQueries, domainManagementStatusQuery, suggestedDomainsQuery, setupDomainStatusQuery, userQuery, skipCloudflareQuery, albUsageQuery, infraMigrationQueries, ingressDomainsQuery, fileEventSourceQuery, partnerDomainNameQuery, domainManagementQueries, getAllScheduledTaskQuery, costManagementQuery, clusterRegionSupportedQuery, partnerIntegrationPluginQuery);
    }
}

