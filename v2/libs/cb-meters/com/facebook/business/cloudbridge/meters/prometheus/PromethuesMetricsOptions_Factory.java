/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.meters.prometheus;

import com.facebook.business.cloudbridge.meters.prometheus.PromethuesMetricsOptions;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PromethuesMetricsOptions_Factory
implements Factory<PromethuesMetricsOptions> {
    public PromethuesMetricsOptions get() {
        return PromethuesMetricsOptions_Factory.newInstance();
    }

    public static PromethuesMetricsOptions_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PromethuesMetricsOptions newInstance() {
        return new PromethuesMetricsOptions();
    }

    private static final class InstanceHolder {
        private static final PromethuesMetricsOptions_Factory INSTANCE = new PromethuesMetricsOptions_Factory();

        private InstanceHolder() {
        }
    }
}

