/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.local;

import com.facebook.business.cloudbridge.infra.solutions.executor.local.LongRunJobExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LongRunJobExecutor_Factory
implements Factory<LongRunJobExecutor> {
    public LongRunJobExecutor get() {
        return LongRunJobExecutor_Factory.newInstance();
    }

    public static LongRunJobExecutor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LongRunJobExecutor newInstance() {
        return new LongRunJobExecutor();
    }

    private static final class InstanceHolder {
        private static final LongRunJobExecutor_Factory INSTANCE = new LongRunJobExecutor_Factory();

        private InstanceHolder() {
        }
    }
}

