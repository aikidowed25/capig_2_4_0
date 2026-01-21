/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.BudgetService$DefaultImpls
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.user.admin.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminCreationHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminCreationHandlerKt;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/handler/BootstrapSystemAdminCreationHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "bootstrapSystemAdminService", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "budgetService", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "costService", "Lcom/facebook/business/cloudbridge/budget/CostService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;Lcom/facebook/business/cloudbridge/budget/BudgetService;Lcom/facebook/business/cloudbridge/budget/CostService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBootstrapSystemAdminCreationHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BootstrapSystemAdminCreationHandler.kt\ncom/facebook/business/cloudbridge/controlplane/account/user/admin/handler/BootstrapSystemAdminCreationHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class BootstrapSystemAdminCreationHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final BootstrapSystemAdminService bootstrapSystemAdminService;
    @NotNull
    private final BudgetService budgetService;
    @NotNull
    private final CostService costService;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    public BootstrapSystemAdminCreationHandler(@NotNull BootstrapSystemAdminService bootstrapSystemAdminService, @NotNull BudgetService budgetService, @NotNull CostService costService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)bootstrapSystemAdminService, (String)"bootstrapSystemAdminService");
        Intrinsics.checkNotNullParameter((Object)budgetService, (String)"budgetService");
        Intrinsics.checkNotNullParameter((Object)costService, (String)"costService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.bootstrapSystemAdminService = bootstrapSystemAdminService;
        this.budgetService = budgetService;
        this.costService = costService;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminCreationHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = body = ctx.body().asJsonObject();
                username = v0 != null ? v0.getString("username") : null;
                v1 = body;
                password = v1 != null ? v1.getString("password") : null;
                v2 = body;
                token = v2 != null ? v2.getString("token") : null;
                var7_10 /* !! */  = username;
                if (var7_10 /* !! */  == null || StringsKt.isBlank((CharSequence)var7_10 /* !! */ ) != false || (var7_10 /* !! */  = (CharSequence)password) == null || StringsKt.isBlank((CharSequence)var7_10 /* !! */ ) != false || (var7_10 /* !! */  = (CharSequence)token) == null || StringsKt.isBlank((CharSequence)var7_10 /* !! */ ) != false) {
                    BootstrapSystemAdminCreationHandlerKt.access$getLogger$p().error((Function0)handleCoro.2.INSTANCE);
                    ctx.fail(HttpResponseStatus.BAD_REQUEST.code());
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.label = 1;
                v3 = this.bootstrapSystemAdminService.verifyInvite(token, (Continuation<? super Boolean>)$continuation);
                if (v3 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl39
            }
            case 1: {
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (BootstrapSystemAdminCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl39:
                // 2 sources

                if (!((Boolean)v3).booleanValue()) {
                    BootstrapSystemAdminCreationHandlerKt.access$getLogger$p().error((Function0)handleCoro.3.INSTANCE);
                    ctx.fail(HttpResponseStatus.UNAUTHORIZED.code());
                    return Unit.INSTANCE;
                }
                var7_10 /* !! */  = this;
                $this$handleCoro_u24lambda_u240 /* !! */  = var7_10 /* !! */ ;
                $i$a$-runCatching-BootstrapSystemAdminCreationHandler$handleCoro$4 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = username;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v4 = $this$handleCoro_u24lambda_u240 /* !! */ .bootstrapSystemAdminService.create(username, password, (Continuation<? super User>)$continuation);
                ** if (v4 != var12_5) goto lbl57
lbl56:
                // 1 sources

                return var12_5;
lbl57:
                // 1 sources

                ** GOTO lbl67
            }
            case 2: {
                $i$a$-runCatching-BootstrapSystemAdminCreationHandler$handleCoro$4 = false;
                username = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (BootstrapSystemAdminCreationHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl67:
                    // 2 sources

                    $this$handleCoro_u24lambda_u240 /* !! */  = Result.constructor-impl((Object)((User)v4));
                }
                catch (Throwable $i$a$-runCatching-BootstrapSystemAdminCreationHandler$handleCoro$4) {
                    $this$handleCoro_u24lambda_u240 /* !! */  = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-BootstrapSystemAdminCreationHandler$handleCoro$4));
                }
                var7_10 /* !! */  = $this$handleCoro_u24lambda_u240 /* !! */ ;
                v5 = Result.exceptionOrNull-impl((Object)var7_10 /* !! */ );
                if (v5 != null) {
                    it = v5;
                    $i$a$-getOrElse-BootstrapSystemAdminCreationHandler$handleCoro$5 = false;
                    BootstrapSystemAdminCreationHandlerKt.access$getLogger$p().error(it, (Function0)handleCoro.5.1.INSTANCE);
                    ctx.fail(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
                    return Unit.INSTANCE;
                }
                if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER) ** GOTO lbl116
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v6 = BudgetService.DefaultImpls.createBudget$default((BudgetService)this.budgetService, (String)username, null, (Continuation)$continuation, (int)2, null);
                ** if (v6 != var12_5) goto lbl91
lbl90:
                // 1 sources

                return var12_5;
lbl91:
                // 1 sources

                ** GOTO lbl99
            }
            case 3: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (BootstrapSystemAdminCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl99:
                // 2 sources

                BootstrapSystemAdminCreationHandlerKt.access$getLogger$p().info((Function0)handleCoro.6.INSTANCE);
                $continuation.L$0 = ctx;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v7 = this.costService.enableCostMonitoring((Continuation)$continuation);
                ** if (v7 != var12_5) goto lbl106
lbl105:
                // 1 sources

                return var12_5;
lbl106:
                // 1 sources

                ** GOTO lbl116
            }
            case 4: {
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
                }
                catch (Exception e) {
                    BootstrapSystemAdminCreationHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to create initial AWS Budget: " + this.$e.getMessage();
                        }
                    });
                }
lbl116:
                // 4 sources

                ctx.response().end();
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

