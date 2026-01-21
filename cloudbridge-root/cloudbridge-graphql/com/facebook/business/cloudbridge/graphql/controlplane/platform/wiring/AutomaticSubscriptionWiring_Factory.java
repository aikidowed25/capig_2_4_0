/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.subscription.AutomaticSubscriptionEnabledQueries
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.AutomaticSubscriptionMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.AutomaticSubscriptionWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.subscription.AutomaticSubscriptionEnabledQueries;
import com.facebook.business.cloudbridge.hub.graphql.mutators.AutomaticSubscriptionMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AutomaticSubscriptionWiring_Factory
implements Factory<AutomaticSubscriptionWiring> {
    private final Provider<AutomaticSubscriptionEnabledQueries> automaticSubscriptionEnabledQueriesProvider;
    private final Provider<AutomaticSubscriptionMutations> automaticSubscriptionMutationsProvider;

    public AutomaticSubscriptionWiring_Factory(Provider<AutomaticSubscriptionEnabledQueries> automaticSubscriptionEnabledQueriesProvider, Provider<AutomaticSubscriptionMutations> automaticSubscriptionMutationsProvider) {
        this.automaticSubscriptionEnabledQueriesProvider = automaticSubscriptionEnabledQueriesProvider;
        this.automaticSubscriptionMutationsProvider = automaticSubscriptionMutationsProvider;
    }

    public AutomaticSubscriptionWiring get() {
        return AutomaticSubscriptionWiring_Factory.newInstance((AutomaticSubscriptionEnabledQueries)this.automaticSubscriptionEnabledQueriesProvider.get(), (AutomaticSubscriptionMutations)this.automaticSubscriptionMutationsProvider.get());
    }

    public static AutomaticSubscriptionWiring_Factory create(Provider<AutomaticSubscriptionEnabledQueries> automaticSubscriptionEnabledQueriesProvider, Provider<AutomaticSubscriptionMutations> automaticSubscriptionMutationsProvider) {
        return new AutomaticSubscriptionWiring_Factory(automaticSubscriptionEnabledQueriesProvider, automaticSubscriptionMutationsProvider);
    }

    public static AutomaticSubscriptionWiring newInstance(AutomaticSubscriptionEnabledQueries automaticSubscriptionEnabledQueries, AutomaticSubscriptionMutations automaticSubscriptionMutations) {
        return new AutomaticSubscriptionWiring(automaticSubscriptionEnabledQueries, automaticSubscriptionMutations);
    }
}

