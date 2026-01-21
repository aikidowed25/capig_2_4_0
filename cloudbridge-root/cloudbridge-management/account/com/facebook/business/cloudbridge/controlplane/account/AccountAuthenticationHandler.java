/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.Session
 *  io.vertx.ext.web.UserContext
 *  io.vertx.ext.web.handler.HttpException
 *  io.vertx.ext.web.impl.UserContextInternal
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.Result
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
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthenticationHandler;
import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.vos.AuthResultVO;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.Session;
import io.vertx.ext.web.UserContext;
import io.vertx.ext.web.handler.HttpException;
import io.vertx.ext.web.impl.UserContextInternal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthenticationHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "accountService", "Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleSuccessfulAuthentication", "authResult", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$Success;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountAuthenticationHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AccountService accountService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String ACCOUNT_LOCKED_MSG = "This account has been temporarily locked due to multiple failed login attempts. Please check your credentials.";
    @NotNull
    public static final String PASSWORD_RESET_REQUIRED_MSG = "You must set a new password before logging in.";
    @NotNull
    private static final String MFA_ENABLED_MSG = "Two-factor authentication is enabled.";
    @NotNull
    private static final String USERNAME_BLANK_MSG = "Username can't be blank.";
    @NotNull
    private static final String PASSWORD_WRONG_MSG = "The email or password you entered was incorrect. Please try again.";
    @NotNull
    private static final String INTERNAL_ERROR_MSG = "An unexpected error occurred.";

    public AccountAuthenticationHandler(@NotNull AccountService accountService) {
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
                /* synthetic */ Object result;
                final /* synthetic */ AccountAuthenticationHandler this$0;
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
                var3_6 /* !! */  = this;
                $this$handleCoro_u24lambda_u240 = var3_6 /* !! */ ;
                $i$a$-runCatching-AccountAuthenticationHandler$handleCoro$2 = false;
                body = ctx.body().asJsonObject();
                v0 = body.getString("username");
                if (v0 == null || (v0 = StringsKt.trim((CharSequence)v0).toString()) == null) {
                    throw new HttpException(HttpResponseStatus.BAD_REQUEST.code(), "Username can't be blank.");
                }
                username = v0;
                v1 = body.getString("password");
                if (v1 == null || (v1 = StringsKt.trim((CharSequence)v1).toString()) == null) {
                    throw new HttpException(HttpResponseStatus.UNAUTHORIZED.code(), "The email or password you entered was incorrect. Please try again.");
                }
                password = v1;
                $continuation.L$0 = ctx;
                $continuation.L$1 = $this$handleCoro_u24lambda_u240;
                $continuation.L$2 = username;
                $continuation.label = 1;
                v2 = AccountService.authenticate$default($this$handleCoro_u24lambda_u240.accountService, username, password, null, (Continuation)$continuation, 4, null);
                ** if (v2 != var12_5) goto lbl34
lbl33:
                // 1 sources

                return var12_5;
lbl34:
                // 1 sources

                ** GOTO lbl44
            }
            case 1: {
                $i$a$-runCatching-AccountAuthenticationHandler$handleCoro$2 = false;
                username = (String)$continuation.L$2;
                $this$handleCoro_u24lambda_u240 = (AccountAuthenticationHandler)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl44:
                    // 2 sources

                    if ((authResult = (AuthResultVO)v2) instanceof AuthResultVO.Success) {
                        $this$handleCoro_u24lambda_u240.handleSuccessfulAuthentication(ctx, (AuthResultVO.Success)authResult);
                        v3 = Unit.INSTANCE;
                    } else {
                        if (Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.UserNotFound.INSTANCE) != false ? true : Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.IncorrectCredentials.INSTANCE)) {
                            throw new HttpException(HttpResponseStatus.UNAUTHORIZED.code(), "The email or password you entered was incorrect. Please try again.");
                        }
                        if (Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.AccountLocked.INSTANCE)) {
                            throw new HttpException(HttpResponseStatus.BAD_REQUEST.code(), "This account has been temporarily locked due to multiple failed login attempts. Please check your credentials.");
                        }
                        if (Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.PasswordResetRequired.INSTANCE)) {
                            throw new HttpException(HttpResponseStatus.BAD_REQUEST.code(), "You must set a new password before logging in.");
                        }
                        if (Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.MfaRequired.INSTANCE)) {
                            v3 = ctx.response().setStatusCode(HttpResponseStatus.UNAUTHORIZED.code()).putHeader("X-Auth-Reason", "MFA_REQUIRED").end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"Two-factor authentication is enabled."))));
                        } else {
                            if (authResult instanceof AuthResultVO.MfaCodeInvalid) {
                                v4 = HttpResponseStatus.INTERNAL_SERVER_ERROR.code();
                                v5 = ((AuthResultVO.MfaCodeInvalid)authResult).getMsg();
                                if (v5 == null) {
                                    v5 = "An unexpected error occurred.";
                                }
                                throw new HttpException(v4, v5);
                            }
                            if (Intrinsics.areEqual((Object)authResult, (Object)AuthResultVO.UnexpectedError.INSTANCE)) {
                                AccountAuthenticationHandler.logger.error("Unhandled authentication case for user: " + username);
                                v3 = ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"Internal server error."))));
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                    var4_7 = Result.constructor-impl((Object)v3);
                }
                catch (Throwable $i$a$-runCatching-AccountAuthenticationHandler$handleCoro$2) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountAuthenticationHandler$handleCoro$2));
                }
                var3_6 /* !! */  = var4_7;
                v6 = Result.exceptionOrNull-impl((Object)var3_6 /* !! */ );
                if (v6 != null) {
                    ex = var4_7 = v6;
                    $i$a$-onFailure-AccountAuthenticationHandler$handleCoro$3 = false;
                    AccountAuthenticationHandler.logger.error("Authentication error", (Throwable)ex);
                    ctx.fail((Throwable)ex);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void handleSuccessfulAuthentication(RoutingContext ctx, AuthResultVO.Success authResult) {
        UserContext userContext = ctx.userContext();
        Intrinsics.checkNotNull((Object)userContext, (String)"null cannot be cast to non-null type io.vertx.ext.web.impl.UserContextInternal");
        ((UserContextInternal)userContext).setUser(authResult.getUser());
        Session session = ctx.session();
        if (session != null) {
            session.regenerateId();
        }
        ctx.next();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthenticationHandler$Companion;", "", "()V", "ACCOUNT_LOCKED_MSG", "", "INTERNAL_ERROR_MSG", "MFA_ENABLED_MSG", "PASSWORD_RESET_REQUIRED_MSG", "PASSWORD_WRONG_MSG", "USERNAME_BLANK_MSG", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

