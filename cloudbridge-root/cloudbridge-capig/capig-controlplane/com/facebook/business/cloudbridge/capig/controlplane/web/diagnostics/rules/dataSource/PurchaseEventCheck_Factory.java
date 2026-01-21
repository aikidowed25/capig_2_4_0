/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.PurchaseEventCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.DiagnosticHelper;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PurchaseEventCheck_Factory
implements Factory<PurchaseEventCheck> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<DiagnosticHelper> diagnosticHelperProvider;

    public PurchaseEventCheck_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<DiagnosticHelper> diagnosticHelperProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.diagnosticHelperProvider = diagnosticHelperProvider;
    }

    public PurchaseEventCheck get() {
        return PurchaseEventCheck_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (DiagnosticHelper)this.diagnosticHelperProvider.get());
    }

    public static PurchaseEventCheck_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<DiagnosticHelper> diagnosticHelperProvider) {
        return new PurchaseEventCheck_Factory(metricsAggregatorProvider, diagnosticHelperProvider);
    }

    public static PurchaseEventCheck newInstance(MetricsAggregator metricsAggregator, DiagnosticHelper diagnosticHelper) {
        return new PurchaseEventCheck(metricsAggregator, diagnosticHelper);
    }
}

