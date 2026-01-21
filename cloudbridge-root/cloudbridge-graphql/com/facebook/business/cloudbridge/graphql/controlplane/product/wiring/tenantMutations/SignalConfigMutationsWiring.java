/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.SignalConfigMutations
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.SignalConfigMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/SignalConfigMutationsWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "signalConfigMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/SignalConfigMutations;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/SignalConfigMutations;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class SignalConfigMutationsWiring
implements GraphQLWiring {
    @NotNull
    private final SignalConfigMutations signalConfigMutations;

    @Inject
    public SignalConfigMutationsWiring(@NotNull SignalConfigMutations signalConfigMutations) {
        Intrinsics.checkNotNullParameter((Object)signalConfigMutations, (String)"signalConfigMutations");
        this.signalConfigMutations = signalConfigMutations;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("SignalConfigMutations", arg_0 -> SignalConfigMutationsWiring.configure$lambda$0(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(SignalConfigMutationsWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.dataFetcher("applyAutoConfig", this$0.signalConfigMutations.applyAutoConfigHandler()).dataFetcher("updateSignalConfigEventsStatus", this$0.signalConfigMutations.updateSignalConfigEventsStatusHandler()).dataFetcher("updateSignalConfigCapiPublish", this$0.signalConfigMutations.updateSignalConfigCapiPublishHandler()).dataFetcher("setupPixelSignalConfig", this$0.signalConfigMutations.setupPixelSignalConfig()).dataFetcher("deleteDataSource", this$0.signalConfigMutations.deleteDataSource()).dataFetcher("setupMultipleDataSets", this$0.signalConfigMutations.setupMultiplePixels());
    }
}

