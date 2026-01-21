/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.CostMetricProvider;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CostMetricProvider_Factory
implements Factory<CostMetricProvider> {
    private final Provider<CostInsightDriver> costInsightDriverProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public CostMetricProvider_Factory(Provider<CostInsightDriver> costInsightDriverProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.costInsightDriverProvider = costInsightDriverProvider;
        this.flagsProvider = flagsProvider;
    }

    public CostMetricProvider get() {
        return CostMetricProvider_Factory.newInstance((CostInsightDriver)this.costInsightDriverProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static CostMetricProvider_Factory create(Provider<CostInsightDriver> costInsightDriverProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new CostMetricProvider_Factory(costInsightDriverProvider, flagsProvider);
    }

    public static CostMetricProvider newInstance(CostInsightDriver costInsightDriver, CloudbridgeFlags flags) {
        return new CostMetricProvider(costInsightDriver, flags);
    }
}

