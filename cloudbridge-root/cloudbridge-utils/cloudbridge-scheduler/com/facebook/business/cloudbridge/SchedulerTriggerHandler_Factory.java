/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.SchedulerTriggerHandler;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class SchedulerTriggerHandler_Factory
implements Factory<SchedulerTriggerHandler> {
    private final Provider<ClusterSecretService> clusterSecretServiceProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public SchedulerTriggerHandler_Factory(Provider<ClusterSecretService> clusterSecretServiceProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.clusterSecretServiceProvider = clusterSecretServiceProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public SchedulerTriggerHandler get() {
        return SchedulerTriggerHandler_Factory.newInstance((ClusterSecretService)this.clusterSecretServiceProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static SchedulerTriggerHandler_Factory create(Provider<ClusterSecretService> clusterSecretServiceProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new SchedulerTriggerHandler_Factory(clusterSecretServiceProvider, clusterDataServiceProvider, configDaoProvider, webClientFactoryProvider);
    }

    public static SchedulerTriggerHandler newInstance(ClusterSecretService clusterSecretService, ClusterDataService clusterDataService, ConfigDao configDao, WebClientFactory webClientFactory) {
        return new SchedulerTriggerHandler(clusterSecretService, clusterDataService, configDao, webClientFactory);
    }
}

