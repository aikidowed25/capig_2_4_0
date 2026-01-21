/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.impl.UserContextInternal
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.mfa;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.mfa.AccountMFAAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.vos.AuthResultVO;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.impl.UserContextInternal;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/mfa/AccountMFAAuthHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "accountService", "Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountMFAAuthHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AccountService accountService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String MFA_CODE_INVALID_MSG = "Invalid MFA code.";
    @NotNull
    private static final String PASSWORD_WRONG_MSG = "The email or password you entered was incorrect. Please try again.";
    @NotNull
    private static final String MISSING_PARAMETERS_MSG = "Required parameters missing.";

    public AccountMFAAuthHandler(@NotNull AccountService accountService) {
        Intrinsics.checkNotNullParameter((Object)accountService, (String)"accountService");
        this.accountService = accountService;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AccountMFAAuthHandler this$0;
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
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                body = ctx.body().asJsonObject();
                v0 /* !! */  = body;
                username = v0 /* !! */  != null && (v0 /* !! */  = v0 /* !! */ .getString("username")) != null ? StringsKt.trim((CharSequence)((CharSequence)v0 /* !! */ )).toString() : null;
                v1 /* !! */  = body;
                password = v1 /* !! */  != null && (v1 /* !! */  = v1 /* !! */ .getString("password")) != null ? StringsKt.trim((CharSequence)((CharSequence)v1 /* !! */ )).toString() : null;
                v2 /* !! */  = body;
                otp = v2 /* !! */  != null && (v2 /* !! */  = v2 /* !! */ .getString("otp")) != null ? StringsKt.trim((CharSequence)((CharSequence)v2 /* !! */ )).toString() : null;
                var7_10 = username;
                if (var7_10 == null || StringsKt.isBlank((CharSequence)var7_10) != false || (var7_10 = (CharSequence)password) == null || StringsKt.isBlank((CharSequence)var7_10) != false || (var7_10 = (CharSequence)otp) == null || StringsKt.isBlank((CharSequence)var7_10) != false) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"Required parameters missing."))));
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = ctx;
                $continuation.L$1 = username;
                $continuation.label = 1;
                v3 = this.accountService.authenticate(username, password, otp, (Continuation<? super AuthResultVO>)$continuation);
                if (v3 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                username = (String)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl36:
                // 2 sources

                if ((authResult = (AuthResultVO)v3) instanceof AuthResultVO.Success) {
                    v4 = ctx.userContext();
                    Intrinsics.checkNotNull((Object)v4, (String)"null cannot be cast to non-null type io.vertx.ext.web.impl.UserContextInternal");
                    ((UserContextInternal)v4).setUser(((AuthResultVO.Success)authResult).getUser());
                    v5 = ctx.session();
                    if (v5 != null) {
                        v5.regenerateId();
                    }
                    ctx.next();
                } else if (authResult instanceof AuthResultVO.MfaCodeInvalid) {
                    v6 = ctx.response().setStatusCode(HttpResponseStatus.UNAUTHORIZED.code());
                    v7 = ((AuthResultVO.MfaCodeInvalid)authResult).getMsg();
                    if (v7 == null) {
                        v7 = "Invalid MFA code.";
                    }
                    v6.end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)v7))));
                } else if (Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.IncorrectCredentials.INSTANCE) != false ? true : Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.UserNotFound.INSTANCE)) {
                    ctx.response().setStatusCode(HttpResponseStatus.UNAUTHORIZED.code()).end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"The email or password you entered was incorrect. Please try again."))));
                } else {
                    AccountMFAAuthHandler.logger.error("Unhandled authentication case for user: " + username);
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"Internal server error."))));
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/mfa/AccountMFAAuthHandler$Companion;", "", "()V", "MFA_CODE_INVALID_MSG", "", "MISSING_PARAMETERS_MSG", "PASSWORD_WRONG_MSG", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

