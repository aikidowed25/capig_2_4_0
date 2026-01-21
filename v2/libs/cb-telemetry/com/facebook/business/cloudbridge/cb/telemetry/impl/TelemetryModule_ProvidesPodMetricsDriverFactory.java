/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.NamespacedPodMeticsDriverFactory;
import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class TelemetryModule_ProvidesPodMetricsDriverFactory
implements Factory<PodsMetricsDriver> {
    private final TelemetryModule module;
    private final Provider<NamespacedPodMeticsDriverFactory> namespacedPodMeticsDriverFactoryProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public TelemetryModule_ProvidesPodMetricsDriverFactory(TelemetryModule module, Provider<NamespacedPodMeticsDriverFactory> namespacedPodMeticsDriverFactoryProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.namespacedPodMeticsDriverFactoryProvider = namespacedPodMeticsDriverFactoryProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public PodsMetricsDriver get() {
        return TelemetryModule_ProvidesPodMetricsDriverFactory.providesPodMetricsDriver(this.module, (NamespacedPodMeticsDriverFactory)this.namespacedPodMeticsDriverFactoryProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static TelemetryModule_ProvidesPodMetricsDriverFactory create(TelemetryModule module, Provider<NamespacedPodMeticsDriverFactory> namespacedPodMeticsDriverFactoryProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new TelemetryModule_ProvidesPodMetricsDriverFactory(module, namespacedPodMeticsDriverFactoryProvider, clusterMetadataProvider);
    }

    public static PodsMetricsDriver providesPodMetricsDriver(TelemetryModule instance, NamespacedPodMeticsDriverFactory namespacedPodMeticsDriverFactory, ClusterMetadata clusterMetadata) {
        return (PodsMetricsDriver)Preconditions.checkNotNullFromProvides((Object)instance.providesPodMetricsDriver(namespacedPodMeticsDriverFactory, clusterMetadata));
    }
}

