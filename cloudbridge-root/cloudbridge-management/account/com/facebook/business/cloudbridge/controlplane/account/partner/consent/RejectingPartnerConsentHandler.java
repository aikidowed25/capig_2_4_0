/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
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
package com.facebook.business.cloudbridge.controlplane.account.partner.consent;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RejectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/partner/consent/RejectingPartnerConsentHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class RejectingPartnerConsentHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;

    @Inject
    public RejectingPartnerConsentHandler(@NotNull ConfigAccessor configAccessor, @NotNull ClusterMetadata clusterMetadata, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.configAccessor = configAccessor;
        this.clusterMetadata = clusterMetadata;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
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
                final /* synthetic */ RejectingPartnerConsentHandler this$0;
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
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (RejectingPartnerConsentHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                isSGW = (Boolean)v0;
                $continuation.L$0 = ctx;
                $continuation.L$1 = null;
                $continuation.Z$0 = isSGW;
                $continuation.label = 2;
                v1 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl38
            }
            case 2: {
                isSGW = $continuation.Z$0;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                partnerConfig = (PartnerConfig)v1;
                if (!isSGW) {
                    var5_8 = partnerConfig.getMetaBusinessId();
                    if (var5_8 == null || StringsKt.isBlank((CharSequence)var5_8) != false) {
                        ctx.response().setStatusCode(403).end();
                    }
                } else if (!partnerConfig.getSignalsGatewayTermsAccepted()) {
                    ctx.response().setStatusCode(403).end();
                }
                ctx.next();
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

