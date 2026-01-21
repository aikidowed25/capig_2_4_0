/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.HubTelemetryService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class HubTelemetryService_Factory
implements Factory<HubTelemetryService> {
    private final Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider;
    private final Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<ClusterMetadata> clusterMetaDataProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<AccountManagementService> accountManagementServiceProvider;
    private final Provider<MetricsProviderList> metricProviderListProvider;
    private final Provider<NativelySupportedDomainsService> nativelySupportedDomainsServiceProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;

    public HubTelemetryService_Factory(Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider, Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetaDataProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<AccountManagementService> accountManagementServiceProvider, Provider<MetricsProviderList> metricProviderListProvider, Provider<NativelySupportedDomainsService> nativelySupportedDomainsServiceProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider) {
        this.solutionRolloutPolicyProvider = solutionRolloutPolicyProvider;
        this.tenantAwareConfigAccessorProvider = tenantAwareConfigAccessorProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.clusterMetaDataProvider = clusterMetaDataProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.accountManagementServiceProvider = accountManagementServiceProvider;
        this.metricProviderListProvider = metricProviderListProvider;
        this.nativelySupportedDomainsServiceProvider = nativelySupportedDomainsServiceProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
    }

    public HubTelemetryService get() {
        return HubTelemetryService_Factory.newInstance((SolutionRolloutPolicy)this.solutionRolloutPolicyProvider.get(), (TenantAwareConfigAccessor)this.tenantAwareConfigAccessorProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (ClusterMetadata)this.clusterMetaDataProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (AccountManagementService)this.accountManagementServiceProvider.get(), (MetricsProviderList)this.metricProviderListProvider.get(), (NativelySupportedDomainsService)this.nativelySupportedDomainsServiceProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get());
    }

    public static HubTelemetryService_Factory create(Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider, Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetaDataProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<AccountManagementService> accountManagementServiceProvider, Provider<MetricsProviderList> metricProviderListProvider, Provider<NativelySupportedDomainsService> nativelySupportedDomainsServiceProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider) {
        return new HubTelemetryService_Factory(solutionRolloutPolicyProvider, tenantAwareConfigAccessorProvider, metricsAggregatorProvider, clusterMetaDataProvider, builtinSolutionsManagerProvider, accountManagementServiceProvider, metricProviderListProvider, nativelySupportedDomainsServiceProvider, dataSourceDbDaoProvider);
    }

    public static HubTelemetryService newInstance(SolutionRolloutPolicy solutionRolloutPolicy, TenantAwareConfigAccessor tenantAwareConfigAccessor, MetricsAggregator metricsAggregator, ClusterMetadata clusterMetaData, BuiltinSolutionsManager builtinSolutionsManager, AccountManagementService accountManagementService, MetricsProviderList metricProviderList, NativelySupportedDomainsService nativelySupportedDomainsService, DataSourceDbDaoCacheWrapper dataSourceDbDao) {
        return new HubTelemetryService(solutionRolloutPolicy, tenantAwareConfigAccessor, metricsAggregator, clusterMetaData, builtinSolutionsManager, accountManagementService, metricProviderList, nativelySupportedDomainsService, dataSourceDbDao);
    }
}

