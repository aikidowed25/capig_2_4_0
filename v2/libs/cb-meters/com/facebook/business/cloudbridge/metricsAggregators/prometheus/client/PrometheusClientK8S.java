/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.prometheus.client;

import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClient;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientK8S;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002J*\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientK8S;", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClient;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "promHost", "", "promPort", "", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;I)V", "buildPrometheusUri", "Ljava/net/URI;", "path", "queryParameters", "queryPrometheus", "T", "promQLQuery", "resultClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removePrometheusMetrics", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class PrometheusClientK8S
implements PrometheusClient {
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final String promHost;
    private final int promPort;

    public PrometheusClientK8S(@NotNull WebClient webClient2, @NotNull String promHost, int promPort) {
        Intrinsics.checkNotNullParameter((Object)webClient2, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)promHost, (String)"promHost");
        this.webClient = webClient2;
        this.promHost = promHost;
        this.promPort = promPort;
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
                final /* synthetic */ PrometheusClientK8S this$0;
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
                uri = this.buildPrometheusUri("/api/v1/query", "query=" + (String)promQLQuery);
                v0 = uri.toURL().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                var5_8 = this.webClient.get(StringsKt.replace$default((String)v0, (String)"+", (String)"%2B", (boolean)false, (int)4, null)).host(uri.getHost()).port(uri.getPort()).send();
                Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"send(...)");
                $continuation.L$0 = resultClass;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)var5_8, $continuation);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                resultClass = (Class)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl27:
                // 2 sources

                return ((HttpResponse)v1).bodyAsJson(resultClass);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final URI buildPrometheusUri(String path, String queryParameters) {
        return new URI("http", null, this.promHost, this.promPort, path, queryParameters, null);
    }

    @Override
    @Nullable
    public Object removePrometheusMetrics(@NotNull String promQLQuery, @NotNull Continuation<? super Unit> $completion) {
        URI uri = this.buildPrometheusUri("/api/v1/admin/tsdb/delete_series", promQLQuery);
        Future future = this.webClient.post(uri.toURL().toString()).host(uri.getHost()).port(uri.getPort()).send();
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"send(...)");
        Object object = VertxCoroutineKt.coAwait((Future)future, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}

