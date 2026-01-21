/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventBasedAutoscaleLimitsQuery_Factory
implements Factory<EventBasedAutoscaleLimitsQuery> {
    private final Provider<AutoscaleManager> autoscaleManagerProvider;
    private final Provider<QPSService> qpsServiceProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public EventBasedAutoscaleLimitsQuery_Factory(Provider<AutoscaleManager> autoscaleManagerProvider, Provider<QPSService> qpsServiceProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.autoscaleManagerProvider = autoscaleManagerProvider;
        this.qpsServiceProvider = qpsServiceProvider;
        this.scopesProvider = scopesProvider;
    }

    public EventBasedAutoscaleLimitsQuery get() {
        return EventBasedAutoscaleLimitsQuery_Factory.newInstance((AutoscaleManager)this.autoscaleManagerProvider.get(), (QPSService)this.qpsServiceProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static EventBasedAutoscaleLimitsQuery_Factory create(Provider<AutoscaleManager> autoscaleManagerProvider, Provider<QPSService> qpsServiceProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new EventBasedAutoscaleLimitsQuery_Factory(autoscaleManagerProvider, qpsServiceProvider, scopesProvider);
    }

    public static EventBasedAutoscaleLimitsQuery newInstance(AutoscaleManager autoscaleManager, QPSService qpsService, CloudBridgeScopes scopes) {
        return new EventBasedAutoscaleLimitsQuery(autoscaleManager, qpsService, scopes);
    }
}

