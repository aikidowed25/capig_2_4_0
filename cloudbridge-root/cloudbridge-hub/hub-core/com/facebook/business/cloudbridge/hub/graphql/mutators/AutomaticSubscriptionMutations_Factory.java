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
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.AutomaticSubscriptionMutations;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticSubscriptionMutations_Factory
implements Factory<AutomaticSubscriptionMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;

    public AutomaticSubscriptionMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
    }

    public AutomaticSubscriptionMutations get() {
        return AutomaticSubscriptionMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AutomaticUpdateManager)this.automaticUpdateManagerProvider.get());
    }

    public static AutomaticSubscriptionMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider) {
        return new AutomaticSubscriptionMutations_Factory(scopesProvider, automaticUpdateManagerProvider);
    }

    public static AutomaticSubscriptionMutations newInstance(CloudBridgeScopes scopes, AutomaticUpdateManager automaticUpdateManager) {
        return new AutomaticSubscriptionMutations(scopes, automaticUpdateManager);
    }
}

