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
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSNodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSRateBasedAutoscale;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSAutoscaleManager_Factory
implements Factory<EKSAutoscaleManager> {
    private final Provider<EKSNodeBasedAutoscale> eksNodeBasedAutoscaleProvider;
    private final Provider<EKSRateBasedAutoscale> eksRateBasedAutoscaleProvider;
    private final Provider<EKSDataPipelineBasedAutoscale> eksDataPipelineBasedAutoscaleProvider;

    public EKSAutoscaleManager_Factory(Provider<EKSNodeBasedAutoscale> eksNodeBasedAutoscaleProvider, Provider<EKSRateBasedAutoscale> eksRateBasedAutoscaleProvider, Provider<EKSDataPipelineBasedAutoscale> eksDataPipelineBasedAutoscaleProvider) {
        this.eksNodeBasedAutoscaleProvider = eksNodeBasedAutoscaleProvider;
        this.eksRateBasedAutoscaleProvider = eksRateBasedAutoscaleProvider;
        this.eksDataPipelineBasedAutoscaleProvider = eksDataPipelineBasedAutoscaleProvider;
    }

    public EKSAutoscaleManager get() {
        return EKSAutoscaleManager_Factory.newInstance((EKSNodeBasedAutoscale)this.eksNodeBasedAutoscaleProvider.get(), (EKSRateBasedAutoscale)this.eksRateBasedAutoscaleProvider.get(), (EKSDataPipelineBasedAutoscale)this.eksDataPipelineBasedAutoscaleProvider.get());
    }

    public static EKSAutoscaleManager_Factory create(Provider<EKSNodeBasedAutoscale> eksNodeBasedAutoscaleProvider, Provider<EKSRateBasedAutoscale> eksRateBasedAutoscaleProvider, Provider<EKSDataPipelineBasedAutoscale> eksDataPipelineBasedAutoscaleProvider) {
        return new EKSAutoscaleManager_Factory(eksNodeBasedAutoscaleProvider, eksRateBasedAutoscaleProvider, eksDataPipelineBasedAutoscaleProvider);
    }

    public static EKSAutoscaleManager newInstance(EKSNodeBasedAutoscale eksNodeBasedAutoscale, EKSRateBasedAutoscale eksRateBasedAutoscale, EKSDataPipelineBasedAutoscale eksDataPipelineBasedAutoscale) {
        return new EKSAutoscaleManager(eksNodeBasedAutoscale, eksRateBasedAutoscale, eksDataPipelineBasedAutoscale);
    }
}

