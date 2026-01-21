/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 *  software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory
implements Factory<SqsAsyncBatchManager> {
    private final QueueServiceModule module;
    private final Provider<SqsAsyncClient> sqsAsyncClientProvider;

    public QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory(QueueServiceModule module, Provider<SqsAsyncClient> sqsAsyncClientProvider) {
        this.module = module;
        this.sqsAsyncClientProvider = sqsAsyncClientProvider;
    }

    public SqsAsyncBatchManager get() {
        return QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory.provideAWSSqsAsyncBatchManager(this.module, (SqsAsyncClient)this.sqsAsyncClientProvider.get());
    }

    public static QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory create(QueueServiceModule module, Provider<SqsAsyncClient> sqsAsyncClientProvider) {
        return new QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory(module, sqsAsyncClientProvider);
    }

    public static SqsAsyncBatchManager provideAWSSqsAsyncBatchManager(QueueServiceModule instance, SqsAsyncClient sqsAsyncClient) {
        return (SqsAsyncBatchManager)Preconditions.checkNotNullFromProvides((Object)instance.provideAWSSqsAsyncBatchManager(sqsAsyncClient));
    }
}

