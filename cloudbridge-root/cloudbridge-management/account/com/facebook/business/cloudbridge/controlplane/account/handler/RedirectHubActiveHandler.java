/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.SessionHandler
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.handler;

import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeUserAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.RedirectHubActiveHandler;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.SessionHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/RedirectHubActiveHandler;", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeUserAuthHandler;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "(Lio/vertx/ext/web/handler/SessionHandler;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class RedirectHubActiveHandler
extends CloudbridgeUserAuthHandler {
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AuthzEngine authzEngine;

    public RedirectHubActiveHandler(@NotNull SessionHandler sessionHandler, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull ConfigDao configDao, @NotNull AuthzEngine authzEngine) {
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        super(sessionHandler);
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.configDao = configDao;
        this.authzEngine = authzEngine;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        block15: {
            block13: {
                block14: {
                    if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
                    var10_3 = $completion;
                    if ((var10_3.label & -2147483648) != 0) {
                        var10_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl(this, $completion){
                            Object L$0;
                            Object L$1;
                            boolean Z$0;
                            int I$0;
                            /* synthetic */ Object result;
                            final /* synthetic */ RedirectHubActiveHandler this$0;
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
                    var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            if (!this.hasUser(ctx)) break block13;
                            $continuation.L$0 = this;
                            $continuation.L$1 = ctx;
                            $continuation.label = 1;
                            v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                            if (v0 == var11_5) {
                                return var11_5;
                            }
                            ** GOTO lbl25
                        }
                        case 1: {
                            ctx = (RoutingContext)$continuation.L$1;
                            this = (RedirectHubActiveHandler)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl25:
                            // 2 sources

                            isSGW = (Boolean)v0;
                            $continuation.L$0 = this;
                            $continuation.L$1 = ctx;
                            $continuation.Z$0 = isSGW;
                            $continuation.label = 2;
                            v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                            if (v1 == var11_5) {
                                return var11_5;
                            }
                            ** GOTO lbl40
                        }
                        case 2: {
                            isSGW = $continuation.Z$0;
                            ctx = (RoutingContext)$continuation.L$1;
                            this = (RedirectHubActiveHandler)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl40:
                            // 2 sources

                            partnerConfig = (PartnerConfig)v1;
                            if (isSGW) break;
                            var6_8 = partnerConfig.getMetaBusinessId();
                            noMetaBizId = var6_8 == null || StringsKt.isBlank((CharSequence)var6_8) != false ? 1 : 0;
                            migratedMetaBizId = Intrinsics.areEqual((Object)partnerConfig.getMetaBusinessId(), (Object)"migrated");
                            $continuation.L$0 = ctx;
                            $continuation.L$1 = null;
                            $continuation.I$0 = noMetaBizId;
                            $continuation.Z$0 = migratedMetaBizId;
                            $continuation.label = 3;
                            v2 = AuthzEngine.isAuthorizedOnPartner$default(this.authzEngine, RoleAction.ADMIN, new RoutingContextRoleStore(ctx), false, (Continuation)$continuation, 4, null);
                            if (v2 == var11_5) {
                                return var11_5;
                            }
                            ** GOTO lbl60
                        }
                        case 3: {
                            migratedMetaBizId = $continuation.Z$0;
                            noMetaBizId = $continuation.I$0;
                            ctx = (RoutingContext)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl60:
                            // 2 sources

                            isAdminPartner = (Boolean)v2;
                            v3 = notActivated = noMetaBizId != 0 || migratedMetaBizId != false && isAdminPartner != false;
                            if (!notActivated) {
                                WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)ctx, (String)"/hub", null, (int)0, (int)12, null);
                            }
                            break block14;
                        }
                    }
                    signalsGatewayTermsAccepted = partnerConfig.getSignalsGatewayTermsAccepted();
                    if (signalsGatewayTermsAccepted) {
                        WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)ctx, (String)"/hub", null, (int)0, (int)12, null);
                    }
                }
                ctx.next();
                break block15;
            }
            this.clearSessionCookie(ctx);
            CloudbridgeUserAuthHandler.sendRedirect$default(this, ctx, null, 1, null);
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

