/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.jobs.NoopAsyncJobTriggerServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopAsyncJobTriggerServiceImpl_Factory
implements Factory<NoopAsyncJobTriggerServiceImpl> {
    public NoopAsyncJobTriggerServiceImpl get() {
        return NoopAsyncJobTriggerServiceImpl_Factory.newInstance();
    }

    public static NoopAsyncJobTriggerServiceImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopAsyncJobTriggerServiceImpl newInstance() {
        return new NoopAsyncJobTriggerServiceImpl();
    }

    private static final class InstanceHolder {
        private static final NoopAsyncJobTriggerServiceImpl_Factory INSTANCE = new NoopAsyncJobTriggerServiceImpl_Factory();

        private InstanceHolder() {
        }
    }
}

