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
 *  io.vertx.core.Handler
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.StaticHandler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import com.facebook.business.cloudbridge.controlplane.account.AccountSubRoute;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import io.vertx.core.Handler;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.StaticHandler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!Bg\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuth;", "", "accountAuthHandlers", "Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;", "authenticator", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "bootstrapSystemAdminService", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "budgetService", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "costService", "Lcom/facebook/business/cloudbridge/budget/CostService;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "accountService", "Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;Lio/vertx/ext/auth/authentication/AuthenticationProvider;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/budget/BudgetService;Lcom/facebook/business/cloudbridge/budget/CostService;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;)V", "addAuthOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "addOverrides", "Lio/vertx/ext/web/Router;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountAuth {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AccountAuthHandlers accountAuthHandlers;
    @NotNull
    private final AuthenticationProvider authenticator;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AccountManagementService accountManagementService;
    @NotNull
    private final UserManager userManager;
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
    public static final String ROOT_URL = "/";
    @NotNull
    public static final String ACCOUNT_ROOT_URL = "/auth";
    @NotNull
    public static final String WEB_RESOURCES_PATH = "com/facebook/business/cloudbridge/ui/account";

    @Inject
    public AccountAuth(@NotNull AccountAuthHandlers accountAuthHandlers, @NotNull AuthenticationProvider authenticator, @NotNull ConfigAccessor configAccessor, @NotNull CloudBridgeScopes scopes, @NotNull AccountManagementService accountManagementService, @NotNull UserManager userManager, @NotNull BootstrapSystemAdminService bootstrapSystemAdminService, @NotNull ClusterMetadata clusterMetadata, @NotNull BudgetService budgetService, @NotNull CostService costService, @NotNull SMTPEmailService smtpEmailService, @NotNull AccountService accountService) {
        Intrinsics.checkNotNullParameter((Object)accountAuthHandlers, (String)"accountAuthHandlers");
        Intrinsics.checkNotNullParameter((Object)authenticator, (String)"authenticator");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)bootstrapSystemAdminService, (String)"bootstrapSystemAdminService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)budgetService, (String)"budgetService");
        Intrinsics.checkNotNullParameter((Object)costService, (String)"costService");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        Intrinsics.checkNotNullParameter((Object)accountService, (String)"accountService");
        this.accountAuthHandlers = accountAuthHandlers;
        this.authenticator = authenticator;
        this.configAccessor = configAccessor;
        this.scopes = scopes;
        this.accountManagementService = accountManagementService;
        this.userManager = userManager;
        this.bootstrapSystemAdminService = bootstrapSystemAdminService;
        this.clusterMetadata = clusterMetadata;
        this.budgetService = budgetService;
        this.costService = costService;
        this.smtpEmailService = smtpEmailService;
        this.accountService = accountService;
    }

    public final void addAuthOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        AccountSubRoute accountSubRoute = new AccountSubRoute(this.authenticator, this.accountAuthHandlers.getSessionHandler(), this.accountManagementService, this.userManager, this.configAccessor, this.scopes, this.bootstrapSystemAdminService, this.clusterMetadata, this.budgetService, this.costService, this.smtpEmailService, this.accountService);
        accountSubRoute.addAuthOpenApiRoutes(router);
    }

    public final void addOverrides(@NotNull Router router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.route("/auth/*").handler((Handler)StaticHandler.create((String)WEB_RESOURCES_PATH).setCachingEnabled(false).setEnableFSTuning(false));
        router.get(ROOT_URL).handler(AccountAuth::addOverrides$lambda$0);
    }

    private static final void addOverrides$lambda$0(RoutingContext ctx) {
        Intrinsics.checkNotNull((Object)ctx);
        WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)ctx, (String)"/auth/login/", null, (int)0, (int)12, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuth$Companion;", "", "()V", "ACCOUNT_ROOT_URL", "", "ROOT_URL", "WEB_RESOURCES_PATH", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

