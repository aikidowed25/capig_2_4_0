/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.google.cloud.pubsub.v1.Publisher
 *  com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.GcpPubSubQueueService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.google.cloud.pubsub.v1.Publisher;
import com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class GcpPubSubQueueService_Factory
implements Factory<GcpPubSubQueueService> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<Publisher> publisherProvider;
    private final Provider<Counters> countersProvider;
    private final Provider<GrpcSubscriberStub> subscriberProvider;

    public GcpPubSubQueueService_Factory(Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<Publisher> publisherProvider, Provider<Counters> countersProvider, Provider<GrpcSubscriberStub> subscriberProvider) {
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.publisherProvider = publisherProvider;
        this.countersProvider = countersProvider;
        this.subscriberProvider = subscriberProvider;
    }

    public GcpPubSubQueueService get() {
        return GcpPubSubQueueService_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (Publisher)this.publisherProvider.get(), (Counters)this.countersProvider.get(), (GrpcSubscriberStub)this.subscriberProvider.get());
    }

    public static GcpPubSubQueueService_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<Publisher> publisherProvider, Provider<Counters> countersProvider, Provider<GrpcSubscriberStub> subscriberProvider) {
        return new GcpPubSubQueueService_Factory(configDaoProvider, clusterMetadataProvider, publisherProvider, countersProvider, subscriberProvider);
    }

    public static GcpPubSubQueueService newInstance(ConfigDao configDao, ClusterMetadata clusterMetadata, Publisher publisher, Counters counters, GrpcSubscriberStub subscriber) {
        return new GcpPubSubQueueService(configDao, clusterMetadata, publisher, counters, subscriber);
    }
}

