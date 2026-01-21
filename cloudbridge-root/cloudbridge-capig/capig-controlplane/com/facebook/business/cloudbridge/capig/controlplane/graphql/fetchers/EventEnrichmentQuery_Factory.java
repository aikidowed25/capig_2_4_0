/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventEnrichmentQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventEnrichmentQuery_Factory
implements Factory<EventEnrichmentQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider;

    public EventEnrichmentQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider) {
        this.scopesProvider = scopesProvider;
        this.enhanceAdvancedMatchingUtilProvider = enhanceAdvancedMatchingUtilProvider;
    }

    public EventEnrichmentQuery get() {
        return EventEnrichmentQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (EnhanceAdvancedMatchingUtil)this.enhanceAdvancedMatchingUtilProvider.get());
    }

    public static EventEnrichmentQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider) {
        return new EventEnrichmentQuery_Factory(scopesProvider, enhanceAdvancedMatchingUtilProvider);
    }

    public static EventEnrichmentQuery newInstance(CloudBridgeScopes scopes, EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil) {
        return new EventEnrichmentQuery(scopes, enhanceAdvancedMatchingUtil);
    }
}

