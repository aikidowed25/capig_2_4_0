/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.InstanceMetadataHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/handler/InstanceMetadataHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class InstanceMetadataHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final DomainHelper domainHelper;

    @Inject
    public InstanceMetadataHandler(@NotNull ClusterMetadata clusterMetadata, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        this.clusterMetadata = clusterMetadata;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.domainHelper = domainHelper;
    }

    /*
     * Unable to fully structure code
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
                Object L$3;
                Object L$4;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ InstanceMetadataHandler this$0;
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
        var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var7_6 = this.clusterMetadata.getClusterType();
                var6_7 = this.clusterMetadata.getInstanceId();
                var5_8 = this.clusterMetadata.getAppVersion();
                var4_9 = 1;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = var5_8;
                $continuation.L$3 = var6_7;
                $continuation.L$4 = var7_6;
                $continuation.I$0 = var4_9;
                $continuation.label = 1;
                v0 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v0 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                var4_9 = $continuation.I$0;
                var7_6 = (ClusterType)$continuation.L$4;
                var6_7 = (String)$continuation.L$3;
                var5_8 = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (InstanceMetadataHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                var8_10 = v0;
                var8_10 = "https://" + var8_10;
                $continuation.L$0 = ctx;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = var6_7;
                $continuation.L$3 = var7_6;
                $continuation.L$4 = var8_10;
                $continuation.I$0 = var4_9;
                $continuation.label = 2;
                v1 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v1 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl58
            }
            case 2: {
                var4_9 = $continuation.I$0;
                var8_10 = (String)$continuation.L$4;
                var7_6 = (ClusterType)$continuation.L$3;
                var6_7 = (String)$continuation.L$2;
                var5_8 = (String)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                var9_11 = v1;
                var12_12 = "https://" + var9_11;
                var13_13 = var8_10;
                var14_14 = var7_6;
                var15_15 = var6_7;
                var16_16 = var5_8;
                var17_17 = var4_9;
                message = JsonObject.mapFrom((Object)new InstanceMetadata(var17_17 != 0, var16_16, var15_15, var14_14, (String)var13_13, var12_12));
                ctx.response().end(Json.encodePrettily((Object)message));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

