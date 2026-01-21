/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientCbRoleQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.client.ClientMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.ClientSecretWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientCbRoleQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.client.ClientMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ClientSecretWiring_Factory
implements Factory<ClientSecretWiring> {
    private final Provider<ClientMutations> clientMutationsProvider;
    private final Provider<ClientQuery> clientQueryProvider;
    private final Provider<ClientCbRoleQuery> clientCbRoleQueryProvider;

    public ClientSecretWiring_Factory(Provider<ClientMutations> clientMutationsProvider, Provider<ClientQuery> clientQueryProvider, Provider<ClientCbRoleQuery> clientCbRoleQueryProvider) {
        this.clientMutationsProvider = clientMutationsProvider;
        this.clientQueryProvider = clientQueryProvider;
        this.clientCbRoleQueryProvider = clientCbRoleQueryProvider;
    }

    public ClientSecretWiring get() {
        return ClientSecretWiring_Factory.newInstance((ClientMutations)this.clientMutationsProvider.get(), (ClientQuery)this.clientQueryProvider.get(), (ClientCbRoleQuery)this.clientCbRoleQueryProvider.get());
    }

    public static ClientSecretWiring_Factory create(Provider<ClientMutations> clientMutationsProvider, Provider<ClientQuery> clientQueryProvider, Provider<ClientCbRoleQuery> clientCbRoleQueryProvider) {
        return new ClientSecretWiring_Factory(clientMutationsProvider, clientQueryProvider, clientCbRoleQueryProvider);
    }

    public static ClientSecretWiring newInstance(ClientMutations clientMutations, ClientQuery clientQuery, ClientCbRoleQuery clientCbRoleQuery) {
        return new ClientSecretWiring(clientMutations, clientQuery, clientCbRoleQuery);
    }
}

