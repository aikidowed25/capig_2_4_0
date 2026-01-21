/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.Ticker
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.BrowserSdkConfig;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Ticker;
import io.vertx.ext.web.client.WebClient;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001 B\u00b7\u0002\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012_\u0010\u0004\u001a[\b\u0001\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\u0098\u0001\u0010\u000f\u001a\u0093\u0001\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012]\u0012[\b\u0001\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u001fR\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkCacheWrapper;", "", "browserSdkConfig", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;", "downloadSdkContent", "Lkotlin/Function4;", "Lio/vertx/ext/web/client/WebClient;", "Lkotlin/ParameterName;", "name", "client", "", "isInitialDownload", "", "version", "Lkotlin/coroutines/Continuation;", "reloadSdkContent", "Lkotlin/Function6;", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkHandler;", "webClient", "browserSdkHandler", "configDao", "ticker", "Lcom/github/benmanes/caffeine/cache/Ticker;", "loaderContext", "Lkotlin/coroutines/CoroutineContext;", "(Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function6;Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkHandler;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/github/benmanes/caffeine/cache/Ticker;Lkotlin/coroutines/CoroutineContext;)V", "browserSdkCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "get", "sdkToServe", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkCacheWrapper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AsyncLoadingCache<String, String> browserSdkCache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public BrowserSdkCacheWrapper(@NotNull BrowserSdkConfig browserSdkConfig, @NotNull Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object> downloadSdkContent2, @NotNull Function6<? super ConfigDao, ? super BrowserSdkHandler, ? super WebClient, ? super String, ? super Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, ? super Continuation<? super String>, ? extends Object> reloadSdkContent2, @NotNull WebClient webClient, @NotNull BrowserSdkHandler browserSdkHandler, @NotNull ConfigDao configDao, @NotNull Ticker ticker, @NotNull CoroutineContext loaderContext) {
        Intrinsics.checkNotNullParameter((Object)browserSdkConfig, (String)"browserSdkConfig");
        Intrinsics.checkNotNullParameter(downloadSdkContent2, (String)"downloadSdkContent");
        Intrinsics.checkNotNullParameter(reloadSdkContent2, (String)"reloadSdkContent");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)browserSdkHandler, (String)"browserSdkHandler");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ticker, (String)"ticker");
        Intrinsics.checkNotNullParameter((Object)loaderContext, (String)"loaderContext");
        Caffeine caffeine = Caffeine.newBuilder().ticker(ticker).refreshAfterWrite(Duration.ofSeconds(browserSdkConfig.getOverrideCacheExpiryInSec()));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"refreshAfterWrite(...)");
        this.browserSdkCache = BuildSuspendKt.buildSuspend((Caffeine)caffeine, (CoroutineContext)loaderContext, (SuspendCacheLoader)((SuspendCacheLoader)new SuspendCacheLoader<String, String>(downloadSdkContent2, webClient, reloadSdkContent2, configDao, browserSdkHandler){
            final /* synthetic */ Function4<WebClient, Boolean, String, Continuation<? super String>, Object> $downloadSdkContent;
            final /* synthetic */ WebClient $webClient;
            final /* synthetic */ Function6<ConfigDao, BrowserSdkHandler, WebClient, String, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, Continuation<? super String>, Object> $reloadSdkContent;
            final /* synthetic */ ConfigDao $configDao;
            final /* synthetic */ BrowserSdkHandler $browserSdkHandler;
            {
                this.$downloadSdkContent = $downloadSdkContent;
                this.$webClient = $webClient;
                this.$reloadSdkContent = $reloadSdkContent;
                this.$configDao = $configDao;
                this.$browserSdkHandler = $browserSdkHandler;
            }

            public Object load(String key, Continuation<? super String> $completion) {
                return this.$downloadSdkContent.invoke((Object)this.$webClient, (Object)Boxing.boxBoolean((boolean)true), null, $completion);
            }

            public Object reload(String key, String oldValue, Continuation<? super String> $completion) {
                return this.$reloadSdkContent.invoke((Object)this.$configDao, (Object)this.$browserSdkHandler, (Object)this.$webClient, (Object)oldValue, this.$downloadSdkContent, $completion);
            }
        }));
    }

    public /* synthetic */ BrowserSdkCacheWrapper(BrowserSdkConfig browserSdkConfig, Function4 function4, Function6 function6, WebClient webClient, BrowserSdkHandler browserSdkHandler, ConfigDao configDao, Ticker ticker, CoroutineContext coroutineContext, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x40) != 0) {
            Ticker ticker2 = Ticker.systemTicker();
            Intrinsics.checkNotNullExpressionValue((Object)ticker2, (String)"systemTicker(...)");
            ticker = ticker2;
        }
        if ((n & 0x80) != 0) {
            coroutineContext = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
        }
        this(browserSdkConfig, (Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>)function4, (Function6<? super ConfigDao, ? super BrowserSdkHandler, ? super WebClient, ? super String, ? super Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, ? super Continuation<? super String>, ? extends Object>)function6, webClient, browserSdkHandler, configDao, ticker, coroutineContext);
    }

    @Nullable
    public final Object get(@NotNull String sdkToServe, @NotNull Continuation<? super String> $completion) {
        CompletableFuture completableFuture = this.browserSdkCache.get((Object)sdkToServe);
        Intrinsics.checkNotNullExpressionValue((Object)completableFuture, (String)"get(...)");
        return FutureKt.await((CompletionStage)completableFuture, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkCacheWrapper$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

