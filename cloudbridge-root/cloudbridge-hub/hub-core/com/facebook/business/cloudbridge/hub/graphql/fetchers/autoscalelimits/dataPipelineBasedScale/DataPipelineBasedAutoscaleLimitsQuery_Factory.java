/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataPipelineBasedAutoscaleLimitsQuery_Factory
implements Factory<DataPipelineBasedAutoscaleLimitsQuery> {
    private final Provider<AutoscaleManager> autoscaleManagerProvider;
    private final Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public DataPipelineBasedAutoscaleLimitsQuery_Factory(Provider<AutoscaleManager> autoscaleManagerProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.autoscaleManagerProvider = autoscaleManagerProvider;
        this.partnerUsageDbDaoProvider = partnerUsageDbDaoProvider;
        this.scopesProvider = scopesProvider;
    }

    public DataPipelineBasedAutoscaleLimitsQuery get() {
        return DataPipelineBasedAutoscaleLimitsQuery_Factory.newInstance((AutoscaleManager)this.autoscaleManagerProvider.get(), (PartnerUsageDbDao)this.partnerUsageDbDaoProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static DataPipelineBasedAutoscaleLimitsQuery_Factory create(Provider<AutoscaleManager> autoscaleManagerProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new DataPipelineBasedAutoscaleLimitsQuery_Factory(autoscaleManagerProvider, partnerUsageDbDaoProvider, scopesProvider);
    }

    public static DataPipelineBasedAutoscaleLimitsQuery newInstance(AutoscaleManager autoscaleManager, PartnerUsageDbDao partnerUsageDbDao, CloudBridgeScopes scopes) {
        return new DataPipelineBasedAutoscaleLimitsQuery(autoscaleManager, partnerUsageDbDao, scopes);
    }
}

