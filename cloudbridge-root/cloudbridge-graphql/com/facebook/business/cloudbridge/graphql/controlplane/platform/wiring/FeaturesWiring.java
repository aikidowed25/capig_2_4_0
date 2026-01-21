/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.query.CapigDeprecationQueries
 *  com.facebook.business.cloudbridge.config.features.query.SignalsGatewayQuery
 *  graphql.schema.DataFetcher
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.config.features.query.CapigDeprecationQueries;
import com.facebook.business.cloudbridge.config.features.query.SignalsGatewayQuery;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import graphql.schema.DataFetcher;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/FeaturesWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "signalsGatewayQuery", "Lcom/facebook/business/cloudbridge/config/features/query/SignalsGatewayQuery;", "capigDeprecationQueries", "Lcom/facebook/business/cloudbridge/config/features/query/CapigDeprecationQueries;", "(Lcom/facebook/business/cloudbridge/config/features/query/SignalsGatewayQuery;Lcom/facebook/business/cloudbridge/config/features/query/CapigDeprecationQueries;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class FeaturesWiring
implements GraphQLWiring {
    @NotNull
    private final SignalsGatewayQuery signalsGatewayQuery;
    @NotNull
    private final CapigDeprecationQueries capigDeprecationQueries;

    @Inject
    public FeaturesWiring(@NotNull SignalsGatewayQuery signalsGatewayQuery, @NotNull CapigDeprecationQueries capigDeprecationQueries) {
        Intrinsics.checkNotNullParameter((Object)signalsGatewayQuery, (String)"signalsGatewayQuery");
        Intrinsics.checkNotNullParameter((Object)capigDeprecationQueries, (String)"capigDeprecationQueries");
        this.signalsGatewayQuery = signalsGatewayQuery;
        this.capigDeprecationQueries = capigDeprecationQueries;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("FeatureQueries", arg_0 -> FeaturesWiring.configure$lambda$0(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(FeaturesWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        typeWiring.dataFetcher("isSignalsGateway", (DataFetcher)this$0.signalsGatewayQuery);
        typeWiring.dataFetcher("isCapigDeprecationEnabled", this$0.capigDeprecationQueries.isCapigDeprecationEnabled());
        return typeWiring.dataFetcher("isCapigDeprecated", this$0.capigDeprecationQueries.isCapigDeprecationEnabled());
    }
}

