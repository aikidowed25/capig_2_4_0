/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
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
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.EKSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.GKEMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.LCSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.OneboxMetricsProviderList;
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
public final class TelemetryModule_ProvideHubMetricsProviderListsFactory
implements Factory<MetricsProviderList> {
    private final TelemetryModule module;
    private final Provider<OneboxMetricsProviderList> oneboxMetricsProviderListProvider;
    private final Provider<LCSMetricsProviderList> lcsMetricsProviderListProvider;
    private final Provider<GKEMetricsProviderList> gkeMetricsProviderListProvider;
    private final Provider<EKSMetricsProviderList> eksMetricsProviderListProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public TelemetryModule_ProvideHubMetricsProviderListsFactory(TelemetryModule module, Provider<OneboxMetricsProviderList> oneboxMetricsProviderListProvider, Provider<LCSMetricsProviderList> lcsMetricsProviderListProvider, Provider<GKEMetricsProviderList> gkeMetricsProviderListProvider, Provider<EKSMetricsProviderList> eksMetricsProviderListProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.oneboxMetricsProviderListProvider = oneboxMetricsProviderListProvider;
        this.lcsMetricsProviderListProvider = lcsMetricsProviderListProvider;
        this.gkeMetricsProviderListProvider = gkeMetricsProviderListProvider;
        this.eksMetricsProviderListProvider = eksMetricsProviderListProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public MetricsProviderList get() {
        return TelemetryModule_ProvideHubMetricsProviderListsFactory.provideHubMetricsProviderLists(this.module, this.oneboxMetricsProviderListProvider, this.lcsMetricsProviderListProvider, this.gkeMetricsProviderListProvider, this.eksMetricsProviderListProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static TelemetryModule_ProvideHubMetricsProviderListsFactory create(TelemetryModule module, Provider<OneboxMetricsProviderList> oneboxMetricsProviderListProvider, Provider<LCSMetricsProviderList> lcsMetricsProviderListProvider, Provider<GKEMetricsProviderList> gkeMetricsProviderListProvider, Provider<EKSMetricsProviderList> eksMetricsProviderListProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new TelemetryModule_ProvideHubMetricsProviderListsFactory(module, oneboxMetricsProviderListProvider, lcsMetricsProviderListProvider, gkeMetricsProviderListProvider, eksMetricsProviderListProvider, clusterMetadataProvider);
    }

    public static MetricsProviderList provideHubMetricsProviderLists(TelemetryModule instance, Provider<OneboxMetricsProviderList> oneboxMetricsProviderList, Provider<LCSMetricsProviderList> lcsMetricsProviderList, Provider<GKEMetricsProviderList> gkeMetricsProviderList, Provider<EKSMetricsProviderList> eksMetricsProviderList, ClusterMetadata clusterMetadata) {
        return (MetricsProviderList)Preconditions.checkNotNullFromProvides((Object)instance.provideHubMetricsProviderLists(oneboxMetricsProviderList, lcsMetricsProviderList, gkeMetricsProviderList, eksMetricsProviderList, clusterMetadata));
    }
}

