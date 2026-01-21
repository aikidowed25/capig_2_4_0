/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.versioning;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhSdkApiVersioningHelper_Factory
implements Factory<AhSdkApiVersioningHelper> {
    private final Provider<Counters> countersProvider;

    public AhSdkApiVersioningHelper_Factory(Provider<Counters> countersProvider) {
        this.countersProvider = countersProvider;
    }

    public AhSdkApiVersioningHelper get() {
        return AhSdkApiVersioningHelper_Factory.newInstance((Counters)this.countersProvider.get());
    }

    public static AhSdkApiVersioningHelper_Factory create(Provider<Counters> countersProvider) {
        return new AhSdkApiVersioningHelper_Factory(countersProvider);
    }

    public static AhSdkApiVersioningHelper newInstance(Counters counters) {
        return new AhSdkApiVersioningHelper(counters);
    }
}

