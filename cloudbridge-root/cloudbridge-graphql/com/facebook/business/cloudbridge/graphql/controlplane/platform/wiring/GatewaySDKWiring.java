/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKInstallationResultQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKVersionInfoQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.sgwsdk.SDKMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKInstallationResultQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKVersionInfoQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.sgwsdk.SDKMutations;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/GatewaySDKWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "versionQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/sgwsdk/SDKVersionInfoQuery;", "installationResultQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/sgwsdk/SDKInstallationResultQuery;", "mutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/sgwsdk/SDKMutations;", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/sgwsdk/SDKVersionInfoQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/sgwsdk/SDKInstallationResultQuery;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/sgwsdk/SDKMutations;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class GatewaySDKWiring
implements GraphQLWiring {
    @NotNull
    private final SDKVersionInfoQuery versionQuery;
    @NotNull
    private final SDKInstallationResultQuery installationResultQuery;
    @NotNull
    private final SDKMutations mutations;

    @Inject
    public GatewaySDKWiring(@NotNull SDKVersionInfoQuery versionQuery, @NotNull SDKInstallationResultQuery installationResultQuery, @NotNull SDKMutations mutations) {
        Intrinsics.checkNotNullParameter((Object)versionQuery, (String)"versionQuery");
        Intrinsics.checkNotNullParameter((Object)installationResultQuery, (String)"installationResultQuery");
        Intrinsics.checkNotNullParameter((Object)mutations, (String)"mutations");
        this.versionQuery = versionQuery;
        this.installationResultQuery = installationResultQuery;
        this.mutations = mutations;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("GatewaySDKQueries", arg_0 -> GatewaySDKWiring.configure$lambda$0(this, arg_0)).type("GatewaySDKMutations", arg_0 -> GatewaySDKWiring.configure$lambda$1(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(GatewaySDKWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        typeWiring.dataFetcher("versionInfo", this$0.versionQuery.get());
        return typeWiring.dataFetcher("installationResult", this$0.installationResultQuery.get());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$1(GatewaySDKWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("install", this$0.mutations.install());
    }
}

