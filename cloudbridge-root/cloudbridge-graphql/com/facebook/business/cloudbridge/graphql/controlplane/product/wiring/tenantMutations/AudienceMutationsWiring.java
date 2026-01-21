/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceConsumerMutations
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceConsumerMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/AudienceMutationsWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "audienceMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceMutations;", "audienceConsumerMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceConsumerMutations;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceMutations;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AudienceConsumerMutations;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class AudienceMutationsWiring
implements GraphQLWiring {
    @NotNull
    private final AudienceMutations audienceMutations;
    @NotNull
    private final AudienceConsumerMutations audienceConsumerMutations;

    @Inject
    public AudienceMutationsWiring(@NotNull AudienceMutations audienceMutations, @NotNull AudienceConsumerMutations audienceConsumerMutations) {
        Intrinsics.checkNotNullParameter((Object)audienceMutations, (String)"audienceMutations");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerMutations, (String)"audienceConsumerMutations");
        this.audienceMutations = audienceMutations;
        this.audienceConsumerMutations = audienceConsumerMutations;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("AudienceMutations", arg_0 -> AudienceMutationsWiring.configure$lambda$0(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(AudienceMutationsWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        typeWiring.dataFetcher("createAudience", this$0.audienceMutations.createAudience());
        typeWiring.dataFetcher("updateAudience", this$0.audienceMutations.updateAudience());
        typeWiring.dataFetcher("deleteAudience", this$0.audienceMutations.deleteAudience());
        typeWiring.dataFetcher("downloadAudience", this$0.audienceMutations.downloadAudience());
        typeWiring.dataFetcher("createAudienceConsumer", this$0.audienceConsumerMutations.createAudienceConsumer());
        typeWiring.dataFetcher("deleteAudienceConsumer", this$0.audienceConsumerMutations.deleteAudienceConsumer());
        typeWiring.dataFetcher("updateAudienceConsumerMetaConfig", this$0.audienceConsumerMutations.updateAudienceConsumerMetaConfig());
        typeWiring.dataFetcher("updateAudienceConsumerCustomConfig", this$0.audienceConsumerMutations.updateAudienceConsumerCustomConfig());
        typeWiring.dataFetcher("triggerAudiencePush", this$0.audienceConsumerMutations.triggerAudiencePush());
        typeWiring.dataFetcher("testAudienceConsumerConnection", this$0.audienceConsumerMutations.testAudienceConsumerConnection());
        return typeWiring.dataFetcher("validateSchema", this$0.audienceConsumerMutations.validateSchema());
    }
}

