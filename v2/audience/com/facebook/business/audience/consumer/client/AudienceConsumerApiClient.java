/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.multipart.MultipartForm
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.client;

import com.facebook.business.audience.consumer.client.AudienceConsumerApiClient;
import com.facebook.business.audience.consumer.client.AudienceConsumerApiError;
import com.facebook.business.audience.consumer.client.AudienceConsumerApiResponse;
import com.facebook.business.audience.consumer.client.AudienceCustomSchemaParser;
import com.facebook.business.audience.consumer.vos.CustomPublisherStatusConfig;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BasicAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.multipart.MultipartForm;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0001+B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJB\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0014J(\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\\\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001f0\u001e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010H\u0082@\u00a2\u0006\u0002\u0010$J\"\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001f0\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u001fH\u0002Jl\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010H\u0086@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2={"Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiClient;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "parser", "Lcom/facebook/business/audience/consumer/client/AudienceCustomSchemaParser;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/audience/consumer/client/AudienceCustomSchemaParser;Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterSecretServiceCacheWrapper;)V", "addAuth", "", "consumerId", "", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "authConfig", "", "req", "Lio/vertx/ext/web/client/HttpRequest;", "Lio/vertx/core/buffer/Buffer;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Ljava/util/Map;Lio/vertx/ext/web/client/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAudiencePayload", "Lio/vertx/core/json/JsonObject;", "audienceList", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "customSchema", "publisherConfig", "Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "executeRequest", "Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiResponse;", "Lio/vertx/ext/web/client/HttpResponse;", "path", "body", "method", "Lio/vertx/core/http/HttpMethod;", "(Ljava/lang/String;Ljava/lang/String;Lio/vertx/core/json/JsonObject;Lio/vertx/core/http/HttpMethod;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processResponse", "response", "updateAudience", "", "urlPath", "(Ljava/lang/String;Ljava/lang/String;Lio/vertx/core/http/HttpMethod;Ljava/util/List;Ljava/lang/String;Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerApiClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final AudienceCustomSchemaParser parser;
    @NotNull
    private final ClusterSecretServiceCacheWrapper secretService;
    public static final long RETRY_INTERVAL = 1000L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AudienceConsumerApiClient(@NotNull WebClient webClient, @NotNull AudienceCustomSchemaParser parser, @NotNull ClusterSecretServiceCacheWrapper secretService) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)parser, (String)"parser");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        this.webClient = webClient;
        this.parser = parser;
        this.secretService = secretService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateAudience(@NotNull String var1_1, @NotNull String var2_2, @NotNull HttpMethod var3_3, @NotNull List<AudienceRecordVO> var4_4, @NotNull String var5_5, @Nullable CustomPublisherStatusConfig var6_6, @NotNull AuthType var7_7, @Nullable Map<String, String> var8_8, @NotNull Continuation<? super AudienceConsumerApiResponse<Boolean>> $completion) {
        if (!($completion instanceof updateAudience.1)) ** GOTO lbl-1000
        var15_10 = $completion;
        if ((var15_10.label & -2147483648) != 0) {
            var15_10.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AudienceConsumerApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateAudience(null, null, null, null, null, null, null, null, (Continuation<? super AudienceConsumerApiResponse<Boolean>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (audienceList.isEmpty()) {
                    return new AudienceConsumerApiResponse<T>(Boxing.boxBoolean((boolean)true), null, 2, null);
                }
                payload = this.createAudiencePayload((List<AudienceRecordVO>)audienceList, (String)customSchema, (CustomPublisherStatusConfig)publisherConfig);
                $continuation.label = 1;
                v0 = this.executeRequest((String)consumerId, (String)urlPath, payload, (HttpMethod)method, (AuthType)authType, (Map<String, String>)authConfig, (Continuation<? super AudienceConsumerApiResponse<HttpResponse<Buffer>>>)$continuation);
                if (v0 == var16_12) {
                    return var16_12;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                response = (AudienceConsumerApiResponse)v0;
                v1 = (HttpResponse)response.getSuccess();
                if (v1 != null) {
                    it = v1;
                    $i$a$-let-AudienceConsumerApiClient$updateAudience$2 = false;
                    v2 = new AudienceConsumerApiResponse<T>(Boxing.boxBoolean((boolean)HttpStatusClass.SUCCESS.contains(it.statusCode())), null, 2, null);
                } else {
                    v2 = new AudienceConsumerApiResponse<T>(null, response.getError(), 1, null);
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateAudience$default(AudienceConsumerApiClient audienceConsumerApiClient, String string, String string2, HttpMethod httpMethod, List list, String string3, CustomPublisherStatusConfig customPublisherStatusConfig, AuthType authType, Map map, Continuation continuation, int n, Object object) {
        if ((n & 0x40) != 0) {
            authType = AuthType.API_KEY;
        }
        return audienceConsumerApiClient.updateAudience(string, string2, httpMethod, list, string3, customPublisherStatusConfig, authType, map, (Continuation<? super AudienceConsumerApiResponse<Boolean>>)continuation);
    }

    private final JsonObject createAudiencePayload(List<AudienceRecordVO> audienceList, String customSchema, CustomPublisherStatusConfig publisherConfig) {
        return this.parser.traverseAndReplace(customSchema, publisherConfig, audienceList);
    }

    /*
     * Unable to fully structure code
     */
    private final Object executeRequest(String var1_1, String var2_2, JsonObject var3_3, HttpMethod var4_4, AuthType var5_5, Map<String, String> var6_6, Continuation<? super AudienceConsumerApiResponse<HttpResponse<Buffer>>> $completion) {
        if (!($completion instanceof executeRequest.1)) ** GOTO lbl-1000
        var13_8 = $completion;
        if ((var13_8.label & -2147483648) != 0) {
            var13_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceConsumerApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AudienceConsumerApiClient.access$executeRequest(this.this$0, null, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var8_11 = this;
                $this$executeRequest_u24lambda_u241 = var8_11;
                $i$a$-runCatching-AudienceConsumerApiClient$executeRequest$2 = false;
                request = $this$executeRequest_u24lambda_u241.webClient.requestAbs((HttpMethod)method, (String)path);
                Intrinsics.checkNotNull((Object)request);
                $continuation.L$0 = this;
                $continuation.L$1 = body;
                $continuation.L$2 = request;
                $continuation.label = 1;
                v0 = super.addAuth((String)consumerId, (AuthType)authType, (Map<String, String>)authConfig, (HttpRequest<Buffer>)request, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var14_10) goto lbl27
lbl26:
                // 1 sources

                return var14_10;
lbl27:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $i$a$-runCatching-AudienceConsumerApiClient$executeRequest$2 = false;
                request = (HttpRequest)$continuation.L$2;
                body = (JsonObject)$continuation.L$1;
                this = (AudienceConsumerApiClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = PipelineUtilsKt.requestWithRetry$default((int)1, (Function1)executeRequest.2.1.INSTANCE, (long)1000L, null, (Function0)((Function0)new Function0<Future<HttpResponse<Buffer>>>(body, (HttpRequest<Buffer>)request){
                    final /* synthetic */ JsonObject $body;
                    final /* synthetic */ HttpRequest<Buffer> $request;
                    {
                        this.$body = $body;
                        this.$request = $request;
                        super(0);
                    }

                    public final Future<HttpResponse<Buffer>> invoke() {
                        Future future;
                        if (this.$body != null) {
                            Future future2 = this.$request.sendJson((Object)this.$body);
                            future = future2;
                            Intrinsics.checkNotNullExpressionValue((Object)future2, (String)"sendJson(...)");
                        } else {
                            Future future3 = this.$request.send();
                            future = future3;
                            Intrinsics.checkNotNullExpressionValue((Object)future3, (String)"send(...)");
                        }
                        return future;
                    }
                }), (Continuation)$continuation, (int)8, null);
                ** if (v1 != var14_10) goto lbl44
lbl43:
                // 1 sources

                return var14_10;
lbl44:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                $i$a$-runCatching-AudienceConsumerApiClient$executeRequest$2 = false;
                this = (AudienceConsumerApiClient)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl53:
                    // 2 sources

                    $this$executeRequest_u24lambda_u241 = Result.constructor-impl((Object)((HttpResponse)v1));
                }
                catch (Throwable $i$a$-runCatching-AudienceConsumerApiClient$executeRequest$2) {
                    $this$executeRequest_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AudienceConsumerApiClient$executeRequest$2));
                }
                var8_11 = $this$executeRequest_u24lambda_u241;
                v2 = Result.exceptionOrNull-impl((Object)var8_11);
                if (v2 == null) {
                    response = (HttpResponse)var8_11;
                    $i$a$-fold-AudienceConsumerApiClient$executeRequest$3 = false;
                    v3 = this.processResponse((HttpResponse<Buffer>)response);
                } else {
                    e = v2;
                    $i$a$-fold-AudienceConsumerApiClient$executeRequest$4 = false;
                    AudienceConsumerApiClient.logger.error(e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Throwable $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "API call failed with exception: " + this.$e.getMessage() + " " + this.$e.getCause();
                        }
                    });
                    v3 = new AudienceConsumerApiResponse<T>(null, new AudienceConsumerApiError(-1, "Exception occurred: " + e.getMessage()), 1, null);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object executeRequest$default(AudienceConsumerApiClient audienceConsumerApiClient, String string, String string2, JsonObject jsonObject, HttpMethod httpMethod, AuthType authType, Map map, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            jsonObject = null;
        }
        return audienceConsumerApiClient.executeRequest(string, string2, jsonObject, httpMethod, authType, map, (Continuation<? super AudienceConsumerApiResponse<HttpResponse<Buffer>>>)continuation);
    }

    private final AudienceConsumerApiResponse<HttpResponse<Buffer>> processResponse(HttpResponse<Buffer> response2) {
        AudienceConsumerApiResponse audienceConsumerApiResponse;
        if (HttpStatusClass.SUCCESS.contains(response2.statusCode())) {
            audienceConsumerApiResponse = new AudienceConsumerApiResponse(response2, null, 2, null);
        } else {
            JsonObject responseBody = response2.bodyAsJsonObject();
            String string = responseBody.getString("message");
            if (string == null) {
                String string2 = responseBody.toString();
                string = string2;
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
            }
            String errorMessage = string;
            AudienceConsumerApiError error = new AudienceConsumerApiError(response2.statusCode(), errorMessage);
            logger.error((Function0)new Function0<Object>(response2, errorMessage){
                final /* synthetic */ HttpResponse<Buffer> $response;
                final /* synthetic */ String $errorMessage;
                {
                    this.$response = $response;
                    this.$errorMessage = $errorMessage;
                    super(0);
                }

                public final Object invoke() {
                    return "API call failed with status code " + this.$response.statusCode() + ": " + this.$errorMessage;
                }
            });
            audienceConsumerApiResponse = new AudienceConsumerApiResponse(null, error, 1, null);
        }
        return audienceConsumerApiResponse;
    }

    /*
     * Unable to fully structure code
     */
    private final Object addAuth(String var1_1, AuthType var2_2, Map<String, String> var3_3, HttpRequest<Buffer> var4_4, Continuation<? super Unit> $completion) {
        if (!($completion instanceof addAuth.1)) ** GOTO lbl-1000
        var13_6 = $completion;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceConsumerApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AudienceConsumerApiClient.access$addAuth(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (authType == AuthType.NONE) {
                    return Unit.INSTANCE;
                }
                if (authType != AuthType.API_KEY) ** GOTO lbl26
                v0 = authConfig;
                v1 = apiKeyAuth = v0 != null ? (ApiKeyAuth)ConversionKt.readConfig((Map)v0, (String)ApiKeyAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(ApiKeyAuth.class)) : null;
                if (Intrinsics.areEqual((Object)(v1 != null ? v1.getAddTo() : null), (Object)"HEADER")) {
                    req.putHeader(apiKeyAuth.getName(), apiKeyAuth.getValue());
                } else {
                    v2 = apiKeyAuth;
                    if (Intrinsics.areEqual((Object)(v2 != null ? v2.getAddTo() : null), (Object)"QUERY_PARAM")) {
                        req.addQueryParam(apiKeyAuth.getName(), apiKeyAuth.getValue());
                    }
                }
                ** GOTO lbl91
lbl26:
                // 1 sources

                if (authType != AuthType.BASIC) ** GOTO lbl32
                v3 = authConfig;
                v4 = basicAuth = v3 != null ? (BasicAuth)ConversionKt.readConfig((Map)v3, (String)BasicAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(BasicAuth.class)) : null;
                req.putHeader("Authorization", "Basic " + (v4 != null ? v4.getCredentials() : null));
                ** GOTO lbl91
lbl32:
                // 1 sources

                if (authType != AuthType.CLIENT_CREDENTIALS) ** GOTO lbl91
                v5 = authConfig;
                clientCredentialsAuth = v5 != null ? (ClientCredentialsAuth)ConversionKt.readConfig((Map)v5, (String)ClientCredentialsAuth.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(ClientCredentialsAuth.class)) : null;
                $continuation.L$0 = this;
                $continuation.L$1 = consumerId;
                $continuation.L$2 = req;
                $continuation.L$3 = clientCredentialsAuth;
                $continuation.label = 1;
                v6 = this.secretService.getSecretValue(consumerId, "client-id", (Continuation)$continuation);
                if (v6 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl51
            }
            case 1: {
                clientCredentialsAuth = (ClientCredentialsAuth)$continuation.L$3;
                req = (HttpRequest)$continuation.L$2;
                consumerId = (String)$continuation.L$1;
                this = (AudienceConsumerApiClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl51:
                // 2 sources

                clientId = (String)v6;
                $continuation.L$0 = this;
                $continuation.L$1 = req;
                $continuation.L$2 = clientCredentialsAuth;
                $continuation.L$3 = clientId;
                $continuation.label = 2;
                v7 = this.secretService.getSecretValue(consumerId, "client-secret", (Continuation)$continuation);
                if (v7 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl68
            }
            case 2: {
                clientId = (String)$continuation.L$3;
                clientCredentialsAuth = (ClientCredentialsAuth)$continuation.L$2;
                req = (HttpRequest)$continuation.L$1;
                this = (AudienceConsumerApiClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl68:
                // 2 sources

                clientSecret = (String)v7;
                requestData = MultipartForm.create().attribute("client_id", clientId).attribute("client_secret", clientSecret).attribute("grant_type", "client_credentials");
                v8 = clientCredentialsAuth;
                v9 = clientCredentialsAuth;
                var11_15 = this.webClient.requestAbs(new HttpMethod(v8 != null ? v8.getHttpMethod() : null), v9 != null ? v9.getAuthEndpoint() : null).sendMultipartForm(requestData);
                Intrinsics.checkNotNullExpressionValue((Object)var11_15, (String)"sendMultipartForm(...)");
                $continuation.L$0 = req;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v10 = VertxCoroutineKt.coAwait((Future)var11_15, (Continuation)$continuation);
                if (v10 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl87
            }
            case 3: {
                req = (HttpRequest)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl87:
                // 2 sources

                response = (HttpResponse)v10;
                accessToken = response.bodyAsJsonObject().getString("access_token");
                req.putHeader("Authorization", "Bearer " + accessToken);
lbl91:
                // 5 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$executeRequest(AudienceConsumerApiClient $this, String consumerId, String path, JsonObject body, HttpMethod method, AuthType authType, Map authConfig, Continuation $completion) {
        return $this.executeRequest(consumerId, path, body, method, authType, authConfig, (Continuation<? super AudienceConsumerApiResponse<HttpResponse<Buffer>>>)$completion);
    }

    public static final /* synthetic */ Object access$addAuth(AudienceConsumerApiClient $this, String consumerId, AuthType authType, Map authConfig, HttpRequest req, Continuation $completion) {
        return $this.addAuth(consumerId, authType, authConfig, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/consumer/client/AudienceConsumerApiClient$Companion;", "", "()V", "RETRY_INTERVAL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

