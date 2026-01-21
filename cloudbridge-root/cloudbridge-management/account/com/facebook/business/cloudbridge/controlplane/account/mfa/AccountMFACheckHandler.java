/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.json.Json
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.UsernamePasswordCredentials
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.kotlin.core.json.JsonKt
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.mfa;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.mfa.AccountMFACheckHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.json.Json;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.UsernamePasswordCredentials;
import io.vertx.ext.web.RoutingContext;
import io.vertx.kotlin.core.json.JsonKt;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0094@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/mfa/AccountMFACheckHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "authenticator", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "(Lio/vertx/ext/auth/authentication/AuthenticationProvider;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAccountMFACheckHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountMFACheckHandler.kt\ncom/facebook/business/cloudbridge/controlplane/account/mfa/AccountMFACheckHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class AccountMFACheckHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AuthenticationProvider authenticator;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String MESSAGE = "message";

    public AccountMFACheckHandler(@NotNull AuthenticationProvider authenticator, @NotNull UserManager userManager, @NotNull SMTPEmailService smtpEmailService, @NotNull CloudBridgeScopes scopes, @NotNull ConfigAccessor configAccessor) {
        Intrinsics.checkNotNullParameter((Object)authenticator, (String)"authenticator");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        this.authenticator = authenticator;
        this.userManager = userManager;
        this.smtpEmailService = smtpEmailService;
        this.scopes = scopes;
        this.configAccessor = configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AccountMFACheckHandler this$0;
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
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$handleCoro_u24lambda_u242 = var3_6;
                $i$a$-runCatching-AccountMFACheckHandler$handleCoro$2 = false;
                v0 = body = ctx.body().asJsonObject();
                username = v0 != null ? v0.getString("username") : null;
                v1 = body;
                v2 = password = v1 != null ? v1.getString("password") : null;
                if (username == null || password == null) {
                    ctx.fail(HttpResponseStatus.BAD_REQUEST.code());
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = ctx;
                $continuation.L$1 = $this$handleCoro_u24lambda_u242;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.label = 1;
                v3 = $this$handleCoro_u24lambda_u242.userManager.getUser(username, (Continuation<? super com.facebook.business.cloudbridge.datamodel.user.User>)$continuation);
                ** if (v3 != var17_5) goto lbl33
lbl32:
                // 1 sources

                return var17_5;
lbl33:
                // 1 sources

                ** GOTO lbl44
            }
            case 1: {
                $i$a$-runCatching-AccountMFACheckHandler$handleCoro$2 = false;
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                $this$handleCoro_u24lambda_u242 = (AccountMFACheckHandler)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl44:
                // 2 sources

                if ((user = (com.facebook.business.cloudbridge.datamodel.user.User)v3).getTemporarilyLocked()) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code());
                    var10_15 = new Pair[]{TuplesKt.to((Object)"message", (Object)"This account is temporarily locked due to excessive login attempts")};
                    ctx.json((Object)JsonKt.jsonObjectOf((Pair[])var10_15));
                    return Unit.INSTANCE;
                }
                credentials = new UsernamePasswordCredentials(username, password);
                var11_17 = $this$handleCoro_u24lambda_u242;
                $this$handleCoro_u24lambda_u242_u24lambda_u240 = var11_17;
                $i$a$-runCatching-AccountMFACheckHandler$handleCoro$2$1 = false;
                var14_21 = $this$handleCoro_u24lambda_u242_u24lambda_u240.authenticator.authenticate((Credentials)credentials);
                Intrinsics.checkNotNullExpressionValue((Object)var14_21, (String)"authenticate(...)");
                $continuation.L$0 = ctx;
                $continuation.L$1 = $this$handleCoro_u24lambda_u242;
                $continuation.L$2 = user;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v4 = VertxCoroutineKt.coAwait((Future)var14_21, (Continuation)$continuation);
                ** if (v4 != var17_5) goto lbl68
lbl67:
                // 1 sources

                return var17_5;
