/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.ActiveTelemetryQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.ActiveTelemetryMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.ActiveTelemetryWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.ActiveTelemetryQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.ActiveTelemetryMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ActiveTelemetryWiring_Factory
implements Factory<ActiveTelemetryWiring> {
    private final Provider<ActiveTelemetryQuery> activeTelemetryQueryProvider;
    private final Provider<ActiveTelemetryMutations> activeTelemetryMutationsProvider;

    public ActiveTelemetryWiring_Factory(Provider<ActiveTelemetryQuery> activeTelemetryQueryProvider, Provider<ActiveTelemetryMutations> activeTelemetryMutationsProvider) {
        this.activeTelemetryQueryProvider = activeTelemetryQueryProvider;
        this.activeTelemetryMutationsProvider = activeTelemetryMutationsProvider;
    }

    public ActiveTelemetryWiring get() {
        return ActiveTelemetryWiring_Factory.newInstance((ActiveTelemetryQuery)this.activeTelemetryQueryProvider.get(), (ActiveTelemetryMutations)this.activeTelemetryMutationsProvider.get());
    }

    public static ActiveTelemetryWiring_Factory create(Provider<ActiveTelemetryQuery> activeTelemetryQueryProvider, Provider<ActiveTelemetryMutations> activeTelemetryMutationsProvider) {
        return new ActiveTelemetryWiring_Factory(activeTelemetryQueryProvider, activeTelemetryMutationsProvider);
    }

    public static ActiveTelemetryWiring newInstance(ActiveTelemetryQuery activeTelemetryQuery, ActiveTelemetryMutations activeTelemetryMutations) {
        return new ActiveTelemetryWiring(activeTelemetryQuery, activeTelemetryMutations);
    }
}

