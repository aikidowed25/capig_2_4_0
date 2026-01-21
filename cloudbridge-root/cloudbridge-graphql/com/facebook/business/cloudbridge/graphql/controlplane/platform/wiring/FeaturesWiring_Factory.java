/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.query.CapigDeprecationQueries
 *  com.facebook.business.cloudbridge.config.features.query.SignalsGatewayQuery
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.config.features.query.CapigDeprecationQueries;
import com.facebook.business.cloudbridge.config.features.query.SignalsGatewayQuery;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.FeaturesWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class FeaturesWiring_Factory
implements Factory<FeaturesWiring> {
    private final Provider<SignalsGatewayQuery> signalsGatewayQueryProvider;
    private final Provider<CapigDeprecationQueries> capigDeprecationQueriesProvider;

    public FeaturesWiring_Factory(Provider<SignalsGatewayQuery> signalsGatewayQueryProvider, Provider<CapigDeprecationQueries> capigDeprecationQueriesProvider) {
        this.signalsGatewayQueryProvider = signalsGatewayQueryProvider;
        this.capigDeprecationQueriesProvider = capigDeprecationQueriesProvider;
    }

    public FeaturesWiring get() {
        return FeaturesWiring_Factory.newInstance((SignalsGatewayQuery)this.signalsGatewayQueryProvider.get(), (CapigDeprecationQueries)this.capigDeprecationQueriesProvider.get());
    }

    public static FeaturesWiring_Factory create(Provider<SignalsGatewayQuery> signalsGatewayQueryProvider, Provider<CapigDeprecationQueries> capigDeprecationQueriesProvider) {
        return new FeaturesWiring_Factory(signalsGatewayQueryProvider, capigDeprecationQueriesProvider);
    }

    public static FeaturesWiring newInstance(SignalsGatewayQuery signalsGatewayQuery, CapigDeprecationQueries capigDeprecationQueries) {
        return new FeaturesWiring(signalsGatewayQuery, capigDeprecationQueries);
    }
}

