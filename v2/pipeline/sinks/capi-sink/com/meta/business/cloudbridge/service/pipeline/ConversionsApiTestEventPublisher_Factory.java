/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiTestEventPublisher;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConversionsApiTestEventPublisher_Factory
implements Factory<ConversionsApiTestEventPublisher> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider;
    private final Provider<PartnerAgentService> partnerAgentServiceProvider;
    private final Provider<Counters> countersProvider;

    public ConversionsApiTestEventPublisher_Factory(Provider<WebClient> webClientProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<PartnerAgentService> partnerAgentServiceProvider, Provider<Counters> countersProvider) {
        this.webClientProvider = webClientProvider;
        this.dataDestDbDaoProvider = dataDestDbDaoProvider;
        this.partnerAgentServiceProvider = partnerAgentServiceProvider;
        this.countersProvider = countersProvider;
    }

    public ConversionsApiTestEventPublisher get() {
        return ConversionsApiTestEventPublisher_Factory.newInstance((WebClient)this.webClientProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestDbDaoProvider.get(), (PartnerAgentService)this.partnerAgentServiceProvider.get(), (Counters)this.countersProvider.get());
    }

    public static ConversionsApiTestEventPublisher_Factory create(Provider<WebClient> webClientProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<PartnerAgentService> partnerAgentServiceProvider, Provider<Counters> countersProvider) {
        return new ConversionsApiTestEventPublisher_Factory(webClientProvider, dataDestDbDaoProvider, partnerAgentServiceProvider, countersProvider);
    }

    public static ConversionsApiTestEventPublisher newInstance(WebClient webClient2, DataDestinationDbDaoCacheWrapper dataDestDbDao, PartnerAgentService partnerAgentService, Counters counters) {
        return new ConversionsApiTestEventPublisher(webClient2, dataDestDbDao, partnerAgentService, counters);
    }
}

