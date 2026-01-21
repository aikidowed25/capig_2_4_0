/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.commons.web.ApiAuthConfig
 *  com.facebook.business.cloudbridge.commons.web.InternalApiAuthConfig
 *  com.facebook.business.cloudbridge.commons.web.UiAuthConfig
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.CookieSameSite
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.InputTrustHandler
 *  io.vertx.ext.web.handler.SessionHandler
 *  io.vertx.ext.web.sstore.SessionStore
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.commons.web.ApiAuthConfig;
import com.facebook.business.cloudbridge.commons.web.InternalApiAuthConfig;
import com.facebook.business.cloudbridge.commons.web.UiAuthConfig;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider;
import com.facebook.business.cloudbridge.controlplane.account.FixedCookieSessionStoreImpl;
import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeUserAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.RedirectHubActiveHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.RedirectNonAgencyAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.RedirectNonAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.RejectNonAgencyAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.RejectNonHeadlessAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.SchedulerAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RedirectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RejectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.http.CookieSameSite;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.InputTrustHandler;
import io.vertx.ext.web.handler.SessionHandler;
import io.vertx.ext.web.sstore.SessionStore;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\u0002\u0010\u001aJ\"\u0010C\u001a\u00020\u001e2\u0006\u0010D\u001a\u0002022\u0012\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G0FJ\"\u0010I\u001a\u0002082\u0006\u0010D\u001a\u0002022\u0012\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G0FR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010)\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u000e\u0010+\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u00101\u001a\u000202\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u000e\u00105\u001a\u000206X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u00107\u001a\u000208\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u00020<X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010=\u001a\u000208\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u0011\u0010?\u001a\u000208\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u000e\u0010A\u001a\u00020BX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006J"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;", "", "vertx", "Lio/vertx/core/Vertx;", "appSecret", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "rejectingPartnerConsentHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RejectingPartnerConsentHandler;", "redirectingPartnerConsentHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RedirectingPartnerConsentHandler;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "clusterSecretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "csrfHandlerProvider", "Lcom/facebook/business/cloudbridge/controlplane/account/CSRFHandlerProvider;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "(Lio/vertx/core/Vertx;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RejectingPartnerConsentHandler;Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RedirectingPartnerConsentHandler;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/cloudbridge/controlplane/account/CSRFHandlerProvider;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;)V", "apiAdminHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/RejectNonAgencyAuthHandler;", "apiHeadlessAuthConfig", "Lcom/facebook/business/cloudbridge/commons/web/ApiAuthConfig;", "getApiHeadlessAuthConfig", "()Lcom/facebook/business/cloudbridge/commons/web/ApiAuthConfig;", "apiHeadlessHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/RejectNonHeadlessAuthHandler;", "apiInternalAuthConfig", "Lcom/facebook/business/cloudbridge/commons/web/InternalApiAuthConfig;", "getApiInternalAuthConfig", "()Lcom/facebook/business/cloudbridge/commons/web/InternalApiAuthConfig;", "apiPartnerAdminAuthConfig", "getApiPartnerAdminAuthConfig", "apiPreActivationHeadlessAuthConfig", "getApiPreActivationHeadlessAuthConfig", "apiSchedulerHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/SchedulerAuthHandler;", "csrfHandler", "Lio/vertx/ext/web/handler/InputTrustHandler;", "redirectHubActivateHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/RedirectHubActiveHandler;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "getSessionHandler", "()Lio/vertx/ext/web/handler/SessionHandler;", "sessionStore", "Lcom/facebook/business/cloudbridge/controlplane/account/FixedCookieSessionStoreImpl;", "uiAuthConfig", "Lcom/facebook/business/cloudbridge/commons/web/UiAuthConfig;", "getUiAuthConfig", "()Lcom/facebook/business/cloudbridge/commons/web/UiAuthConfig;", "uiHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/RedirectNonAuthHandler;", "uiPreActivationAuthConfig", "getUiPreActivationAuthConfig", "uiPreActivationViewAuthConfig", "getUiPreActivationViewAuthConfig", "uiViewHandler", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/RedirectNonAgencyAuthHandler;", "safeApiAuthConfig", "session", "authHandlers", "", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "safeUiAuthConfig", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountAuthHandlers {
    @NotNull
    private final String appSecret;
    @NotNull
    private final FixedCookieSessionStoreImpl sessionStore;
    @NotNull
    private final InputTrustHandler csrfHandler;
    @NotNull
    private final SessionHandler sessionHandler;
    @NotNull
    private final SchedulerAuthHandler apiSchedulerHandler;
    @NotNull
    private final RejectNonHeadlessAuthHandler apiHeadlessHandler;
    @NotNull
    private final RejectNonAgencyAuthHandler apiAdminHandler;
    @NotNull
    private final RedirectNonAuthHandler uiHandler;
    @NotNull
    private final RedirectHubActiveHandler redirectHubActivateHandler;
    @NotNull
    private final RedirectNonAgencyAuthHandler uiViewHandler;
    @NotNull
    private final ApiAuthConfig apiHeadlessAuthConfig;
    @NotNull
    private final InternalApiAuthConfig apiInternalAuthConfig;
    @NotNull
    private final ApiAuthConfig apiPreActivationHeadlessAuthConfig;
    @NotNull
    private final ApiAuthConfig apiPartnerAdminAuthConfig;
    @NotNull
    private final UiAuthConfig uiAuthConfig;
    @NotNull
    private final UiAuthConfig uiPreActivationAuthConfig;
    @NotNull
    private final UiAuthConfig uiPreActivationViewAuthConfig;

    @Inject
    public AccountAuthHandlers(@NotNull Vertx vertx, @Named(value="app secret") @NotNull String appSecret, @NotNull ClusterMetadata clusterMetadata, @NotNull HeadlessClientManagementService headlessClientManagementService, @NotNull RejectingPartnerConsentHandler rejectingPartnerConsentHandler, @NotNull RedirectingPartnerConsentHandler redirectingPartnerConsentHandler, @NotNull AuthzEngine authzEngine, @NotNull ConfigDao configDao, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull ClusterSecretService clusterSecretService, @NotNull CSRFHandlerProvider csrfHandlerProvider, @NotNull ClusterDataService clusterDataService) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)appSecret, (String)"appSecret");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)headlessClientManagementService, (String)"headlessClientManagementService");
        Intrinsics.checkNotNullParameter((Object)((Object)rejectingPartnerConsentHandler), (String)"rejectingPartnerConsentHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)redirectingPartnerConsentHandler), (String)"redirectingPartnerConsentHandler");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)clusterSecretService, (String)"clusterSecretService");
        Intrinsics.checkNotNullParameter((Object)csrfHandlerProvider, (String)"csrfHandlerProvider");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        this.appSecret = appSecret;
        this.sessionStore = new FixedCookieSessionStoreImpl(vertx, this.appSecret);
        this.csrfHandler = csrfHandlerProvider.createCSRFHandler();
        SessionHandler sessionHandler = SessionHandler.create((SessionStore)this.sessionStore).setCookieSecureFlag(true).setCookieHttpOnlyFlag(true).setCookieSameSite(CookieSameSite.STRICT);
        Intrinsics.checkNotNullExpressionValue((Object)sessionHandler, (String)"setCookieSameSite(...)");
        this.sessionHandler = sessionHandler;
        this.apiSchedulerHandler = new SchedulerAuthHandler(clusterMetadata.getClusterType(), configDao, clusterSecretService, clusterDataService);
        this.apiHeadlessHandler = new RejectNonHeadlessAuthHandler(this.sessionHandler, headlessClientManagementService);
        this.apiAdminHandler = new RejectNonAgencyAuthHandler(this.sessionHandler, authzEngine, RoleAction.ADMIN);
        this.uiHandler = new RedirectNonAuthHandler(this.sessionHandler);
        this.redirectHubActivateHandler = new RedirectHubActiveHandler(this.sessionHandler, ahpConfigFeatures, configDao, authzEngine);
        this.uiViewHandler = new RedirectNonAgencyAuthHandler(this.sessionHandler, authzEngine, RoleAction.VIEW);
        Object[] objectArray = new AbstractCoroutineRouteHandler[]{this.apiHeadlessHandler, rejectingPartnerConsentHandler};
        this.apiHeadlessAuthConfig = this.safeApiAuthConfig(this.sessionHandler, CollectionsKt.listOf((Object[])objectArray));
        this.apiInternalAuthConfig = new InternalApiAuthConfig(CollectionsKt.listOf((Object)((Object)this.apiSchedulerHandler)));
        this.apiPreActivationHeadlessAuthConfig = this.safeApiAuthConfig(this.sessionHandler, CollectionsKt.listOf((Object)((Object)this.apiHeadlessHandler)));
        this.apiPartnerAdminAuthConfig = this.safeApiAuthConfig(this.sessionHandler, CollectionsKt.listOf((Object)((Object)this.apiAdminHandler)));
        objectArray = new AbstractCoroutineRouteHandler[]{this.uiHandler, redirectingPartnerConsentHandler};
        this.uiAuthConfig = this.safeUiAuthConfig(this.sessionHandler, CollectionsKt.listOf((Object[])objectArray));
        objectArray = new CloudbridgeUserAuthHandler[]{this.uiHandler, this.redirectHubActivateHandler};
        this.uiPreActivationAuthConfig = this.safeUiAuthConfig(this.sessionHandler, CollectionsKt.listOf((Object[])objectArray));
        this.uiPreActivationViewAuthConfig = this.safeUiAuthConfig(this.sessionHandler, CollectionsKt.listOf((Object)((Object)this.uiViewHandler)));
    }

    @NotNull
    public final SessionHandler getSessionHandler() {
        return this.sessionHandler;
    }

    @NotNull
    public final ApiAuthConfig getApiHeadlessAuthConfig() {
        return this.apiHeadlessAuthConfig;
    }

    @NotNull
    public final InternalApiAuthConfig getApiInternalAuthConfig() {
        return this.apiInternalAuthConfig;
    }

    @NotNull
    public final ApiAuthConfig getApiPreActivationHeadlessAuthConfig() {
        return this.apiPreActivationHeadlessAuthConfig;
    }

    @NotNull
    public final ApiAuthConfig getApiPartnerAdminAuthConfig() {
        return this.apiPartnerAdminAuthConfig;
    }

    @NotNull
    public final UiAuthConfig getUiAuthConfig() {
        return this.uiAuthConfig;
    }

    @NotNull
    public final UiAuthConfig getUiPreActivationAuthConfig() {
        return this.uiPreActivationAuthConfig;
    }

    @NotNull
    public final UiAuthConfig getUiPreActivationViewAuthConfig() {
        return this.uiPreActivationViewAuthConfig;
    }

    @NotNull
    public final ApiAuthConfig safeApiAuthConfig(@NotNull SessionHandler session, @NotNull List<? extends Handler<RoutingContext>> authHandlers) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        Intrinsics.checkNotNullParameter(authHandlers, (String)"authHandlers");
        return new ApiAuthConfig(session, authHandlers, this.csrfHandler);
    }

    @NotNull
    public final UiAuthConfig safeUiAuthConfig(@NotNull SessionHandler session, @NotNull List<? extends Handler<RoutingContext>> authHandlers) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        Intrinsics.checkNotNullParameter(authHandlers, (String)"authHandlers");
        return new UiAuthConfig(session, authHandlers, this.csrfHandler);
    }
}

