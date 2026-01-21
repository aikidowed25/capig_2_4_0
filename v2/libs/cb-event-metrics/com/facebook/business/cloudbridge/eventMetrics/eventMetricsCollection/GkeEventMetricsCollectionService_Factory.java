/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.GkeEventMetricsCollectionService;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GkeEventMetricsCollectionService_Factory
implements Factory<GkeEventMetricsCollectionService> {
    private final Provider<KubernetesClient> kubeClientProvider;
    private final Provider<ClusterSecretService> clusterSecretServiceProvider;
    private final Provider<EventMetricsService> eventMetricsServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<Vertx> vertxProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public GkeEventMetricsCollectionService_Factory(Provider<KubernetesClient> kubeClientProvider, Provider<ClusterSecretService> clusterSecretServiceProvider, Provider<EventMetricsService> eventMetricsServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<Vertx> vertxProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.kubeClientProvider = kubeClientProvider;
        this.clusterSecretServiceProvider = clusterSecretServiceProvider;
        this.eventMetricsServiceProvider = eventMetricsServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.vertxProvider = vertxProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public GkeEventMetricsCollectionService get() {
        return GkeEventMetricsCollectionService_Factory.newInstance((KubernetesClient)this.kubeClientProvider.get(), (ClusterSecretService)this.clusterSecretServiceProvider.get(), (EventMetricsService)this.eventMetricsServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (Vertx)this.vertxProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static GkeEventMetricsCollectionService_Factory create(Provider<KubernetesClient> kubeClientProvider, Provider<ClusterSecretService> clusterSecretServiceProvider, Provider<EventMetricsService> eventMetricsServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<Vertx> vertxProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new GkeEventMetricsCollectionService_Factory(kubeClientProvider, clusterSecretServiceProvider, eventMetricsServiceProvider, configDaoProvider, vertxProvider, webClientFactoryProvider);
    }

    public static GkeEventMetricsCollectionService newInstance(KubernetesClient kubeClient, ClusterSecretService clusterSecretService, EventMetricsService eventMetricsService, ConfigDao configDao, Vertx vertx, WebClientFactory webClientFactory) {
        return new GkeEventMetricsCollectionService(kubeClient, clusterSecretService, eventMetricsService, configDao, vertx, webClientFactory);
    }
}

