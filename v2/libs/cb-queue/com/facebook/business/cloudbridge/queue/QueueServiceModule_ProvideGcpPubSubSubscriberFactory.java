/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueServiceModule_ProvideGcpPubSubSubscriberFactory
implements Factory<GrpcSubscriberStub> {
    private final QueueServiceModule module;

    public QueueServiceModule_ProvideGcpPubSubSubscriberFactory(QueueServiceModule module) {
        this.module = module;
    }

    public GrpcSubscriberStub get() {
        return QueueServiceModule_ProvideGcpPubSubSubscriberFactory.provideGcpPubSubSubscriber(this.module);
    }

    public static QueueServiceModule_ProvideGcpPubSubSubscriberFactory create(QueueServiceModule module) {
        return new QueueServiceModule_ProvideGcpPubSubSubscriberFactory(module);
    }

    public static GrpcSubscriberStub provideGcpPubSubSubscriber(QueueServiceModule instance) {
        return (GrpcSubscriberStub)Preconditions.checkNotNullFromProvides((Object)instance.provideGcpPubSubSubscriber());
    }
}

