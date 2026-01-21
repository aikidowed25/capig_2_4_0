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

import com.facebook.business.cloudbridge.autoscale.impl.noop.NoopQPSService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopQPSService_Factory
implements Factory<NoopQPSService> {
    public NoopQPSService get() {
        return NoopQPSService_Factory.newInstance();
    }

    public static NoopQPSService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopQPSService newInstance() {
        return new NoopQPSService();
    }

    private static final class InstanceHolder {
        private static final NoopQPSService_Factory INSTANCE = new NoopQPSService_Factory();

        private InstanceHolder() {
        }
    }
}

