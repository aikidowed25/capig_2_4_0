/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010\u0014\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u001e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkConfigMetaClient;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "graphApiBaseUrl", "", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;)V", "buildErrorMessage", "destinationId", "response", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "buildUrl", "metaCapiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "createRequestBody", "Lio/vertx/core/json/JsonObject;", "accessToken", "appLinkAutoSetupEnabled", "", "handleResponse", "reportAppLinkSetupStatus", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhSdkConfigMetaClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhSdkConfigMetaClient.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkConfigMetaClient\n+ 2 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,56:1\n62#2:57\n*S KotlinDebug\n*F\n+ 1 AhSdkConfigMetaClient.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkConfigMetaClient\n*L\n34#1:57\n*E\n"})
public final class AhSdkConfigMetaClient {
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String graphApiBaseUrl;

    @Inject
    public AhSdkConfigMetaClient(@NotNull WebClient webClient, @Named(value="graph api base url") @NotNull String graphApiBaseUrl) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)graphApiBaseUrl, (String)"graphApiBaseUrl");
        this.webClient = webClient;
        this.graphApiBaseUrl = graphApiBaseUrl;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object reportAppLinkSetupStatus(@NotNull MetaCAPIConfig var1_1, boolean var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof reportAppLinkSetupStatus.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AhSdkConfigMetaClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.reportAppLinkSetupStatus(null, false, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                requestBody = this.createRequestBody(metaCapiConfig.getAccessToken(), appLinkAutoSetupEnabled != false);
                url = this.buildUrl(metaCapiConfig);
                var7_9 = this.webClient.postAbs(url).sendJson((Object)requestBody);
                Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"sendJson(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = metaCapiConfig;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var7_9, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl28
            }
            case 1: {
                metaCapiConfig = (MetaCAPIConfig)$continuation.L$1;
                this = (AhSdkConfigMetaClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                response = (HttpResponse)v0;
                v1 = metaCapiConfig.getDestinationId();
                Intrinsics.checkNotNull((Object)response);
                return Boxing.boxBoolean((boolean)this.handleResponse(v1, (HttpResponse<Buffer>)response));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final JsonObject createRequestBody(String accessToken, boolean appLinkAutoSetupEnabled) {
        boolean $i$f$json = false;
        Json $this$createRequestBody_u24lambda_u240 = Json.INSTANCE;
        boolean bl = false;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"access_token", (Object)accessToken), TuplesKt.to((Object)"applink_autosetup", (Object)appLinkAutoSetupEnabled)};
        return JsonKt.obj((Json)$this$createRequestBody_u24lambda_u240, (Pair[])pairArray);
    }

    private final String buildUrl(MetaCAPIConfig metaCapiConfig) {
        return this.graphApiBaseUrl + "/" + metaCapiConfig.getApiVersion() + "/" + metaCapiConfig.getDestinationId() + "/ahp_configs";
    }

    private final boolean handleResponse(String destinationId, HttpResponse<Buffer> response) {
        if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
            throw new GraphAPIException(this.buildErrorMessage(destinationId, response));
        }
        return true;
    }

    private final String buildErrorMessage(String destinationId, HttpResponse<Buffer> response) {
        return "Failed to update the ahSdk config for CAPI dataSetId: " + destinationId + " with response code " + response.statusCode() + " and message " + response.statusMessage() + ". Response details: " + response.body();
    }
}

