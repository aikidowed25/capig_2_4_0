/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientCbRoleQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.client.ClientMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientCbRoleQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.client.ClientQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.client.ClientMutations;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ClientSecretWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "clientMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/client/ClientMutations;", "clientQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/client/ClientQuery;", "clientCbRoleQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/client/ClientCbRoleQuery;", "(Lcom/facebook/business/cloudbridge/hub/graphql/mutators/client/ClientMutations;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/client/ClientQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/client/ClientCbRoleQuery;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class ClientSecretWiring
implements GraphQLWiring {
    @NotNull
    private final ClientMutations clientMutations;
    @NotNull
    private final ClientQuery clientQuery;
    @NotNull
    private final ClientCbRoleQuery clientCbRoleQuery;

    @Inject
    public ClientSecretWiring(@NotNull ClientMutations clientMutations, @NotNull ClientQuery clientQuery, @NotNull ClientCbRoleQuery clientCbRoleQuery) {
        Intrinsics.checkNotNullParameter((Object)clientMutations, (String)"clientMutations");
        Intrinsics.checkNotNullParameter((Object)clientQuery, (String)"clientQuery");
        Intrinsics.checkNotNullParameter((Object)clientCbRoleQuery, (String)"clientCbRoleQuery");
        this.clientMutations = clientMutations;
        this.clientQuery = clientQuery;
        this.clientCbRoleQuery = clientCbRoleQuery;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("ClientSecretMutations", arg_0 -> ClientSecretWiring.configure$lambda$0(this, arg_0)).type("ClientSecretQuery", arg_0 -> ClientSecretWiring.configure$lambda$1(this, arg_0)).type("ClientCbRolesQuery", arg_0 -> ClientSecretWiring.configure$lambda$2(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(ClientSecretWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("generateClientSecret", this$0.clientMutations.generateNewClient()).dataFetcher("regenerateClientSecret", this$0.clientMutations.regenerateClientSecret()).dataFetcher("revokeClientSecret", this$0.clientMutations.deleteClient());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$1(ClientSecretWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("getClients", this$0.clientQuery.getAllClients());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$2(ClientSecretWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("getRoles", this$0.clientCbRoleQuery.get());
    }
}

