/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetMigrationTenantsQuery;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetMigrationTenantsQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "infraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantMigrationStatusDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GetMigrationTenantsQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final InfraMigrationService infraMigrationService;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthManager;

    @Inject
    public GetMigrationTenantsQuery(@NotNull CloudBridgeScopes scopes, @NotNull InfraMigrationService infraMigrationService, @NotNull DataMigrationAuthManager dataMigrationAuthManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)infraMigrationService, (String)"infraMigrationService");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        this.scopes = scopes;
        this.infraMigrationService = infraMigrationService;
        this.dataMigrationAuthManager = dataMigrationAuthManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<ConnectionDTO<TenantMigrationStatusDTO>>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ConnectionDTO<TenantMigrationStatusDTO>>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ GetMigrationTenantsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArguments();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getArguments(...)");
                        paginationInput = PaginationInput.Companion.fromMap(v0);
                        migrationId = (String)env.getArguments().get("migrationId");
                        v1 = GetMigrationTenantsQuery.access$getDataMigrationAuthManager$p(this.this$0);
                        v2 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        v3 = migrationId;
                        Intrinsics.checkNotNull((Object)v3);
                        this.L$0 = paginationInput;
                        this.L$1 = migrationId;
                        this.label = 1;
                        v4 = v1.canUserAdminMigration(v2, v3, (Continuation)this);
                        if (v4 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl26
                    }
                    case 1: {
                        migrationId = (String)this.L$1;
                        paginationInput = (PaginationInput)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl26:
                        // 2 sources

                        if (!((Boolean)v4).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to the get migration status", null, 2, null);
                        }
                        this.L$0 = paginationInput;
                        this.L$1 = null;
                        this.label = 2;
                        v5 = GetMigrationTenantsQuery.access$getInfraMigrationService$p(this.this$0).getMigrationTenantStatuses(migrationId, paginationInput.getFirst(), paginationInput.getAfter(), (Continuation<? super EntityPage<TenantMigrationStatusDTO>>)((Continuation)this));
                        if (v5 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl39
                    }
                    case 2: {
                        paginationInput = (PaginationInput)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl39:
                        // 2 sources

                        tenantsPage = (EntityPage)v5;
                        return ConnectionDTO.Companion.fromEntityPage(tenantsPage, (Function1)get.1.INSTANCE, paginationInput.getAfter());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ConnectionDTO<TenantMigrationStatusDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataMigrationAuthManager access$getDataMigrationAuthManager$p(GetMigrationTenantsQuery $this) {
        return $this.dataMigrationAuthManager;
    }

    public static final /* synthetic */ InfraMigrationService access$getInfraMigrationService$p(GetMigrationTenantsQuery $this) {
        return $this.infraMigrationService;
    }
}

