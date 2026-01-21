/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.noop;

import com.facebook.business.cloudbridge.infra.solutions.executor.noop.NoopExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopExecutor_Factory
implements Factory<NoopExecutor> {
    public NoopExecutor get() {
        return NoopExecutor_Factory.newInstance();
    }

    public static NoopExecutor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopExecutor newInstance() {
        return new NoopExecutor();
    }

    private static final class InstanceHolder {
        private static final NoopExecutor_Factory INSTANCE = new NoopExecutor_Factory();

        private InstanceHolder() {
        }
    }
}

