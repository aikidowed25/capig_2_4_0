/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.handler;

import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.SchedulerAuthHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0094@\u00a2\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u00020\u0013*\u00020\u0010H\u0084@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/SchedulerAuthHandler;", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeAuthHandler;", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterSecretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;)V", "logger", "Lmu/KLogger;", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasValidAccessToken", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class SchedulerAuthHandler
extends CloudbridgeAuthHandler {
    @NotNull
    private final ClusterType clusterType;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterSecretService clusterSecretService;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final KLogger logger;

    public SchedulerAuthHandler(@NotNull ClusterType clusterType, @NotNull ConfigDao configDao, @NotNull ClusterSecretService clusterSecretService, @NotNull ClusterDataService clusterDataService) {
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterSecretService, (String)"clusterSecretService");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        this.clusterType = clusterType;
        this.configDao = configDao;
        this.clusterSecretService = clusterSecretService;
        this.clusterDataService = clusterDataService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ SchedulerAuthHandler this$0;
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
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 /* !! */  = this;
                $this$handleCoro_u24lambda_u240 /* !! */  = (SchedulerAuthHandler)var4_6 /* !! */ ;
                $i$a$-runCatching-SchedulerAuthHandler$handleCoro$schedulerEnabled$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.label = 1;
                v0 = $this$handleCoro_u24lambda_u240 /* !! */ .clusterDataService.getDataValueAsBoolean("EVENT_BRIDGE_SCHEDULER_CONFIG", "SCHEDULER_ENABLED", (Continuation)$continuation);
                ** if (v0 != var9_5) goto lbl24
lbl23:
                // 1 sources

                return var9_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-SchedulerAuthHandler$handleCoro$schedulerEnabled$1 = false;
                ctx = (RoutingContext)$continuation.L$1;
                this = (SchedulerAuthHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl33:
                    // 2 sources

                    v1 = (Boolean)v0;
                    $this$handleCoro_u24lambda_u240 /* !! */  = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(v1 != null ? v1 : false)));
                }
                catch (Throwable var6_10) {
                    $this$handleCoro_u24lambda_u240 /* !! */  = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var6_10));
                }
                var4_6 /* !! */  = $this$handleCoro_u24lambda_u240 /* !! */ ;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = var4_6 /* !! */ ;
                $continuation.label = 2;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(EventBridgeSchedulerConfig.class), (Continuation)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl54
            }
            case 2: {
                var4_6 /* !! */  = $continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (SchedulerAuthHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl54:
                // 2 sources

                $this$handleCoro_u24lambda_u240 /* !! */  = Boxing.boxBoolean((boolean)((EventBridgeSchedulerConfig)v2).getSchedulerEnabled());
                schedulerEnabled = (Boolean)(Result.isFailure-impl((Object)var4_6 /* !! */ ) != false ? $this$handleCoro_u24lambda_u240 /* !! */  : var4_6 /* !! */ );
                if (!schedulerEnabled) ** GOTO lbl-1000
                $continuation.L$0 = ctx;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.hasValidAccessToken(ctx, (Continuation<? super Boolean>)$continuation);
                if (v3 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl69
            }
            case 3: {
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl69:
                // 2 sources

                if (!((Boolean)v3).booleanValue()) {
                    error = new JsonObject().put("message", (Object)"Unauthorized request");
                    result = new JsonObject().put("data", null).put("errors", (Object)new JsonArray().add((Object)error));
                    ctx.response().setStatusCode(403).end(result.toBuffer());
                } else lbl-1000:
                // 2 sources

                {
                    ctx.next();
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected final Object hasValidAccessToken(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Boolean> $completion) {
        block9: {
            if (!($completion instanceof hasValidAccessToken.1)) ** GOTO lbl-1000
            var5_3 = $completion;
            if ((var5_3.label & -2147483648) != 0) {
                var5_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    /* synthetic */ Object result;
                    final /* synthetic */ SchedulerAuthHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.hasValidAccessToken(null, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = $this$hasValidAccessToken;
                    $continuation.label = 1;
                    v0 = this.clusterSecretService.isSecretAvailable("scheduler-api-key", (Continuation)$continuation);
                    if (v0 == var6_5) {
                        return var6_5;
                    }
                    ** GOTO lbl24
                }
                case 1: {
                    $this$hasValidAccessToken = (RoutingContext)$continuation.L$1;
                    this = (SchedulerAuthHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = $this$hasValidAccessToken;
                    $continuation.label = 2;
                    v1 = this.clusterSecretService.getSecretValue("scheduler-api-key", "api-key", (Continuation)$continuation);
                    if (v1 == var6_5) {
                        return var6_5;
                    }
                    ** GOTO lbl37
                }
                case 2: {
                    $this$hasValidAccessToken = (RoutingContext)$continuation.L$1;
                    this = (SchedulerAuthHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl37:
                    // 2 sources

                    secretValue = (String)v1;
                    v2 = Intrinsics.areEqual((Object)secretValue, (Object)this.accessToken($this$hasValidAccessToken));
                    break block9;
                }
            }
            v2 = false;
        }
        return Boxing.boxBoolean((boolean)v2);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

