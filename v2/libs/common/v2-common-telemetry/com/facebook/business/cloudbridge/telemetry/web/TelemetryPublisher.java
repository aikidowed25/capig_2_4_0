/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  io.vertx.core.Future
 *  io.vertx.core.MultiMap
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.random.Random
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.web;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.Future;
import io.vertx.core.MultiMap;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "getPublishUrl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logToManagedLoggingService", "", "payload", "Lio/vertx/core/json/JsonObject;", "publish", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishTelemetryData", "", "telemetryData", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class TelemetryPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final long MAX_DELAY_MS = 300000L;

    @Inject
    public TelemetryPublisher(@NotNull WebClient webClient, @NotNull ConfigAccessor configAccessor, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.webClient = webClient;
        this.configAccessor = configAccessor;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
        this.scopes = scopes;
    }

    @Nullable
    public final Object publishTelemetryData(@NotNull JsonObject telemetryData, @NotNull Continuation<? super Boolean> $completion) {
        logger.info((Function0)publishTelemetryData.2.INSTANCE);
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        return BuildersKt.async$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, telemetryData, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ TelemetryPublisher this$0;
            final /* synthetic */ JsonObject $telemetryData;
            {
                this.this$0 = $receiver;
                this.$telemetryData = $telemetryData;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var3_4 /* !! */  = $this$async = (CoroutineScope)this.L$0;
                        var4_5 = this.this$0;
                        var5_6 /* !! */  = this.$telemetryData;
                        $i$a$-runCatching-TelemetryPublisher$publishTelemetryData$3$1 = false;
                        this.L$0 = var4_5;
                        this.L$1 = var5_6 /* !! */ ;
                        this.label = 1;
                        v0 = DelayKt.delay((long)Random.Default.nextLong(300000L), (Continuation)this);
                        ** if (v0 != var8_2) goto lbl18
lbl17:
                        // 1 sources

                        return var8_2;
lbl18:
                        // 1 sources

                        ** GOTO lbl27
                    }
                    case 1: {
                        $i$a$-runCatching-TelemetryPublisher$publishTelemetryData$3$1 = false;
                        var5_6 /* !! */  = (JsonObject)this.L$1;
                        var4_5 = (TelemetryPublisher)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl27:
                        // 2 sources

                        var4_5.logToManagedLoggingService(var5_6 /* !! */ );
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v1 = var4_5.publish(var5_6 /* !! */ , (Continuation<? super HttpResponse<Buffer>>)this);
                        ** if (v1 != var8_2) goto lbl34
lbl33:
                        // 1 sources

                        return var8_2;
lbl34:
                        // 1 sources

                        ** GOTO lbl41
                    }
                    case 2: {
                        $i$a$-runCatching-TelemetryPublisher$publishTelemetryData$3$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl41:
                            // 2 sources

                            var6_9 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)true));
                        }
                        catch (Throwable $i$a$-runCatching-TelemetryPublisher$publishTelemetryData$3$1) {
                            var6_9 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-TelemetryPublisher$publishTelemetryData$3$1));
                        }
                        var3_4 /* !! */  = var6_9;
                        var4_5 = this.$telemetryData;
                        v2 = Result.exceptionOrNull-impl((Object)var3_4 /* !! */ );
                        if (v2 != null) {
                            e /* !! */  = var5_6 /* !! */  = v2;
                            $i$a$-onFailure-TelemetryPublisher$publishTelemetryData$3$2 = false;
                            TelemetryPublisher.access$getLogger$cp().error((Throwable)e /* !! */ , (Function0)new Function0<Object>((JsonObject)var4_5){
                                final /* synthetic */ JsonObject $telemetryData;
                                {
                                    this.$telemetryData = $telemetryData;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Failed to publish telemetry metrics data with data " + this.$telemetryData;
                                }
                            });
                        }
                        var4_5 = Boxing.boxBoolean((boolean)false);
                        return Result.isFailure-impl((Object)var3_4 /* !! */ ) != false ? var4_5 : var3_4 /* !! */ ;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null).await($completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object publish(@NotNull JsonObject var1_1, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        if (!($completion instanceof publish.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TelemetryPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publish(null, (Continuation<? super HttpResponse<Buffer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.label = 1;
                v0 = this.getPublishUrl((Continuation<? super String>)$continuation);
                if (v0 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                payload = (JsonObject)$continuation.L$1;
                this = (TelemetryPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                url = (String)v0;
                payload.put("instance_id", (Object)this.clusterMetadata.getInstanceId());
                payload.put("cluster_type", (Object)this.clusterMetadata.getClusterType().getValue());
                var9_7 = "host_url";
                var8_8 = payload;
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.L$2 = url;
                $continuation.L$3 = var8_8;
                $continuation.L$4 = var9_7;
                $continuation.label = 2;
                v1 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v1 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl49
            }
            case 2: {
                var9_7 = (String)$continuation.L$4;
                var8_8 = (JsonObject)$continuation.L$3;
                url = (String)$continuation.L$2;
                payload = (JsonObject)$continuation.L$1;
                this = (TelemetryPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                var10_9 = v1;
                var8_8.put(var9_7, var10_9);
                urlPathJoiner = StringsKt.endsWith$default((String)url, (String)"/", (boolean)false, (int)2, null) != false ? "" : "/";
                absUrl = url + urlPathJoiner + "cloudbridge_logging_events";
                form = MultiMap.caseInsensitiveMultiMap();
                form.set("access_token", "533664028219413|d8ab15d291ab172ae52b2f3519c74703");
                form.set("data", Json.encode((Object)payload));
                var7_13 = this.webClient.postAbs(absUrl).sendForm(form);
                Intrinsics.checkNotNullExpressionValue((Object)var7_13, (String)"sendForm(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = VertxCoroutineKt.coAwait((Future)var7_13, (Continuation)$continuation);
                if (v2 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl74
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl74:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"coAwait(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final void logToManagedLoggingService(@NotNull JsonObject payload) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        logger.info((Function0)new Function0<Object>(payload){
            final /* synthetic */ JsonObject $payload;
            {
                this.$payload = $payload;
                super(0);
            }

            public final Object invoke() {
                return "Telemetry log" + Json.encode((Object)this.$payload);
            }
        });
    }

    /*
     * Unable to fully structure code
     */
    private final Object getPublishUrl(Continuation<? super String> $completion) {
        if (!($completion instanceof getPublishUrl.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TelemetryPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TelemetryPublisher.access$getPublishUrl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return ((SolutionsHubConfig)v0).getTelemetryPublishServiceUrl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ Object access$getPublishUrl(TelemetryPublisher $this, Continuation $completion) {
        return $this.getPublishUrl((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher$Companion;", "", "()V", "MAX_DELAY_MS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

