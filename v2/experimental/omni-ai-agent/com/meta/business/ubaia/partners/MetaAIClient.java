/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiPartnerConfig
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpServerRequest
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RequestBody
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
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
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.partners;

import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiPartnerConfig;
import com.meta.business.ubaia.partners.GenericPartnerClient;
import com.meta.business.ubaia.partners.MetaAIClient;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RequestBody;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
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
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/meta/business/ubaia/partners/MetaAIClient;", "", "partnerClient", "Lcom/meta/business/ubaia/partners/GenericPartnerClient;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/meta/business/ubaia/partners/GenericPartnerClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getConfigAccessor", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "getPartnerClient", "()Lcom/meta/business/ubaia/partners/GenericPartnerClient;", "initiateMessage", "", "partner", "", "messageRequest", "Lio/vertx/core/http/HttpServerRequest;", "body", "Lio/vertx/ext/web/RequestBody;", "(Ljava/lang/String;Lio/vertx/core/http/HttpServerRequest;Lio/vertx/ext/web/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMetaAIClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaAIClient.kt\ncom/meta/business/ubaia/partners/MetaAIClient\n+ 2 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,59:1\n62#2:60\n*S KotlinDebug\n*F\n+ 1 MetaAIClient.kt\ncom/meta/business/ubaia/partners/MetaAIClient\n*L\n29#1:60\n*E\n"})
public final class MetaAIClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GenericPartnerClient partnerClient;
    @NotNull
    private final ConfigDao configAccessor;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public MetaAIClient(@NotNull GenericPartnerClient partnerClient, @NotNull ConfigDao configAccessor) {
        Intrinsics.checkNotNullParameter((Object)partnerClient, (String)"partnerClient");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        this.partnerClient = partnerClient;
        this.configAccessor = configAccessor;
    }

    @NotNull
    public final GenericPartnerClient getPartnerClient() {
        return this.partnerClient;
    }

    @NotNull
    public final ConfigDao getConfigAccessor() {
        return this.configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object initiateMessage(@NotNull String var1_1, @NotNull HttpServerRequest var2_2, @NotNull RequestBody var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof initiateMessage.1)) ** GOTO lbl-1000
        var14_5 = $completion;
        if ((var14_5.label & -2147483648) != 0) {
            var14_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ MetaAIClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.initiateMessage(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = partner;
                $continuation.L$2 = messageRequest;
                $continuation.L$3 = body;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(OmniAiPartnerConfig.class), (Continuation)$continuation);
                if (v0 == var15_7) {
                    return var15_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                body = (RequestBody)$continuation.L$3;
                messageRequest = (HttpServerRequest)$continuation.L$2;
                partner = (String)$continuation.L$1;
                this = (MetaAIClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                metaAIConfig = ((OmniAiPartnerConfig)v0).getMetaAi();
                v1 = messageRequest.headers().get("Content-Type");
                if (v1 == null) {
                    v1 = "application/json";
                }
                contentType = v1;
                $i$f$json = false;
                $this$initiateMessage_u24lambda_u240 = Json.INSTANCE;
                $i$a$-json-MetaAIClient$initiateMessage$data$1 = false;
                var11_14 = new Pair[1];
                var12_15 = new Pair[]{TuplesKt.to((Object)"request_id", (Object)"bhp-gen-12345"), TuplesKt.to((Object)"type", (Object)"request"), TuplesKt.to((Object)"body", (Object)body.asString()), TuplesKt.to((Object)"content_type", (Object)contentType), TuplesKt.to((Object)"partner_platform", (Object)partner)};
                var11_14[0] = TuplesKt.to((Object)"data", (Object)CollectionsKt.listOf((Object)JsonKt.obj((Json)$this$initiateMessage_u24lambda_u240, (Pair[])var12_15)));
                data = JsonKt.obj((Json)$this$initiateMessage_u24lambda_u240, (Pair[])var11_14);
                MetaAIClient.logger.debug((Function0)new Function0<Object>(data){
                    final /* synthetic */ JsonObject $data;
                    {
                        this.$data = $data;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Sending Data to Meta AI: " + this.$data;
                    }
                });
                v2 = metaAIConfig.getEndpoint();
                var9_12 = data.toBuffer();
                Intrinsics.checkNotNullExpressionValue((Object)var9_12, (String)"toBuffer(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v3 = this.partnerClient.makeHttpRequest("META_AI", "POST", v2, var9_12, metaAIConfig, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v3 == var15_7) {
                    return var15_7;
                }
                ** GOTO lbl58
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl58:
                // 2 sources

                if (!HttpStatusClass.SUCCESS.contains((response = (HttpResponse)v3).statusCode())) {
                    throw new RuntimeException("request to Meta failed: Status:[" + response.statusCode() + "], body:[" + response.bodyAsString() + "]");
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/ubaia/partners/MetaAIClient$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

