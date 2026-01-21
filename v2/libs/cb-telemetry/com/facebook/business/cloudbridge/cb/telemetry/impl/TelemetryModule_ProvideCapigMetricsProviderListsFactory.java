/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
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
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpDebugEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.LCSEventProviderList;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class TelemetryModule_ProvideCapigMetricsProviderListsFactory
implements Factory<MetricsProviderList> {
    private final TelemetryModule module;
    private final Provider<AhpEventProviderList> ahpEventProviderListProvider;
    private final Provider<AhpDebugEventProviderList> ahpDebugEventProviderListProvider;
    private final Provider<LCSEventProviderList> lcsEventProviderListProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public TelemetryModule_ProvideCapigMetricsProviderListsFactory(TelemetryModule module, Provider<AhpEventProviderList> ahpEventProviderListProvider, Provider<AhpDebugEventProviderList> ahpDebugEventProviderListProvider, Provider<LCSEventProviderList> lcsEventProviderListProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.module = module;
        this.ahpEventProviderListProvider = ahpEventProviderListProvider;
        this.ahpDebugEventProviderListProvider = ahpDebugEventProviderListProvider;
        this.lcsEventProviderListProvider = lcsEventProviderListProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.flagsProvider = flagsProvider;
    }

    public MetricsProviderList get() {
        return TelemetryModule_ProvideCapigMetricsProviderListsFactory.provideCapigMetricsProviderLists(this.module, this.ahpEventProviderListProvider, this.ahpDebugEventProviderListProvider, this.lcsEventProviderListProvider, (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static TelemetryModule_ProvideCapigMetricsProviderListsFactory create(TelemetryModule module, Provider<AhpEventProviderList> ahpEventProviderListProvider, Provider<AhpDebugEventProviderList> ahpDebugEventProviderListProvider, Provider<LCSEventProviderList> lcsEventProviderListProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new TelemetryModule_ProvideCapigMetricsProviderListsFactory(module, ahpEventProviderListProvider, ahpDebugEventProviderListProvider, lcsEventProviderListProvider, clusterMetadataProvider, flagsProvider);
    }

    public static MetricsProviderList provideCapigMetricsProviderLists(TelemetryModule instance, Provider<AhpEventProviderList> ahpEventProviderList, Provider<AhpDebugEventProviderList> ahpDebugEventProviderList, Provider<LCSEventProviderList> lcsEventProviderList, ClusterMetadata clusterMetadata, CloudbridgeFlags flags) {
        return (MetricsProviderList)Preconditions.checkNotNullFromProvides((Object)instance.provideCapigMetricsProviderLists(ahpEventProviderList, ahpDebugEventProviderList, lcsEventProviderList, clusterMetadata, flags));
    }
}

