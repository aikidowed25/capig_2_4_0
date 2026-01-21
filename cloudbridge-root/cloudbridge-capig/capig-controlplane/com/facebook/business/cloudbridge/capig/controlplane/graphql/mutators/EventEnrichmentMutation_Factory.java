/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.EventEnrichmentMutation;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventEnrichmentMutation_Factory
implements Factory<EventEnrichmentMutation> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider;

    public EventEnrichmentMutation_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.enhanceAdvancedMatchingUtilProvider = enhanceAdvancedMatchingUtilProvider;
    }

    public EventEnrichmentMutation get() {
        return EventEnrichmentMutation_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get(), (EnhanceAdvancedMatchingUtil)this.enhanceAdvancedMatchingUtilProvider.get());
    }

    public static EventEnrichmentMutation_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<EnhanceAdvancedMatchingUtil> enhanceAdvancedMatchingUtilProvider) {
        return new EventEnrichmentMutation_Factory(scopesProvider, configDaoProvider, enhanceAdvancedMatchingUtilProvider);
    }

    public static EventEnrichmentMutation newInstance(CloudBridgeScopes scopes, TenantAwareConfigDao configDao, EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil) {
        return new EventEnrichmentMutation(scopes, configDao, enhanceAdvancedMatchingUtil);
    }
}

