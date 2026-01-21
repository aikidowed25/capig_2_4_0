/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DiagnosticQueries
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DiagnosticQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.DiagnosticWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DiagnosticWiring_Factory
implements Factory<DiagnosticWiring> {
    private final Provider<DiagnosticQueries> diagnosticQueriesProvider;

    public DiagnosticWiring_Factory(Provider<DiagnosticQueries> diagnosticQueriesProvider) {
        this.diagnosticQueriesProvider = diagnosticQueriesProvider;
    }

    public DiagnosticWiring get() {
        return DiagnosticWiring_Factory.newInstance((DiagnosticQueries)this.diagnosticQueriesProvider.get());
    }

    public static DiagnosticWiring_Factory create(Provider<DiagnosticQueries> diagnosticQueriesProvider) {
        return new DiagnosticWiring_Factory(diagnosticQueriesProvider);
    }

    public static DiagnosticWiring newInstance(DiagnosticQueries diagnosticQueries) {
        return new DiagnosticWiring(diagnosticQueries);
    }
}

