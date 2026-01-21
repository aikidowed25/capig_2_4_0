/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Handler
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.kotlin.core.json.JsonKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AccountForgotPasswordHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Handler;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import io.vertx.kotlin.core.json.JsonKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountForgotPasswordHandler;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;)V", "handle", "", "context", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountForgotPasswordHandler
implements Handler<RoutingContext> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String MESSAGE = "message";

    public AccountForgotPasswordHandler(@NotNull ConfigAccessor configAccessor, @NotNull UserManager userManager, @NotNull CloudBridgeScopes scopes, @NotNull SMTPEmailService smtpEmailService) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        this.configAccessor = configAccessor;
        this.userManager = userManager;
        this.scopes = scopes;
        this.smtpEmailService = smtpEmailService;
    }

    public void handle(@NotNull RoutingContext context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        try {
            String username;
            JsonObject body;
            JsonObject jsonObject = body = context.body().asJsonObject();
            String string = username = jsonObject != null ? jsonObject.getString("username") : null;
            if (username == null) {
                context.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code());
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)MESSAGE, (Object)"username is null")};
                context.json((Object)JsonKt.jsonObjectOf((Pair[])pairArray));
            } else {
                String string2 = this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getSimpleName(...)");
                BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string2), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, context, username, null){
                    Object L$0;
                    int label;
                    final /* synthetic */ AccountForgotPasswordHandler this$0;
                    final /* synthetic */ RoutingContext $context;
                    final /* synthetic */ String $username;
                    {
                        this.this$0 = $receiver;
                        this.$context = $context;
                        this.$username = $username;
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
                                v0 = AccountForgotPasswordHandler.access$getSmtpEmailService$p(this.this$0).isSMTPSetupAndEnabled((Continuation)this);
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

                                if (((Boolean)v0).booleanValue()) ** GOTO lbl20
                                this.$context.response().setStatusCode(HttpResponseStatus.EXPECTATION_FAILED.code());
                                var2_3 = new Pair[]{TuplesKt.to((Object)"message", (Object)"SMTP is not enabled")};
                                this.$context.json((Object)JsonKt.jsonObjectOf((Pair[])var2_3));
                                ** GOTO lbl58
lbl20:
                                // 1 sources

                                this.label = 2;
                                v1 = AccountForgotPasswordHandler.access$getConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)this);
                                if (v1 == var6_2) {
                                    return var6_2;
                                }
                                ** GOTO lbl28
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl28:
                                // 2 sources

                                partnerConfig = (PartnerConfig)v1;
                                this.L$0 = partnerConfig;
                                this.label = 3;
                                v2 = AccountForgotPasswordHandler.access$getUserManager$p(this.this$0).getUser(this.$username, (Continuation<? super User>)((Continuation)this));
                                if (v2 == var6_2) {
                                    return var6_2;
                                }
                                ** GOTO lbl39
                            }
                            case 3: {
                                partnerConfig = (PartnerConfig)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v2 = $result;
lbl39:
                                // 2 sources

                                user = (User)v2;
                                this.L$0 = null;
                                this.label = 4;
                                v3 = UserManager.sendEmail$default(AccountForgotPasswordHandler.access$getUserManager$p(this.this$0), user.getId(), EmailType.RESET_PASSWORD, partnerConfig.getPartnerDisplayName(), "", false, null, null, (Continuation)this, 112, null);
                                if (v3 == var6_2) {
                                    return var6_2;
                                }
                                ** GOTO lbl49
                            }
                            case 4: {
                                ResultKt.throwOnFailure((Object)$result);
                                v3 = $result;
lbl49:
                                // 2 sources

                                if ((result = (SendEmailResponse)v3).getSuccess()) {
                                    this.$context.response().setStatusCode(HttpResponseStatus.OK.code()).end();
                                } else {
                                    this.$context.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
                                    var5_7 = new Pair[]{TuplesKt.to((Object)"message", (Object)"Failed to send email")};
                                    this.$context.json((Object)JsonKt.jsonObjectOf((Pair[])var5_7));
                                }
lbl58:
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
                }), (int)3, null);
            }
        }
        catch (Exception e) {
            logger.error((Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to process forget password request, exception: " + this.$e.getMessage() + ", " + this.$e.getCause();
                }
            });
            context.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)MESSAGE, (Object)"Failed to process request")};
            context.json((Object)JsonKt.jsonObjectOf((Pair[])pairArray));
        }
    }

    public static final /* synthetic */ SMTPEmailService access$getSmtpEmailService$p(AccountForgotPasswordHandler $this) {
        return $this.smtpEmailService;
    }

    public static final /* synthetic */ ConfigAccessor access$getConfigAccessor$p(AccountForgotPasswordHandler $this) {
        return $this.configAccessor;
    }

    public static final /* synthetic */ UserManager access$getUserManager$p(AccountForgotPasswordHandler $this) {
        return $this.userManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountForgotPasswordHandler$Companion;", "", "()V", "MESSAGE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

