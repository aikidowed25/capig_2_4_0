/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.client;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.client.ClientMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClientMutations_Factory
implements Factory<ClientMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider;
    private final Provider<UserManager> userManagerProvider;

    public ClientMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider, Provider<UserManager> userManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.headlessClientManagementServiceProvider = headlessClientManagementServiceProvider;
        this.userManagerProvider = userManagerProvider;
    }

    public ClientMutations get() {
        return ClientMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (HeadlessClientManagementService)this.headlessClientManagementServiceProvider.get(), (UserManager)this.userManagerProvider.get());
    }

    public static ClientMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider, Provider<UserManager> userManagerProvider) {
        return new ClientMutations_Factory(scopesProvider, authzEngineProvider, headlessClientManagementServiceProvider, userManagerProvider);
    }

    public static ClientMutations newInstance(CloudBridgeScopes scopes, AuthzEngine authzEngine, HeadlessClientManagementService headlessClientManagementService, UserManager userManager) {
        return new ClientMutations(scopes, authzEngine, headlessClientManagementService, userManager);
    }
}

