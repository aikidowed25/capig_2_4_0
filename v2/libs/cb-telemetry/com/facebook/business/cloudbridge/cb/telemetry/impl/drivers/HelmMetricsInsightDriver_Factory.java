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

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.HelmMetricsInsightDriver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HelmMetricsInsightDriver_Factory
implements Factory<HelmMetricsInsightDriver> {
    public HelmMetricsInsightDriver get() {
        return HelmMetricsInsightDriver_Factory.newInstance();
    }

    public static HelmMetricsInsightDriver_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HelmMetricsInsightDriver newInstance() {
        return new HelmMetricsInsightDriver();
    }

    private static final class InstanceHolder {
        private static final HelmMetricsInsightDriver_Factory INSTANCE = new HelmMetricsInsightDriver_Factory();

        private InstanceHolder() {
        }
    }
}

