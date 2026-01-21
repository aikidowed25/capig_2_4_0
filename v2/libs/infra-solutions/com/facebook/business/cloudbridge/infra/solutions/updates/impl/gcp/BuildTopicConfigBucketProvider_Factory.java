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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfigBucketProvider;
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
public final class BuildTopicConfigBucketProvider_Factory
implements Factory<BuildTopicConfigBucketProvider> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public BuildTopicConfigBucketProvider_Factory(Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider) {
        this.webClientProvider = webClientProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public BuildTopicConfigBucketProvider get() {
        return BuildTopicConfigBucketProvider_Factory.newInstance((WebClient)this.webClientProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static BuildTopicConfigBucketProvider_Factory create(Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider) {
        return new BuildTopicConfigBucketProvider_Factory(webClientProvider, configDaoProvider);
    }

    public static BuildTopicConfigBucketProvider newInstance(WebClient webClient, ConfigDao configDao) {
        return new BuildTopicConfigBucketProvider(webClient, configDao);
    }
}

