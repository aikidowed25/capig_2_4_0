/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.autoscale.impl.noop;

import com.facebook.business.cloudbridge.autoscale.impl.noop.NoopAutoscaleManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopAutoscaleManager_Factory
implements Factory<NoopAutoscaleManager> {
    public NoopAutoscaleManager get() {
        return NoopAutoscaleManager_Factory.newInstance();
    }

    public static NoopAutoscaleManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopAutoscaleManager newInstance() {
        return new NoopAutoscaleManager();
    }

    private static final class InstanceHolder {
        private static final NoopAutoscaleManager_Factory INSTANCE = new NoopAutoscaleManager_Factory();

        private InstanceHolder() {
        }
    }
}

