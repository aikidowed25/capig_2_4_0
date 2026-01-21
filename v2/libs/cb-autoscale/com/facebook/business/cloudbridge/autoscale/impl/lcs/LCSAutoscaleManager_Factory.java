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
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSRateBasedAutoscale;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSAutoscaleManager_Factory
implements Factory<LCSAutoscaleManager> {
    private final Provider<LCSRateBasedAutoscale> lcsRateBasedAutoscaleProvider;
    private final Provider<LCSDataPipelineBasedAutoscale> lcsDataPipelineBasedAutoscaleProvider;

    public LCSAutoscaleManager_Factory(Provider<LCSRateBasedAutoscale> lcsRateBasedAutoscaleProvider, Provider<LCSDataPipelineBasedAutoscale> lcsDataPipelineBasedAutoscaleProvider) {
        this.lcsRateBasedAutoscaleProvider = lcsRateBasedAutoscaleProvider;
        this.lcsDataPipelineBasedAutoscaleProvider = lcsDataPipelineBasedAutoscaleProvider;
    }

    public LCSAutoscaleManager get() {
        return LCSAutoscaleManager_Factory.newInstance((LCSRateBasedAutoscale)this.lcsRateBasedAutoscaleProvider.get(), (LCSDataPipelineBasedAutoscale)this.lcsDataPipelineBasedAutoscaleProvider.get());
    }

    public static LCSAutoscaleManager_Factory create(Provider<LCSRateBasedAutoscale> lcsRateBasedAutoscaleProvider, Provider<LCSDataPipelineBasedAutoscale> lcsDataPipelineBasedAutoscaleProvider) {
        return new LCSAutoscaleManager_Factory(lcsRateBasedAutoscaleProvider, lcsDataPipelineBasedAutoscaleProvider);
    }

    public static LCSAutoscaleManager newInstance(LCSRateBasedAutoscale lcsRateBasedAutoscale, LCSDataPipelineBasedAutoscale lcsDataPipelineBasedAutoscale) {
        return new LCSAutoscaleManager(lcsRateBasedAutoscale, lcsDataPipelineBasedAutoscale);
    }
}

