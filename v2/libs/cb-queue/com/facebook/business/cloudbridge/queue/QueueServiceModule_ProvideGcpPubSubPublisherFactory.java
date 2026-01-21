/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.google.cloud.pubsub.v1.Publisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import com.google.cloud.pubsub.v1.Publisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueServiceModule_ProvideGcpPubSubPublisherFactory
implements Factory<Publisher> {
    private final QueueServiceModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public QueueServiceModule_ProvideGcpPubSubPublisherFactory(QueueServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public Publisher get() {
        return QueueServiceModule_ProvideGcpPubSubPublisherFactory.provideGcpPubSubPublisher(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static QueueServiceModule_ProvideGcpPubSubPublisherFactory create(QueueServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new QueueServiceModule_ProvideGcpPubSubPublisherFactory(module, clusterMetadataProvider);
    }

    public static Publisher provideGcpPubSubPublisher(QueueServiceModule instance, ClusterMetadata clusterMetadata) {
        return (Publisher)Preconditions.checkNotNullFromProvides((Object)instance.provideGcpPubSubPublisher(clusterMetadata));
    }
}

