/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.datausage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.datausage.PipelineUsageService;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineUsageService_Factory
implements Factory<PipelineUsageService> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;

    public PipelineUsageService_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<TenantAwareConfigDao> configDaoProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.partnerUsageDbDaoProvider = partnerUsageDbDaoProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public PipelineUsageService get() {
        return PipelineUsageService_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (PartnerUsageDbDao)this.partnerUsageDbDaoProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get());
    }

    public static PipelineUsageService_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<TenantAwareConfigDao> configDaoProvider) {
        return new PipelineUsageService_Factory(metricsAggregatorProvider, scopesProvider, tenantDbDaoProvider, pipelineDbDaoProvider, partnerUsageDbDaoProvider, configDaoProvider);
    }

    public static PipelineUsageService newInstance(MetricsAggregator metricsAggregator, CloudBridgeScopes scopes, TenantDbDao tenantDbDao, PipelineDbDao pipelineDbDao, PartnerUsageDbDao partnerUsageDbDao, TenantAwareConfigDao configDao) {
        return new PipelineUsageService(metricsAggregator, scopes, tenantDbDao, pipelineDbDao, partnerUsageDbDao, configDao);
    }
}

