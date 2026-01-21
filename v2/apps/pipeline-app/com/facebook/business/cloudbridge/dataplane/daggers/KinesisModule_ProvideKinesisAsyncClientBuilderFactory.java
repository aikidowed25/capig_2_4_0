/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class KinesisModule_ProvideKinesisAsyncClientBuilderFactory
implements Factory<KinesisAsyncClientBuilder> {
    private final KinesisModule module;

    public KinesisModule_ProvideKinesisAsyncClientBuilderFactory(KinesisModule module) {
        this.module = module;
    }

    public KinesisAsyncClientBuilder get() {
        return KinesisModule_ProvideKinesisAsyncClientBuilderFactory.provideKinesisAsyncClientBuilder(this.module);
    }

    public static KinesisModule_ProvideKinesisAsyncClientBuilderFactory create(KinesisModule module) {
        return new KinesisModule_ProvideKinesisAsyncClientBuilderFactory(module);
    }

    public static KinesisAsyncClientBuilder provideKinesisAsyncClientBuilder(KinesisModule instance) {
        return (KinesisAsyncClientBuilder)Preconditions.checkNotNullFromProvides((Object)instance.provideKinesisAsyncClientBuilder());
    }
}

