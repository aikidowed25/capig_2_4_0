/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.fasterxml.jackson.core.JsonParser$Feature
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.ConversionBitsConfig;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u0002H\f\"\u0006\b\u0000\u0010\f\u0018\u0001*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0082\b\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "graphApiBaseUrl", "", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;)V", "loadSkanConversionBitsConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionBitsConfig;", "metaDatasetId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readValue", "T", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "s", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/String;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAppConfigMetaClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppConfigMetaClient.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient\n*L\n1#1,52:1\n23#1:53\n*S KotlinDebug\n*F\n+ 1 AppConfigMetaClient.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AppConfigMetaClient\n*L\n41#1:53\n*E\n"})
public final class AppConfigMetaClient {
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String graphApiBaseUrl;

    @Inject
    public AppConfigMetaClient(@NotNull WebClient webClient, @Named(value="graph api base url") @NotNull String graphApiBaseUrl) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)graphApiBaseUrl, (String)"graphApiBaseUrl");
        this.webClient = webClient;
        this.graphApiBaseUrl = graphApiBaseUrl;
    }

    private final /* synthetic */ <T> T readValue(ObjectMapper $this$readValue, String s) {
        boolean $i$f$readValue = false;
        Intrinsics.needClassReification();
        return (T)$this$readValue.readValue(s, new TypeReference<T>(){});
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object loadSkanConversionBitsConfig(@NotNull String var1_1, @NotNull Continuation<? super ConversionBitsConfig> $completion) {
        if (!($completion instanceof loadSkanConversionBitsConfig.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AppConfigMetaClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.loadSkanConversionBitsConfig(null, (Continuation<? super ConversionBitsConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.webClient.getAbs(this.graphApiBaseUrl + "/v21.0/533664028219413/ios_skadnetwork_conversion_config/?dataset_id=" + metaDatasetId).send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = metaDatasetId;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                metaDatasetId = (String)$continuation.L$1;
                this = (AppConfigMetaClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                if (WebUtils.INSTANCE.isSuccessResponse((response = (HttpResponse)v1).statusCode())) {
                    v2 = response.bodyAsJsonObject().getJsonArray("data").toString();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toString(...)");
                    data = v2;
                    v3 = new ObjectMapper().configure(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES, true);
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"configure(...)");
                    $this$readValue$iv = v3;
                    $i$f$readValue = false;
                    return CollectionsKt.firstOrNull((List)((List)$this$readValue$iv.readValue(data, (TypeReference)new TypeReference<List<? extends ConversionBitsConfig>>(){})));
                }
                throw new GraphAPIException("Failed to query the app configs endpoint for " + metaDatasetId + " with response code " + response.statusCode() + " and message " + response.statusMessage() + ".response details " + response.body());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

