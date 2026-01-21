/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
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
package com.facebook.business.cloudbridge.controlplane.account.user.admin.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapAdminSetupStatus;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.handler.BootstrapSystemAdminSetupHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/handler/BootstrapSystemAdminSetupHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "bootstrapSystemAdminService", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class BootstrapSystemAdminSetupHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final BootstrapSystemAdminService bootstrapSystemAdminService;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    public BootstrapSystemAdminSetupHandler(@NotNull BootstrapSystemAdminService bootstrapSystemAdminService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)bootstrapSystemAdminService, (String)"bootstrapSystemAdminService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.bootstrapSystemAdminService = bootstrapSystemAdminService;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        block9: {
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
                    int I$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ BootstrapSystemAdminSetupHandler this$0;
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
            var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (this.clusterMetadata.getClusterType() != ClusterType.GCP_GKE) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.label = 1;
                    v0 = this.bootstrapSystemAdminService.checkAdminExist((Continuation<? super Boolean>)$continuation);
                    if (v0 == var10_5) {
                        return var10_5;
                    }
                    ** GOTO lbl25
                }
                case 1: {
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (BootstrapSystemAdminSetupHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl25:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) break;
                    var4_6 = 0;
                    $continuation.L$0 = ctx;
                    $continuation.L$1 = null;
                    $continuation.I$0 = var4_6;
                    $continuation.label = 2;
                    v1 = this.bootstrapSystemAdminService.getSetupInstructionsUrl((Continuation<? super String>)$continuation);
                    if (v1 == var10_5) {
                        return var10_5;
                    }
                    ** GOTO lbl40
                }
                case 2: {
                    var4_6 = $continuation.I$0;
                    ctx = (RoutingContext)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl40:
                    // 2 sources

                    var5_7 = v1;
                    var8_8 = (String)var5_7;
                    var9_9 = var4_6;
                    message = JsonObject.mapFrom((Object)new BootstrapAdminSetupStatus(var9_9 != 0, var8_8));
                    ctx.response().end(Json.encodePrettily((Object)message));
                    break block9;
                }
            }
            message = JsonObject.mapFrom((Object)new BootstrapAdminSetupStatus(true, ""));
            ctx.response().end(Json.encodePrettily((Object)message));
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

