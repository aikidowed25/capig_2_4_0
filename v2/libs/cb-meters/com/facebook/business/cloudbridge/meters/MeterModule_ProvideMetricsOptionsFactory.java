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
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.meters;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meters.MeterModule;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.meters.otlp.OtlpMetricsOptions;
import com.facebook.business.cloudbridge.meters.prometheus.PromethuesMetricsOptions;
import com.facebook.business.cloudbridge.meters.simple.SimpleMetricsOptions;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MeterModule_ProvideMetricsOptionsFactory
implements Factory<MeterOptionsProvider> {
    private final MeterModule module;
    private final Provider<PromethuesMetricsOptions> promethuesMetricsOptionsProvider;
    private final Provider<SimpleMetricsOptions> simpleMetricsOptionsProvider;
    private final Provider<OtlpMetricsOptions> otlpMetricsOptionsProvider;
    private final Provider<MeterConfig> meterConfigProvider;

    public MeterModule_ProvideMetricsOptionsFactory(MeterModule module, Provider<PromethuesMetricsOptions> promethuesMetricsOptionsProvider, Provider<SimpleMetricsOptions> simpleMetricsOptionsProvider, Provider<OtlpMetricsOptions> otlpMetricsOptionsProvider, Provider<MeterConfig> meterConfigProvider) {
        this.module = module;
        this.promethuesMetricsOptionsProvider = promethuesMetricsOptionsProvider;
        this.simpleMetricsOptionsProvider = simpleMetricsOptionsProvider;
        this.otlpMetricsOptionsProvider = otlpMetricsOptionsProvider;
        this.meterConfigProvider = meterConfigProvider;
    }

    public MeterOptionsProvider get() {
        return MeterModule_ProvideMetricsOptionsFactory.provideMetricsOptions(this.module, this.promethuesMetricsOptionsProvider, this.simpleMetricsOptionsProvider, this.otlpMetricsOptionsProvider, (MeterConfig)this.meterConfigProvider.get());
    }

    public static MeterModule_ProvideMetricsOptionsFactory create(MeterModule module, Provider<PromethuesMetricsOptions> promethuesMetricsOptionsProvider, Provider<SimpleMetricsOptions> simpleMetricsOptionsProvider, Provider<OtlpMetricsOptions> otlpMetricsOptionsProvider, Provider<MeterConfig> meterConfigProvider) {
        return new MeterModule_ProvideMetricsOptionsFactory(module, promethuesMetricsOptionsProvider, simpleMetricsOptionsProvider, otlpMetricsOptionsProvider, meterConfigProvider);
    }

    public static MeterOptionsProvider provideMetricsOptions(MeterModule instance, Provider<PromethuesMetricsOptions> promethuesMetricsOptions, Provider<SimpleMetricsOptions> simpleMetricsOptions, Provider<OtlpMetricsOptions> otlpMetricsOptions, MeterConfig meterConfig) {
        return (MeterOptionsProvider)Preconditions.checkNotNullFromProvides((Object)instance.provideMetricsOptions(promethuesMetricsOptions, simpleMetricsOptions, otlpMetricsOptions, meterConfig));
    }
}

