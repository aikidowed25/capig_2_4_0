/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory
implements Factory<CloudWatchAsyncClientBuilder> {
    private final KinesisModule module;

    public KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory(KinesisModule module) {
        this.module = module;
    }

    public CloudWatchAsyncClientBuilder get() {
        return KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory.provideCloudWatchAsyncClientBuilder(this.module);
    }

    public static KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory create(KinesisModule module) {
        return new KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory(module);
    }

    public static CloudWatchAsyncClientBuilder provideCloudWatchAsyncClientBuilder(KinesisModule instance) {
        return (CloudWatchAsyncClientBuilder)Preconditions.checkNotNullFromProvides((Object)instance.provideCloudWatchAsyncClientBuilder());
    }
}

