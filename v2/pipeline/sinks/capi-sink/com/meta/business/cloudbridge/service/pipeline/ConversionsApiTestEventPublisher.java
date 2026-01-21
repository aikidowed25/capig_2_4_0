/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.meta.business.cloudbridge.service.pipeline.PublishFailureException
 *  com.meta.business.cloudbridge.util.GraphVersionKt
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiPublisherHelperKt;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiTestEventPublisher;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import com.meta.business.cloudbridge.service.pipeline.PublishFailureException;
import com.meta.business.cloudbridge.util.GraphVersionKt;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ.\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0018R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/ConversionsApiTestEventPublisher;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "dataDestDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "partnerAgentService", "Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;)V", "createRequestBody", "Lio/vertx/core/json/JsonObject;", "events", "", "capiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "testEventCode", "", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConversionsApiTestEventPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversionsApiTestEventPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/ConversionsApiTestEventPublisher\n+ 2 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,116:1\n62#2:117\n*S KotlinDebug\n*F\n+ 1 ConversionsApiTestEventPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/ConversionsApiTestEventPublisher\n*L\n107#1:117\n*E\n"})
public final class ConversionsApiTestEventPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestDbDao;
    @NotNull
    private final PartnerAgentService partnerAgentService;
    @NotNull
    private final Counters counters;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public ConversionsApiTestEventPublisher(@NotNull WebClient webClient2, @NotNull DataDestinationDbDaoCacheWrapper dataDestDbDao, @NotNull PartnerAgentService partnerAgentService, @NotNull Counters counters) {
        Intrinsics.checkNotNullParameter((Object)webClient2, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)dataDestDbDao, (String)"dataDestDbDao");
        Intrinsics.checkNotNullParameter((Object)partnerAgentService, (String)"partnerAgentService");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        this.webClient = webClient2;
        this.dataDestDbDao = dataDestDbDao;
        this.partnerAgentService = partnerAgentService;
        this.counters = counters;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object publish(@Nullable ProcessableEvent var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof publish.1)) ** GOTO lbl-1000
        var20_4 = $completion;
        if ((var20_4.label & -2147483648) != 0) {
            var20_4.label -= -2147483648;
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
                final /* synthetic */ ConversionsApiTestEventPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publish(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (event == null) {
                    return Unit.INSTANCE;
                }
                tenantId = event.getTenantId();
                destinationId = event.getDestinationId();
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = testEventCode;
                $continuation.L$3 = destinationId;
                $continuation.label = 1;
                v0 = this.dataDestDbDao.getById(tenantId, destinationId, (Continuation)$continuation);
                if (v0 == var21_6) {
                    return var21_6;
                }
                ** GOTO lbl32
            }
            case 1: {
                destinationId = (String)$continuation.L$3;
                testEventCode = (String)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (ConversionsApiTestEventPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                v1 = dataDestinationConfig = (DataDestinationConfig)v0;
                Intrinsics.checkNotNull((Object)v1);
                if (!v1.getEnabled()) {
                    ConversionsApiTestEventPublisher.logger.info((Function0)new Function0<Object>(destinationId){
                        final /* synthetic */ String $destinationId;
                        {
                            this.$destinationId = $destinationId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "DataDestination is disabled for destinationId: " + this.$destinationId;
                        }
                    });
                    return Unit.INSTANCE;
                }
                capiConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)dataDestinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                if (!ConversionsApiPublisherHelperKt.isValidConfig(dataDestinationConfig, capiConfig)) {
                    return Unit.INSTANCE;
                }
                v2 = capiConfig;
                Intrinsics.checkNotNull((Object)v2);
                validatedCapiConfig = v2;
                sinkId = dataDestinationConfig.getId();
                preparedEvents = CollectionsKt.listOf((Object)JsonObject.mapFrom((Object)event.getServerSideEvent()));
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = validatedCapiConfig;
                $continuation.L$3 = sinkId;
                $continuation.label = 2;
                v3 = this.createRequestBody(preparedEvents, capiConfig, testEventCode, (Continuation<? super JsonObject>)$continuation);
                if (v3 == var21_6) {
                    return var21_6;
                }
                ** GOTO lbl61
            }
            case 2: {
                sinkId = (String)$continuation.L$3;
                validatedCapiConfig = (MetaCAPIConfig)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (ConversionsApiTestEventPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl61:
                // 2 sources

                body = (JsonObject)v3;
                destId = validatedCapiConfig.getDestinationId();
                var13_16 = this;
                $this$publish_u24lambda_u240 = var13_16;
                $i$a$-runCatching-ConversionsApiTestEventPublisher$publish$3 = false;
                version = GraphVersionKt.getSupportedGraphVersion((String)validatedCapiConfig.getApiVersion());
                var17_23 = $this$publish_u24lambda_u240.webClient.postAbs("https://graph.facebook.com//" + version + "/" + destId + "/events").sendJson((Object)body);
                Intrinsics.checkNotNullExpressionValue((Object)var17_23, (String)"sendJson(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = sinkId;
                $continuation.L$3 = destId;
                $continuation.L$4 = $this$publish_u24lambda_u240;
                $continuation.label = 3;
                v4 = VertxCoroutineKt.coAwait((Future)var17_23, (Continuation)$continuation);
                ** if (v4 != var21_6) goto lbl81
lbl80:
                // 1 sources

                return var21_6;
lbl81:
                // 1 sources

                ** GOTO lbl93
            }
            case 3: {
                $i$a$-runCatching-ConversionsApiTestEventPublisher$publish$3 = false;
                $this$publish_u24lambda_u240 = (ConversionsApiTestEventPublisher)$continuation.L$4;
                destId = (String)$continuation.L$3;
                sinkId = (String)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (ConversionsApiTestEventPublisher)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl93:
                    // 2 sources

                    if (!HttpStatusClass.SUCCESS.contains((response = (HttpResponse)v4).statusCode())) {
                        Intrinsics.checkNotNull((Object)response);
                        throw new PublishFailureException(response);
                    }
                    $this$publish_u24lambda_u240.counters.incConversionsAPIPublishSuccess(sinkId, String.valueOf(response.statusCode()));
                    v5 = event.getServerSideEvent().getOriginalEventName();
                    if (v5 == null) {
                        v5 = event.getServerSideEvent().getEventName();
                    }
                    eventName = v5;
                    $this$publish_u24lambda_u240.counters.incEventSent(sinkId, PipelineUtilsKt.getEventName((String)eventName));
                    ConversionsApiTestEventPublisher.logger.debug((Function0)new Function0<Object>((HttpResponse<Buffer>)response){
                        final /* synthetic */ HttpResponse<Buffer> $response;
                        {
                            this.$response = $response;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Conversions API call successful - response: " + this.$response.bodyAsJsonObject();
                        }
                    });
                    var14_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-ConversionsApiTestEventPublisher$publish$3) {
                    var14_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-ConversionsApiTestEventPublisher$publish$3));
                }
                var13_16 = var14_17;
                v6 = Result.exceptionOrNull-impl((Object)var13_16);
                if (v6 != null) {
                    t = var14_17 = v6;
                    $i$a$-onFailure-ConversionsApiTestEventPublisher$publish$4 = false;
                    if (t instanceof PublishFailureException) {
                        responseErrorCode = PipelineUtilsKt.getResponseErrorCode((HttpResponse)((PublishFailureException)t).getResponse(), (KLogger)ConversionsApiTestEventPublisher.logger);
                        v7 = destId;
                        Intrinsics.checkNotNull((Object)v7);
                        this.counters.incConversionsAPIResponseErrorCode(v7, responseErrorCode);
                        ConversionsApiTestEventPublisher.logger.error((Throwable)t, (Function0)new Function0<Object>((Throwable)t, responseErrorCode){
                            final /* synthetic */ Throwable $t;
                            final /* synthetic */ String $responseErrorCode;
                            {
                                this.$t = $t;
                                this.$responseErrorCode = $responseErrorCode;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Conversions API call failed with Http error code: " + ((PublishFailureException)this.$t).getResponse().statusCode() + " with internal error code: " + this.$responseErrorCode + " - response: " + ((PublishFailureException)this.$t).getResponse().body();
                            }
                        });
                    } else {
                        v8 = var18_24 = t.getClass().getSimpleName();
                        if (v8 == null) {
                            v9 = "UnknownException";
                        } else {
                            Intrinsics.checkNotNull((Object)v8);
                            v9 = var18_24;
                        }
                        exception = v9;
                        v10 = destId;
                        Intrinsics.checkNotNull((Object)v10);
                        this.counters.incConversionsAPIResponseErrorCode(v10, "exception." + exception);
                        ConversionsApiTestEventPublisher.logger.error((Throwable)t, (Function0)new Function0<Object>((Throwable)t){
                            final /* synthetic */ Throwable $t;
                            {
                                this.$t = $t;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Conversions API call failed with unknown exception: " + this.$t.getMessage() + " " + this.$t.getCause();
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object createRequestBody(List<? extends JsonObject> var1_1, MetaCAPIConfig var2_2, String var3_3, Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof createRequestBody.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConversionsApiTestEventPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ConversionsApiTestEventPublisher.access$createRequestBody(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $i$f$json = false;
                $this$createRequestBody_u24lambda_u242 = Json.INSTANCE;
                $i$a$-json-ConversionsApiTestEventPublisher$createRequestBody$2 = false;
                var8_11 = new Pair[4];
                v0 = capiConfig;
                if (v0 == null || (v0 = v0.getAccessToken()) == null) {
                    v0 = "";
                }
                var8_11[0] = TuplesKt.to((Object)"access_token", (Object)v0);
                var9_12 = "partner_agent";
                var10_13 = 1;
                var11_14 = var8_11;
                var12_15 = $this$createRequestBody_u24lambda_u242;
                $continuation.L$0 = events;
                $continuation.L$1 = testEventCode;
                $continuation.L$2 = $this$createRequestBody_u24lambda_u242;
                $continuation.L$3 = var8_11;
                $continuation.L$4 = var9_12;
                $continuation.L$5 = var11_14;
                $continuation.L$6 = var12_15;
                $continuation.I$0 = var10_13;
                $continuation.label = 1;
                v1 = this.partnerAgentService.getPartnerAgent((Continuation<? super String>)$continuation);
                if (v1 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl50
            }
            case 1: {
                $i$f$json = false;
                $i$a$-json-ConversionsApiTestEventPublisher$createRequestBody$2 = false;
                var10_13 = $continuation.I$0;
                var12_15 = (Json)$continuation.L$6;
                var11_14 = (Pair[])$continuation.L$5;
                var9_12 = (String)$continuation.L$4;
                var8_11 = (Pair[])$continuation.L$3;
                $this$createRequestBody_u24lambda_u242 = (Json)$continuation.L$2;
                testEventCode = (String)$continuation.L$1;
                events = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl50:
                // 2 sources

                var13_16 = v1;
                var11_14[var10_13] = TuplesKt.to((Object)var9_12, (Object)var13_16);
                var8_11[2] = TuplesKt.to((Object)"data", (Object)JsonKt.array((Json)$this$createRequestBody_u24lambda_u242, (Iterable)events));
                var8_11[3] = TuplesKt.to((Object)"test_event_code", (Object)testEventCode);
                return JsonKt.obj((Json)var12_15, (Pair[])var8_11);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$createRequestBody(ConversionsApiTestEventPublisher $this, List events, MetaCAPIConfig capiConfig, String testEventCode, Continuation $completion) {
        return $this.createRequestBody(events, capiConfig, testEventCode, (Continuation<? super JsonObject>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/ConversionsApiTestEventPublisher$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

