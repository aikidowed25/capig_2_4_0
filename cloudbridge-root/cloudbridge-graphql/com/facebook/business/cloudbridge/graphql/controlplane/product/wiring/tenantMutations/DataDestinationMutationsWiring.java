/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/DataDestinationMutationsWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "dataDestinationMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataDestinationMutations;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataDestinationMutations;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class DataDestinationMutationsWiring
implements GraphQLWiring {
    @NotNull
    private final DataDestinationMutations dataDestinationMutations;

    @Inject
    public DataDestinationMutationsWiring(@NotNull DataDestinationMutations dataDestinationMutations) {
        Intrinsics.checkNotNullParameter((Object)dataDestinationMutations, (String)"dataDestinationMutations");
        this.dataDestinationMutations = dataDestinationMutations;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("DataDestinationMutations", arg_0 -> DataDestinationMutationsWiring.configure$lambda$0(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(DataDestinationMutationsWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        typeWiring.dataFetcher("createDataDestination", this$0.dataDestinationMutations.createDataDestinationHandler());
        typeWiring.dataFetcher("updateDataDestinationCapiConfig", this$0.dataDestinationMutations.updateDataDestinationCapiConfigHandler());
        typeWiring.dataFetcher("updateDataDestinationHttpConfig", this$0.dataDestinationMutations.updateDataDestinationHttpConfigHandler());
        typeWiring.dataFetcher("updateDataDestinationAudienceStorageConfig", this$0.dataDestinationMutations.updateDataDestinationAudienceStorageConfigHandler());
        typeWiring.dataFetcher("updateDataDestination", this$0.dataDestinationMutations.updateDataDestinationHandler());
        typeWiring.dataFetcher("deleteDataDestination", this$0.dataDestinationMutations.deleteDataDestinationHandler());
        typeWiring.dataFetcher("testHttpDataDestinationConnection", DataDestinationMutations.testHttpDataDestinationConnectionHandler$default((DataDestinationMutations)this$0.dataDestinationMutations, (long)0L, (int)1, null));
        typeWiring.dataFetcher("validateHttpSchema", this$0.dataDestinationMutations.validateHttpSchemaHandler());
        typeWiring.dataFetcher("createDataDestinationFromExistingDestination", this$0.dataDestinationMutations.createDataDestinationFromExistingDestinationHandler());
        typeWiring.dataFetcher("connectDataDestinationToPipeline", this$0.dataDestinationMutations.connectDataDestinationToPipelineHandler());
        return typeWiring.dataFetcher("disconnectDataDestinationFromPipeline", this$0.dataDestinationMutations.disconnectDataDestinationFromPipeline());
    }
}