lbl68:
                // 1 sources

                ** GOTO lbl80
            }
            case 2: {
                $i$a$-runCatching-AccountMFACheckHandler$handleCoro$2 = false;
                $i$a$-runCatching-AccountMFACheckHandler$handleCoro$2$1 = false;
                user = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$2;
                $this$handleCoro_u24lambda_u242 = (AccountMFACheckHandler)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl80:
                    // 2 sources

                    var12_18 = Result.constructor-impl((Object)((User)v4));
                    {
                        catch (Throwable $i$a$-runCatching-AccountMFACheckHandler$handleCoro$2$1) {
                            var12_18 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountMFACheckHandler$handleCoro$2$1));
                        }
                    }
                    var11_17 = var12_18;
                    if (Result.exceptionOrNull-impl((Object)var11_17) != null) {
                        $i$a$-getOrElse-AccountMFACheckHandler$handleCoro$2$2 = false;
                        ctx.response().setStatusCode(HttpResponseStatus.UNAUTHORIZED.code()).end(Json.encodePrettily((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"Incorrect username or password."))));
                        return Unit.INSTANCE;
                    }
                    v5 = $this$handleCoro_u24lambda_u242.scopes;
                    v6 = $this$handleCoro_u24lambda_u242.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getSimpleName(...)");
                    var4_7 = Result.constructor-impl((Object)BuildersKt.launch$default((CoroutineScope)v5.newScope(v6), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($this$handleCoro_u24lambda_u242, ctx, user, null){
                        int label;
                        final /* synthetic */ AccountMFACheckHandler $this_runCatching;
                        final /* synthetic */ RoutingContext $ctx;
                        final /* synthetic */ com.facebook.business.cloudbridge.datamodel.user.User $user;
                        {
                            this.$this_runCatching = $receiver;
                            this.$ctx = $ctx;
                            this.$user = $user;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    this.label = 1;
                                    v0 = AccountMFACheckHandler.access$getSmtpEmailService$p(this.$this_runCatching).isSMTPSetupAndEnabled((Continuation)this);
                                    if (v0 == var5_2) {
                                        return var5_2;
                                    }
                                    ** GOTO lbl13
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl13:
                                    // 2 sources

                                    if (((Boolean)v0).booleanValue()) ** GOTO lbl20
                                    this.$ctx.response().setStatusCode(HttpResponseStatus.EXPECTATION_FAILED.code());
                                    var2_3 = new Pair[]{TuplesKt.to((Object)"message", (Object)"SMTP is not enabled. Please contact cluster administrator to enable SMTP.")};
                                    this.$ctx.json((Object)JsonKt.jsonObjectOf((Pair[])var2_3));
                                    ** GOTO lbl46
lbl20:
                                    // 1 sources

                                    this.label = 2;
                                    v1 = AccountMFACheckHandler.access$getConfigAccessor$p(this.$this_runCatching).readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)this);
                                    if (v1 == var5_2) {
                                        return var5_2;
                                    }
                                    ** GOTO lbl28
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v1 = $result;
lbl28:
                                    // 2 sources

                                    partnerConfig = (PartnerConfig)v1;
                                    this.label = 3;
                                    v2 = UserManager.sendEmail$default(AccountMFACheckHandler.access$getUserManager$p(this.$this_runCatching), this.$user.getId(), EmailType.OTP, partnerConfig.getPartnerDisplayName(), "", false, null, null, (Continuation)this, 112, null);
                                    if (v2 == var5_2) {
                                        return var5_2;
                                    }
                                    ** GOTO lbl37
                                }
                                case 3: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v2 = $result;
lbl37:
                                    // 2 sources

                                    if ((result = (SendEmailResponse)v2).getSuccess()) {
                                        this.$ctx.response().setStatusCode(HttpResponseStatus.OK.code()).end();
                                    } else {
                                        this.$ctx.response().setStatusCode(result.getStatusCode());
                                        var4_6 = new Pair[]{TuplesKt.to((Object)"message", (Object)result.getStatusMessage())};
                                        this.$ctx.json((Object)JsonKt.jsonObjectOf((Pair[])var4_6));
                                    }
lbl46:
                                    // 3 sources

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
                    }), (int)3, null));
                }
                catch (Throwable var5_10) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var5_10));
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ SMTPEmailService access$getSmtpEmailService$p(AccountMFACheckHandler $this) {
        return $this.smtpEmailService;
    }

    public static final /* synthetic */ ConfigAccessor access$getConfigAccessor$p(AccountMFACheckHandler $this) {
        return $this.configAccessor;
    }

    public static final /* synthetic */ UserManager access$getUserManager$p(AccountMFACheckHandler $this) {
        return $this.userManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/mfa/AccountMFACheckHandler$Companion;", "", "()V", "MESSAGE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

