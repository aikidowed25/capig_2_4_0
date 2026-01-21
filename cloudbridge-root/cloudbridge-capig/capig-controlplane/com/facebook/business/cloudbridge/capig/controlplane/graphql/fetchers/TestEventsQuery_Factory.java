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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TestEventsQuery;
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
public final class TestEventsQuery_Factory
implements Factory<TestEventsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TestEventService> testEventServiceProvider;

    public TestEventsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TestEventService> testEventServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.testEventServiceProvider = testEventServiceProvider;
    }

    public TestEventsQuery get() {
        return TestEventsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TestEventService)this.testEventServiceProvider.get());
    }

    public static TestEventsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TestEventService> testEventServiceProvider) {
        return new TestEventsQuery_Factory(scopesProvider, testEventServiceProvider);
    }

    public static TestEventsQuery newInstance(CloudBridgeScopes scopes, TestEventService testEventService) {
        return new TestEventsQuery(scopes, testEventService);
    }
}

