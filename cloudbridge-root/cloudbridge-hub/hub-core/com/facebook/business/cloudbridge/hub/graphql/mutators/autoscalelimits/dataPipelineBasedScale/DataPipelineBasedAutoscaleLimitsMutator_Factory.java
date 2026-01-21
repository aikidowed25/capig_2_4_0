/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.dataPipelineBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsMutator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataPipelineBasedAutoscaleLimitsMutator_Factory
implements Factory<DataPipelineBasedAutoscaleLimitsMutator> {
    private final Provider<AutoscaleManager> autoscaleManagerProvider;

    public DataPipelineBasedAutoscaleLimitsMutator_Factory(Provider<AutoscaleManager> autoscaleManagerProvider) {
        this.autoscaleManagerProvider = autoscaleManagerProvider;
    }

    public DataPipelineBasedAutoscaleLimitsMutator get() {
        return DataPipelineBasedAutoscaleLimitsMutator_Factory.newInstance((AutoscaleManager)this.autoscaleManagerProvider.get());
    }

    public static DataPipelineBasedAutoscaleLimitsMutator_Factory create(Provider<AutoscaleManager> autoscaleManagerProvider) {
        return new DataPipelineBasedAutoscaleLimitsMutator_Factory(autoscaleManagerProvider);
    }

    public static DataPipelineBasedAutoscaleLimitsMutator newInstance(AutoscaleManager autoscaleManager) {
        return new DataPipelineBasedAutoscaleLimitsMutator(autoscaleManager);
    }
}

