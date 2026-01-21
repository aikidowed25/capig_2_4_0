/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.AWSCostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NoopCostInsightDriver;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TelemetryModule_ProvidesCostInsightDriverFactory
implements Factory<CostInsightDriver> {
    private final TelemetryModule module;
    private final Provider<AWSCostInsightDriver> costAWSInsightDriverProvider;
    private final Provider<NoopCostInsightDriver> noopCostInsightDriverProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public TelemetryModule_ProvidesCostInsightDriverFactory(TelemetryModule module, Provider<AWSCostInsightDriver> costAWSInsightDriverProvider, Provider<NoopCostInsightDriver> noopCostInsightDriverProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.costAWSInsightDriverProvider = costAWSInsightDriverProvider;
        this.noopCostInsightDriverProvider = noopCostInsightDriverProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CostInsightDriver get() {
        return TelemetryModule_ProvidesCostInsightDriverFactory.providesCostInsightDriver(this.module, this.costAWSInsightDriverProvider, this.noopCostInsightDriverProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static TelemetryModule_ProvidesCostInsightDriverFactory create(TelemetryModule module, Provider<AWSCostInsightDriver> costAWSInsightDriverProvider, Provider<NoopCostInsightDriver> noopCostInsightDriverProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new TelemetryModule_ProvidesCostInsightDriverFactory(module, costAWSInsightDriverProvider, noopCostInsightDriverProvider, clusterMetadataProvider);
    }

    public static CostInsightDriver providesCostInsightDriver(TelemetryModule instance, Provider<AWSCostInsightDriver> costAWSInsightDriver, Provider<NoopCostInsightDriver> noopCostInsightDriver, ClusterMetadata clusterMetadata) {
        return (CostInsightDriver)Preconditions.checkNotNullFromProvides((Object)instance.providesCostInsightDriver(costAWSInsightDriver, noopCostInsightDriver, clusterMetadata));
    }
}

