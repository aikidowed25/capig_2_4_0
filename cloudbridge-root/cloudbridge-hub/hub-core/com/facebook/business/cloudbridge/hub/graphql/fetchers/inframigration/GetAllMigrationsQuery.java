/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.auth.User
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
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
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllMigrationsQuery;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetAllMigrationsQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "infraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "dataMigrationAuthService", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InfraMigrationStatusDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GetAllMigrationsQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final InfraMigrationService infraMigrationService;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthService;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final UserManager userManager;

    @Inject
    public GetAllMigrationsQuery(@NotNull CloudBridgeScopes scopes, @NotNull InfraMigrationService infraMigrationService, @NotNull DataMigrationAuthManager dataMigrationAuthService, @NotNull TenantManager tenantManager, @NotNull UserManager userManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)infraMigrationService, (String)"infraMigrationService");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthService, (String)"dataMigrationAuthService");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        this.scopes = scopes;
        this.infraMigrationService = infraMigrationService;
        this.dataMigrationAuthService = dataMigrationAuthService;
        this.tenantManager = tenantManager;
        this.userManager = userManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<ConnectionDTO<InfraMigrationStatusDTO>>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ConnectionDTO<InfraMigrationStatusDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ GetAllMigrationsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var21_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = GetAllMigrationsQuery.access$getDataMigrationAuthService$p(this.this$0).isAgencyUser(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
                        if (v0 == var21_2) {
                            return var21_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        isPartnerUser = (Boolean)v0;
                        v1 = env.getArguments();
                        Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getArguments(...)");
                        paginationInput = PaginationInput.Companion.fromMap(v1);
                        if (!isPartnerUser) break;
                        this.L$0 = paginationInput;
                        this.label = 2;
                        v2 = InfraMigrationService.DefaultImpls.getAllMigrations$default(GetAllMigrationsQuery.access$getInfraMigrationService$p(this.this$0), paginationInput.getFirst(), paginationInput.getAfter(), false, null, (Continuation)this, 12, null);
                        if (v2 == var21_2) {
                            return var21_2;
                        }
                        ** GOTO lbl31
                    }
                    case 2: {
                        paginationInput = (PaginationInput)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl31:
                        // 2 sources

                        v3 = (EntityPage)v2;
                        ** GOTO lbl82
                    }
                }
                ctxUser = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).user();
                Intrinsics.checkNotNull((Object)ctxUser);
                userName = UserUtilKt.getUserName((io.vertx.ext.auth.User)ctxUser);
                this.L$0 = paginationInput;
                this.label = 3;
                v4 = GetAllMigrationsQuery.access$getUserManager$p(this.this$0).getUser(userName, (Continuation)this);
                if (v4 == var21_2) {
                    return var21_2;
                }
                ** GOTO lbl46
                {
                    case 3: {
                        paginationInput = (PaginationInput)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl46:
                        // 2 sources

                        user = (User)v4;
                        this.L$0 = paginationInput;
                        this.label = 4;
                        v5 = GetAllMigrationsQuery.access$getTenantManager$p(this.this$0).getTenantsForUser(user.getId(), true, (Continuation)this);
                        if (v5 == var21_2) {
                            return var21_2;
                        }
                        ** GOTO lbl57
                    }
                    case 4: {
                        paginationInput = (PaginationInput)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl57:
                        // 2 sources

                        userAdminTenants = (List)v5;
                        $this$map$iv = userAdminTenants;
                        $i$f$map = false;
                        var13_12 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var18_17 = (Tenant)item$iv$iv;
                            var20_19 = destination$iv$iv;
                            $i$a$-map-GetAllMigrationsQuery$get$1$migrationsPage$userAdminTenantIds$1 = false;
                            var20_19.add(it.getId());
                        }
                        userAdminTenantIds = (List)destination$iv$iv;
                        this.L$0 = paginationInput;
                        this.label = 5;
                        v6 = GetAllMigrationsQuery.access$getInfraMigrationService$p(this.this$0).getAllMigrations(null, paginationInput.getAfter(), true, userAdminTenantIds, (Continuation<? super EntityPage<InfraMigrationStatusDTO>>)((Continuation)this));
                        if (v6 == var21_2) {
                            return var21_2;
                        }
                        ** GOTO lbl81
                    }
                    case 5: {
                        paginationInput = (PaginationInput)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl81:
                        // 2 sources

                        v3 = (EntityPage)v6;
lbl82:
                        // 2 sources

                        migrationsPage = v3;
                        return ConnectionDTO.Companion.fromEntityPage(migrationsPage, (Function1)get.1.INSTANCE, paginationInput.getAfter());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ConnectionDTO<InfraMigrationStatusDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataMigrationAuthManager access$getDataMigrationAuthService$p(GetAllMigrationsQuery $this) {
        return $this.dataMigrationAuthService;
    }

    public static final /* synthetic */ InfraMigrationService access$getInfraMigrationService$p(GetAllMigrationsQuery $this) {
        return $this.infraMigrationService;
    }

    public static final /* synthetic */ UserManager access$getUserManager$p(GetAllMigrationsQuery $this) {
        return $this.userManager;
    }

    public static final /* synthetic */ TenantManager access$getTenantManager$p(GetAllMigrationsQuery $this) {
        return $this.tenantManager;
    }
}

