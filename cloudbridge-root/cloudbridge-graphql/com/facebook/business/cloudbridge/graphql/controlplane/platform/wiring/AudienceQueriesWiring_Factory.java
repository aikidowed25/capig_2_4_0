/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.audience.AudienceReadinessQuery
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.AudienceQueriesWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.audience.AudienceReadinessQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceQueriesWiring_Factory
implements Factory<AudienceQueriesWiring> {
    private final Provider<AudienceReadinessQuery> audienceReadinessQueryProvider;

    public AudienceQueriesWiring_Factory(Provider<AudienceReadinessQuery> audienceReadinessQueryProvider) {
        this.audienceReadinessQueryProvider = audienceReadinessQueryProvider;
    }

    public AudienceQueriesWiring get() {
        return AudienceQueriesWiring_Factory.newInstance((AudienceReadinessQuery)this.audienceReadinessQueryProvider.get());
    }

    public static AudienceQueriesWiring_Factory create(Provider<AudienceReadinessQuery> audienceReadinessQueryProvider) {
        return new AudienceQueriesWiring_Factory(audienceReadinessQueryProvider);
    }

    public static AudienceQueriesWiring newInstance(AudienceReadinessQuery audienceReadinessQuery) {
        return new AudienceQueriesWiring(audienceReadinessQuery);
    }
}

