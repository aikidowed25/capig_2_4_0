/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  io.lettuce.core.ScriptOutputType
 *  io.lettuce.core.cluster.api.reactive.RedisAdvancedClusterReactiveCommands
 *  io.micrometer.core.instrument.Counter
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  reactor.core.publisher.Mono
 *  reactor.util.retry.Retry
 *  reactor.util.retry.Retry$RetrySignal
 */
package com.facebook.business.cloudbridge.ratelimit.cache;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.ratelimit.RateLimitConstants;
import com.facebook.business.cloudbridge.ratelimit.RateLimitService;
import com.facebook.business.cloudbridge.ratelimit.cache.RedisRateLimitService;
import io.lettuce.core.ScriptOutputType;
import io.lettuce.core.cluster.api.reactive.RedisAdvancedClusterReactiveCommands;
import io.micrometer.core.instrument.Counter;
import io.vertx.ext.web.RoutingContext;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/ratelimit/cache/RedisRateLimitService;", "Lcom/facebook/business/cloudbridge/ratelimit/RateLimitService;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "reactiveCommands", "Lio/lettuce/core/cluster/api/reactive/RedisAdvancedClusterReactiveCommands;", "", "(Lcom/facebook/business/capig/extension/service/meters/Meters;Lio/lettuce/core/cluster/api/reactive/RedisAdvancedClusterReactiveCommands;)V", "logger", "Lmu/KLogger;", "luaScript", "scriptSha", "throttledRequestsCounter", "Lio/micrometer/core/instrument/Counter;", "isAllowed", "Lreactor/core/publisher/Mono;", "", "pixelId", "qps", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lreactor/core/publisher/Mono;", "keyFor", "rateLimitPerPixel", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-ratelimit.jar-java17"})
public final class RedisRateLimitService
implements RateLimitService {
    @NotNull
    private final RedisAdvancedClusterReactiveCommands<String, String> reactiveCommands;
    @NotNull
    private final Counter throttledRequestsCounter;
    @NotNull
    private final String luaScript;
    @NotNull
    private final KLogger logger;
    @Nullable
    private final String scriptSha;

    public RedisRateLimitService(@NotNull Meters meters, @NotNull RedisAdvancedClusterReactiveCommands<String, String> reactiveCommands) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter(reactiveCommands, (String)"reactiveCommands");
        this.reactiveCommands = reactiveCommands;
        String[] stringArray = new String[]{"target", "total"};
        this.throttledRequestsCounter = meters.counter("ratelimit_throttled", stringArray);
        this.luaScript = "--[[\n  KEYS[1]     \u2013 counter key for this user/window\n  ARGV[1]     \u2013 max allowed requests in window\n  ARGV[2]     \u2013 window duration in seconds\n  Returns 1 if allowed, 0 if denied\n]]\nlocal key       = KEYS[1]\nlocal maxReq    = tonumber(ARGV[1])\nlocal windowSec = tonumber(ARGV[2])\n\n-- Atomically increment (creates key = 1 if missing)\nlocal current = redis.call(\"INCR\", key)\n-- On first increment, set TTL so it auto-expires\n-- Always make sure the key will have it's ttl.\nredis.call(\"EXPIRE\", key, windowSec)\n\nif tonumber(current) > tonumber(ARGV[1]) then\n    -- Rate limit exceeded\n    return 0\nend\n\n-- Request is allowed\nreturn 1";
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.scriptSha = (String)this.reactiveCommands.scriptLoad(this.luaScript).doOnError(arg_0 -> RedisRateLimitService.scriptSha$lambda$0((Function1)new Function1<Throwable, Unit>(this){
            final /* synthetic */ RedisRateLimitService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final void invoke(Throwable err) {
                RedisRateLimitService.access$getLogger$p(this.this$0).warn("Failed to load rate-limit script. Error " + err.getMessage());
            }
        }, arg_0)).retryWhen((Retry)Retry.fixedDelay((long)3L, (Duration)Duration.ofSeconds(3L)).doAfterRetry(arg_0 -> RedisRateLimitService.scriptSha$lambda$1(this, arg_0))).cache().block();
    }

    @NotNull
    public final Mono<Boolean> isAllowed(@NotNull String pixelId, @Nullable Integer qps) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        int windowSec = RateLimitConstants.INSTANCE.getEVALUATION_WINDOW_SECONDS();
        Integer n = qps;
        int allowedRps = n != null ? n.intValue() : RateLimitConstants.INSTANCE.getDEFAULT_RATE_LIMIT();
        int maxHits = allowedRps * windowSec;
        String key = this.keyFor(pixelId);
        Object[] objectArray = new String[]{key};
        Object[] objectArray2 = objectArray;
        objectArray = new String[]{String.valueOf(maxHits), String.valueOf(windowSec)};
        Mono mono = this.reactiveCommands.evalsha(this.scriptSha, ScriptOutputType.INTEGER, objectArray2, objectArray).single().map(arg_0 -> RedisRateLimitService.isAllowed$lambda$2(isAllowed.1.INSTANCE, arg_0)).onErrorResume(arg_0 -> RedisRateLimitService.isAllowed$lambda$3(isAllowed.2.INSTANCE, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)mono, (String)"onErrorResume(...)");
        return mono;
    }

    @Override
    @Nullable
    public Object rateLimitPerPixel(@NotNull RoutingContext ctx, @NotNull String pixelId, @Nullable Integer qps, @NotNull Continuation<? super Unit> $completion) {
        CharSequence charSequence = this.scriptSha;
        if (charSequence == null || charSequence.length() == 0) {
            ctx.next();
            return Unit.INSTANCE;
        }
        this.isAllowed(pixelId, qps).subscribe(arg_0 -> RedisRateLimitService.rateLimitPerPixel$lambda$4((Function1)new Function1<Boolean, Unit>(ctx, this){
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ RedisRateLimitService this$0;
            {
                this.$ctx = $ctx;
                this.this$0 = $receiver;
                super(1);
            }

            public final void invoke(Boolean allowed) {
                Intrinsics.checkNotNull((Object)allowed);
                if (allowed.booleanValue()) {
                    this.$ctx.next();
                } else {
                    RedisRateLimitService.access$getThrottledRequestsCounter$p(this.this$0).increment();
                    this.$ctx.response().setStatusCode(429).end("Too Many Requests");
                }
            }
        }, arg_0), arg_0 -> RedisRateLimitService.rateLimitPerPixel$lambda$5((Function1)new Function1<Throwable, Unit>(ctx){
            final /* synthetic */ RoutingContext $ctx;
            {
                this.$ctx = $ctx;
                super(1);
            }

            public final void invoke(Throwable throwable) {
                this.$ctx.next();
            }
        }, arg_0));
        return Unit.INSTANCE;
    }

    private final String keyFor(String pixelId) {
        long currentWindow = System.currentTimeMillis() / (long)1000 / (long)RateLimitConstants.INSTANCE.getEVALUATION_WINDOW_SECONDS();
        return "ratelimit:{" + pixelId + "}:" + currentWindow;
    }

    private static final void scriptSha$lambda$0(Function1 $tmp0, Object p0) {
        $tmp0.invoke(p0);
    }

    private static final void scriptSha$lambda$1(RedisRateLimitService this$0, Retry.RetrySignal signal) {
        this$0.logger.warn("Retrying to load the script lua after the following failure " + signal.failure().getMessage());
    }

    private static final Boolean isAllowed$lambda$2(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Mono isAllowed$lambda$3(Function1 $tmp0, Object p0) {
        return (Mono)$tmp0.invoke(p0);
    }

    private static final void rateLimitPerPixel$lambda$4(Function1 $tmp0, Object p0) {
        $tmp0.invoke(p0);
    }

    private static final void rateLimitPerPixel$lambda$5(Function1 $tmp0, Object p0) {
        $tmp0.invoke(p0);
    }

    public static final /* synthetic */ Counter access$getThrottledRequestsCounter$p(RedisRateLimitService $this) {
        return $this.throttledRequestsCounter;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(RedisRateLimitService $this) {
        return $this.logger;
    }
}

