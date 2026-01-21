/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dataplane.DeferralLinkHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DeferralLinkHandler_Factory
implements Factory<DeferralLinkHandler> {
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<WebClient> webClientProvider;

    public DeferralLinkHandler_Factory(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<WebClient> webClientProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.webClientProvider = webClientProvider;
    }

    public DeferralLinkHandler get() {
        return DeferralLinkHandler_Factory.newInstance((DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (WebClient)this.webClientProvider.get());
    }

    public static DeferralLinkHandler_Factory create(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<WebClient> webClientProvider) {
        return new DeferralLinkHandler_Factory(dataSourceDbDaoProvider, pipelineDbDaoProvider, dataDestinationDbDaoProvider, webClientProvider);
    }

    public static DeferralLinkHandler newInstance(DataSourceDbDao dataSourceDbDao, PipelineDbDao pipelineDbDao, DataDestinationDbDao dataDestinationDbDao, WebClient webClient) {
        return new DeferralLinkHandler(dataSourceDbDao, pipelineDbDao, dataDestinationDbDao, webClient);
    }
}

