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
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InMemoryCounters_Factory
implements Factory<InMemoryCounters> {
    private final Provider<Meters> metersProvider;

    public InMemoryCounters_Factory(Provider<Meters> metersProvider) {
        this.metersProvider = metersProvider;
    }

    public InMemoryCounters get() {
        return InMemoryCounters_Factory.newInstance((Meters)this.metersProvider.get());
    }

    public static InMemoryCounters_Factory create(Provider<Meters> metersProvider) {
        return new InMemoryCounters_Factory(metersProvider);
    }

    public static InMemoryCounters newInstance(Meters meters) {
        return new InMemoryCounters(meters);
    }
}

