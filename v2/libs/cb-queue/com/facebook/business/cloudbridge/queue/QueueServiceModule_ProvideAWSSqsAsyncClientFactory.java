/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueServiceModule_ProvideAWSSqsAsyncClientFactory
implements Factory<SqsAsyncClient> {
    private final QueueServiceModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public QueueServiceModule_ProvideAWSSqsAsyncClientFactory(QueueServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public SqsAsyncClient get() {
        return QueueServiceModule_ProvideAWSSqsAsyncClientFactory.provideAWSSqsAsyncClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static QueueServiceModule_ProvideAWSSqsAsyncClientFactory create(QueueServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new QueueServiceModule_ProvideAWSSqsAsyncClientFactory(module, clusterMetadataProvider);
    }

    public static SqsAsyncClient provideAWSSqsAsyncClient(QueueServiceModule instance, ClusterMetadata clusterMetadata) {
        return (SqsAsyncClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAWSSqsAsyncClient(clusterMetadata));
    }
}

