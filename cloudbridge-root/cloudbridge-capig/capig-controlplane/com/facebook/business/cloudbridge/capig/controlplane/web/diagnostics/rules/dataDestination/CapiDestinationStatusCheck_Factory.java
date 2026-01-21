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

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiDestinationStatusCheck;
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
public final class CapiDestinationStatusCheck_Factory
implements Factory<CapiDestinationStatusCheck> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<String> graphApiBaseUrlProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;

    public CapiDestinationStatusCheck_Factory(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
    }

    public CapiDestinationStatusCheck get() {
        return CapiDestinationStatusCheck_Factory.newInstance((WebClient)this.webClientProvider.get(), (String)this.graphApiBaseUrlProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get());
    }

    public static CapiDestinationStatusCheck_Factory create(Provider<WebClient> webClientProvider, Provider<String> graphApiBaseUrlProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        return new CapiDestinationStatusCheck_Factory(webClientProvider, graphApiBaseUrlProvider, pipelineManagerProvider, dataDestinationDbDaoProvider);
    }

    public static CapiDestinationStatusCheck newInstance(WebClient webClient, String graphApiBaseUrl, PipelineManager pipelineManager, DataDestinationDbDao dataDestinationDbDao) {
        return new CapiDestinationStatusCheck(webClient, graphApiBaseUrl, pipelineManager, dataDestinationDbDao);
    }
}

