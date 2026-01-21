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
package com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.eventBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsMutator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventBasedAutoscaleLimitsMutator_Factory
implements Factory<EventBasedAutoscaleLimitsMutator> {
    private final Provider<AutoscaleManager> autoscaleManagerProvider;

    public EventBasedAutoscaleLimitsMutator_Factory(Provider<AutoscaleManager> autoscaleManagerProvider) {
        this.autoscaleManagerProvider = autoscaleManagerProvider;
    }

    public EventBasedAutoscaleLimitsMutator get() {
        return EventBasedAutoscaleLimitsMutator_Factory.newInstance((AutoscaleManager)this.autoscaleManagerProvider.get());
    }

    public static EventBasedAutoscaleLimitsMutator_Factory create(Provider<AutoscaleManager> autoscaleManagerProvider) {
        return new EventBasedAutoscaleLimitsMutator_Factory(autoscaleManagerProvider);
    }

    public static EventBasedAutoscaleLimitsMutator newInstance(AutoscaleManager autoscaleManager) {
        return new EventBasedAutoscaleLimitsMutator(autoscaleManager);
    }
}

