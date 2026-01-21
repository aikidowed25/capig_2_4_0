/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.subscription;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.subscription.AutomaticSubscriptionEnabledQueries;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticSubscriptionEnabledQueries_Factory
implements Factory<AutomaticSubscriptionEnabledQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;

    public AutomaticSubscriptionEnabledQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
    }

    public AutomaticSubscriptionEnabledQueries get() {
        return AutomaticSubscriptionEnabledQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AutomaticUpdateManager)this.automaticUpdateManagerProvider.get());
    }

    public static AutomaticSubscriptionEnabledQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider) {
        return new AutomaticSubscriptionEnabledQueries_Factory(scopesProvider, automaticUpdateManagerProvider);
    }

    public static AutomaticSubscriptionEnabledQueries newInstance(CloudBridgeScopes scopes, AutomaticUpdateManager automaticUpdateManager) {
        return new AutomaticSubscriptionEnabledQueries(scopes, automaticUpdateManager);
    }
}

