/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LiteInMemoryCounters_Factory
implements Factory<LiteInMemoryCounters> {
    private final Provider<Meters> metersProvider;

    public LiteInMemoryCounters_Factory(Provider<Meters> metersProvider) {
        this.metersProvider = metersProvider;
    }

    public LiteInMemoryCounters get() {
        return LiteInMemoryCounters_Factory.newInstance((Meters)this.metersProvider.get());
    }

    public static LiteInMemoryCounters_Factory create(Provider<Meters> metersProvider) {
        return new LiteInMemoryCounters_Factory(metersProvider);
    }

    public static LiteInMemoryCounters newInstance(Meters meters) {
        return new LiteInMemoryCounters(meters);
    }
}

