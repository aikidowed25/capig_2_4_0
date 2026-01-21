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

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityScoreCheck;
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
public final class CapiEventMatchQualityScoreCheck_Factory
implements Factory<CapiEventMatchQualityScoreCheck> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<String> graphApiBaseUrlProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;

    public CapiEventMatchQualityScoreCheck_Factory(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
    }

    public CapiEventMatchQualityScoreCheck get() {
        return CapiEventMatchQualityScoreCheck_Factory.newInstance((WebClient)this.webClientProvider.get(), (String)this.graphApiBaseUrlProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get());
    }

    public static CapiEventMatchQualityScoreCheck_Factory create(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        return new CapiEventMatchQualityScoreCheck_Factory(webClientProvider, graphApiBaseUrlProvider, dataDestinationDbDaoProvider);
    }

    public static CapiEventMatchQualityScoreCheck newInstance(WebClient webClient, String graphApiBaseUrl, DataDestinationDbDao dataDestinationDbDao) {
        return new CapiEventMatchQualityScoreCheck(webClient, graphApiBaseUrl, dataDestinationDbDao);
    }
}

