/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.TestEventSessionConfigAccessPatterns
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.testEvent.TestEventServiceImpl
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.testEvent;

import com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.TestEventSessionConfigAccessPatterns;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.testEvent.TestEventServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TestEventServiceImpl_Factory
implements Factory<TestEventServiceImpl> {
    private final Provider<TestEventSessionConfigAccessPatterns> sessionAccessProvider;
    private final Provider<TestEventConfigAccessPatterns> eventAccessProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public TestEventServiceImpl_Factory(Provider<TestEventSessionConfigAccessPatterns> sessionAccessProvider, Provider<TestEventConfigAccessPatterns> eventAccessProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.sessionAccessProvider = sessionAccessProvider;
        this.eventAccessProvider = eventAccessProvider;
        this.metricsProvider = metricsProvider;
    }

    public TestEventServiceImpl get() {
        return TestEventServiceImpl_Factory.newInstance((TestEventSessionConfigAccessPatterns)this.sessionAccessProvider.get(), (TestEventConfigAccessPatterns)this.eventAccessProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static TestEventServiceImpl_Factory create(Provider<TestEventSessionConfigAccessPatterns> sessionAccessProvider, Provider<TestEventConfigAccessPatterns> eventAccessProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new TestEventServiceImpl_Factory(sessionAccessProvider, eventAccessProvider, metricsProvider);
    }

    public static TestEventServiceImpl newInstance(TestEventSessionConfigAccessPatterns sessionAccess, TestEventConfigAccessPatterns eventAccess, CloudbridgeMetrics metrics) {
        return new TestEventServiceImpl(sessionAccess, eventAccess, metrics);
    }
}

