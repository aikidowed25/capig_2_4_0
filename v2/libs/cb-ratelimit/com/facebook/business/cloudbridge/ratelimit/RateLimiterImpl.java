/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.ratelimit;

import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.ratelimit.RateLimitService;
import com.facebook.business.cloudbridge.ratelimit.RateLimiter;
import com.facebook.business.cloudbridge.ratelimit.RateLimiterImpl;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/ratelimit/RateLimiterImpl;", "Lcom/facebook/business/cloudbridge/ratelimit/RateLimiter;", "rateLimitService", "Lcom/facebook/business/cloudbridge/ratelimit/RateLimitService;", "configImageWrapper", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageCacheWrapper;", "(Lcom/facebook/business/cloudbridge/ratelimit/RateLimitService;Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageCacheWrapper;)V", "getConfigImageWrapper", "()Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageCacheWrapper;", "logger", "Lmu/KLogger;", "getRateLimitService", "()Lcom/facebook/business/cloudbridge/ratelimit/RateLimitService;", "getPixelQPS", "", "pixelId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rateLimitPerPixel", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-ratelimit.jar-java17"})
public final class RateLimiterImpl
implements RateLimiter {
    @NotNull
    private final RateLimitService rateLimitService;
    @NotNull
    private final ConfigImageCacheWrapper configImageWrapper;
    @NotNull
    private final KLogger logger;

    @Inject
    public RateLimiterImpl(@NotNull RateLimitService rateLimitService, @NotNull ConfigImageCacheWrapper configImageWrapper) {
        Intrinsics.checkNotNullParameter((Object)rateLimitService, (String)"rateLimitService");
        Intrinsics.checkNotNullParameter((Object)configImageWrapper, (String)"configImageWrapper");
        this.rateLimitService = rateLimitService;
        this.configImageWrapper = configImageWrapper;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final RateLimitService getRateLimitService() {
        return this.rateLimitService;
    }

    @NotNull
    public final ConfigImageCacheWrapper getConfigImageWrapper() {
        return this.configImageWrapper;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object rateLimitPerPixel(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof rateLimitPerPixel.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ RateLimiterImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.rateLimitPerPixel(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = ctx.body().asJsonObject();
                v1 = v0 != null ? v0.getString("fb.pixel_id") : null;
                if (v1 == null) {
                    v1 = "";
                }
                if (StringsKt.isBlank((CharSequence)(pixelId = v1))) {
                    ctx.next();
                    break;
                }
                var6_7 = pixelId;
                var5_8 = ctx;
                var4_9 = this.rateLimitService;
                $continuation.L$0 = var4_9;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = var6_7;
                $continuation.label = 1;
                v2 = this.getPixelQPS(pixelId, (Continuation<? super Integer>)$continuation);
                if (v2 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                var6_7 = (String)$continuation.L$2;
                var5_8 = (RoutingContext)$continuation.L$1;
                var4_9 = (RateLimitService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                var7_10 = v2;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = var4_9.rateLimitPerPixel(var5_8, var6_7, (Integer)var7_10, (Continuation<? super Unit>)$continuation);
                if (v3 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl48
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl48:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getPixelQPS(@NotNull String var1_1, @NotNull Continuation<? super Integer> $completion) {
        if (!($completion instanceof getPixelQPS.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ RateLimiterImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPixelQPS(null, (Continuation<? super Integer>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.label = 1;
                v0 = this.configImageWrapper.getTenantIdByDataSource(pixelId, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                pixelId = (String)$continuation.L$1;
                this = (RateLimiterImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    return null;
                }
                tenantId = v1;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = this.configImageWrapper.getDataSource(tenantId, pixelId, (Continuation)$continuation);
                if (v2 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl38
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl38:
                // 2 sources

                v3 = (DataSourceConfig)v2;
                if (v3 == null) {
                    return null;
                }
                datasource = v3;
                if (datasource.getCustomConfigs().containsKey("rateLimitQps")) {
                    v4 = (String)datasource.getCustomConfigs().get("rateLimitQps");
                    return v4 != null ? Boxing.boxInt((int)Integer.parseInt(v4)) : null;
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

