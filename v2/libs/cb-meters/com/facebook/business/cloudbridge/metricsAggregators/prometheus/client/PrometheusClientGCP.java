/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.auth.oauth2.GoogleCredentials
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.prometheus.client;

import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClient;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientGCP;
import com.google.auth.oauth2.GoogleCredentials;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.net.URI;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J*\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientGCP;", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClient;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "projectId", "", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;)V", "buildPrometheusUri", "Ljava/net/URI;", "path", "queryParameters", "queryPrometheus", "T", "promQLQuery", "resultClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removePrometheusMetrics", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class PrometheusClientGCP
implements PrometheusClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String projectId;
    public static final int httpsPort = 443;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final GoogleCredentials credentials;

    public PrometheusClientGCP(@NotNull WebClient webClient2, @NotNull String projectId) {
        Intrinsics.checkNotNullParameter((Object)webClient2, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)projectId, (String)"projectId");
        this.webClient = webClient2;
        this.projectId = projectId;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public <T> Object queryPrometheus(@NotNull String var1_1, @NotNull Class<T> var2_2, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof queryPrometheus.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PrometheusClientGCP this$0;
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
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                PrometheusClientGCP.credentials.refreshIfExpired();
                uri = this.buildPrometheusUri("/v1/projects/" + this.projectId + "/location/global/prometheus/api/v1/query", "query=" + (String)promQLQuery);
                v0 = uri.toURL().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                var5_8 = this.webClient.get(StringsKt.replace$default((String)v0, (String)"+", (String)"%2B", (boolean)false, (int)4, null)).ssl(Boxing.boxBoolean((boolean)true)).host(uri.getHost()).port(uri.getPort()).bearerTokenAuthentication(PrometheusClientGCP.credentials.getAccessToken().getTokenValue()).send();
                Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"send(...)");
                $continuation.L$0 = resultClass;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)var5_8, $continuation);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl28
            }
            case 1: {
                resultClass = (Class)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl28:
                // 2 sources

                return ((HttpResponse)v1).bodyAsJson(resultClass);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final URI buildPrometheusUri(String path, String queryParameters) {
        return new URI("https", null, "monitoring.googleapis.com", 443, path, queryParameters, null);
    }

    @Override
    @Nullable
    public Object removePrometheusMetrics(@NotNull String promQLQuery, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)removePrometheusMetrics.2.INSTANCE);
        return Unit.INSTANCE;
    }

    static {
        String[] stringArray = new String[]{"https://www.googleapis.com/auth/monitoring", "https://www.googleapis.com/auth/monitoring.read"};
        GoogleCredentials googleCredentials = GoogleCredentials.getApplicationDefault().createScoped(stringArray);
        Intrinsics.checkNotNullExpressionValue((Object)googleCredentials, (String)"createScoped(...)");
        credentials = googleCredentials;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientGCP$Companion;", "", "()V", "credentials", "Lcom/google/auth/oauth2/GoogleCredentials;", "getCredentials", "()Lcom/google/auth/oauth2/GoogleCredentials;", "httpsPort", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final GoogleCredentials getCredentials() {
            return credentials;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

