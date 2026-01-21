/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NoopCostInsightDriver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopCostInsightDriver_Factory
implements Factory<NoopCostInsightDriver> {
    public NoopCostInsightDriver get() {
        return NoopCostInsightDriver_Factory.newInstance();
    }

    public static NoopCostInsightDriver_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopCostInsightDriver newInstance() {
        return new NoopCostInsightDriver();
    }

    private static final class InstanceHolder {
        private static final NoopCostInsightDriver_Factory INSTANCE = new NoopCostInsightDriver_Factory();

        private InstanceHolder() {
        }
    }
}

