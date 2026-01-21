/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder
 *  software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class KinesisModule_ProvidesKinesisMainPipelineTopicFactory
implements Factory<KinesisPipelineImplTopic> {
    private final KinesisModule module;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<KinesisAsyncClientBuilder> kinesisAsyncClientBuilderProvider;
    private final Provider<DynamoDbAsyncClientBuilder> dynamoDbAsyncClientBuilderProvider;
    private final Provider<CloudWatchAsyncClientBuilder> cloudWatchAsyncClientBuilderProvider;

    public KinesisModule_ProvidesKinesisMainPipelineTopicFactory(KinesisModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<KinesisAsyncClientBuilder> kinesisAsyncClientBuilderProvider, Provider<DynamoDbAsyncClientBuilder> dynamoDbAsyncClientBuilderProvider, Provider<CloudWatchAsyncClientBuilder> cloudWatchAsyncClientBuilderProvider) {
        this.module = module;
        this.scopesProvider = scopesProvider;
        this.kinesisAsyncClientBuilderProvider = kinesisAsyncClientBuilderProvider;
        this.dynamoDbAsyncClientBuilderProvider = dynamoDbAsyncClientBuilderProvider;
        this.cloudWatchAsyncClientBuilderProvider = cloudWatchAsyncClientBuilderProvider;
    }

    public KinesisPipelineImplTopic get() {
        return KinesisModule_ProvidesKinesisMainPipelineTopicFactory.providesKinesisMainPipelineTopic(this.module, (CloudBridgeScopes)this.scopesProvider.get(), (KinesisAsyncClientBuilder)this.kinesisAsyncClientBuilderProvider.get(), (DynamoDbAsyncClientBuilder)this.dynamoDbAsyncClientBuilderProvider.get(), (CloudWatchAsyncClientBuilder)this.cloudWatchAsyncClientBuilderProvider.get());
    }

    public static KinesisModule_ProvidesKinesisMainPipelineTopicFactory create(KinesisModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<KinesisAsyncClientBuilder> kinesisAsyncClientBuilderProvider, Provider<DynamoDbAsyncClientBuilder> dynamoDbAsyncClientBuilderProvider, Provider<CloudWatchAsyncClientBuilder> cloudWatchAsyncClientBuilderProvider) {
        return new KinesisModule_ProvidesKinesisMainPipelineTopicFactory(module, scopesProvider, kinesisAsyncClientBuilderProvider, dynamoDbAsyncClientBuilderProvider, cloudWatchAsyncClientBuilderProvider);
    }

    public static KinesisPipelineImplTopic providesKinesisMainPipelineTopic(KinesisModule instance, CloudBridgeScopes scopes, KinesisAsyncClientBuilder kinesisAsyncClientBuilder, DynamoDbAsyncClientBuilder dynamoDbAsyncClientBuilder, CloudWatchAsyncClientBuilder cloudWatchAsyncClientBuilder) {
        return (KinesisPipelineImplTopic)Preconditions.checkNotNullFromProvides((Object)instance.providesKinesisMainPipelineTopic(scopes, kinesisAsyncClientBuilder, dynamoDbAsyncClientBuilder, cloudWatchAsyncClientBuilder));
    }
}

