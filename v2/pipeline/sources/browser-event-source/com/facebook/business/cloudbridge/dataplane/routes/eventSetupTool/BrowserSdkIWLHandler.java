/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.micrometer.core.instrument.Counter
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.BrowserSdkConfig;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserSdkIWLHandler;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.micrometer.core.instrument.Counter;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ(\u0010\u0014\u001a\u0014 \u0013*\t\u0018\u00010\u0011\u00a2\u0006\u0002\b\u00120\u0011\u00a2\u0006\u0002\b\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\u0016\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u0010\u001dR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R,\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u0010\u0012\u0016\u0012\u0014 \u0013*\t\u0018\u00010\u0011\u00a2\u0006\u0002\b\u00120\u0011\u00a2\u0006\u0002\b\u00120\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserSdkIWLHandler;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "browserSdkConfig", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;)V", "browserSdkEndpointRequest", "Lio/micrometer/core/instrument/Counter;", "scriptContentOverrideCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Lio/vertx/core/buffer/Buffer;", "Lio/vertx/codegen/annotations/Nullable;", "kotlin.jvm.PlatformType", "getScriptContent", "pixelId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTargetUrl", "handle", "", "event", "handleSuspend", "context", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkIWLHandler
implements Handler<RoutingContext> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final Counter browserSdkEndpointRequest;
    @NotNull
    private final AsyncLoadingCache<String, Buffer> scriptContentOverrideCache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int MAX_AGE_VALUE = 86400;

    public BrowserSdkIWLHandler(@NotNull WebClient webClient, @NotNull Meters meters, @NotNull BrowserSdkConfig browserSdkConfig, @NotNull DataSourceIdHelper dataSourceIdHelper) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)browserSdkConfig, (String)"browserSdkConfig");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        this.dataSourceIdHelper = dataSourceIdHelper;
        String[] stringArray = new String[]{"target", "browser_sdk_endpoint"};
        this.browserSdkEndpointRequest = meters.counter("ingress_hit", stringArray);
        Caffeine caffeine = Caffeine.newBuilder().refreshAfterWrite(Duration.ofSeconds(browserSdkConfig.getOverrideCacheExpiryInSec()));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"refreshAfterWrite(...)");
        this.scriptContentOverrideCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(webClient, this){
            final /* synthetic */ WebClient $webClient;
            final /* synthetic */ BrowserSdkIWLHandler this$0;
            {
                this.$webClient = $webClient;
                this.this$0 = $receiver;
            }

            public final Object load(String pixelId, Continuation<? super Buffer> $completion) {
                Future future = this.$webClient.getAbs(BrowserSdkIWLHandler.access$getTargetUrl(this.this$0, pixelId)).send().map(arg_0 -> scriptContentOverrideCache.1.load$lambda$0(scriptContentOverrideCache.1.INSTANCE, arg_0));
                Intrinsics.checkNotNullExpressionValue((Object)future, (String)"map(...)");
                return VertxCoroutineKt.coAwait((Future)future, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }

            private static final Buffer load$lambda$0(Function1 $tmp0, Object p0) {
                return (Buffer)$tmp0.invoke(p0);
            }
        }, (int)1, null);
    }

    private final Object getScriptContent(String pixelId, Continuation<? super Buffer> $completion) {
        CompletableFuture completableFuture = this.scriptContentOverrideCache.get((Object)pixelId);
        Intrinsics.checkNotNullExpressionValue((Object)completableFuture, (String)"get(...)");
        return FutureKt.await((CompletionStage)completableFuture, $completion);
    }

    private final String getTargetUrl(String pixelId) {
        return BrowserSdkConfig.Companion.getIWLTargetUrl(pixelId);
    }

    public void handle(@NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, event, null){
            int label;
            final /* synthetic */ BrowserSdkIWLHandler this$0;
            final /* synthetic */ RoutingContext $event;
            {
                this.this$0 = $receiver;
                this.$event = $event;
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
                        BrowserSdkIWLHandler.access$getBrowserSdkEndpointRequest$p(this.this$0).increment();
                        this.label = 1;
                        Object object3 = BrowserSdkIWLHandler.access$handleSuspend(this.this$0, this.$event, (Continuation)this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object handleSuspend(RoutingContext var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleSuspend.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkIWLHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BrowserSdkIWLHandler.access$handleSuspend(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                pixelId = context.pathParam("pixel_id");
                response = context.response();
                response.putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"public, max-age=86400");
                response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/x-javascript;charset=utf-8");
                response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, (CharSequence)"*");
                response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, (CharSequence)"token");
                response.putHeader((CharSequence)HttpHeaderNames.PRAGMA, (CharSequence)"public");
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = response;
                $continuation.label = 1;
                v0 = DataSourceIdHelper.processWithContext$default((DataSourceIdHelper)this.dataSourceIdHelper, (String)pixelId, (RoutingContext)context, (boolean)false, (Continuation)$continuation, (int)4, null);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl38
            }
            case 1: {
                response = (HttpServerResponse)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (BrowserSdkIWLHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNull((Object)pixelId);
                $continuation.L$0 = pixelId;
                $continuation.L$1 = response;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.getScriptContent(pixelId, (Continuation<? super Buffer>)$continuation);
                ** if (v1 != var8_5) goto lbl50
lbl49:
                // 1 sources

                return var8_5;
lbl50:
                // 1 sources

                ** GOTO lbl58
            }
            case 2: {
                response = (HttpServerResponse)$continuation.L$1;
                pixelId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl58:
                    // 2 sources

                    scriptContent = (Buffer)v1;
                    response.setStatusCode(HttpResponseStatus.OK.code());
                    response.end(scriptContent);
                }
                catch (Exception e) {
                    BrowserSdkIWLHandler.logger.error((Throwable)e, (Function0)new Function0<Object>(pixelId){
                        final /* synthetic */ String $pixelId;
                        {
                            this.$pixelId = $pixelId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to fetch IWL JS, pixelId: " + this.$pixelId;
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.NOT_FOUND.code()).end();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getScriptContent(BrowserSdkIWLHandler $this, String pixelId, Continuation $completion) {
        return $this.getScriptContent(pixelId, (Continuation<? super Buffer>)$completion);
    }

    public static final /* synthetic */ Counter access$getBrowserSdkEndpointRequest$p(BrowserSdkIWLHandler $this) {
        return $this.browserSdkEndpointRequest;
    }

    public static final /* synthetic */ Object access$handleSuspend(BrowserSdkIWLHandler $this, RoutingContext context, Continuation $completion) {
        return $this.handleSuspend(context, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ String access$getTargetUrl(BrowserSdkIWLHandler $this, String pixelId) {
        return $this.getTargetUrl(pixelId);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserSdkIWLHandler$Companion;", "", "()V", "MAX_AGE_VALUE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

