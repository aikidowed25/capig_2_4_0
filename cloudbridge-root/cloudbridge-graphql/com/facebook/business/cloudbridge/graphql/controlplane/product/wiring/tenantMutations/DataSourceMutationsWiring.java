/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AHSDKDataSourceConfigMutations
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataSourceMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AHSDKDataSourceConfigMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataSourceMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/DataSourceMutationsWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "dataSourceMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataSourceMutations;", "ahSDKDataSourceConfigMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AHSDKDataSourceConfigMutations;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataSourceMutations;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AHSDKDataSourceConfigMutations;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class DataSourceMutationsWiring
implements GraphQLWiring {
    @NotNull
    private final DataSourceMutations dataSourceMutations;
    @NotNull
    private final AHSDKDataSourceConfigMutations ahSDKDataSourceConfigMutations;

    @Inject
    public DataSourceMutationsWiring(@NotNull DataSourceMutations dataSourceMutations, @NotNull AHSDKDataSourceConfigMutations ahSDKDataSourceConfigMutations) {
        Intrinsics.checkNotNullParameter((Object)dataSourceMutations, (String)"dataSourceMutations");
        Intrinsics.checkNotNullParameter((Object)ahSDKDataSourceConfigMutations, (String)"ahSDKDataSourceConfigMutations");
        this.dataSourceMutations = dataSourceMutations;
        this.ahSDKDataSourceConfigMutations = ahSDKDataSourceConfigMutations;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("DataSourceMutations", arg_0 -> DataSourceMutationsWiring.configure$lambda$0(this, arg_0)).type("AHSDKDataSourceConfigMutations", arg_0 -> DataSourceMutationsWiring.configure$lambda$1(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(DataSourceMutationsWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("createDataSourceForPipeline", this$0.dataSourceMutations.createDataSourceForPipelineHandler()).dataFetcher("updateDataSource", this$0.dataSourceMutations.updateDataSourceHandler()).dataFetcher("updateRateLimitQps", this$0.dataSourceMutations.updateRateLimitQpsHandler()).dataFetcher("deleteRateLimitQps", this$0.dataSourceMutations.deleteRateLimitQpsHandler()).dataFetcher("createGatewayPixelHeaderCode", this$0.dataSourceMutations.createGatewayPixelHeaderCodeHandler()).dataFetcher("deleteDataSource", this$0.dataSourceMutations.deleteDataSourceHandler()).dataFetcher("updateGatewayPixelConfig", this$0.dataSourceMutations.updateGatewayPixelConfigHandler()).dataFetcher("updateConfigFromMetaPixel", this$0.dataSourceMutations.updateConfigFromMetaPixel()).dataFetcher("updateESTRulesFromMetaPixel", this$0.dataSourceMutations.updateESTRulesFromMetaPixel()).dataFetcher("updateGatewayWhatsAppConfigForSource", this$0.dataSourceMutations.updateGatewayWhatsAppConfigForSourceHandler()).dataFetcher("updateGatewayWebhookConfigForSource", this$0.dataSourceMutations.updateGatewayWebhookConfigForSourceHandler()).dataFetcher("validateWebhookSchema", this$0.dataSourceMutations.validateWebhookSchemaHandler()).dataFetcher("updateGatewayPixelSideLoading", this$0.dataSourceMutations.updateGatewayPixelSideLoadingHandler()).dataFetcher("migrateMetaCAPIPipelineToAHP", this$0.dataSourceMutations.migrateMetaCAPIPipelineToAHPHandler()).dataFetcher("updateSGWOBInfoForAHPPixel", this$0.dataSourceMutations.updateSGWOBInfoForAHPPixelHandler());
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$1(DataSourceMutationsWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("updateAHSDKConfigForSource", this$0.ahSDKDataSourceConfigMutations.updateAHSDKConfigForSourceHandler());
    }
}

