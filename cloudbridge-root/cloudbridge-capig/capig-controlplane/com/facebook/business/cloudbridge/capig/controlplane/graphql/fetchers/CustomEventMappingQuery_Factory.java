/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.CustomEventMappingManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CustomEventMappingQuery_Factory
implements Factory<CustomEventMappingQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<CustomEventMappingManager> customEventMappingManagerProvider;

    public CustomEventMappingQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<CustomEventMappingManager> customEventMappingManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.authManagerProvider = authManagerProvider;
        this.customEventMappingManagerProvider = customEventMappingManagerProvider;
    }

    public CustomEventMappingQuery get() {
        return CustomEventMappingQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthManager)this.authManagerProvider.get(), (CustomEventMappingManager)this.customEventMappingManagerProvider.get());
    }

    public static CustomEventMappingQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<CustomEventMappingManager> customEventMappingManagerProvider) {
        return new CustomEventMappingQuery_Factory(scopesProvider, authManagerProvider, customEventMappingManagerProvider);
    }

    public static CustomEventMappingQuery newInstance(CloudBridgeScopes scopes, AuthManager authManager, CustomEventMappingManager customEventMappingManager) {
        return new CustomEventMappingQuery(scopes, authManager, customEventMappingManager);
    }
}

