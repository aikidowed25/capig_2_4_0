/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  io.vertx.core.AsyncResult
 *  io.vertx.core.Handler
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.Session
 *  io.vertx.ext.web.handler.HttpException
 *  io.vertx.ext.web.handler.SessionHandler
 *  io.vertx.ext.web.handler.StaticHandler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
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
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthenticationHandler;
import com.facebook.business.cloudbridge.controlplane.account.AccountForgotPasswordHandler;
import com.facebook.business.cloudbridge.controlplane.account.AccountSubRoute;
import com.facebook.business.cloudbridge.controlplane.account.AccountVerifyHandler;
import com.facebook.business.cloudbridge.controlplane.account.FixedCookieSessionStoreImpl;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.mfa.AccountMFAAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.mfa.AccountMFACheckHandler;
import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminCreationHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminInviteValidationHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminSetupHandler;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import io.vertx.core.AsyncResult;
import io.vertx.core.Handler;
import io.vertx.core.http.HttpHeaders;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.Session;
import io.vertx.ext.web.handler.HttpException;
import io.vertx.ext.web.handler.SessionHandler;
import io.vertx.ext.web.handler.StaticHandler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.core.json.JsonKt;
import java.net.URLDecoder;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 /2\u00020\u0001:\u0001/Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\u0002\u0010\u001aJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010(\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u000e\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0010\u0010*\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountSubRoute;", "", "authenticationProvider", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "bootstrapSystemAdminService", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "budgetService", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "costService", "Lcom/facebook/business/cloudbridge/budget/CostService;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "accountService", "Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;", "(Lio/vertx/ext/auth/authentication/AuthenticationProvider;Lio/vertx/ext/web/handler/SessionHandler;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/budget/BudgetService;Lcom/facebook/business/cloudbridge/budget/CostService;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;)V", "loginFailureHandler", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "loginSuccessHandler", "logoutHandler", "preVerifyHandler", "redirectAuthenticatedRequests", "addAuthOpenApiForgotPasswordRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "addAuthOpenApiLoginRoutes", "addAuthOpenApiLogoutRoutes", "addAuthOpenApiMfaRoutes", "addAuthOpenApiRoutes", "addAuthOpenApiSystemAdminRoutes", "addAuthOpenApiVerifyRoutes", "getValidatedRedirectTarget", "", "redirectTarget", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountSubRoute {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AuthenticationProvider authenticationProvider;
    @NotNull
    private final SessionHandler sessionHandler;
    @NotNull
    private final AccountManagementService accountManagementService;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final BootstrapSystemAdminService bootstrapSystemAdminService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final BudgetService budgetService;
    @NotNull
    private final CostService costService;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final AccountService accountService;
    @NotNull
    private final Handler<RoutingContext> redirectAuthenticatedRequests;
    @NotNull
    private final Handler<RoutingContext> loginSuccessHandler;
    @NotNull
    private final Handler<RoutingContext> loginFailureHandler;
    @NotNull
    private final Handler<RoutingContext> logoutHandler;
    @NotNull
    private final Handler<RoutingContext> preVerifyHandler;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String LOGIN_URL = "/login";
    @NotNull
    public static final String MESSAGE = "message";
    @NotNull
    private static final Handler<RoutingContext> noCacheHandler = AccountSubRoute::noCacheHandler$lambda$6;

    public AccountSubRoute(@NotNull AuthenticationProvider authenticationProvider, @NotNull SessionHandler sessionHandler, @NotNull AccountManagementService accountManagementService, @NotNull UserManager userManager, @NotNull ConfigAccessor configAccessor, @NotNull CloudBridgeScopes scopes, @NotNull BootstrapSystemAdminService bootstrapSystemAdminService, @NotNull ClusterMetadata clusterMetadata, @NotNull BudgetService budgetService, @NotNull CostService costService, @NotNull SMTPEmailService smtpEmailService, @NotNull AccountService accountService) {
        Intrinsics.checkNotNullParameter((Object)authenticationProvider, (String)"authenticationProvider");
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)bootstrapSystemAdminService, (String)"bootstrapSystemAdminService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)budgetService, (String)"budgetService");
        Intrinsics.checkNotNullParameter((Object)costService, (String)"costService");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        Intrinsics.checkNotNullParameter((Object)accountService, (String)"accountService");
        this.authenticationProvider = authenticationProvider;
        this.sessionHandler = sessionHandler;
        this.accountManagementService = accountManagementService;
        this.userManager = userManager;
        this.configAccessor = configAccessor;
        this.scopes = scopes;
        this.bootstrapSystemAdminService = bootstrapSystemAdminService;
        this.clusterMetadata = clusterMetadata;
        this.budgetService = budgetService;
        this.costService = costService;
        this.smtpEmailService = smtpEmailService;
        this.accountService = accountService;
        this.redirectAuthenticatedRequests = arg_0 -> AccountSubRoute.redirectAuthenticatedRequests$lambda$0(this, arg_0);
        this.loginSuccessHandler = AccountSubRoute::loginSuccessHandler$lambda$1;
        this.loginFailureHandler = AccountSubRoute::loginFailureHandler$lambda$2;
        this.logoutHandler = arg_0 -> AccountSubRoute.logoutHandler$lambda$4(this, arg_0);
        this.preVerifyHandler = arg_0 -> AccountSubRoute.preVerifyHandler$lambda$5(this, arg_0);
    }

    @NotNull
    public final String getValidatedRedirectTarget(@Nullable String redirectTarget) {
        String redirectUri = "/hub";
        CharSequence charSequence = redirectTarget;
        if (!(charSequence == null || charSequence.length() == 0)) {
            try {
                String decodedRedirectTarget = URLDecoder.decode(redirectTarget, "UTF-8");
                if (Intrinsics.areEqual((Object)decodedRedirectTarget, (Object)"/hub/autoconfig")) {
                    Intrinsics.checkNotNull((Object)decodedRedirectTarget);
                    redirectUri = decodedRedirectTarget;
                }
            }
            catch (Exception e) {
                logger.error((Throwable)e, (Function0)getValidatedRedirectTarget.1.INSTANCE);
            }
        }
        return redirectUri;
    }

    public final void addAuthOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        this.addAuthOpenApiLoginRoutes(router);
        this.addAuthOpenApiMfaRoutes(router);
        this.addAuthOpenApiForgotPasswordRoutes(router);
        this.addAuthOpenApiVerifyRoutes(router);
        this.addAuthOpenApiLogoutRoutes(router);
        this.addAuthOpenApiSystemAdminRoutes(router);
    }

    private final void addAuthOpenApiLoginRoutes(RouterBuilder router) {
        router.getRoute("getLoginPage").addHandler(this.redirectAuthenticatedRequests).addHandler(noCacheHandler).addHandler((Handler)StaticHandler.create((String)"com/facebook/business/cloudbridge/ui/account").setCachingEnabled(false).setEnableFSTuning(false));
        router.getRoute("authenticateLogin").addHandler((Handler)new AccountAuthenticationHandler(this.accountService)).addHandler(FixedCookieSessionStoreImpl.Companion::fixSessionHandler).addHandler(this.loginSuccessHandler).addFailureHandler(this.loginFailureHandler);
    }

    private final void addAuthOpenApiMfaRoutes(RouterBuilder router) {
        router.getRoute("checkMfaLogin").addHandler((Handler)new AccountMFACheckHandler(this.authenticationProvider, this.userManager, this.smtpEmailService, this.scopes, this.configAccessor));
        router.getRoute("authenticateMfaLogin").addHandler((Handler)new AccountMFAAuthHandler(this.accountService)).addHandler(FixedCookieSessionStoreImpl.Companion::fixSessionHandler).addHandler(this.loginSuccessHandler).addFailureHandler(this.loginFailureHandler);
    }

    private final void addAuthOpenApiForgotPasswordRoutes(RouterBuilder router) {
        router.getRoute("getForgotPasswordPage").addHandler(this.redirectAuthenticatedRequests).addHandler(noCacheHandler).addHandler((Handler)StaticHandler.create((String)"com/facebook/business/cloudbridge/ui/account").setCachingEnabled(false).setEnableFSTuning(false));
        router.getRoute("processForgotPassword").addHandler((Handler)new AccountForgotPasswordHandler(this.configAccessor, this.userManager, this.scopes, this.smtpEmailService));
    }

    private final void addAuthOpenApiVerifyRoutes(RouterBuilder router) {
        router.getRoute("getVerifyPage").addHandler(this.preVerifyHandler).addHandler(noCacheHandler).addHandler((Handler)StaticHandler.create((String)"com/facebook/business/cloudbridge/ui/account").setCachingEnabled(false).setEnableFSTuning(false));
        router.getRoute("verifyUser").addHandler((Handler)new AccountVerifyHandler(this.authenticationProvider, this.accountManagementService, this.userManager)).addHandler(FixedCookieSessionStoreImpl.Companion::fixSessionHandler).addHandler(this.loginSuccessHandler).addFailureHandler(this.loginFailureHandler);
    }

    private final void addAuthOpenApiLogoutRoutes(RouterBuilder router) {
        router.getRoute("logoutUser").addHandler(noCacheHandler).addHandler(this.logoutHandler);
    }

    private final void addAuthOpenApiSystemAdminRoutes(RouterBuilder router) {
        router.getRoute("getCreateSystemAdminPage").addHandler(this.preVerifyHandler).addHandler(noCacheHandler).addHandler((Handler)StaticHandler.create((String)"com/facebook/business/cloudbridge/ui/account").setCachingEnabled(false).setEnableFSTuning(false));
        router.getRoute("createSystemAdmin").addHandler((Handler)new BootstrapSystemAdminCreationHandler(this.bootstrapSystemAdminService, this.budgetService, this.costService, this.clusterMetadata));
        router.getRoute("getVerifySystemAdminInvitePage").addHandler(this.preVerifyHandler).addHandler(noCacheHandler).addHandler((Handler)StaticHandler.create((String)"com/facebook/business/cloudbridge/ui/account").setCachingEnabled(false).setEnableFSTuning(false));
        router.getRoute("verifySystemAdminInvite").addHandler((Handler)new BootstrapSystemAdminInviteValidationHandler(this.bootstrapSystemAdminService));
        router.getRoute("verifySystemAdminSetup").addHandler((Handler)new BootstrapSystemAdminSetupHandler(this.bootstrapSystemAdminService, this.clusterMetadata));
    }

    private static final void redirectAuthenticatedRequests$lambda$0(AccountSubRoute this$0, RoutingContext ctx) {
        User user = ctx.user();
        if (user != null) {
            CloudBridgeScopes cloudBridgeScopes = this$0.scopes;
            String string = this$0.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
            BuildersKt.launch$default((CoroutineScope)cloudBridgeScopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, this$0, null){
                int label;
                final /* synthetic */ RoutingContext $ctx;
                final /* synthetic */ AccountSubRoute this$0;
                {
                    this.$ctx = $ctx;
                    this.this$0 = $receiver;
                    super(2, $completion);
                }

                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)object);
                            String redirectTarget = this.$ctx.request().getParam("redirect_uri");
                            redirectTarget = this.this$0.getValidatedRedirectTarget(redirectTarget);
                            Object object2 = this.$ctx;
                            Intrinsics.checkNotNull((Object)object2);
                            RoutingContext routingContext = object2;
                            object2 = redirectTarget;
                            Intrinsics.checkNotNull((Object)object2);
                            WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)routingContext, (String)object2, (String)("Already logged in. Redirecting to " + redirectTarget + "."), (int)0, (int)8, null);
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
        } else {
            ctx.next();
        }
    }

    private static final void loginSuccessHandler$lambda$1(RoutingContext ctx) {
        ctx.json((Object)JsonKt.jsonObjectOf((Pair[])new Pair[0]));
    }

    private static final void loginFailureHandler$lambda$2(RoutingContext ctx) {
        Throwable failure = ctx.failure();
        logger.info((Function0)new Function0<Object>(failure){
            final /* synthetic */ Throwable $failure;
            {
                this.$failure = $failure;
                super(0);
            }

            public final Object invoke() {
                return "Failed to log in user: " + this.$failure.getMessage();
            }
        });
        if (failure instanceof HttpException) {
            ctx.response().setStatusCode(((HttpException)failure).getStatusCode());
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)MESSAGE, (Object)"Failed to login user.")};
            ctx.json((Object)JsonKt.jsonObjectOf((Pair[])pairArray));
        } else {
            ctx.next();
        }
    }

    private static final void logoutHandler$lambda$4$lambda$3(RoutingContext $ctx, String $redirectUri, AsyncResult it) {
        Session session = $ctx.session();
        if (session != null) {
            session.destroy();
        }
        CharSequence charSequence = $redirectUri;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            Intrinsics.checkNotNull((Object)$ctx);
            WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)$ctx, (String)"/auth/login", (String)"Logged out. Redirecting to the login page", (int)0, (int)8, null);
        } else {
            Intrinsics.checkNotNull((Object)$ctx);
            WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)$ctx, (String)"/auth/login", (String)"Logged out. Redirecting to the login page", (int)0, (int)8, null);
        }
    }

    private static final void logoutHandler$lambda$4(AccountSubRoute this$0, RoutingContext ctx) {
        String redirectUri = ctx.request().getParam("redirect_uri");
        ctx.userContext().clear();
        Intrinsics.checkNotNull((Object)ctx);
        AccountSubRoute.Companion.wipeSessionCookie(ctx, this$0.sessionHandler, (Handler<AsyncResult<Void>>)arg_0 -> AccountSubRoute.logoutHandler$lambda$4$lambda$3(ctx, redirectUri, arg_0));
    }

    private static final void preVerifyHandler$lambda$5(AccountSubRoute this$0, RoutingContext ctx) {
        User user = ctx.user();
        if (user != null) {
            CloudBridgeScopes cloudBridgeScopes = this$0.scopes;
            String string = this$0.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
            BuildersKt.launch$default((CoroutineScope)cloudBridgeScopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, user, this$0, null){
                int label;
                final /* synthetic */ RoutingContext $ctx;
                final /* synthetic */ User $user;
                final /* synthetic */ AccountSubRoute this$0;
                {
                    this.$ctx = $ctx;
                    this.$user = $user;
                    this.this$0 = $receiver;
                    super(2, $completion);
                }

                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)object);
                            String email = this.$ctx.request().getParam("email");
                            User user = this.$user;
                            Intrinsics.checkNotNull((Object)user);
                            String username = UserUtilKt.getUserName(user);
                            if (Intrinsics.areEqual((Object)username, (Object)email)) {
                                user = this.$ctx;
                                Intrinsics.checkNotNull((Object)user);
                                WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)user, (String)"/hub", (String)"Already logged in. Redirecting to homepage.", (int)0, (int)8, null);
                            } else {
                                this.$ctx.userContext().clear();
                                user = this.$ctx;
                                Intrinsics.checkNotNull((Object)user);
                                com.facebook.business.cloudbridge.controlplane.account.AccountSubRoute$Companion.access$wipeSessionCookie(AccountSubRoute.Companion, (RoutingContext)user, AccountSubRoute.access$getSessionHandler$p(this.this$0), arg_0 -> preVerifyHandler.1.1.invokeSuspend$lambda$0(this.$ctx, arg_0));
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

                private static final void invokeSuspend$lambda$0(RoutingContext $ctx, AsyncResult it) {
                    Session session = $ctx.session();
                    if (session != null) {
                        session.destroy();
                    }
                    $ctx.next();
                }
            }), (int)3, null);
        } else {
            ctx.next();
        }
    }

    private static final void noCacheHandler$lambda$6(RoutingContext ctx) {
        ctx.response().putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"no-store");
        ctx.next();
    }

    public static final /* synthetic */ SessionHandler access$getSessionHandler$p(AccountSubRoute $this) {
        return $this.sessionHandler;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J,\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountSubRoute$Companion;", "", "()V", "LOGIN_URL", "", "MESSAGE", "logger", "Lmu/KLogger;", "noCacheHandler", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "getNoCacheHandler", "()Lio/vertx/core/Handler;", "wipeSessionCookie", "", "ctx", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "handler", "Lio/vertx/core/AsyncResult;", "Ljava/lang/Void;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Handler<RoutingContext> getNoCacheHandler() {
            return noCacheHandler;
        }

        private final void wipeSessionCookie(RoutingContext ctx, SessionHandler sessionHandler, Handler<AsyncResult<Void>> handler) {
            sessionHandler.newSession(ctx);
            sessionHandler.flush(ctx, true).andThen(handler);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

