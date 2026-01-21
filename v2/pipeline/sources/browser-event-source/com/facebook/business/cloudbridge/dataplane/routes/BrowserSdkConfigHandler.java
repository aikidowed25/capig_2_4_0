/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.future.FutureKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkConfigHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.RoutingContext;
import java.time.Duration;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0094@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkConfigHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "flagUtil", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;", "browserSdkUtil", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;)V", "configOverrideCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkConfigHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final AHPixelFeatureFlagUtil flagUtil;
    @NotNull
    private final BrowserSdkUtil browserSdkUtil;
    @NotNull
    private final AsyncLoadingCache<String, String> configOverrideCache;
    public static final int MAX_AGE_VALUE = 1200;
    public static final int CACHE_TTL = 3600;

    @Inject
    public BrowserSdkConfigHandler(@NotNull AhPixelService ahPixelService, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull AHPixelFeatureFlagUtil flagUtil, @NotNull BrowserSdkUtil browserSdkUtil) {
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)flagUtil, (String)"flagUtil");
        Intrinsics.checkNotNullParameter((Object)browserSdkUtil, (String)"browserSdkUtil");
        this.ahPixelService = ahPixelService;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.flagUtil = flagUtil;
        this.browserSdkUtil = browserSdkUtil;
        Caffeine caffeine = Caffeine.newBuilder().refreshAfterWrite(Duration.ofSeconds(3600L));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"refreshAfterWrite(...)");
        this.configOverrideCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ BrowserSdkConfigHandler this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(String pixelId, Continuation<? super String> $completion) {
                return BrowserSdkConfigHandler.access$getBrowserSdkUtil$p(this.this$0).getSdkConfigs(pixelId, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    /*
     * Unable to fully structure code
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
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkConfigHandler this$0;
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
                pixelId = ctx.pathParam("pixel_id");
                response = ctx.response();
                var6_8 = this.configOverrideCache.get((Object)pixelId);
                Intrinsics.checkNotNullExpressionValue((Object)var6_8, (String)"get(...)");
                $continuation.L$0 = response;
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var6_8, (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                response = (HttpServerResponse)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if ((configJS = (String)v0) == null) {
                    response.setStatusCode(HttpResponseStatus.NOT_FOUND.code()).end();
                    return Unit.INSTANCE;
                }
                response.putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"public, max-age=1200");
                response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/x-javascript;charset=utf-8");
                response.end(configJS);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ BrowserSdkUtil access$getBrowserSdkUtil$p(BrowserSdkConfigHandler $this) {
        return $this.browserSdkUtil;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkConfigHandler$Companion;", "", "()V", "CACHE_TTL", "", "MAX_AGE_VALUE", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

