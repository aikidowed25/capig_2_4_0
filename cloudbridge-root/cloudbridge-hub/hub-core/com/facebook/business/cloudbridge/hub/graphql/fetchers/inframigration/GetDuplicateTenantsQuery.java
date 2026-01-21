/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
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

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.GetDuplicateTenantsResultDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetDuplicateTenantsQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "infraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/GetDuplicateTenantsResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GetDuplicateTenantsQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final InfraTenantPreMigrationService infraTenantPreMigrationService;

    @Inject
    public GetDuplicateTenantsQuery(@NotNull CloudBridgeScopes scopes, @NotNull InfraTenantPreMigrationService infraTenantPreMigrationService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)infraTenantPreMigrationService, (String)"infraTenantPreMigrationService");
        this.scopes = scopes;
        this.infraTenantPreMigrationService = infraTenantPreMigrationService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<GetDuplicateTenantsResultDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GetDuplicateTenantsResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ GetDuplicateTenantsQuery this$0;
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
                        this.label = 1;
                        v1 = GetDuplicateTenantsQuery.access$getInfraTenantPreMigrationService$p(this.this$0).fetchDuplicateTenants(migrationId, (Continuation<? super List<Tenant>>)((Continuation)this));
                        if (v1 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl20
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl20:
                        // 2 sources

                        duplicateTenants = (List)v1;
                        $this$map$iv = duplicateTenants;
                        $i$f$map = false;
                        var8_9 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var13_14 = (Tenant)item$iv$iv;
                            var15_16 = destination$iv$iv;
                            $i$a$-map-GetDuplicateTenantsQuery$get$1$1 = false;
                            var15_16.add(new TenantDTO(tenant.getId(), tenant.getName(), tenant.getStatus().status, tenant.getCanPartnerManage(), null, null, null, false, false, false, 1008, null));
                        }
                        var16_17 = (List)destination$iv$iv;
                        return new GetDuplicateTenantsResultDTO(var16_17);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GetDuplicateTenantsResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ InfraTenantPreMigrationService access$getInfraTenantPreMigrationService$p(GetDuplicateTenantsQuery $this) {
        return $this.infraTenantPreMigrationService;
    }
}

