/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AhintegrityProcessorUtil_Factory
implements Factory<AhintegrityProcessorUtil> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider;

    public AhintegrityProcessorUtil_Factory(Provider<WebClient> webClientProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.dataDestDbDaoProvider = dataDestDbDaoProvider;
    }

    public AhintegrityProcessorUtil get() {
        return AhintegrityProcessorUtil_Factory.newInstance((WebClient)this.webClientProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestDbDaoProvider.get());
    }

    public static AhintegrityProcessorUtil_Factory create(Provider<WebClient> webClientProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider) {
        return new AhintegrityProcessorUtil_Factory(webClientProvider, dataDestDbDaoProvider);
    }

    public static AhintegrityProcessorUtil newInstance(WebClient webClient, DataDestinationDbDaoCacheWrapper dataDestDbDao) {
        return new AhintegrityProcessorUtil(webClient, dataDestDbDao);
    }
}

