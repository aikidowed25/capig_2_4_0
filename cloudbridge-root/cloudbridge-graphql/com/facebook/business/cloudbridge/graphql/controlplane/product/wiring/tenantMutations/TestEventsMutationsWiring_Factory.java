/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.TestEventsMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.TestEventsMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.TestEventsMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class TestEventsMutationsWiring_Factory
implements Factory<TestEventsMutationsWiring> {
    private final Provider<TestEventsMutations> testEventsMutationsProvider;

    public TestEventsMutationsWiring_Factory(Provider<TestEventsMutations> testEventsMutationsProvider) {
        this.testEventsMutationsProvider = testEventsMutationsProvider;
    }

    public TestEventsMutationsWiring get() {
        return TestEventsMutationsWiring_Factory.newInstance((TestEventsMutations)this.testEventsMutationsProvider.get());
    }

    public static TestEventsMutationsWiring_Factory create(Provider<TestEventsMutations> testEventsMutationsProvider) {
        return new TestEventsMutationsWiring_Factory(testEventsMutationsProvider);
    }

    public static TestEventsMutationsWiring newInstance(TestEventsMutations testEventsMutations) {
        return new TestEventsMutationsWiring(testEventsMutations);
    }
}

