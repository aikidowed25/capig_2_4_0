/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AhsdkDownloadHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhsdkDownloadHandler_Factory
implements Factory<AhsdkDownloadHandler> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public AhsdkDownloadHandler_Factory(Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public AhsdkDownloadHandler get() {
        return AhsdkDownloadHandler_Factory.newInstance((WebClient)this.webClientProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static AhsdkDownloadHandler_Factory create(Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider) {
        return new AhsdkDownloadHandler_Factory(webClientProvider, configDaoProvider);
    }

    public static AhsdkDownloadHandler newInstance(WebClient webClient, ConfigDao configDao) {
        return new AhsdkDownloadHandler(webClient, configDao);
    }
}

