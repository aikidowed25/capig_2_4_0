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
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.S3ConfigReadService;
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
public final class S3ConfigReadService_Factory
implements Factory<S3ConfigReadService> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public S3ConfigReadService_Factory(Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public S3ConfigReadService get() {
        return S3ConfigReadService_Factory.newInstance((WebClient)this.webClientProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static S3ConfigReadService_Factory create(Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider) {
        return new S3ConfigReadService_Factory(webClientProvider, configDaoProvider);
    }

    public static S3ConfigReadService newInstance(WebClient webClient, ConfigDao configDao) {
        return new S3ConfigReadService(webClient, configDao);
    }
}

