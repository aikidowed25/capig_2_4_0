/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.micrometer.core.instrument.MeterRegistry
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.meterRegistries;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.micrometer.core.instrument.MeterRegistry;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class MeterRegistryModule_ProvideMeterRegistryFactory
implements Factory<MeterRegistry> {
    private final MeterRegistryModule module;
    private final Provider<MeterOptionsProvider> meterOptionsProvider;
    private final Provider<MeterConfig> meterConfigProvider;

    public MeterRegistryModule_ProvideMeterRegistryFactory(MeterRegistryModule module, Provider<MeterOptionsProvider> meterOptionsProvider, Provider<MeterConfig> meterConfigProvider) {
        this.module = module;
        this.meterOptionsProvider = meterOptionsProvider;
        this.meterConfigProvider = meterConfigProvider;
    }

    public MeterRegistry get() {
        return MeterRegistryModule_ProvideMeterRegistryFactory.provideMeterRegistry(this.module, (MeterOptionsProvider)this.meterOptionsProvider.get(), (MeterConfig)this.meterConfigProvider.get());
    }

    public static MeterRegistryModule_ProvideMeterRegistryFactory create(MeterRegistryModule module, Provider<MeterOptionsProvider> meterOptionsProvider, Provider<MeterConfig> meterConfigProvider) {
        return new MeterRegistryModule_ProvideMeterRegistryFactory(module, meterOptionsProvider, meterConfigProvider);
    }

    public static MeterRegistry provideMeterRegistry(MeterRegistryModule instance, MeterOptionsProvider meterOptionsProvider, MeterConfig meterConfig) {
        return (MeterRegistry)Preconditions.checkNotNullFromProvides((Object)instance.provideMeterRegistry(meterOptionsProvider, meterConfig));
    }
}

