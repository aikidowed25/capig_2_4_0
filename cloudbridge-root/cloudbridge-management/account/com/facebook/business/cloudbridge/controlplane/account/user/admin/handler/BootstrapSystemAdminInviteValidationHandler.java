/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.user.admin.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminInviteValidationHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminInviteValidationHandlerKt;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/handler/BootstrapSystemAdminInviteValidationHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "bootstrapSystemAdminService", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class BootstrapSystemAdminInviteValidationHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final BootstrapSystemAdminService bootstrapSystemAdminService;

    public BootstrapSystemAdminInviteValidationHandler(@NotNull BootstrapSystemAdminService bootstrapSystemAdminService) {
        Intrinsics.checkNotNullParameter((Object)bootstrapSystemAdminService, (String)"bootstrapSystemAdminService");
        this.bootstrapSystemAdminService = bootstrapSystemAdminService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminInviteValidationHandler this$0;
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
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = body = ctx.body().asJsonObject();
                token = v0 != null ? v0.getString("token") : null;
                var5_8 = token;
                if (var5_8 == null || StringsKt.isBlank((CharSequence)var5_8) != false) {
                    BootstrapSystemAdminInviteValidationHandlerKt.access$getLogger$p().error((Function0)handleCoro.2.INSTANCE);
                    ctx.fail(HttpResponseStatus.BAD_REQUEST.code());
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = ctx;
                $continuation.label = 1;
                v1 = this.bootstrapSystemAdminService.verifyInvite(token, (Continuation<? super Boolean>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl29:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    BootstrapSystemAdminInviteValidationHandlerKt.access$getLogger$p().error((Function0)handleCoro.3.INSTANCE);
                    ctx.fail(HttpResponseStatus.UNAUTHORIZED.code());
                    return Unit.INSTANCE;
                }
                ctx.response().end();
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

