/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class LateBindingCloudbridgeMetricsEnabledChecker_Factory
implements Factory<LateBindingCloudbridgeMetricsEnabledChecker> {
    public LateBindingCloudbridgeMetricsEnabledChecker get() {
        return LateBindingCloudbridgeMetricsEnabledChecker_Factory.newInstance();
    }

    public static LateBindingCloudbridgeMetricsEnabledChecker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LateBindingCloudbridgeMetricsEnabledChecker newInstance() {
        return new LateBindingCloudbridgeMetricsEnabledChecker();
    }

    private static final class InstanceHolder {
        private static final LateBindingCloudbridgeMetricsEnabledChecker_Factory INSTANCE = new LateBindingCloudbridgeMetricsEnabledChecker_Factory();

        private InstanceHolder() {
        }
    }
}

