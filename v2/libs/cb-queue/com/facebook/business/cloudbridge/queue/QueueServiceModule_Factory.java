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

import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueServiceModule_Factory
implements Factory<QueueServiceModule> {
    public QueueServiceModule get() {
        return QueueServiceModule_Factory.newInstance();
    }

    public static QueueServiceModule_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static QueueServiceModule newInstance() {
        return new QueueServiceModule();
    }

    private static final class InstanceHolder {
        private static final QueueServiceModule_Factory INSTANCE = new QueueServiceModule_Factory();

        private InstanceHolder() {
        }
    }
}

