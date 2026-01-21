/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.Ticker
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Ticker;
import java.lang.invoke.LambdaMetafactory;
import java.time.Duration;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0003B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\rH\u0096@\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0014R,\u0010\t\u001a \u0012\u0004\u0012\u00020\u000b\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\r0\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "delegate", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;)V", "ticker", "Lcom/github/benmanes/caffeine/cache/Ticker;", "loaderContext", "Lkotlin/coroutines/CoroutineContext;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/github/benmanes/caffeine/cache/Ticker;Lkotlin/coroutines/CoroutineContext;)V", "cache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Ljava/util/Optional;", "", "createOrReplaceSecret", "", "name", "secret", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecret", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecretValue", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidate", "isSecretAvailable", "", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class ClusterSecretServiceCacheWrapper
implements ClusterSecretService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterSecretService delegate;
    @NotNull
    private final AsyncLoadingCache<String, Optional<Map<String, String>>> cache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final Duration CACHE_REFRESH_DURATION = Duration.ofMinutes(15L);
    private static final Duration CACHE_EXPIRE_DURATION = Duration.ofMinutes(20L);

    public ClusterSecretServiceCacheWrapper(@NotNull ClusterSecretService delegate, @NotNull Ticker ticker, @NotNull CoroutineContext loaderContext) {
        Intrinsics.checkNotNullParameter((Object)delegate, (String)"delegate");
        Intrinsics.checkNotNullParameter((Object)ticker, (String)"ticker");
        Intrinsics.checkNotNullParameter((Object)loaderContext, (String)"loaderContext");
        this.delegate = delegate;
        Caffeine caffeine = Caffeine.newBuilder().ticker(ticker).refreshAfterWrite(CACHE_REFRESH_DURATION).expireAfterWrite(CACHE_EXPIRE_DURATION);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        this.cache = BuildSuspendKt.buildSuspend((Caffeine)caffeine, (CoroutineContext)loaderContext, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ ClusterSecretServiceCacheWrapper this$0;
            {
                this.this$0 = $receiver;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object load(String var1_1, Continuation<? super Optional<Map<String, String>>> $completion) {
                if (!($completion instanceof cache.load.1)) ** GOTO lbl-1000
                var7_3 = $completion;
                if ((var7_3.label & -2147483648) != 0) {
                    var7_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        final /* synthetic */ cache.1<K, V> this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        public final Object invokeSuspend(Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.load(null, (Continuation<Optional<Map<String, String>>>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        ClusterSecretServiceCacheWrapper.access$getLogger$cp().debug((Function0)new Function0<Object>((String)name){
                            final /* synthetic */ String $name;
                            {
                                this.$name = $name;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Reading from db for name: " + this.$name;
                            }
                        });
                        $continuation.label = 1;
                        v0 = ClusterSecretServiceCacheWrapper.access$getDelegate$p(this.this$0).getSecret((String)name, (Continuation)$continuation);
                        ** if (v0 != var8_5) goto lbl19
lbl18:
                        // 1 sources

                        return var8_5;
lbl19:
                        // 1 sources

                        ** GOTO lbl25
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl25:
                            // 2 sources

                            var4_6 /* !! */  = Optional.of(v0);
                        }
                        catch (NoSuchElementException var5_7) {
                            var4_6 /* !! */  = Optional.empty();
                        }
                        var3_8 = var4_6 /* !! */ ;
                        Intrinsics.checkNotNull(var3_8);
                        return var3_8;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        });
    }

    public /* synthetic */ ClusterSecretServiceCacheWrapper(ClusterSecretService clusterSecretService, Ticker ticker, CoroutineContext coroutineContext, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            Ticker ticker2 = Ticker.systemTicker();
            Intrinsics.checkNotNullExpressionValue((Object)ticker2, (String)"systemTicker(...)");
            ticker = ticker2;
        }
        if ((n & 4) != 0) {
            coroutineContext = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
        }
        this(clusterSecretService, ticker, coroutineContext);
    }

    @Inject
    public ClusterSecretServiceCacheWrapper(@NotNull ClusterSecretService delegate) {
        Intrinsics.checkNotNullParameter((Object)delegate, (String)"delegate");
        Ticker ticker = Ticker.systemTicker();
        Intrinsics.checkNotNullExpressionValue((Object)ticker, (String)"systemTicker(...)");
        this(delegate, ticker, (CoroutineContext)EmptyCoroutineContext.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getSecret(@NotNull String var1_1, @NotNull Continuation<? super Map<String, String>> $completion) {
        if (!($completion instanceof getSecret.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ClusterSecretServiceCacheWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSecret(null, (Continuation<? super Map<String, String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this.cache.get((Object)name);
                Intrinsics.checkNotNullExpressionValue((Object)var3_6, (String)"get(...)");
                $continuation.L$0 = name;
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var3_6, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = ((Optional)v0).orElseThrow((Supplier<NoSuchElementException>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, getSecret$lambda$0(java.lang.String ), ()Ljava/util/NoSuchElementException;)((String)name));
                Intrinsics.checkNotNullExpressionValue(v1, (String)"orElseThrow(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getSecretValue(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getSecretValue.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ClusterSecretServiceCacheWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSecretValue(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = name;
                $continuation.L$1 = key;
                $continuation.label = 1;
                v0 = this.getSecret(name, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                key = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (String)((Map)v0).get(key);
                if (v1 == null) {
                    throw new IndexOutOfBoundsException("key " + key + " not found in " + name);
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object isSecretAvailable(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isSecretAvailable.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ClusterSecretServiceCacheWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isSecretAvailable(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this.cache.get((Object)name);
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

                return Boxing.boxBoolean((boolean)((Optional)v0).isPresent());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object createOrReplaceSecret(@NotNull String var1_1, @NotNull Map<String, String> var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createOrReplaceSecret.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ClusterSecretServiceCacheWrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createOrReplaceSecret(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = name;
                $continuation.label = 1;
                v0 = this.delegate.createOrReplaceSecret(name, (Map)secret, (Continuation)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                name = (String)$continuation.L$1;
                this = (ClusterSecretServiceCacheWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                this.cache.synchronous().refresh((Object)name);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final void invalidate(@NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.cache.synchronous().invalidate((Object)name);
    }

    private static final NoSuchElementException getSecret$lambda$0(String $name) {
        return new NoSuchElementException("secret " + $name + " not found");
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ ClusterSecretService access$getDelegate$p(ClusterSecretServiceCacheWrapper $this) {
        return $this.delegate;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "CACHE_REFRESH_DURATION", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

