/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/inframigration/GetAllTenantQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GetAllTenantQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final UserManager userManager;

    @Inject
    public GetAllTenantQuery(@NotNull CloudBridgeScopes scopes, @NotNull AuthzEngine authzEngine, @NotNull TenantManager tenantManager, @NotNull UserManager userManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        this.scopes = scopes;
        this.authzEngine = authzEngine;
        this.tenantManager = tenantManager;
        this.userManager = userManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<TenantsDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantsDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ GetAllTenantQuery this$0;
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
                        it = (DataFetchingEnvironment)this.L$0;
                        filterWhereUserIsAdmin = (Boolean)it.getArgument("filterWhereUserIsAdmin");
                        this.L$0 = it;
                        this.L$1 = filterWhereUserIsAdmin;
                        this.label = 1;
                        v0 = GetAllTenantQuery.access$getAuthzEngine$p(this.this$0).isAuthorizedOnPartner(RoleAction.ADMIN, (RoleStore)new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)it)), true, (Continuation)this);
                        if (v0 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl19
                    }
                    case 1: {
                        filterWhereUserIsAdmin = (Boolean)this.L$1;
                        it = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl19:
                        // 2 sources

                        if (!(isPartnerUser = ((Boolean)v0).booleanValue())) break;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v1 = GetAllTenantQuery.access$getTenantManager$p(this.this$0).getAllTenant((Continuation)this);
                        if (v1 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl30
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl30:
                        // 2 sources

                        v2 = (List)v1;
                        ** GOTO lbl58
                    }
                }
                var7_6 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)it).user();
                Intrinsics.checkNotNullExpressionValue((Object)var7_6, (String)"user(...)");
                userName = UserUtilKt.getUserName((io.vertx.ext.auth.User)var7_6);
                this.L$0 = filterWhereUserIsAdmin;
                this.L$1 = null;
                this.label = 3;
                v3 = GetAllTenantQuery.access$getUserManager$p(this.this$0).getUser(userName, (Continuation)this);
                if (v3 == var17_2) {
                    return var17_2;
                }
                ** GOTO lbl46
                {
                    case 3: {
                        filterWhereUserIsAdmin = (Boolean)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl46:
                        // 2 sources

                        user = (User)v3;
                        v4 = filterWhereUserIsAdmin;
                        this.L$0 = null;
                        this.label = 4;
                        v5 = GetAllTenantQuery.access$getTenantManager$p(this.this$0).getTenantsForUser(user.getId(), v4 != null ? v4 : false, (Continuation)this);
                        if (v5 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl57
                    }
                    case 4: {
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl57:
                        // 2 sources

                        v2 = (List)v5;
lbl58:
                        // 2 sources

                        tenants = v2;
                        $this$map$iv = tenants;
                        $i$f$map = false;
                        var8_10 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var13_15 = (Tenant)item$iv$iv;
                            var15_17 = destination$iv$iv;
                            $i$a$-map-GetAllTenantQuery$get$1$1 = false;
                            var15_17.add(new TenantDTO(tenant.getId(), tenant.getName(), tenant.getStatus().status, tenant.getCanPartnerManage(), null, null, null, false, false, false, 1008, null));
                        }
                        var16_18 = (List)destination$iv$iv;
                        return new TenantsDTO(var16_18);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantsDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ AuthzEngine access$getAuthzEngine$p(GetAllTenantQuery $this) {
        return $this.authzEngine;
    }

    public static final /* synthetic */ TenantManager access$getTenantManager$p(GetAllTenantQuery $this) {
        return $this.tenantManager;
    }

    public static final /* synthetic */ UserManager access$getUserManager$p(GetAllTenantQuery $this) {
        return $this.userManager;
    }
}

