/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiConnectorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiPartnerConfig
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.partners;

import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiConnectorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiPartnerConfig;
import com.meta.business.ubaia.partners.GenericPartnerClient;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ@\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/meta/business/ubaia/partners/GenericPartnerClient;", "", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lio/vertx/ext/web/client/WebClient;)V", "getConfigAccessor", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "fetchData", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "request", "Lio/vertx/core/json/JsonObject;", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeHttpRequest", "partner", "", "method", "endpoint", "body", "connectorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiConnectorConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/vertx/core/buffer/Buffer;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiConnectorConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
public final class GenericPartnerClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configAccessor;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GenericPartnerClient(@NotNull ConfigDao configAccessor, @NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.configAccessor = configAccessor;
        this.webClient = webClient;
    }

    @NotNull
    public final ConfigDao getConfigAccessor() {
        return this.configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchData(@NotNull JsonObject var1_1, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        if (!($completion instanceof fetchData.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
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
                final /* synthetic */ GenericPartnerClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchData(null, (Continuation<? super HttpResponse<Buffer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                endpoint = request.getString("url");
                method = request.getString("http_method");
                v0 = request.getString("body");
                if (v0 == null) {
                    v0 = body = "";
                }
                if ((v1 = request.getString("partner_platform")) == null) {
                    v1 = "unknown";
                }
                partner = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = endpoint;
                $continuation.L$2 = method;
                $continuation.L$3 = body;
                $continuation.L$4 = partner;
                $continuation.label = 1;
                v2 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(OmniAiPartnerConfig.class), (Continuation)$continuation);
                if (v2 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl38
            }
            case 1: {
                partner = (String)$continuation.L$4;
                body = (String)$continuation.L$3;
                method = (String)$continuation.L$2;
                endpoint = (String)$continuation.L$1;
                this = (GenericPartnerClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl38:
                // 2 sources

                connectorConfig = (OmniAiConnectorConfig)((OmniAiPartnerConfig)v2).getPartners().get(partner);
                Intrinsics.checkNotNull((Object)method);
                var8_11 = Buffer.buffer((String)body);
                Intrinsics.checkNotNullExpressionValue((Object)var8_11, (String)"buffer(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v3 = this.makeHttpRequest(partner, method, endpoint, var8_11, connectorConfig, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v3 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl55
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl55:
                // 2 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object makeHttpRequest(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @NotNull Buffer var4_4, @Nullable OmniAiConnectorConfig var5_5, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        if (!($completion instanceof makeHttpRequest.1)) ** GOTO lbl-1000
        var11_7 = $completion;
        if ((var11_7.label & -2147483648) != 0) {
            var11_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GenericPartnerClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.makeHttpRequest(null, null, null, null, null, (Continuation<? super HttpResponse<Buffer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = method.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toUpperCase(...)");
                partnerRequest = this.webClient.requestAbs(HttpMethod.valueOf((String)v0), (String)endpoint);
                partnerRequest.putHeader("Content-Type", "application/json");
                v1 = connectorConfig;
                var8_11 = v1 != null && (v1 = v1.getApiKey()) != null ? v1.getName() : null;
                if (!(var8_11 == null || var8_11.length() == 0)) {
                    v2 = connectorConfig;
                    v3 = v2 != null && (v2 = v2.getApiKey()) != null ? v2.getAddTo() : (addTo = null);
                    if (Intrinsics.areEqual((Object)addTo, (Object)"HEADER")) {
                        partnerRequest.putHeader(connectorConfig.getApiKey().getName(), connectorConfig.getApiKey().getValue());
                    } else if (Intrinsics.areEqual((Object)addTo, (Object)"QUERY_PARAM")) {
                        partnerRequest.addQueryParam(connectorConfig.getApiKey().getName(), connectorConfig.getApiKey().getValue());
                    }
                }
                GenericPartnerClient.logger.debug((Function0)new Function0<Object>((String)partner, (HttpRequest<Buffer>)partnerRequest, (Buffer)body){
                    final /* synthetic */ String $partner;
                    final /* synthetic */ HttpRequest<Buffer> $partnerRequest;
                    final /* synthetic */ Buffer $body;
                    {
                        this.$partner = $partner;
                        this.$partnerRequest = $partnerRequest;
                        this.$body = $body;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Sending request to partner: " + this.$partner + ", with: method=" + this.$partnerRequest.method() + ", headers=" + this.$partnerRequest.headers() + ", uri=" + this.$partnerRequest.uri() + ", body=" + this.$body;
                    }
                });
                var9_12 = partnerRequest.sendBuffer((Buffer)body);
                Intrinsics.checkNotNullExpressionValue((Object)var9_12, (String)"sendBuffer(...)");
                $continuation.label = 1;
                v4 = VertxCoroutineKt.coAwait((Future)var9_12, (Continuation)$continuation);
                if (v4 == var12_9) {
                    return var12_9;
                }
                ** GOTO lbl40
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl40:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"coAwait(...)");
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/meta/business/ubaia/partners/GenericPartnerClient$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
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

