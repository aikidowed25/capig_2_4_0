/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.AsyncCacheLoader
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  kotlin.Metadata
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.CoroutineContext$Key
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.ExecutorsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.cache;

import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoaderAdapter;
import com.github.benmanes.caffeine.cache.AsyncCacheLoader;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aP\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0006\b\u0000\u0012\u0002H\u00030\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\b\u00a8\u0006\t"}, d2={"buildSuspend", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "K", "V", "Lcom/github/benmanes/caffeine/cache/Caffeine;", "context", "Lkotlin/coroutines/CoroutineContext;", "loader", "Lcom/facebook/business/cloudbridge/commons/cache/SuspendCacheLoader;", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBuildSuspend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildSuspend.kt\ncom/facebook/business/cloudbridge/commons/cache/BuildSuspendKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class BuildSuspendKt {
    @NotNull
    public static final <K, V> AsyncLoadingCache<K, V> buildSuspend(@NotNull Caffeine<? super K, ? super V> $this$buildSuspend, @NotNull CoroutineContext context, @NotNull SuspendCacheLoader<K, V> loader) {
        Intrinsics.checkNotNullParameter($this$buildSuspend, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter(loader, (String)"loader");
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher)context.get((CoroutineContext.Key)CoroutineDispatcher.Key);
        if (coroutineDispatcher != null) {
            CoroutineDispatcher it = coroutineDispatcher;
            boolean bl = false;
            $this$buildSuspend.executor(ExecutorsKt.asExecutor((CoroutineDispatcher)it));
        }
        AsyncLoadingCache asyncLoadingCache = $this$buildSuspend.buildAsync((AsyncCacheLoader)new SuspendCacheLoaderAdapter<K, V>(context, loader));
        Intrinsics.checkNotNullExpressionValue((Object)asyncLoadingCache, (String)"buildAsync(...)");
        return asyncLoadingCache;
    }

    public static /* synthetic */ AsyncLoadingCache buildSuspend$default(Caffeine caffeine, CoroutineContext coroutineContext, SuspendCacheLoader suspendCacheLoader, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
        }
        return BuildSuspendKt.buildSuspend(caffeine, coroutineContext, suspendCacheLoader);
    }
}

