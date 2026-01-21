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
package com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.nodeBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsMutator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NodeBasedAutoscaleLimitsMutator_Factory
implements Factory<NodeBasedAutoscaleLimitsMutator> {
    private final Provider<AutoscaleManager> autoscaleManagerProvider;

    public NodeBasedAutoscaleLimitsMutator_Factory(Provider<AutoscaleManager> autoscaleManagerProvider) {
        this.autoscaleManagerProvider = autoscaleManagerProvider;
    }

    public NodeBasedAutoscaleLimitsMutator get() {
        return NodeBasedAutoscaleLimitsMutator_Factory.newInstance((AutoscaleManager)this.autoscaleManagerProvider.get());
    }

    public static NodeBasedAutoscaleLimitsMutator_Factory create(Provider<AutoscaleManager> autoscaleManagerProvider) {
        return new NodeBasedAutoscaleLimitsMutator_Factory(autoscaleManagerProvider);
    }

    public static NodeBasedAutoscaleLimitsMutator newInstance(AutoscaleManager autoscaleManager) {
        return new NodeBasedAutoscaleLimitsMutator(autoscaleManager);
    }
}

