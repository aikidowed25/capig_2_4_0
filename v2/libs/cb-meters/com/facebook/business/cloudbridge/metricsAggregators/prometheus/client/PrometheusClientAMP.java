/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
 *  software.amazon.awssdk.http.HttpExecuteRequest
 *  software.amazon.awssdk.http.SdkHttpMethod
 *  software.amazon.awssdk.http.SdkHttpRequest
 *  software.amazon.awssdk.http.apache.ApacheHttpClient
 *  software.amazon.awssdk.http.auth.aws.signer.AwsV4HttpSigner
 *  software.amazon.awssdk.http.auth.spi.signer.SignRequest
 *  software.amazon.awssdk.http.auth.spi.signer.SignRequest$Builder
 *  software.amazon.awssdk.identity.spi.AwsCredentialsIdentity
 *  software.amazon.awssdk.identity.spi.Identity
 */
package com.facebook.business.cloudbridge.metricsAggregators.prometheus.client;

import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClient;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientAMP;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.http.HttpExecuteRequest;
import software.amazon.awssdk.http.SdkHttpMethod;
import software.amazon.awssdk.http.SdkHttpRequest;
import software.amazon.awssdk.http.apache.ApacheHttpClient;
import software.amazon.awssdk.http.auth.aws.signer.AwsV4HttpSigner;
import software.amazon.awssdk.http.auth.spi.signer.SignRequest;
import software.amazon.awssdk.identity.spi.AwsCredentialsIdentity;
import software.amazon.awssdk.identity.spi.Identity;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J*\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00070\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientAMP;", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClient;", "ampQueryEndpoint", "", "region", "(Ljava/lang/String;Ljava/lang/String;)V", "queryPrometheus", "T", "promQLQuery", "resultClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removePrometheusMetrics", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class PrometheusClientAMP
implements PrometheusClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String ampQueryEndpoint;
    @NotNull
    private final String region;
    @NotNull
    public static final String APS_SERVICE_NAME = "aps";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public PrometheusClientAMP(@NotNull String ampQueryEndpoint, @NotNull String region) {
        Intrinsics.checkNotNullParameter((Object)ampQueryEndpoint, (String)"ampQueryEndpoint");
        Intrinsics.checkNotNullParameter((Object)region, (String)"region");
        this.ampQueryEndpoint = ampQueryEndpoint;
        this.region = region;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public <T> Object queryPrometheus(@NotNull String var1_1, @NotNull Class<T> var2_2, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof queryPrometheus.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusClientAMP this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.queryPrometheus(null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = AwsV4HttpSigner.create();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"create(...)");
                aws4Signer = v0;
                credentialsProvider = DefaultCredentialsProvider.create();
                var8_9 = credentialsProvider.resolveIdentity();
                Intrinsics.checkNotNullExpressionValue((Object)var8_9, (String)"resolveIdentity(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = promQLQuery;
                $continuation.L$2 = resultClass;
                $continuation.L$3 = aws4Signer;
                $continuation.label = 1;
                v1 = FutureKt.await((CompletionStage)var8_9, $continuation);
                if (v1 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl34
            }
            case 1: {
                aws4Signer = (AwsV4HttpSigner)$continuation.L$3;
                resultClass = (Class)$continuation.L$2;
                promQLQuery = (String)$continuation.L$1;
                this = (PrometheusClientAMP)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"await(...)");
                credentials = (AwsCredentialsIdentity)v1;
                v2 = SdkHttpRequest.builder().uri(this.ampQueryEndpoint + "api/v1/query").putRawQueryParameter("query", promQLQuery).method(SdkHttpMethod.GET).build();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"build(...)");
                httpRequest = (SdkHttpRequest)v2;
                signRequest = (SignRequest)((SignRequest.Builder)((SignRequest.Builder)((SignRequest.Builder)SignRequest.builder((Identity)((Identity)credentials)).request(httpRequest)).putProperty(AwsV4HttpSigner.SERVICE_SIGNING_NAME, (Object)"aps")).putProperty(AwsV4HttpSigner.REGION_NAME, (Object)this.region)).build();
                var10_12 = aws4Signer.sign(signRequest);
                Intrinsics.checkNotNullExpressionValue((Object)var10_12, (String)"sign(...)");
                signedRequest = var10_12;
                v3 = ApacheHttpClient.create();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"create(...)");
                httpClient = v3;
                var12_14 = HttpExecuteRequest.builder().request(signedRequest.request()).build();
                Intrinsics.checkNotNullExpressionValue((Object)var12_14, (String)"build(...)");
                httpExecuteRequest = var12_14;
                var13_16 /* !! */  = httpClient.prepareRequest(httpExecuteRequest).call();
                Intrinsics.checkNotNullExpressionValue((Object)var13_16 /* !! */ , (String)"call(...)");
                httpResponse = var13_16 /* !! */ ;
                var13_16 /* !! */  = httpResponse.responseBody().get();
                Intrinsics.checkNotNullExpressionValue((Object)var13_16 /* !! */ , (String)"get(...)");
                var13_16 /* !! */  = (InputStream)var13_16 /* !! */ ;
                var14_17 = Charsets.UTF_8;
                var13_16 /* !! */  = new InputStreamReader((InputStream)var13_16 /* !! */ , (Charset)var14_17);
                var14_17 = null;
                try {
                    it = (InputStreamReader)var13_16 /* !! */ ;
                    $i$a$-use-PrometheusClientAMP$queryPrometheus$2 = false;
                    var17_22 = new ObjectMapper().readValue((Reader)it, resultClass);
                    return var17_22;
                }
                catch (Throwable var15_19) {
                    var14_17 = var15_19;
                    throw var15_19;
                }
                finally {
                    CloseableKt.closeFinally((Closeable)var13_16 /* !! */ , (Throwable)var14_17);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object removePrometheusMetrics(@NotNull String promQLQuery, @NotNull Continuation<? super Unit> $completion) {
        logger.error((Function0)removePrometheusMetrics.2.INSTANCE);
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientAMP$Companion;", "", "()V", "APS_SERVICE_NAME", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

