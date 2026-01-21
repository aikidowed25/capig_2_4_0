/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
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
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetAllMigratingTenantDataResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.MigratingTenantDataDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetAllMigratingTenantDataQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "infraMigrationJobDetailsService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/GetAllMigratingTenantDataResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GetAllMigratingTenantDataQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthManager;
    @NotNull
    private final InfraMigrationJobDetailsService infraMigrationJobDetailsService;

    @Inject
    public GetAllMigratingTenantDataQuery(@NotNull CloudBridgeScopes scopes, @NotNull DataMigrationAuthManager dataMigrationAuthManager, @NotNull InfraMigrationJobDetailsService infraMigrationJobDetailsService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        Intrinsics.checkNotNullParameter((Object)infraMigrationJobDetailsService, (String)"infraMigrationJobDetailsService");
        this.scopes = scopes;
        this.dataMigrationAuthManager = dataMigrationAuthManager;
        this.infraMigrationJobDetailsService = infraMigrationJobDetailsService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<GetAllMigratingTenantDataResultDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GetAllMigratingTenantDataResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ GetAllMigratingTenantDataQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var17_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputMap = (Map)v0;
                        var5_5 = inputMap.get("migrationId");
                        Intrinsics.checkNotNull(var5_5, (String)"null cannot be cast to non-null type kotlin.String");
                        migrationId = (String)var5_5;
                        this.L$0 = migrationId;
                        this.label = 1;
                        v1 = GetAllMigratingTenantDataQuery.access$getDataMigrationAuthManager$p(this.this$0).canUserAdminMigration(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), migrationId, (Continuation)this);
                        if (v1 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        migrationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl22:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to the fetch tenant migration data", null, 2, null);
                        }
                        this.L$0 = null;
                        this.label = 2;
                        v2 = InfraMigrationJobDetailsService.DefaultImpls.getMigrationTenantStatuses$default(GetAllMigratingTenantDataQuery.access$getInfraMigrationJobDetailsService$p(this.this$0), migrationId, null, null, (Continuation)this, 6, null);
                        if (v2 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl33
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl33:
                        // 2 sources

                        tenantDataList = ((EntityPage)v2).getItems();
                        $this$map$iv = tenantDataList;
                        $i$f$map = false;
                        var8_9 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var13_14 = (TenantMigrationStatusDTO)item$iv$iv;
                            var15_16 = destination$iv$iv;
                            $i$a$-map-GetAllMigratingTenantDataQuery$get$1$1 = false;
                            var15_16.add(new MigratingTenantDataDTO(it.getTenantId(), it.getTenantId(), it.getTenantMigrationStatus().ordinal()));
                        }
                        var16_17 = (List)destination$iv$iv;
                        return new GetAllMigratingTenantDataResultDTO(var16_17);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GetAllMigratingTenantDataResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataMigrationAuthManager access$getDataMigrationAuthManager$p(GetAllMigratingTenantDataQuery $this) {
        return $this.dataMigrationAuthManager;
    }

    public static final /* synthetic */ InfraMigrationJobDetailsService access$getInfraMigrationJobDetailsService$p(GetAllMigratingTenantDataQuery $this) {
        return $this.infraMigrationJobDetailsService;
    }
}

