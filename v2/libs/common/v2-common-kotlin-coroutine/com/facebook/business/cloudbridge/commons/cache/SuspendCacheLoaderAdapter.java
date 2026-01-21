/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.AsyncCacheLoader
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.ExecutorsKt
 *  kotlinx.coroutines.future.FutureKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.cache;

import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.github.benmanes.caffeine.cache.AsyncCacheLoader;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u00a2\u0006\u0002\u0010\bJ%\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0016\u00a2\u0006\u0002\u0010\u000eJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\rH\u0016\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/commons/cache/SuspendCacheLoaderAdapter;", "K", "V", "Lcom/github/benmanes/caffeine/cache/AsyncCacheLoader;", "context", "Lkotlin/coroutines/CoroutineContext;", "loader", "Lcom/facebook/business/cloudbridge/commons/cache/SuspendCacheLoader;", "(Lkotlin/coroutines/CoroutineContext;Lcom/facebook/business/cloudbridge/commons/cache/SuspendCacheLoader;)V", "asyncLoad", "Ljava/util/concurrent/CompletableFuture;", "key", "executor", "Ljava/util/concurrent/Executor;", "(Ljava/lang/Object;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;", "asyncReload", "oldValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
public final class SuspendCacheLoaderAdapter<K, V>
implements AsyncCacheLoader<K, V> {
    @NotNull
    private final CoroutineContext context;
    @NotNull
    private final SuspendCacheLoader<K, V> loader;

    public SuspendCacheLoaderAdapter(@NotNull CoroutineContext context, @NotNull SuspendCacheLoader<K, V> loader) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter(loader, (String)"loader");
        this.context = context;
        this.loader = loader;
    }

    public /* synthetic */ SuspendCacheLoaderAdapter(CoroutineContext coroutineContext, SuspendCacheLoader suspendCacheLoader, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            coroutineContext = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
        }
        this(coroutineContext, suspendCacheLoader);
    }

    @NotNull
    public CompletableFuture<? extends V> asyncLoad(K key, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter((Object)executor, (String)"executor");
        return FutureKt.asCompletableFuture((Deferred)BuildersKt.async$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)this.context.plus((CoroutineContext)ExecutorsKt.from((Executor)executor))), null, null, (Function2)new Function2<CoroutineScope, Continuation<? super V>, Object>(this, key, null){
            int label;
            final /* synthetic */ SuspendCacheLoaderAdapter<K, V> this$0;
            final /* synthetic */ K $key;
            {
                this.this$0 = $receiver;
                this.$key = $key;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = SuspendCacheLoaderAdapter.access$getLoader$p(this.this$0).load(this.$key, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super V> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (int)3, null));
    }

    @NotNull
    public CompletableFuture<V> asyncReload(K key, V oldValue, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter((Object)executor, (String)"executor");
        return FutureKt.asCompletableFuture((Deferred)BuildersKt.async$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)this.context.plus((CoroutineContext)ExecutorsKt.from((Executor)executor))), null, null, (Function2)new Function2<CoroutineScope, Continuation<? super V>, Object>(this, key, oldValue, null){
            int label;
            final /* synthetic */ SuspendCacheLoaderAdapter<K, V> this$0;
            final /* synthetic */ K $key;
            final /* synthetic */ V $oldValue;
            {
                this.this$0 = $receiver;
                this.$key = $key;
                this.$oldValue = $oldValue;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = SuspendCacheLoaderAdapter.access$getLoader$p(this.this$0).reload(this.$key, this.$oldValue, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super V> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (int)3, null));
    }

    public static final /* synthetic */ SuspendCacheLoader access$getLoader$p(SuspendCacheLoaderAdapter $this) {
        return $this.loader;
    }
}

