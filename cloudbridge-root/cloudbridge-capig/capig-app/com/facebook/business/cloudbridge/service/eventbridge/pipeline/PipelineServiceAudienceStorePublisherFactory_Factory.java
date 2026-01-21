/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.managers.interfaces.AudienceDataManager
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.audience.managers.interfaces.AudienceDataManager;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineServiceAudienceStorePublisherFactory_Factory
implements Factory<PipelineServiceAudienceStorePublisherFactory> {
    private final Provider<AudienceDataManager> audienceDataManagerProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider;
    private final Provider<Counters> countersProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public PipelineServiceAudienceStorePublisherFactory_Factory(Provider<AudienceDataManager> audienceDataManagerProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<Counters> countersProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.audienceDataManagerProvider = audienceDataManagerProvider;
        this.dataDestDbDaoProvider = dataDestDbDaoProvider;
        this.countersProvider = countersProvider;
        this.metricsProvider = metricsProvider;
    }

    public PipelineServiceAudienceStorePublisherFactory get() {
        return PipelineServiceAudienceStorePublisherFactory_Factory.newInstance((AudienceDataManager)this.audienceDataManagerProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestDbDaoProvider.get(), (Counters)this.countersProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static PipelineServiceAudienceStorePublisherFactory_Factory create(Provider<AudienceDataManager> audienceDataManagerProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<Counters> countersProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new PipelineServiceAudienceStorePublisherFactory_Factory(audienceDataManagerProvider, dataDestDbDaoProvider, countersProvider, metricsProvider);
    }

    public static PipelineServiceAudienceStorePublisherFactory newInstance(AudienceDataManager audienceDataManager, DataDestinationDbDaoCacheWrapper dataDestDbDao, Counters counters, CloudbridgeMetrics metrics) {
        return new PipelineServiceAudienceStorePublisherFactory(audienceDataManager, dataDestDbDao, counters, metrics);
    }
}

