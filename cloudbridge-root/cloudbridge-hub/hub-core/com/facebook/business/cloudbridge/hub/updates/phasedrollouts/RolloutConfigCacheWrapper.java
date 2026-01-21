/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.Ticker
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.future.FutureKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfig;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Ticker;
import java.time.Duration;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0011R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigCacheWrapper;", "", "configManager", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigReadManager;", "timeToRefresh", "Ljava/time/Duration;", "ticker", "Lcom/github/benmanes/caffeine/cache/Ticker;", "loaderContext", "Lkotlin/coroutines/CoroutineContext;", "(Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigReadManager;Ljava/time/Duration;Lcom/github/benmanes/caffeine/cache/Ticker;Lkotlin/coroutines/CoroutineContext;)V", "cache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfig;", "getConfigByVersion", "version", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RolloutConfigCacheWrapper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RolloutConfigReadManager configManager;
    @NotNull
    private final AsyncLoadingCache<String, RolloutConfig> cache;
    private static final Duration CACHE_REFRESH_DURATION = Duration.ofMinutes(10L);
    private static final Duration CACHE_EXPIRE_DURATION = Duration.ofDays(1L);

    @Inject
    public RolloutConfigCacheWrapper(@NotNull RolloutConfigReadManager configManager, @NotNull Duration timeToRefresh, @NotNull Ticker ticker, @NotNull CoroutineContext loaderContext) {
        Intrinsics.checkNotNullParameter((Object)configManager, (String)"configManager");
        Intrinsics.checkNotNullParameter((Object)timeToRefresh, (String)"timeToRefresh");
        Intrinsics.checkNotNullParameter((Object)ticker, (String)"ticker");
        Intrinsics.checkNotNullParameter((Object)loaderContext, (String)"loaderContext");
        this.configManager = configManager;
        Caffeine caffeine = Caffeine.newBuilder().refreshAfterWrite(timeToRefresh).expireAfterWrite(CACHE_EXPIRE_DURATION).ticker(ticker);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"ticker(...)");
        this.cache = BuildSuspendKt.buildSuspend((Caffeine)caffeine, (CoroutineContext)loaderContext, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ RolloutConfigCacheWrapper this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(String version, Continuation<? super RolloutConfig> $completion) {
                return RolloutConfigCacheWrapper.access$getConfigManager$p(this.this$0).getConfigByVersion(version, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        });
    }

    public /* synthetic */ RolloutConfigCacheWrapper(RolloutConfigReadManager rolloutConfigReadManager, Duration duration, Ticker ticker, CoroutineContext coroutineContext, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            Duration duration2 = CACHE_REFRESH_DURATION;
            Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"CACHE_REFRESH_DURATION");
            duration = duration2;
        }
        if ((n & 4) != 0) {
            Ticker ticker2 = Ticker.systemTicker();
            Intrinsics.checkNotNullExpressionValue((Object)ticker2, (String)"systemTicker(...)");
            ticker = ticker2;
        }
        if ((n & 8) != 0) {
            coroutineContext = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
        }
        this(rolloutConfigReadManager, duration, ticker, coroutineContext);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getConfigByVersion(@NotNull String var1_1, @NotNull Continuation<? super RolloutConfig> $completion) {
        if (!($completion instanceof getConfigByVersion.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RolloutConfigCacheWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getConfigByVersion(null, (Continuation<? super RolloutConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this.cache.get((Object)version);
                Intrinsics.checkNotNullExpressionValue((Object)var3_6, (String)"get(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var3_6, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"await(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ RolloutConfigReadManager access$getConfigManager$p(RolloutConfigCacheWrapper $this) {
        return $this.configManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigCacheWrapper$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "CACHE_REFRESH_DURATION", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

