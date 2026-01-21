/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.commons.logging.HashValue
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.UsernamePasswordCredentials
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.impl.UserContextInternal
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.commons.logging.HashValue;
import com.facebook.business.cloudbridge.controlplane.account.AccountVerifyHandler;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.UsernamePasswordCredentials;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.impl.UserContextInternal;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountVerifyHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "authenticator", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "(Lio/vertx/ext/auth/authentication/AuthenticationProvider;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAccountVerifyHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountVerifyHandler.kt\ncom/facebook/business/cloudbridge/controlplane/account/AccountVerifyHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class AccountVerifyHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AuthenticationProvider authenticator;
    @NotNull
    private final AccountManagementService accountManagementService;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public AccountVerifyHandler(@NotNull AuthenticationProvider authenticator, @NotNull AccountManagementService accountManagementService, @NotNull UserManager userManager) {
        Intrinsics.checkNotNullParameter((Object)authenticator, (String)"authenticator");
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        this.authenticator = authenticator;
        this.accountManagementService = accountManagementService;
        this.userManager = userManager;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var18_3 = $completion;
        if ((var18_3.label & -2147483648) != 0) {
            var18_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AccountVerifyHandler this$0;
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
        var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$handleCoro_u24lambda_u244 /* !! */  = var3_6;
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2 = false;
                v0 = body = ctx.body().asJsonObject();
                username = v0 != null ? v0.getString("username") : null;
                v1 = body;
                password = v1 != null ? v1.getString("password") : null;
                v2 = body;
                v3 = token = v2 != null ? v2.getString("token") : null;
                if (username == null || password == null || token == null) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = ctx;
                $continuation.L$1 = $this$handleCoro_u24lambda_u244 /* !! */ ;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.label = 1;
                v4 = $this$handleCoro_u24lambda_u244 /* !! */ .userManager.verifyTokenForUser(username, token, ctx, (Continuation<? super Boolean>)$continuation);
                ** if (v4 != var19_5) goto lbl36
lbl35:
                // 1 sources

                return var19_5;
lbl36:
                // 1 sources

                ** GOTO lbl47
            }
            case 1: {
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2 = false;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                $this$handleCoro_u24lambda_u244 /* !! */  = (AccountVerifyHandler)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl47:
                // 2 sources

                if (!(result = ((Boolean)v4).booleanValue())) {
                    ctx.response().setStatusMessage("Token Validation Failed").setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                var11_17 /* !! */  = $this$handleCoro_u24lambda_u244 /* !! */ ;
                $this$handleCoro_u24lambda_u244_u24lambda_u240 /* !! */  = var11_17 /* !! */ ;
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2$1 = false;
                $continuation.L$0 = ctx;
                $continuation.L$1 = $this$handleCoro_u24lambda_u244 /* !! */ ;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.label = 2;
                v5 = $this$handleCoro_u24lambda_u244_u24lambda_u240 /* !! */ .accountManagementService.updateAccountPassword(username, password, (Continuation<? super Unit>)$continuation);
                ** if (v5 != var19_5) goto lbl65
lbl64:
                // 1 sources

                return var19_5;
lbl65:
                // 1 sources

                ** GOTO lbl78
            }
            case 2: {
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2 = false;
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2$1 = false;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                $this$handleCoro_u24lambda_u244 /* !! */  = (AccountVerifyHandler)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl78:
                // 2 sources

                $this$handleCoro_u24lambda_u244_u24lambda_u240 /* !! */  = Result.constructor-impl((Object)Unit.INSTANCE);
                {
                    catch (Throwable $i$a$-runCatching-AccountVerifyHandler$handleCoro$2$1) {
                        $this$handleCoro_u24lambda_u244_u24lambda_u240 /* !! */  = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountVerifyHandler$handleCoro$2$1));
                    }
                }
                var11_17 /* !! */  = $this$handleCoro_u24lambda_u244_u24lambda_u240 /* !! */ ;
                if (Result.exceptionOrNull-impl((Object)var11_17 /* !! */ ) != null) {
                    $i$a$-getOrElse-AccountVerifyHandler$handleCoro$2$2 = false;
                    ctx.response().setStatusMessage("Update Password Failed").setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                credentials = new UsernamePasswordCredentials(username, password);
                var13_21 = $this$handleCoro_u24lambda_u244 /* !! */ ;
                $this$handleCoro_u24lambda_u244_u24lambda_u242 = var13_21;
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2$authenticated$1 = false;
                var16_25 = $this$handleCoro_u24lambda_u244_u24lambda_u242.authenticator.authenticate((Credentials)credentials);
                Intrinsics.checkNotNullExpressionValue((Object)var16_25, (String)"authenticate(...)");
                $continuation.L$0 = ctx;
                $continuation.L$1 = $this$handleCoro_u24lambda_u244 /* !! */ ;
                $continuation.L$2 = username;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v6 = VertxCoroutineKt.coAwait((Future)var16_25, (Continuation)$continuation);
                ** if (v6 != var19_5) goto lbl106
lbl105:
                // 1 sources

                return var19_5;
lbl106:
                // 1 sources

                ** GOTO lbl118
            }
            case 3: {
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2 = false;
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2$authenticated$1 = false;
                username = (String)$continuation.L$2;
                $this$handleCoro_u24lambda_u244 /* !! */  = (AccountVerifyHandler)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl118:
                // 2 sources

                var14_22 = Result.constructor-impl((Object)((User)v6));
                {
                    catch (Throwable $i$a$-runCatching-AccountVerifyHandler$handleCoro$2$authenticated$1) {
                        var14_22 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountVerifyHandler$handleCoro$2$authenticated$1));
                    }
                }
                var13_21 = var14_22;
                if (Result.exceptionOrNull-impl((Object)var13_21) != null) {
                    $i$a$-getOrElse-AccountVerifyHandler$handleCoro$2$authenticated$2 = false;
                    AccountVerifyHandler.logger.error((Function0)new Function0<Object>(username){
                        final /* synthetic */ String $username;
                        {
                            this.$username = $username;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to authenticate account " + new HashValue((Object)this.$username);
                        }
                    });
                    ctx.response().setStatusMessage("User Authorization Failed").setStatusCode(HttpResponseStatus.UNAUTHORIZED.code()).end();
                    return Unit.INSTANCE;
                }
                authenticated = (User)var13_21;
                $continuation.L$0 = ctx;
                $continuation.L$1 = authenticated;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v7 = $this$handleCoro_u24lambda_u244 /* !! */ .userManager.disableTokenForUser(username, ctx, (Continuation<? super Boolean>)$continuation);
                ** if (v7 != var19_5) goto lbl139
