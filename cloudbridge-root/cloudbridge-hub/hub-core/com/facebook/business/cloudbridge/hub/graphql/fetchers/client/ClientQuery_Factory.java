/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.client;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClientQuery_Factory
implements Factory<ClientQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider;

    public ClientQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.headlessClientManagementServiceProvider = headlessClientManagementServiceProvider;
    }

    public ClientQuery get() {
        return ClientQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (HeadlessClientManagementService)this.headlessClientManagementServiceProvider.get());
    }

    public static ClientQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider) {
        return new ClientQuery_Factory(scopesProvider, headlessClientManagementServiceProvider);
    }

    public static ClientQuery newInstance(CloudBridgeScopes scopes, HeadlessClientManagementService headlessClientManagementService) {
        return new ClientQuery(scopes, headlessClientManagementService);
    }
}

