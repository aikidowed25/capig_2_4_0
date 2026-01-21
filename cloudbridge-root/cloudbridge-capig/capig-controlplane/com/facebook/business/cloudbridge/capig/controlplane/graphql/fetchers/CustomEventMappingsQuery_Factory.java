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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingsQuery;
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
public final class CustomEventMappingsQuery_Factory
implements Factory<CustomEventMappingsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<CustomEventMappingManager> customEventMappingManagerProvider;

    public CustomEventMappingsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<CustomEventMappingManager> customEventMappingManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.authManagerProvider = authManagerProvider;
        this.customEventMappingManagerProvider = customEventMappingManagerProvider;
    }

    public CustomEventMappingsQuery get() {
        return CustomEventMappingsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthManager)this.authManagerProvider.get(), (CustomEventMappingManager)this.customEventMappingManagerProvider.get());
    }

    public static CustomEventMappingsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<CustomEventMappingManager> customEventMappingManagerProvider) {
        return new CustomEventMappingsQuery_Factory(scopesProvider, authManagerProvider, customEventMappingManagerProvider);
    }

    public static CustomEventMappingsQuery newInstance(CloudBridgeScopes scopes, AuthManager authManager, CustomEventMappingManager customEventMappingManager) {
        return new CustomEventMappingsQuery(scopes, authManager, customEventMappingManager);
    }
}

