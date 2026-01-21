/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.EventEnrichmentMutation
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.FBLoginIDFlagMutation
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateDomainFilterMutation
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateEventFilterMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.wiring;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.EventEnrichmentMutation;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.FBLoginIDFlagMutation;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateDomainFilterMutation;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateEventFilterMutation;
import com.facebook.business.cloudbridge.graphql.controlplane.common.wiring.TenantMutationsWiring;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class TenantMutationsWiring_Factory
implements Factory<TenantMutationsWiring> {
    private final Provider<TenantMutations> platformTenantMutationsProvider;
    private final Provider<UpdateEventFilterMutation> updateEventFilterProvider;
    private final Provider<UpdateDomainFilterMutation> updateDomainFilterProvider;
    private final Provider<EventEnrichmentMutation> updateEventEnrichmentProvider;
    private final Provider<FBLoginIDFlagMutation> updateFBLoginIDFlagProvider;

    public TenantMutationsWiring_Factory(Provider<TenantMutations> platformTenantMutationsProvider, Provider<UpdateEventFilterMutation> updateEventFilterProvider, Provider<UpdateDomainFilterMutation> updateDomainFilterProvider, Provider<EventEnrichmentMutation> updateEventEnrichmentProvider, Provider<FBLoginIDFlagMutation> updateFBLoginIDFlagProvider) {
        this.platformTenantMutationsProvider = platformTenantMutationsProvider;
        this.updateEventFilterProvider = updateEventFilterProvider;
        this.updateDomainFilterProvider = updateDomainFilterProvider;
        this.updateEventEnrichmentProvider = updateEventEnrichmentProvider;
        this.updateFBLoginIDFlagProvider = updateFBLoginIDFlagProvider;
    }

    public TenantMutationsWiring get() {
        return TenantMutationsWiring_Factory.newInstance((TenantMutations)this.platformTenantMutationsProvider.get(), (UpdateEventFilterMutation)this.updateEventFilterProvider.get(), (UpdateDomainFilterMutation)this.updateDomainFilterProvider.get(), (EventEnrichmentMutation)this.updateEventEnrichmentProvider.get(), (FBLoginIDFlagMutation)this.updateFBLoginIDFlagProvider.get());
    }

    public static TenantMutationsWiring_Factory create(Provider<TenantMutations> platformTenantMutationsProvider, Provider<UpdateEventFilterMutation> updateEventFilterProvider, Provider<UpdateDomainFilterMutation> updateDomainFilterProvider, Provider<EventEnrichmentMutation> updateEventEnrichmentProvider, Provider<FBLoginIDFlagMutation> updateFBLoginIDFlagProvider) {
        return new TenantMutationsWiring_Factory(platformTenantMutationsProvider, updateEventFilterProvider, updateDomainFilterProvider, updateEventEnrichmentProvider, updateFBLoginIDFlagProvider);
    }

    public static TenantMutationsWiring newInstance(TenantMutations platformTenantMutations, UpdateEventFilterMutation updateEventFilter, UpdateDomainFilterMutation updateDomainFilter, EventEnrichmentMutation updateEventEnrichment, FBLoginIDFlagMutation updateFBLoginIDFlag) {
        return new TenantMutationsWiring(platformTenantMutations, updateEventFilter, updateDomainFilter, updateEventEnrichment, updateFBLoginIDFlag);
    }
}

