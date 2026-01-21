/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKERateBasedAutoscale;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GKEAutoscaleManager_Factory
implements Factory<GKEAutoscaleManager> {
    private final Provider<GKERateBasedAutoscale> gkeRateBasedAutoscaleProvider;
    private final Provider<GKEDataPipelineBasedAutoscale> gkeDataPipelineBasedAutoscaleProvider;

    public GKEAutoscaleManager_Factory(Provider<GKERateBasedAutoscale> gkeRateBasedAutoscaleProvider, Provider<GKEDataPipelineBasedAutoscale> gkeDataPipelineBasedAutoscaleProvider) {
        this.gkeRateBasedAutoscaleProvider = gkeRateBasedAutoscaleProvider;
        this.gkeDataPipelineBasedAutoscaleProvider = gkeDataPipelineBasedAutoscaleProvider;
    }

    public GKEAutoscaleManager get() {
        return GKEAutoscaleManager_Factory.newInstance((GKERateBasedAutoscale)this.gkeRateBasedAutoscaleProvider.get(), (GKEDataPipelineBasedAutoscale)this.gkeDataPipelineBasedAutoscaleProvider.get());
    }

    public static GKEAutoscaleManager_Factory create(Provider<GKERateBasedAutoscale> gkeRateBasedAutoscaleProvider, Provider<GKEDataPipelineBasedAutoscale> gkeDataPipelineBasedAutoscaleProvider) {
        return new GKEAutoscaleManager_Factory(gkeRateBasedAutoscaleProvider, gkeDataPipelineBasedAutoscaleProvider);
    }

    public static GKEAutoscaleManager newInstance(GKERateBasedAutoscale gkeRateBasedAutoscale, GKEDataPipelineBasedAutoscale gkeDataPipelineBasedAutoscale) {
        return new GKEAutoscaleManager(gkeRateBasedAutoscale, gkeDataPipelineBasedAutoscale);
    }
}

