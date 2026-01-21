/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.meters.otlp;

import com.facebook.business.cloudbridge.meters.otlp.OtlpMetricsOptions;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OtlpMetricsOptions_Factory
implements Factory<OtlpMetricsOptions> {
    public OtlpMetricsOptions get() {
        return OtlpMetricsOptions_Factory.newInstance();
    }

    public static OtlpMetricsOptions_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OtlpMetricsOptions newInstance() {
        return new OtlpMetricsOptions();
    }

    private static final class InstanceHolder {
        private static final OtlpMetricsOptions_Factory INSTANCE = new OtlpMetricsOptions_Factory();

        private InstanceHolder() {
        }
    }
}

