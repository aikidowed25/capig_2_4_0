/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CCRuleEvaluateProcessor_Factory
implements Factory<CCRuleEvaluateProcessor> {
    private final Provider<AhintegrityProcessorUtil> ahIntegrityHelperProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public CCRuleEvaluateProcessor_Factory(Provider<AhintegrityProcessorUtil> ahIntegrityHelperProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.ahIntegrityHelperProvider = ahIntegrityHelperProvider;
        this.metricsProvider = metricsProvider;
    }

    public CCRuleEvaluateProcessor get() {
        return CCRuleEvaluateProcessor_Factory.newInstance((AhintegrityProcessorUtil)this.ahIntegrityHelperProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static CCRuleEvaluateProcessor_Factory create(Provider<AhintegrityProcessorUtil> ahIntegrityHelperProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new CCRuleEvaluateProcessor_Factory(ahIntegrityHelperProvider, metricsProvider);
    }

    public static CCRuleEvaluateProcessor newInstance(AhintegrityProcessorUtil ahIntegrityHelper, CloudbridgeMetrics metrics) {
        return new CCRuleEvaluateProcessor(ahIntegrityHelper, metrics);
    }
}

