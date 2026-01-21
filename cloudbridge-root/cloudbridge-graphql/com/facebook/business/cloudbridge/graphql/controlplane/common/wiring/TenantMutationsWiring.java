/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.EventEnrichmentMutation
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.FBLoginIDFlagMutation
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateDomainFilterMutation
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateEventFilterMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.wiring;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.EventEnrichmentMutation;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.FBLoginIDFlagMutation;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateDomainFilterMutation;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateEventFilterMutation;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import java.time.Instant;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/common/wiring/TenantMutationsWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "platformTenantMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations;", "updateEventFilter", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/UpdateEventFilterMutation;", "updateDomainFilter", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/UpdateDomainFilterMutation;", "updateEventEnrichment", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/EventEnrichmentMutation;", "updateFBLoginIDFlag", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/FBLoginIDFlagMutation;", "(Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/UpdateEventFilterMutation;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/UpdateDomainFilterMutation;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/EventEnrichmentMutation;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/FBLoginIDFlagMutation;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "wirePlatformFetchers", "typeWiringBuilder", "Lgraphql/schema/idl/TypeRuntimeWiring$Builder;", "wireProductFetchers", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class TenantMutationsWiring
implements GraphQLWiring {
    @NotNull
    private final TenantMutations platformTenantMutations;
    @NotNull
    private final UpdateEventFilterMutation updateEventFilter;
    @NotNull
    private final UpdateDomainFilterMutation updateDomainFilter;
    @NotNull
    private final EventEnrichmentMutation updateEventEnrichment;
    @NotNull
    private final FBLoginIDFlagMutation updateFBLoginIDFlag;

    @Inject
    public TenantMutationsWiring(@NotNull TenantMutations platformTenantMutations, @NotNull UpdateEventFilterMutation updateEventFilter, @NotNull UpdateDomainFilterMutation updateDomainFilter, @NotNull EventEnrichmentMutation updateEventEnrichment, @NotNull FBLoginIDFlagMutation updateFBLoginIDFlag) {
        Intrinsics.checkNotNullParameter((Object)platformTenantMutations, (String)"platformTenantMutations");
        Intrinsics.checkNotNullParameter((Object)updateEventFilter, (String)"updateEventFilter");
        Intrinsics.checkNotNullParameter((Object)updateDomainFilter, (String)"updateDomainFilter");
        Intrinsics.checkNotNullParameter((Object)updateEventEnrichment, (String)"updateEventEnrichment");
        Intrinsics.checkNotNullParameter((Object)updateFBLoginIDFlag, (String)"updateFBLoginIDFlag");
        this.platformTenantMutations = platformTenantMutations;
        this.updateEventFilter = updateEventFilter;
        this.updateDomainFilter = updateDomainFilter;
        this.updateEventEnrichment = updateEventEnrichment;
        this.updateFBLoginIDFlag = updateFBLoginIDFlag;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("TenantMutations", arg_0 -> TenantMutationsWiring.configure$lambda$0(this, arg_0));
    }

    private final void wirePlatformFetchers(TypeRuntimeWiring.Builder typeWiringBuilder) {
        typeWiringBuilder.dataFetcher("createTenant", this.platformTenantMutations.createTenant()).dataFetcher("updateTenant", this.platformTenantMutations.updateTenant()).dataFetcher("updateTenantStatus", this.platformTenantMutations.updateTenantStatus()).dataFetcher("deleteTenant", this.platformTenantMutations.deleteTenant());
    }

    private final void wireProductFetchers(TypeRuntimeWiring.Builder typeWiringBuilder) {
        typeWiringBuilder.dataFetcher("updateEventFilter", (DataFetcher)this.updateEventFilter).dataFetcher("updateDomainFilter", (DataFetcher)this.updateDomainFilter).dataFetcher("signalMutations", TenantMutationsWiring::wireProductFetchers$lambda$1).dataFetcher("updateEventEnrichment", (DataFetcher)this.updateEventEnrichment).dataFetcher("updateFBLoginIDFlag", (DataFetcher)this.updateFBLoginIDFlag).dataFetcher("dataSourceMutations", TenantMutationsWiring::wireProductFetchers$lambda$2).dataFetcher("dataPipelineMutations", TenantMutationsWiring::wireProductFetchers$lambda$3).dataFetcher("ahSdkDataSourceConfigMutations", TenantMutationsWiring::wireProductFetchers$lambda$4).dataFetcher("dataDestinationMutations", TenantMutationsWiring::wireProductFetchers$lambda$5).dataFetcher("audienceMutations", TenantMutationsWiring::wireProductFetchers$lambda$6).dataFetcher("testEventsMutations", TenantMutationsWiring::wireProductFetchers$lambda$7).dataFetcher("metricMutations", TenantMutationsWiring::wireProductFetchers$lambda$8).dataFetcher("diagnostic", TenantMutationsWiring::wireProductFetchers$lambda$9).dataFetcher("customEventMappingMutations", TenantMutationsWiring::wireProductFetchers$lambda$10);
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(TenantMutationsWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        Intrinsics.checkNotNull((Object)typeWiring);
        this$0.wireProductFetchers(typeWiring);
        this$0.wirePlatformFetchers(typeWiring);
        return typeWiring;
    }

    private static final Object wireProductFetchers$lambda$1(DataFetchingEnvironment it) {
        it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
        return it.getGraphQlContext().put((Object)"queryTimestamp", (Object)Instant.now().getEpochSecond());
    }

    private static final Object wireProductFetchers$lambda$2(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$3(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$4(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$5(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$6(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$7(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$8(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$9(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }

    private static final Object wireProductFetchers$lambda$10(DataFetchingEnvironment it) {
        return it.getGraphQlContext().put((Object)"tenantId", it.getGraphQlContext().get((Object)"tenantId"));
    }
}

