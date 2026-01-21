/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 *  software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.AwsSqsQueueService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsSqsQueueService_Factory
implements Factory<AwsSqsQueueService> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<SqsAsyncClient> sqsAsyncClientProvider;
    private final Provider<SqsAsyncBatchManager> sqsAsyncBatchManagerProvider;
    private final Provider<Counters> countersProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public AwsSqsQueueService_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<SqsAsyncClient> sqsAsyncClientProvider, Provider<SqsAsyncBatchManager> sqsAsyncBatchManagerProvider, Provider<Counters> countersProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.sqsAsyncClientProvider = sqsAsyncClientProvider;
        this.sqsAsyncBatchManagerProvider = sqsAsyncBatchManagerProvider;
        this.countersProvider = countersProvider;
        this.scopesProvider = scopesProvider;
    }

    public AwsSqsQueueService get() {
        return AwsSqsQueueService_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (SqsAsyncClient)this.sqsAsyncClientProvider.get(), (SqsAsyncBatchManager)this.sqsAsyncBatchManagerProvider.get(), (Counters)this.countersProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static AwsSqsQueueService_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<SqsAsyncClient> sqsAsyncClientProvider, Provider<SqsAsyncBatchManager> sqsAsyncBatchManagerProvider, Provider<Counters> countersProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new AwsSqsQueueService_Factory(clusterMetadataProvider, sqsAsyncClientProvider, sqsAsyncBatchManagerProvider, countersProvider, scopesProvider);
    }

    public static AwsSqsQueueService newInstance(ClusterMetadata clusterMetadata, SqsAsyncClient sqsAsyncClient, SqsAsyncBatchManager sqsAsyncBatchManager, Counters counters, CloudBridgeScopes scopes) {
        return new AwsSqsQueueService(clusterMetadata, sqsAsyncClient, sqsAsyncBatchManager, counters, scopes);
    }
}

