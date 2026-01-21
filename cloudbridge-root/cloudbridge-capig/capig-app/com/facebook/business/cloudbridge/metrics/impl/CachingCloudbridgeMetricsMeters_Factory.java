/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CachingCloudbridgeMetricsMeters_Factory
implements Factory<CachingCloudbridgeMetricsMeters> {
    private final Provider<Meters> metersProvider;

    public CachingCloudbridgeMetricsMeters_Factory(Provider<Meters> metersProvider) {
        this.metersProvider = metersProvider;
    }

    public CachingCloudbridgeMetricsMeters get() {
        return CachingCloudbridgeMetricsMeters_Factory.newInstance((Meters)this.metersProvider.get());
    }

    public static CachingCloudbridgeMetricsMeters_Factory create(Provider<Meters> metersProvider) {
        return new CachingCloudbridgeMetricsMeters_Factory(metersProvider);
    }

    public static CachingCloudbridgeMetricsMeters newInstance(Meters meters) {
        return new CachingCloudbridgeMetricsMeters(meters);
    }
}

