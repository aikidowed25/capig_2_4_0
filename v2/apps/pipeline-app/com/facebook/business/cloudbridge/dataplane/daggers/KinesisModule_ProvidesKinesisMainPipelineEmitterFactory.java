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
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class KinesisModule_ProvidesKinesisMainPipelineEmitterFactory
implements Factory<KinesisPipelineEmitter> {
    private final KinesisModule module;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<KinesisAsyncClientBuilder> kinesisAsyncClientBuilderProvider;

    public KinesisModule_ProvidesKinesisMainPipelineEmitterFactory(KinesisModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<KinesisAsyncClientBuilder> kinesisAsyncClientBuilderProvider) {
        this.module = module;
        this.scopesProvider = scopesProvider;
        this.kinesisAsyncClientBuilderProvider = kinesisAsyncClientBuilderProvider;
    }

    public KinesisPipelineEmitter get() {
        return KinesisModule_ProvidesKinesisMainPipelineEmitterFactory.providesKinesisMainPipelineEmitter(this.module, (CloudBridgeScopes)this.scopesProvider.get(), (KinesisAsyncClientBuilder)this.kinesisAsyncClientBuilderProvider.get());
    }

    public static KinesisModule_ProvidesKinesisMainPipelineEmitterFactory create(KinesisModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<KinesisAsyncClientBuilder> kinesisAsyncClientBuilderProvider) {
        return new KinesisModule_ProvidesKinesisMainPipelineEmitterFactory(module, scopesProvider, kinesisAsyncClientBuilderProvider);
    }

    public static KinesisPipelineEmitter providesKinesisMainPipelineEmitter(KinesisModule instance, CloudBridgeScopes scopes, KinesisAsyncClientBuilder kinesisAsyncClientBuilder) {
        return (KinesisPipelineEmitter)Preconditions.checkNotNullFromProvides((Object)instance.providesKinesisMainPipelineEmitter(scopes, kinesisAsyncClientBuilder));
    }
}

