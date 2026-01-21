/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityAvailabilityCheck;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CapiEventMatchQualityAvailabilityCheck_Factory
implements Factory<CapiEventMatchQualityAvailabilityCheck> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<String> graphApiBaseUrlProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;

    public CapiEventMatchQualityAvailabilityCheck_Factory(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
    }

    public CapiEventMatchQualityAvailabilityCheck get() {
        return CapiEventMatchQualityAvailabilityCheck_Factory.newInstance((WebClient)this.webClientProvider.get(), (String)this.graphApiBaseUrlProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get());
    }

    public static CapiEventMatchQualityAvailabilityCheck_Factory create(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        return new CapiEventMatchQualityAvailabilityCheck_Factory(webClientProvider, graphApiBaseUrlProvider, dataDestinationDbDaoProvider);
    }

    public static CapiEventMatchQualityAvailabilityCheck newInstance(WebClient webClient, String graphApiBaseUrl, DataDestinationDbDao dataDestinationDbDao) {
        return new CapiEventMatchQualityAvailabilityCheck(webClient, graphApiBaseUrl, dataDestinationDbDao);
    }
}

