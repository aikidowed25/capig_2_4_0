/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.client;

import com.facebook.business.audience.consumer.AudienceConsumerHelper;
import com.facebook.business.audience.consumer.client.DfcaApiClient;
import com.facebook.business.audience.consumer.client.DfcaApiError;
import com.facebook.business.audience.consumer.client.DfcaApiResponse;
import com.facebook.business.audience.consumer.client.DfcaPublisherSession;
import com.facebook.business.audience.consumer.vos.DfcaSingleKeyIdentifierSchema;
import com.facebook.business.audience.consumer.vos.MetaAudienceRecordVO;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\u00020\u0001:\u0001.B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ:\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ.\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJT\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0082@\u00a2\u0006\u0002\u0010&J2\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@\u00a2\u0006\u0002\u0010)JD\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0082@\u00a2\u0006\u0002\u0010-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2={"Lcom/facebook/business/audience/consumer/client/DfcaApiClient;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "helper", "Lcom/facebook/business/audience/consumer/AudienceConsumerHelper;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/audience/consumer/AudienceConsumerHelper;)V", "acceptCAToS", "Lcom/facebook/business/audience/consumer/client/DfcaApiResponse;", "", "accessToken", "", "adAccountId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAudience", "customAudienceId", "session", "Lcom/facebook/business/audience/consumer/client/DfcaPublisherSession;", "addAudienceList", "", "Lcom/facebook/business/audience/consumer/vos/MetaAudienceRecordVO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/consumer/client/DfcaPublisherSession;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCAToS", "checkCustomAudienceStatus", "createCustomAudience", "audienceName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCustomAudience", "executeRequest", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "path", "queryParams", "", "body", "Lio/vertx/core/json/JsonObject;", "method", "Lio/vertx/core/http/HttpMethod;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lio/vertx/core/json/JsonObject;Lio/vertx/core/http/HttpMethod;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAudience", "removeAudienceList", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAudience", "audienceList", "sessionObj", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lio/vertx/core/json/JsonObject;Lio/vertx/core/http/HttpMethod;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDfcaApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DfcaApiClient.kt\ncom/facebook/business/audience/consumer/client/DfcaApiClient\n+ 2 json.kt\nio/vertx/kotlin/core/json/JsonKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n62#2:262\n62#2:263\n62#2:264\n62#2:273\n11102#3:265\n11437#3,3:266\n1557#4:269\n1628#4,3:270\n1#5:274\n*S KotlinDebug\n*F\n+ 1 DfcaApiClient.kt\ncom/facebook/business/audience/consumer/client/DfcaApiClient\n*L\n63#1:262\n90#1:263\n131#1:264\n157#1:273\n133#1:265\n133#1:266,3\n135#1:269\n135#1:270,3\n*E\n"})
public final class DfcaApiClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final AudienceConsumerHelper helper;
    @NotNull
    private static final String BASE_URL = "https://graph.facebook.com";
    @NotNull
    private static final String META_GRAPH_API_VERSION = "v18.0";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DfcaApiClient(@NotNull WebClient webClient, @NotNull AudienceConsumerHelper helper) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)helper, (String)"helper");
        this.webClient = webClient;
        this.helper = helper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object checkCAToS(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        if (!($completion instanceof checkCAToS.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkCAToS(null, null, (Continuation<? super DfcaApiResponse<Boolean>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = "act_" + (String)adAccountId + "/customaudiences";
                v1 = MapsKt.mapOf((Pair)TuplesKt.to((Object)"fields", (Object)"tos_accepted"));
                v2 = HttpMethod.GET;
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"GET");
                $continuation.label = 1;
                v3 = DfcaApiClient.executeRequest$default(this, v0, var1_1, v1, null, v2, (Continuation)$continuation, 8, null);
                if (v3 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl24:
                // 2 sources

                response = (DfcaApiResponse)v3;
                v4 = (HttpResponse)response.getSuccess();
                if (v4 != null) {
                    it = v4;
                    $i$a$-let-DfcaApiClient$checkCAToS$2 = false;
                    v5 = new DfcaApiResponse<T>(Boxing.boxBoolean((boolean)(it.bodyAsJsonObject().getJsonArray("data").size() != 0)), null, 2, null);
                } else {
                    v5 = new DfcaApiResponse<T>(null, response.getError(), 1, null);
                }
                return v5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object acceptCAToS(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        if (!($completion instanceof acceptCAToS.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.acceptCAToS(null, null, (Continuation<? super DfcaApiResponse<Boolean>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = "act_" + (String)adAccountId + "/customaudiencestos";
                v1 = MapsKt.mapOf((Pair)TuplesKt.to((Object)"tos_id", (Object)"custom_audience_tos"));
                v2 = HttpMethod.POST;
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"POST");
                $continuation.label = 1;
                v3 = DfcaApiClient.executeRequest$default(this, v0, var1_1, v1, null, v2, (Continuation)$continuation, 8, null);
                if (v3 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl24:
                // 2 sources

                response = (DfcaApiResponse)v3;
                v4 = (HttpResponse)response.getSuccess();
                if (v4 != null) {
                    it = v4;
                    $i$a$-let-DfcaApiClient$acceptCAToS$2 = false;
                    v5 = var7_10 = it.bodyAsJsonObject().getBoolean("success");
                    if (v5 == null) {
                        v6 = false;
                    } else {
                        Intrinsics.checkNotNull((Object)v5);
                        v6 = var7_10;
                    }
                    v7 = new DfcaApiResponse<T>(Boxing.boxBoolean((boolean)v6), null, 2, null);
                } else {
                    v7 = new DfcaApiResponse<T>(null, response.getError(), 1, null);
                }
                return v7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCustomAudience(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super DfcaApiResponse<String>> $completion) {
        if (!($completion instanceof createCustomAudience.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCustomAudience(null, null, null, (Continuation<? super DfcaApiResponse<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $i$f$json = false;
                $this$createCustomAudience_u24lambda_u242 = Json.INSTANCE;
                $i$a$-json-DfcaApiClient$createCustomAudience$body$1 = false;
                var9_12 = new Pair[]{TuplesKt.to((Object)"access_token", (Object)accessToken), TuplesKt.to((Object)"name", (Object)audienceName), TuplesKt.to((Object)"subtype", (Object)"CUSTOM"), TuplesKt.to((Object)"description", (Object)"SGW custom audience"), TuplesKt.to((Object)"customer_file_source", (Object)"USER_PROVIDED_ONLY")};
                body = JsonKt.obj((Json)$this$createCustomAudience_u24lambda_u242, (Pair[])var9_12);
                v0 = "act_" + (String)adAccountId + "/customaudiences";
                v1 = HttpMethod.POST;
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"POST");
                $continuation.label = 1;
                v2 = DfcaApiClient.executeRequest$default(this, v0, var1_1, null, body, v1, (Continuation)$continuation, 4, null);
                if (v2 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl30
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl30:
                // 2 sources

                response = (DfcaApiResponse)v2;
                v3 = (HttpResponse)response.getSuccess();
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-DfcaApiClient$createCustomAudience$2 = false;
                    v4 = new DfcaApiResponse<T>(it.bodyAsJsonObject().getString("id"), null, 2, null);
                } else {
                    v4 = new DfcaApiResponse<T>(null, response.getError(), 1, null);
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object addAudience(@NotNull String accessToken, @NotNull String customAudienceId, @NotNull DfcaPublisherSession session, @NotNull List<MetaAudienceRecordVO> addAudienceList, @NotNull Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        boolean $i$f$json = false;
        Json $this$addAudience_u24lambda_u244 = Json.INSTANCE;
        boolean bl = false;
        Pair[] pairArray = new Pair[3];
        Long l = session.getSessionId();
        pairArray[0] = TuplesKt.to((Object)"session_id", (Object)(l != null ? Boxing.boxLong((long)l) : null));
        pairArray[1] = TuplesKt.to((Object)"batch_seq", (Object)session.getBatchSeq());
        pairArray[2] = TuplesKt.to((Object)"last_batch_flag", (Object)session.getLastBatchFlag());
        JsonObject sessionObj = JsonKt.obj((Json)$this$addAudience_u24lambda_u244, (Pair[])pairArray);
        HttpMethod httpMethod = HttpMethod.POST;
        Intrinsics.checkNotNullExpressionValue((Object)httpMethod, (String)"POST");
        return this.updateAudience(accessToken, customAudienceId, addAudienceList, sessionObj, httpMethod, $completion);
    }

    @Nullable
    public final Object removeAudience(@NotNull String accessToken, @NotNull String customAudienceId, @NotNull List<MetaAudienceRecordVO> removeAudienceList, @NotNull Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        HttpMethod httpMethod = HttpMethod.DELETE;
        Intrinsics.checkNotNullExpressionValue((Object)httpMethod, (String)"DELETE");
        return this.updateAudience(accessToken, customAudienceId, removeAudienceList, null, httpMethod, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateAudience(String var1_1, String var2_2, List<MetaAudienceRecordVO> var3_3, JsonObject var4_4, HttpMethod var5_5, Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        if (!($completion instanceof updateAudience.1)) ** GOTO lbl-1000
        var28_7 = $completion;
        if ((var28_7.label & -2147483648) != 0) {
            var28_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DfcaApiClient.access$updateAudience(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var29_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (audienceList.isEmpty()) {
                    return new DfcaApiResponse<T>(Boxing.boxBoolean((boolean)true), null, 2, null);
                }
                $i$f$json = false;
                $this$updateAudience_u24lambda_u247 = Json.INSTANCE;
                $i$a$-json-DfcaApiClient$updateAudience$payload$1 = false;
                var11_17 = new Pair[2];
                var12_19 = DfcaSingleKeyIdentifierSchema.values();
                var13_20 = "schema";
                var14_21 = 0;
                var15_22 = var11_17;
                var16_23 = $this$updateAudience_u24lambda_u247;
                $i$f$map = false;
                var18_26 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(((void)$this$map$iv).length);
                $i$f$mapTo = false;
                for (MetaAudienceRecordVO item$iv$iv : $this$mapTo$iv$iv) {
                    var24_34 = item$iv$iv;
                    var25_36 = destination$iv$iv;
                    $i$a$-map-DfcaApiClient$updateAudience$payload$1$1 = false;
                    var25_36.add((String[])it.getValue());
                }
                var25_36 = (List)destination$iv$iv;
                var15_22[var14_21] = TuplesKt.to((Object)var13_20, (Object)var25_36);
                $this$map$iv = (Iterable)audienceList;
                var13_20 = "data";
                var14_21 = 1;
                var15_22 = var11_17;
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    item$iv$iv = (MetaAudienceRecordVO)item$iv$iv;
                    var25_36 = destination$iv$iv;
                    $i$a$-map-DfcaApiClient$updateAudience$payload$1$2 = false;
                    var26_38 = new String[15];
                    var26_38[0] = record.getExternalId();
                    var26_38[1] = this.helper.encodeSingleIdentifier(record.getEmail());
                    var26_38[2] = this.helper.encodeSingleIdentifier(record.getPhone());
                    var26_38[3] = this.helper.encodeSingleIdentifier(record.getGender());
                    v0 = record.getBirthYear();
                    var26_38[4] = this.helper.encodeSingleIdentifier(v0 != null ? v0.toString() : null);
                    v1 = record.getBirthMonth();
                    var26_38[5] = this.helper.encodeSingleIdentifier(v1 != null ? v1.toString() : null);
                    v2 = record.getBirthDay();
                    var26_38[6] = this.helper.encodeSingleIdentifier(v2 != null ? v2.toString() : null);
                    var26_38[7] = this.helper.encodeSingleIdentifier(record.getLastname());
                    var26_38[8] = this.helper.encodeSingleIdentifier(record.getFirstname());
                    var26_38[9] = this.helper.encodeSingleIdentifier(record.getFirstInitial());
                    var26_38[10] = this.helper.encodeSingleIdentifier(record.getCity());
                    var26_38[11] = this.helper.encodeSingleIdentifier(record.getState());
                    var26_38[12] = this.helper.encodeSingleIdentifier(record.getZipCode());
                    var26_38[13] = record.getMadid();
                    var26_38[14] = this.helper.encodeSingleIdentifier(record.getCountry());
                    var25_36.add(var26_38);
                }
                var25_36 = (List)destination$iv$iv;
                var15_22[var14_21] = TuplesKt.to((Object)var13_20, var25_36);
                payload = JsonKt.obj((Json)var16_23, (Pair[])var11_17);
                $i$f$json = false;
                $this$updateAudience_u24lambda_u2410 = Json.INSTANCE;
                $i$a$-json-DfcaApiClient$updateAudience$body$1 = false;
                var12_19 = new Pair[]{TuplesKt.to((Object)"access_token", (Object)accessToken), TuplesKt.to((Object)"payload", (Object)payload)};
                $this$updateAudience_u24lambda_u2410_u24lambda_u249 = var12_19 = JsonKt.obj((Json)$this$updateAudience_u24lambda_u2410, (Pair[])var12_19);
                $i$a$-apply-DfcaApiClient$updateAudience$body$1$1 = false;
                v3 = sessionObj;
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-DfcaApiClient$updateAudience$body$1$1$1 = false;
                    $this$updateAudience_u24lambda_u2410_u24lambda_u249.put("session", (Object)it);
                }
                body = var12_19;
                $continuation.label = 1;
                v4 = DfcaApiClient.executeRequest$default(this, (String)customAudienceId + "/users", var1_1, null, (JsonObject)body, (HttpMethod)method, (Continuation)$continuation, 4, null);
                if (v4 == var29_9) {
                    return var29_9;
                }
                ** GOTO lbl97
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl97:
                // 2 sources

                response = (DfcaApiResponse)v4;
                v5 = (HttpResponse)response.getSuccess();
                if (v5 != null) {
                    it = v5;
                    $i$a$-let-DfcaApiClient$updateAudience$2 = false;
                    v6 = new DfcaApiResponse<T>(Boxing.boxBoolean((boolean)HttpStatusClass.SUCCESS.contains(it.statusCode())), null, 2, null);
                } else {
                    v6 = new DfcaApiResponse<T>(null, response.getError(), 1, null);
                }
                return v6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteCustomAudience(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        if (!($completion instanceof deleteCustomAudience.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteCustomAudience(null, null, (Continuation<? super DfcaApiResponse<Boolean>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = HttpMethod.DELETE;
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"DELETE");
                $continuation.label = 1;
                v1 = DfcaApiClient.executeRequest$default(this, var2_2, var1_1, null, null, v0, (Continuation)$continuation, 12, null);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl22:
                // 2 sources

                response = (DfcaApiResponse)v1;
                v2 = (HttpResponse)response.getSuccess();
                if (v2 != null) {
                    it = v2;
                    $i$a$-let-DfcaApiClient$deleteCustomAudience$2 = false;
                    v3 = var7_10 = it.bodyAsJsonObject().getBoolean("success");
                    if (v3 == null) {
                        v4 = false;
                    } else {
                        Intrinsics.checkNotNull((Object)v3);
                        v4 = var7_10;
                    }
                    v5 = new DfcaApiResponse<T>(Boxing.boxBoolean((boolean)v4), null, 2, null);
                } else {
                    v5 = new DfcaApiResponse<T>(null, response.getError(), 1, null);
                }
                return v5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object checkCustomAudienceStatus(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DfcaApiResponse<Boolean>> $completion) {
        if (!($completion instanceof checkCustomAudienceStatus.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkCustomAudienceStatus(null, null, (Continuation<? super DfcaApiResponse<Boolean>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = MapsKt.mapOf((Pair)TuplesKt.to((Object)"fields", (Object)"operation_status"));
                v1 = HttpMethod.GET;
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"GET");
                $continuation.label = 1;
                v2 = DfcaApiClient.executeRequest$default(this, var2_2, var1_1, v0, null, v1, (Continuation)$continuation, 8, null);
                if (v2 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl23:
                // 2 sources

                response = (DfcaApiResponse)v2;
                v3 = (HttpResponse)response.getSuccess();
                if (v3 != null) {
                    it = v3;
                    $i$a$-let-DfcaApiClient$checkCustomAudienceStatus$2 = false;
                    v4 = new DfcaApiResponse<T>(Boxing.boxBoolean((boolean)HttpStatusClass.SUCCESS.contains(it.statusCode())), null, 2, null);
                } else {
                    v4 = new DfcaApiResponse<T>(null, response.getError(), 1, null);
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object executeRequest(String var1_1, String var2_2, Map<String, String> var3_3, JsonObject var4_4, HttpMethod var5_5, Continuation<? super DfcaApiResponse<HttpResponse<Buffer>>> $completion) {
        if (!($completion instanceof executeRequest.1)) ** GOTO lbl-1000
        var13_7 = $completion;
        if ((var13_7.label & -2147483648) != 0) {
            var13_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DfcaApiClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DfcaApiClient.access$executeRequest(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (StringsKt.startsWith$default((String)path, (String)"/", (boolean)false, (int)2, null)) {
                    v0 = path.substring(1);
                    v1 = v0;
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"substring(...)");
                } else {
                    v1 = var1_1;
                }
                normalizedPath = v1;
                $continuation.label = 1;
                v2 = PipelineUtilsKt.requestWithRetry$default((int)1, (Function1)executeRequest.response.1.INSTANCE, (long)100L, null, (Function0)((Function0)new Function0<Future<HttpResponse<Buffer>>>(this, (HttpMethod)method, normalizedPath, (JsonObject)body, (String)accessToken, (Map<String, String>)queryParams){
                    final /* synthetic */ DfcaApiClient this$0;
                    final /* synthetic */ HttpMethod $method;
                    final /* synthetic */ String $normalizedPath;
                    final /* synthetic */ JsonObject $body;
                    final /* synthetic */ String $accessToken;
                    final /* synthetic */ Map<String, String> $queryParams;
                    {
                        this.this$0 = $receiver;
                        this.$method = $method;
                        this.$normalizedPath = $normalizedPath;
                        this.$body = $body;
                        this.$accessToken = $accessToken;
                        this.$queryParams = $queryParams;
                        super(0);
                    }

                    public final Future<HttpResponse<Buffer>> invoke() {
                        HttpRequest httpRequest;
                        HttpRequest httpRequest2 = DfcaApiClient.access$getWebClient$p(this.this$0).requestAbs(this.$method, "https://graph.facebook.com/v18.0/" + this.$normalizedPath);
                        String string = this.$accessToken;
                        Map<String, String> map = this.$queryParams;
                        HttpRequest $this$invoke_u24lambda_u241 = httpRequest2;
                        boolean bl = false;
                        $this$invoke_u24lambda_u241.addQueryParam("access_token", string);
                        Map<String, String> $this$forEach$iv = map;
                        boolean $i$f$forEach = false;
                        Iterator<Map.Entry<String, String>> iterator = $this$forEach$iv.entrySet().iterator();
                        while (iterator.hasNext()) {
                            Map.Entry<String, String> element$iv;
                            Map.Entry<String, String> entry = element$iv = iterator.next();
                            boolean bl2 = false;
                            String key = entry.getKey();
                            String value = entry.getValue();
                            $this$invoke_u24lambda_u241.addQueryParam(key, value);
                        }
                        HttpRequest request = httpRequest2;
                        if (this.$body != null) {
                            httpRequest2 = request.sendJson((Object)this.$body);
                            Intrinsics.checkNotNull((Object)httpRequest2);
                            httpRequest = httpRequest2;
                        } else {
                            httpRequest2 = request.send();
                            Intrinsics.checkNotNull((Object)httpRequest2);
                            httpRequest = httpRequest2;
                        }
                        return httpRequest;
                    }
                }), (Continuation)$continuation, (int)8, null);
                ** if (v2 != var14_9) goto lbl25
lbl24:
                // 1 sources

                return var14_9;
lbl25:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl31:
                    // 2 sources

                    if ((responseBody = (response = (HttpResponse)v2).bodyAsJsonObject()).containsKey("error")) {
                        errorJson = responseBody.getJsonObject("error");
                        v3 = errorJson.getInteger("code");
                        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getInteger(...)");
                        v4 = ((Number)v3).intValue();
                        v5 = errorJson.getString("message");
                        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getString(...)");
                        error = new DfcaApiError(v4, v5, errorJson.getString("type"), errorJson.getString("fbtrace_id"));
                        DfcaApiClient.logger.error((Function0)new Function0<Object>(error){
                            final /* synthetic */ DfcaApiError $error;
                            {
                                this.$error = $error;
                                super(0);
                            }

                            public final Object invoke() {
                                return "DFCA call failed with exception: " + this.$error;
                            }
                        });
                        return new DfcaApiResponse<T>(null, error, 1, null);
                    }
                    return new DfcaApiResponse<T>(response, null, 2, null);
                }
                catch (Exception e) {
                    DfcaApiClient.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "DFCA call failed with exception: " + this.$e.getMessage() + " " + this.$e.getCause();
                        }
                    });
                    error = new DfcaApiError(-1, "Exception occurred: " + e.getMessage(), Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName(), null, 8, null);
                    return new DfcaApiResponse<T>(null, error, 1, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object executeRequest$default(DfcaApiClient dfcaApiClient, String string, String string2, Map map, JsonObject jsonObject, HttpMethod httpMethod, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 8) != 0) {
            jsonObject = null;
        }
        return dfcaApiClient.executeRequest(string, string2, map, jsonObject, httpMethod, (Continuation<? super DfcaApiResponse<HttpResponse<Buffer>>>)continuation);
    }

    public static final /* synthetic */ Object access$updateAudience(DfcaApiClient $this, String accessToken, String customAudienceId, List audienceList, JsonObject sessionObj, HttpMethod method, Continuation $completion) {
        return $this.updateAudience(accessToken, customAudienceId, audienceList, sessionObj, method, (Continuation<? super DfcaApiResponse<Boolean>>)$completion);
    }

    public static final /* synthetic */ Object access$executeRequest(DfcaApiClient $this, String path, String accessToken, Map queryParams, JsonObject body, HttpMethod method, Continuation $completion) {
        return $this.executeRequest(path, accessToken, queryParams, body, method, (Continuation<? super DfcaApiResponse<HttpResponse<Buffer>>>)$completion);
    }

    public static final /* synthetic */ WebClient access$getWebClient$p(DfcaApiClient $this) {
        return $this.webClient;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/audience/consumer/client/DfcaApiClient$Companion;", "", "()V", "BASE_URL", "", "META_GRAPH_API_VERSION", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

