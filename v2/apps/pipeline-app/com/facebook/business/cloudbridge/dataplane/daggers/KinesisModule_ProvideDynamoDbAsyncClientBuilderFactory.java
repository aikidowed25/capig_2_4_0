/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory
implements Factory<DynamoDbAsyncClientBuilder> {
    private final KinesisModule module;

    public KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory(KinesisModule module) {
        this.module = module;
    }

    public DynamoDbAsyncClientBuilder get() {
        return KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory.provideDynamoDbAsyncClientBuilder(this.module);
    }

    public static KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory create(KinesisModule module) {
        return new KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory(module);
    }

    public static DynamoDbAsyncClientBuilder provideDynamoDbAsyncClientBuilder(KinesisModule instance) {
        return (DynamoDbAsyncClientBuilder)Preconditions.checkNotNullFromProvides((Object)instance.provideDynamoDbAsyncClientBuilder());
    }
}

