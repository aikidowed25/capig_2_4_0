/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.micrometer.core.instrument.MeterRegistry
 *  javax.inject.Provider
 */
package com.facebook.business.capig.extension.service.meters;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.micrometer.core.instrument.MeterRegistry;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetersModule_ProvideMetersFactory
implements Factory<Meters> {
    private final MetersModule module;
    private final Provider<MeterRegistry> meterRegistryProvider;

    public MetersModule_ProvideMetersFactory(MetersModule module, Provider<MeterRegistry> meterRegistryProvider) {
        this.module = module;
        this.meterRegistryProvider = meterRegistryProvider;
    }

    public Meters get() {
        return MetersModule_ProvideMetersFactory.provideMeters(this.module, (MeterRegistry)this.meterRegistryProvider.get());
    }

    public static MetersModule_ProvideMetersFactory create(MetersModule module, Provider<MeterRegistry> meterRegistryProvider) {
        return new MetersModule_ProvideMetersFactory(module, meterRegistryProvider);
    }

    public static Meters provideMeters(MetersModule instance, MeterRegistry meterRegistry) {
        return (Meters)Preconditions.checkNotNullFromProvides((Object)instance.provideMeters(meterRegistry));
    }
}

