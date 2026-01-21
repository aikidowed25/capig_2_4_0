/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.queue.NoOpQueueService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class NoOpQueueService_Factory
implements Factory<NoOpQueueService> {
    public NoOpQueueService get() {
        return NoOpQueueService_Factory.newInstance();
    }

    public static NoOpQueueService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpQueueService newInstance() {
        return new NoOpQueueService();
    }

    private static final class InstanceHolder {
        private static final NoOpQueueService_Factory INSTANCE = new NoOpQueueService_Factory();

        private InstanceHolder() {
        }
    }
}

