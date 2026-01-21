/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataPipelineMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataPipelineMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.PipelineMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PipelineMutationsWiring_Factory
implements Factory<PipelineMutationsWiring> {
    private final Provider<DataPipelineMutations> dataPipelineMutationsProvider;

    public PipelineMutationsWiring_Factory(Provider<DataPipelineMutations> dataPipelineMutationsProvider) {
        this.dataPipelineMutationsProvider = dataPipelineMutationsProvider;
    }

    public PipelineMutationsWiring get() {
        return PipelineMutationsWiring_Factory.newInstance((DataPipelineMutations)this.dataPipelineMutationsProvider.get());
    }

    public static PipelineMutationsWiring_Factory create(Provider<DataPipelineMutations> dataPipelineMutationsProvider) {
        return new PipelineMutationsWiring_Factory(dataPipelineMutationsProvider);
    }

    public static PipelineMutationsWiring newInstance(DataPipelineMutations dataPipelineMutations) {
        return new PipelineMutationsWiring(dataPipelineMutations);
    }
}

