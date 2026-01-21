/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceConsumerMutations
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceConsumerMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.AudienceMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AudienceMutationsWiring_Factory
implements Factory<AudienceMutationsWiring> {
    private final Provider<AudienceMutations> audienceMutationsProvider;
    private final Provider<AudienceConsumerMutations> audienceConsumerMutationsProvider;

    public AudienceMutationsWiring_Factory(Provider<AudienceMutations> audienceMutationsProvider, Provider<AudienceConsumerMutations> audienceConsumerMutationsProvider) {
        this.audienceMutationsProvider = audienceMutationsProvider;
        this.audienceConsumerMutationsProvider = audienceConsumerMutationsProvider;
    }

    public AudienceMutationsWiring get() {
        return AudienceMutationsWiring_Factory.newInstance((AudienceMutations)this.audienceMutationsProvider.get(), (AudienceConsumerMutations)this.audienceConsumerMutationsProvider.get());
    }

    public static AudienceMutationsWiring_Factory create(Provider<AudienceMutations> audienceMutationsProvider, Provider<AudienceConsumerMutations> audienceConsumerMutationsProvider) {
        return new AudienceMutationsWiring_Factory(audienceMutationsProvider, audienceConsumerMutationsProvider);
    }

    public static AudienceMutationsWiring newInstance(AudienceMutations audienceMutations, AudienceConsumerMutations audienceConsumerMutations) {
        return new AudienceMutationsWiring(audienceMutations, audienceConsumerMutations);
    }
}

