/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersHandler;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserIWLParametersTransformer;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0094@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "transformer", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserIWLParametersTransformer;)V", "getIwlParams", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameter;", "tenantId", "", "pixelId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserIWLParametersHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final BrowserIWLParametersTransformer transformer;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public BrowserIWLParametersHandler(@NotNull AhPixelService ahPixelService, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull BrowserIWLParametersTransformer transformer) {
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)transformer, (String)"transformer");
        this.ahPixelService = ahPixelService;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.transformer = transformer;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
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
                final /* synthetic */ BrowserIWLParametersHandler this$0;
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
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                response = ctx.response();
                pixelId = ctx.pathParam("pixel_id");
                Intrinsics.checkNotNull((Object)pixelId);
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = pixelId;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(pixelId, (Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                pixelId = (String)$continuation.L$2;
                response = (HttpServerResponse)$continuation.L$1;
                this = (BrowserIWLParametersHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                tenantId = (String)v0;
                if (pixelId == null || tenantId == null) {
                    BrowserIWLParametersHandler.logger.error((Function0)new Function0<Object>(pixelId, tenantId){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$pixelId = $pixelId;
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Pixel or tenant is null, pixelId: " + this.$pixelId + ", tenantId: " + this.$tenantId;
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end("No valid data source or tenant fount.");
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = response;
                $continuation.L$2 = pixelId;
                $continuation.label = 2;
                v1 = this.getIwlParams(tenantId, pixelId, (Continuation<? super List<IWLParameter>>)$continuation);
                ** if (v1 != var10_5) goto lbl44
lbl43:
                // 1 sources

                return var10_5;
lbl44:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                pixelId = (String)$continuation.L$2;
                response = (HttpServerResponse)$continuation.L$1;
                this = (BrowserIWLParametersHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl53:
                    // 2 sources

                    if ((v2 = (List)v1) == null) {
                        v2 = CollectionsKt.emptyList();
                    }
                    iwlParameters = v2;
                    convertedIWLParameters = this.transformer.convertToClientSideIWLParameters(iwlParameters);
                    response.setStatusCode(HttpResponseStatus.OK.code());
                    response.putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"no-cache");
                    response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/json");
                    response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, (CharSequence)"*");
                    response.putHeader(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, (CharSequence)"token");
                    response.putHeader((CharSequence)HttpHeaderNames.PRAGMA, (CharSequence)"public");
                    response.end(Json.encode(convertedIWLParameters));
                }
                catch (Exception e) {
                    BrowserIWLParametersHandler.logger.error((Function0)new Function0<Object>(pixelId, e){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ Exception $e;
                        {
                            this.$pixelId = $pixelId;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to fetch or transform IWL parameters, pixelId: " + this.$pixelId + ", exception: " + this.$e.getMessage() + ", " + this.$e.getCause();
                        }
                    });
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getIwlParams(String var1_1, String var2_2, Continuation<? super List<IWLParameter>> $completion) {
        if (!($completion instanceof getIwlParams.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BrowserIWLParametersHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BrowserIWLParametersHandler.access$getIwlParams(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.ahPixelService.getStorageConfig((String)tenantId, (String)pixelId, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                v1 = (AHPixelStorageConfig)v0;
                if (v1 == null) {
                    return null;
                }
                storageConfig = v1;
                return storageConfig.getIwlParameters();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getIwlParams(BrowserIWLParametersHandler $this, String tenantId, String pixelId, Continuation $completion) {
        return $this.getIwlParams(tenantId, pixelId, (Continuation<? super List<IWLParameter>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/BrowserIWLParametersHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

