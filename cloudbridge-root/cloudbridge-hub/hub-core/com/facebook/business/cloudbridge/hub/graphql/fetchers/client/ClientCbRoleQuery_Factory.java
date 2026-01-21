/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.client;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientCbRoleQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClientCbRoleQuery_Factory
implements Factory<ClientCbRoleQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;

    public ClientCbRoleQuery_Factory(Provider<CloudBridgeScopes> scopesProvider) {
        this.scopesProvider = scopesProvider;
    }

    public ClientCbRoleQuery get() {
        return ClientCbRoleQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get());
    }

    public static ClientCbRoleQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider) {
        return new ClientCbRoleQuery_Factory(scopesProvider);
    }

    public static ClientCbRoleQuery newInstance(CloudBridgeScopes scopes) {
        return new ClientCbRoleQuery(scopes);
    }
}

