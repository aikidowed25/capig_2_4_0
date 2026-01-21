/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.audience;

import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.audience.AudienceReadinessQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceReadinessQuery_Factory
implements Factory<AudienceReadinessQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AudienceService> audienceServiceProvider;

    public AudienceReadinessQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceService> audienceServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.audienceServiceProvider = audienceServiceProvider;
    }

    public AudienceReadinessQuery get() {
        return AudienceReadinessQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AudienceService)this.audienceServiceProvider.get());
    }

    public static AudienceReadinessQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceService> audienceServiceProvider) {
        return new AudienceReadinessQuery_Factory(scopesProvider, audienceServiceProvider);
    }

    public static AudienceReadinessQuery newInstance(CloudBridgeScopes scopes, AudienceService audienceService) {
        return new AudienceReadinessQuery(scopes, audienceService);
    }
}

