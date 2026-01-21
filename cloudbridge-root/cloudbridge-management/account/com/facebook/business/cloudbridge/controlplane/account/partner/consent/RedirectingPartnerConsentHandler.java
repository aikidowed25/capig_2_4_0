/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.partner.consent;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RedirectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RedirectingPartnerConsentHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class RedirectingPartnerConsentHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    public static final String ACTIVATE_PATH = "/hub/activate/";
    @NotNull
    public static final String MIGRATED = "migrated";

    @Inject
    public RedirectingPartnerConsentHandler(@NotNull ConfigDao configDao, @NotNull AuthzEngine authzEngine, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.configDao = configDao;
        this.authzEngine = authzEngine;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        block14: {
            if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
            var7_3 = $completion;
            if ((var7_3.label & -2147483648) != 0) {
                var7_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ RedirectingPartnerConsentHandler this$0;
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
                    ctx.request().pause();
                    if (Intrinsics.areEqual((Object)ctx.normalizedPath(), (Object)"/hub/activate/")) break block14;
                    v0 = ctx.normalizedPath();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"normalizedPath(...)");
                    if (StringsKt.contains$default((CharSequence)v0, (CharSequence)"static", (boolean)false, (int)2, null)) break block14;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.label = 1;
                    v1 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                    if (v1 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl30
                }
                case 1: {
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (RedirectingPartnerConsentHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl30:
                    // 2 sources

                    isSGW = (Boolean)v1;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.Z$0 = isSGW;
                    $continuation.label = 2;
                    v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                    if (v2 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl45
                }
                case 2: {
                    isSGW = $continuation.Z$0;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (RedirectingPartnerConsentHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl45:
                    // 2 sources

                    partnerConfig = (PartnerConfig)v2;
                    if (isSGW) break;
                    var5_8 = partnerConfig.getMetaBusinessId();
                    if (var5_8 == null || StringsKt.isBlank((CharSequence)var5_8) != false) ** GOTO lbl62
                    $continuation.L$0 = ctx;
                    $continuation.L$1 = partnerConfig;
                    $continuation.label = 3;
                    v3 = AuthzEngine.isAuthorizedOnPartner$default(this.authzEngine, RoleAction.ADMIN, new RoutingContextRoleStore(ctx), false, (Continuation)$continuation, 4, null);
                    if (v3 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl61
                }
                case 3: {
                    partnerConfig = (PartnerConfig)$continuation.L$1;
                    ctx = (RoutingContext)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl61:
                    // 2 sources

                    if (!((Boolean)v3).booleanValue() || !Intrinsics.areEqual((Object)partnerConfig.getMetaBusinessId(), (Object)"migrated")) break block14;
lbl62:
                    // 2 sources

                    WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)ctx, (String)"/hub/activate/", null, (int)0, (int)12, null);
                    break block14;
                }
            }
            signalsGatewayTermsAccepted = partnerConfig.getSignalsGatewayTermsAccepted();
            if (!signalsGatewayTermsAccepted) {
                WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)ctx, (String)"/hub/activate/", null, (int)0, (int)12, null);
            }
        }
        ctx.request().resume();
        ctx.next();
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RedirectingPartnerConsentHandler$Companion;", "", "()V", "ACTIVATE_PATH", "", "MIGRATED", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

