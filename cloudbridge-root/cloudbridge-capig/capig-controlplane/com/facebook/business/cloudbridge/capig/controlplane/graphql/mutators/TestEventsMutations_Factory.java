/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.testEvent.TestEventService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.TestEventsMutations;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.testEvent.TestEventService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TestEventsMutations_Factory
implements Factory<TestEventsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TestEventService> testEventServiceProvider;

    public TestEventsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TestEventService> testEventServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.testEventServiceProvider = testEventServiceProvider;
    }

    public TestEventsMutations get() {
        return TestEventsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TestEventService)this.testEventServiceProvider.get());
    }

    public static TestEventsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TestEventService> testEventServiceProvider) {
        return new TestEventsMutations_Factory(scopesProvider, testEventServiceProvider);
    }

    public static TestEventsMutations newInstance(CloudBridgeScopes scopes, TestEventService testEventService) {
        return new TestEventsMutations(scopes, testEventService);
    }
}

