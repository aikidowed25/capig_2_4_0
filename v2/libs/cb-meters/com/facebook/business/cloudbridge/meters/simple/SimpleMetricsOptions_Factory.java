/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.meters.simple;

import com.facebook.business.cloudbridge.meters.simple.SimpleMetricsOptions;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SimpleMetricsOptions_Factory
implements Factory<SimpleMetricsOptions> {
    public SimpleMetricsOptions get() {
        return SimpleMetricsOptions_Factory.newInstance();
    }

    public static SimpleMetricsOptions_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleMetricsOptions newInstance() {
        return new SimpleMetricsOptions();
    }

    private static final class InstanceHolder {
        private static final SimpleMetricsOptions_Factory INSTANCE = new SimpleMetricsOptions_Factory();

        private InstanceHolder() {
        }
    }
}

