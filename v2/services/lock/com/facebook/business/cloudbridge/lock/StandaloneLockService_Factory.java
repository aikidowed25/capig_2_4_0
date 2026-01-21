/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.lock.StandaloneLockService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class StandaloneLockService_Factory
implements Factory<StandaloneLockService> {
    public StandaloneLockService get() {
        return StandaloneLockService_Factory.newInstance();
    }

    public static StandaloneLockService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StandaloneLockService newInstance() {
        return new StandaloneLockService();
    }

    private static final class InstanceHolder {
        private static final StandaloneLockService_Factory INSTANCE = new StandaloneLockService_Factory();

        private InstanceHolder() {
        }
    }
}

