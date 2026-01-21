/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.queue.AwsSqsQueueService;
import com.facebook.business.cloudbridge.queue.GcpPubSubQueueService;
import com.facebook.business.cloudbridge.queue.NoOpQueueService;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueServiceModule_ProvideQueueServiceFactory
implements Factory<QueueService> {
    private final QueueServiceModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<GcpPubSubQueueService> gcpPubSubQueueServiceProvider;
    private final Provider<AwsSqsQueueService> awsSqsQueueServiceProvider;
    private final Provider<NoOpQueueService> noOpQueueServiceProvider;

    public QueueServiceModule_ProvideQueueServiceFactory(QueueServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GcpPubSubQueueService> gcpPubSubQueueServiceProvider, Provider<AwsSqsQueueService> awsSqsQueueServiceProvider, Provider<NoOpQueueService> noOpQueueServiceProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.gcpPubSubQueueServiceProvider = gcpPubSubQueueServiceProvider;
        this.awsSqsQueueServiceProvider = awsSqsQueueServiceProvider;
        this.noOpQueueServiceProvider = noOpQueueServiceProvider;
    }

    public QueueService get() {
        return QueueServiceModule_ProvideQueueServiceFactory.provideQueueService(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.gcpPubSubQueueServiceProvider, this.awsSqsQueueServiceProvider, this.noOpQueueServiceProvider);
    }

    public static QueueServiceModule_ProvideQueueServiceFactory create(QueueServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GcpPubSubQueueService> gcpPubSubQueueServiceProvider, Provider<AwsSqsQueueService> awsSqsQueueServiceProvider, Provider<NoOpQueueService> noOpQueueServiceProvider) {
        return new QueueServiceModule_ProvideQueueServiceFactory(module, clusterMetadataProvider, gcpPubSubQueueServiceProvider, awsSqsQueueServiceProvider, noOpQueueServiceProvider);
    }

    public static QueueService provideQueueService(QueueServiceModule instance, ClusterMetadata clusterMetadata, Provider<GcpPubSubQueueService> gcpPubSubQueueService, Provider<AwsSqsQueueService> awsSqsQueueService, Provider<NoOpQueueService> noOpQueueService) {
        return (QueueService)Preconditions.checkNotNullFromProvides((Object)instance.provideQueueService(clusterMetadata, gcpPubSubQueueService, awsSqsQueueService, noOpQueueService));
    }
}

