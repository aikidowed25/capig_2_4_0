/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.DataDestinationMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationMutationsWiring_Factory
implements Factory<DataDestinationMutationsWiring> {
    private final Provider<DataDestinationMutations> dataDestinationMutationsProvider;

    public DataDestinationMutationsWiring_Factory(Provider<DataDestinationMutations> dataDestinationMutationsProvider) {
        this.dataDestinationMutationsProvider = dataDestinationMutationsProvider;
    }

    public DataDestinationMutationsWiring get() {
        return DataDestinationMutationsWiring_Factory.newInstance((DataDestinationMutations)this.dataDestinationMutationsProvider.get());
    }

    public static DataDestinationMutationsWiring_Factory create(Provider<DataDestinationMutations> dataDestinationMutationsProvider) {
        return new DataDestinationMutationsWiring_Factory(dataDestinationMutationsProvider);
    }

    public static DataDestinationMutationsWiring newInstance(DataDestinationMutations dataDestinationMutations) {
        return new DataDestinationMutationsWiring(dataDestinationMutations);
    }
}