lbl138:
                // 1 sources

                return var19_5;
lbl139:
                // 1 sources

                ** GOTO lbl148
            }
            case 4: {
                $i$a$-runCatching-AccountVerifyHandler$handleCoro$2 = false;
                authenticated = (User)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl148:
                    // 2 sources

                    v8 = ctx.userContext();
                    Intrinsics.checkNotNull((Object)v8, (String)"null cannot be cast to non-null type io.vertx.ext.web.impl.UserContextInternal");
                    ((UserContextInternal)v8).setUser(authenticated);
                    v9 = ctx.session();
                    if (v9 != null) {
                        v9.regenerateId();
                    }
                    ctx.next();
                    $this$handleCoro_u24lambda_u244 /* !! */  = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-AccountVerifyHandler$handleCoro$2) {
                    $this$handleCoro_u24lambda_u244 /* !! */  = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountVerifyHandler$handleCoro$2));
                }
                var3_6 = $this$handleCoro_u24lambda_u244 /* !! */ ;
                v10 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v10 != null) {
                    it = v10;
                    $i$a$-getOrElse-AccountVerifyHandler$handleCoro$3 = false;
                    AccountVerifyHandler.logger.warn((Function0)new Function0<Object>(it){
                        final /* synthetic */ Throwable $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Exception Failed to verify account, exception: " + this.$it.getMessage() + ", " + this.$it.getCause();
                        }
                    });
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end();
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountVerifyHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

