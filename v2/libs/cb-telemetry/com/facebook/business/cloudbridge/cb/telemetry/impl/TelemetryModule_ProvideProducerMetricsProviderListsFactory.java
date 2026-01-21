/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.ProducerEventProviderList;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class TelemetryModule_ProvideProducerMetricsProviderListsFactory
implements Factory<MetricsProviderList> {
    private final TelemetryModule module;
    private final Provider<ProducerEventProviderList> producerEventProviderListProvider;

    public TelemetryModule_ProvideProducerMetricsProviderListsFactory(TelemetryModule module, Provider<ProducerEventProviderList> producerEventProviderListProvider) {
        this.module = module;
        this.producerEventProviderListProvider = producerEventProviderListProvider;
    }

    public MetricsProviderList get() {
        return TelemetryModule_ProvideProducerMetricsProviderListsFactory.provideProducerMetricsProviderLists(this.module, this.producerEventProviderListProvider);
    }

    public static TelemetryModule_ProvideProducerMetricsProviderListsFactory create(TelemetryModule module, Provider<ProducerEventProviderList> producerEventProviderListProvider) {
        return new TelemetryModule_ProvideProducerMetricsProviderListsFactory(module, producerEventProviderListProvider);
    }

    public static MetricsProviderList provideProducerMetricsProviderLists(TelemetryModule instance, Provider<ProducerEventProviderList> producerEventProviderList) {
        return (MetricsProviderList)Preconditions.checkNotNullFromProvides((Object)instance.provideProducerMetricsProviderLists(producerEventProviderList));
    }
}

