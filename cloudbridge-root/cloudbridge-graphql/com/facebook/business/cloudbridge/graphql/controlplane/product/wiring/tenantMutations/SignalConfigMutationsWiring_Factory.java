/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.SignalConfigMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.SignalConfigMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.SignalConfigMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SignalConfigMutationsWiring_Factory
implements Factory<SignalConfigMutationsWiring> {
    private final Provider<SignalConfigMutations> signalConfigMutationsProvider;

    public SignalConfigMutationsWiring_Factory(Provider<SignalConfigMutations> signalConfigMutationsProvider) {
        this.signalConfigMutationsProvider = signalConfigMutationsProvider;
    }

    public SignalConfigMutationsWiring get() {
        return SignalConfigMutationsWiring_Factory.newInstance((SignalConfigMutations)this.signalConfigMutationsProvider.get());
    }

    public static SignalConfigMutationsWiring_Factory create(Provider<SignalConfigMutations> signalConfigMutationsProvider) {
        return new SignalConfigMutationsWiring_Factory(signalConfigMutationsProvider);
    }

    public static SignalConfigMutationsWiring newInstance(SignalConfigMutations signalConfigMutations) {
        return new SignalConfigMutationsWiring(signalConfigMutations);
    }
}

