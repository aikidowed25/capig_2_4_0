/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.CustomEventMappingMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.CustomEventMappingMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.CustomEventMappingMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CustomEventMappingMutationsWiring_Factory
implements Factory<CustomEventMappingMutationsWiring> {
    private final Provider<CustomEventMappingMutations> customEventMappingMutationsProvider;

    public CustomEventMappingMutationsWiring_Factory(Provider<CustomEventMappingMutations> customEventMappingMutationsProvider) {
        this.customEventMappingMutationsProvider = customEventMappingMutationsProvider;
    }

    public CustomEventMappingMutationsWiring get() {
        return CustomEventMappingMutationsWiring_Factory.newInstance((CustomEventMappingMutations)this.customEventMappingMutationsProvider.get());
    }

    public static CustomEventMappingMutationsWiring_Factory create(Provider<CustomEventMappingMutations> customEventMappingMutationsProvider) {
        return new CustomEventMappingMutationsWiring_Factory(customEventMappingMutationsProvider);
    }

    public static CustomEventMappingMutationsWiring newInstance(CustomEventMappingMutations customEventMappingMutations) {
        return new CustomEventMappingMutationsWiring(customEventMappingMutations);
    }
}

