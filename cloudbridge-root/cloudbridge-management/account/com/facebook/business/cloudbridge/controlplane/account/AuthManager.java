/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetchingEnvironment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ2\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0012J:\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "isAuthOnPartner", "", "roleAction", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "env", "Lgraphql/schema/DataFetchingEnvironment;", "allowMetaAccess", "", "(Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;Lgraphql/schema/DataFetchingEnvironment;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthOnTenant", "allowPartnerAccess", "(Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;Lgraphql/schema/DataFetchingEnvironment;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tenantId", "", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;Lgraphql/schema/DataFetchingEnvironment;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthOnTenantAdminOrPartnerManage", "(Lgraphql/schema/DataFetchingEnvironment;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AuthManager {
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final TenantDbDao tenantDbDao;

    @Inject
    public AuthManager(@NotNull AuthzEngine authzEngine, @NotNull TenantDbDao tenantDbDao) {
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        this.authzEngine = authzEngine;
        this.tenantDbDao = tenantDbDao;
    }

    @Nullable
    public final Object isAuthOnTenant(@NotNull RoleAction roleAction, @NotNull DataFetchingEnvironment env, boolean allowMetaAccess, boolean allowPartnerAccess, @NotNull Continuation<? super Unit> $completion) {
        String tenantId = TenantHelper.INSTANCE.getTenantIdFromEnv(env);
        Object object = this.isAuthOnTenant(tenantId, roleAction, env, allowMetaAccess, allowPartnerAccess, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object isAuthOnTenant$default(AuthManager authManager, RoleAction roleAction, DataFetchingEnvironment dataFetchingEnvironment, boolean bl, boolean bl2, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            bl2 = false;
        }
        return authManager.isAuthOnTenant(roleAction, dataFetchingEnvironment, bl, bl2, (Continuation<? super Unit>)continuation);
    }

    @Nullable
    public final Object isAuthOnTenant(@NotNull String tenantId, @NotNull RoleAction roleAction, @NotNull DataFetchingEnvironment env, boolean allowMetaAccess, boolean allowPartnerAccess, @NotNull Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(tenantId, this, env, allowPartnerAccess, roleAction, allowMetaAccess, null){
            int label;
            final /* synthetic */ String $tenantId;
            final /* synthetic */ AuthManager this$0;
            final /* synthetic */ DataFetchingEnvironment $env;
            final /* synthetic */ boolean $allowPartnerAccess;
            final /* synthetic */ RoleAction $roleAction;
            final /* synthetic */ boolean $allowMetaAccess;
            {
                this.$tenantId = $tenantId;
                this.this$0 = $receiver;
                this.$env = $env;
                this.$allowPartnerAccess = $allowPartnerAccess;
                this.$roleAction = $roleAction;
                this.$allowMetaAccess = $allowMetaAccess;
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
                        this.label = 1;
                        v0 = TenantHelper.INSTANCE.getActiveTenantFromDB(this.$tenantId, AuthManager.access$getTenantDbDao$p(this.this$0), (Continuation<? super Tenant>)((Continuation)this));
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        tenant = (Tenant)v0;
                        roleStore = new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)this.$env));
                        effectiveAllowPartnerAccess = this.$allowPartnerAccess != false ? this.$allowPartnerAccess : tenant.getCanPartnerManage();
                        v1 = AuthManager.access$getAuthzEngine$p(this.this$0);
                        var5_6 = tenant.getId();
                        Intrinsics.checkNotNullExpressionValue((Object)var5_6, (String)"getId(...)");
                        this.label = 2;
                        v2 = v1.isAuthorizedOnTenant(this.$roleAction, var5_6, roleStore, effectiveAllowPartnerAccess != false, this.$allowMetaAccess, (Continuation<? super Boolean>)((Continuation)this));
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl27
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl27:
                        // 2 sources

                        if (!((Boolean)v2).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized for " + this.$roleAction + " on tenant id " + this.$tenantId, null, 2, null);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object isAuthOnTenant$default(AuthManager authManager, String string, RoleAction roleAction, DataFetchingEnvironment dataFetchingEnvironment, boolean bl, boolean bl2, Continuation continuation, int n, Object object) {
        if ((n & 8) != 0) {
            bl = false;
        }
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        return authManager.isAuthOnTenant(string, roleAction, dataFetchingEnvironment, bl, bl2, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isAuthOnPartner(@NotNull RoleAction var1_1, @NotNull DataFetchingEnvironment var2_2, boolean var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof isAuthOnPartner.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AuthManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isAuthOnPartner(null, null, false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                roleStore = new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env));
                $continuation.L$0 = roleAction;
                $continuation.label = 1;
                v0 = this.authzEngine.isAuthorizedOnPartner(roleAction, roleStore, allowMetaAccess != false, (Continuation<? super Boolean>)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl23
            }
            case 1: {
                roleAction = (RoleAction)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new ForbiddenSGException("User is not authorized for partner " + roleAction, null, 2, null);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object isAuthOnPartner$default(AuthManager authManager, RoleAction roleAction, DataFetchingEnvironment dataFetchingEnvironment, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return authManager.isAuthOnPartner(roleAction, dataFetchingEnvironment, bl, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isAuthOnTenantAdminOrPartnerManage(@NotNull DataFetchingEnvironment var1_1, boolean var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof isAuthOnTenantAdminOrPartnerManage.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AuthManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isAuthOnTenantAdminOrPartnerManage(null, false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = env;
                $continuation.Z$0 = allowMetaAccess;
                $continuation.label = 1;
                v0 = this.isAuthOnPartner(RoleAction.MANAGE, env, allowMetaAccess != false, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var7_6) goto lbl21
lbl20:
                // 1 sources

                return var7_6;
lbl21:
                // 1 sources

                ** GOTO lbl42
            }
            case 1: {
                allowMetaAccess = $continuation.Z$0;
                env = (DataFetchingEnvironment)$continuation.L$1;
                this = (AuthManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
                    ** GOTO lbl42
                }
                catch (ForbiddenSGException var4_7) {
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.label = 2;
                    v1 = AuthManager.isAuthOnTenant$default(this, RoleAction.ADMIN, env, allowMetaAccess != false, false, (Continuation)$continuation, 8, null);
                    if (v1 == var7_6) {
                        return var7_6;
                    }
                    ** GOTO lbl42
                }
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object isAuthOnTenantAdminOrPartnerManage$default(AuthManager authManager, DataFetchingEnvironment dataFetchingEnvironment, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return authManager.isAuthOnTenantAdminOrPartnerManage(dataFetchingEnvironment, bl, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(AuthManager $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ AuthzEngine access$getAuthzEngine$p(AuthManager $this) {
        return $this.authzEngine;
    }
}

