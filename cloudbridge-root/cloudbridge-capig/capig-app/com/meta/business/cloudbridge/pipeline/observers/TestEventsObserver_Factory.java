/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.testEvent.TestEventService
 *  com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.testEvent.TestEventService;
import com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TestEventsObserver_Factory
implements Factory<TestEventsObserver> {
    private final Provider<TestEventService> testEventServiceProvider;

    public TestEventsObserver_Factory(Provider<TestEventService> testEventServiceProvider) {
        this.testEventServiceProvider = testEventServiceProvider;
    }

    public TestEventsObserver get() {
        return TestEventsObserver_Factory.newInstance((TestEventService)this.testEventServiceProvider.get());
    }

    public static TestEventsObserver_Factory create(Provider<TestEventService> testEventServiceProvider) {
        return new TestEventsObserver_Factory(testEventServiceProvider);
    }

    public static TestEventsObserver newInstance(TestEventService testEventService) {
        return new TestEventsObserver(testEventService);
    }
}

