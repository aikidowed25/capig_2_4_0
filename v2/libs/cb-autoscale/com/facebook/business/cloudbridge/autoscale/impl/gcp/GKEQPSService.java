/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.LoadBalancerResponse
 *  com.facebook.business.cloudbridge.autoscale.LoadBalancerResponse$Data$Result
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.google.auth.oauth2.GoogleCredentials
 *  io.fabric8.kubernetes.api.model.networking.v1.Ingress
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  io.vertx.core.Future
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.LoadBalancerResponse;
import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEQPSService;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.google.auth.oauth2.GoogleCredentials;
import io.fabric8.kubernetes.api.model.networking.v1.Ingress;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.vertx.core.Future;
import io.vertx.core.json.Json;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002J \u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u00180\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\n\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEQPSService;", "Lcom/facebook/business/cloudbridge/autoscale/QPSService;", "kubernetesClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "(Lio/fabric8/kubernetes/client/KubernetesClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "buildGCPMonitoringUri", "Ljava/net/URI;", "path", "", "queryParameters", "buildLoadBalancerQPSPerEndpointQuery", "projectId", "urlMapName", "buildLoadBalancerQPSQuery", "timeInterval", "Ljava/time/Duration;", "getPeakEventQPS", "", "(Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQPSandStatusCodePerEndpoint", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUrlMap", "queryGCPMonitoring", "Lcom/facebook/business/cloudbridge/autoscale/LoadBalancerResponse;", "promQLQuery", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKEQPSService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKEQPSService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEQPSService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n774#2:173\n865#2,2:174\n1863#2,2:176\n*S KotlinDebug\n*F\n+ 1 GKEQPSService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEQPSService\n*L\n157#1:173\n157#1:174,2\n158#1:176,2\n*E\n"})
public final class GKEQPSService
implements QPSService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubernetesClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final WebClientFactory webClientFactory;
    public static final int HTTPS_PORT = 443;
    @NotNull
    public static final String GCP_INGRESS = "gce-ingress";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GKEQPSService(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubernetesClient, @NotNull ClusterMetadata clusterMetadata, @Named(value="WebClientFactory Default") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        this.kubernetesClient = kubernetesClient;
        this.clusterMetadata = clusterMetadata;
        this.webClientFactory = webClientFactory;
    }

    private final String getUrlMap() {
        try {
            return (String)((Ingress)((Resource)this.kubernetesClient.network().v1().ingresses().withName(GCP_INGRESS)).get()).getMetadata().getAnnotations().get("ingress.kubernetes.io/url-map");
        }
        catch (Throwable e) {
            throw new Exception("Connot get url map from ingress", e);
        }
    }

    private final URI buildGCPMonitoringUri(String path, String queryParameters) {
        return new URI("https", null, "monitoring.googleapis.com", 443, path, queryParameters, null);
    }

    private final String buildLoadBalancerQPSQuery(String projectId, String urlMapName, Duration timeInterval) {
        long timeIntervalInDay = timeInterval.toHours();
        return "max_over_time(sum by (url_map_name)(rate(loadbalancing_googleapis_com:https_request_count{monitored_resource=\"https_lb_rule\",project_id=\"" + projectId + "\",url_map_name=\"" + urlMapName + "\",matched_url_path_rule=\"/events\"}[1m]))[" + timeIntervalInDay + "h:1m])";
    }

    private final String buildLoadBalancerQPSPerEndpointQuery(String projectId, String urlMapName) {
        return "topk(30, sum by (response_code,url_map_name,matched_url_path_rule)(rate(loadbalancing_googleapis_com:https_backend_request_count{monitored_resource=\"https_lb_rule\",project_id=\"" + projectId + "\", url_map_name=\"" + urlMapName + "\"}[1h])))";
    }

    /*
     * Unable to fully structure code
     */
    private final Object queryGCPMonitoring(String var1_1, Continuation<? super LoadBalancerResponse> $completion) {
        if (!($completion instanceof queryGCPMonitoring.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GKEQPSService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GKEQPSService.access$queryGCPMonitoring(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_6 = new String[]{"https://www.googleapis.com/auth/monitoring", "https://www.googleapis.com/auth/monitoring.read"};
                v0 = GoogleCredentials.getApplicationDefault().createScoped(var5_6);
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"createScoped(...)");
                credentials = v0;
                credentials.refreshIfExpired();
                webClient = WebClientFactory.build$default((WebClientFactory)this.webClientFactory, null, (Function1)queryGCPMonitoring.webClient.1.INSTANCE, (int)1, null);
                projectId = this.clusterMetadata.getProjectID();
                uri = this.buildGCPMonitoringUri("/v1/projects/" + projectId + "/location/global/prometheus/api/v1/query", "query=" + (String)promQLQuery);
                v1 = uri.toURL().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                var8_11 = webClient.get(StringsKt.replace$default((String)v1, (String)"+", (String)"%2B", (boolean)false, (int)4, null)).ssl(Boxing.boxBoolean((boolean)true)).host(uri.getHost()).port(uri.getPort()).bearerTokenAuthentication(credentials.getAccessToken().getTokenValue()).send();
                Intrinsics.checkNotNullExpressionValue((Object)var8_11, (String)"send(...)");
                $continuation.label = 1;
                v2 = VertxCoroutineKt.coAwait((Future)var8_11, (Continuation)$continuation);
                ** if (v2 != var11_5) goto lbl30
lbl29:
                // 1 sources

                return var11_5;
lbl30:
                // 1 sources

                ** GOTO lbl36
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl36:
                    // 2 sources

                    response = (HttpResponse)v2;
                    var3_7 = (LoadBalancerResponse)Json.decodeValue((String)response.body().toString(), LoadBalancerResponse.class);
                }
                catch (Exception e) {
                    GKEQPSService.logger.error((Throwable)e, (Function0)queryGCPMonitoring.2.INSTANCE);
                    var3_7 = null;
                }
                return var3_7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getPeakEventQPS(@NotNull Duration var1_1, @NotNull Continuation<? super Float> $completion) {
        if (!($completion instanceof getPeakEventQPS.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GKEQPSService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPeakEventQPS(null, (Continuation<? super Float>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                projectId = this.clusterMetadata.getProjectID();
                v0 = this.getUrlMap();
                if (v0 == null) {
                    return Boxing.boxFloat((float)-1.0f);
                }
                urlMap = v0;
                query = this.buildLoadBalancerQPSQuery(projectId, urlMap, (Duration)timeInterval);
                $continuation.label = 1;
                v1 = this.queryGCPMonitoring(query, (Continuation<? super LoadBalancerResponse>)$continuation);
                if (v1 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                loadBalancerScalarResponse = (LoadBalancerResponse)v1;
                try {
                    if (loadBalancerScalarResponse == null) {
                        GKEQPSService.logger.error((Function0)getPeakEventQPS.qps.1.INSTANCE);
                        v2 = 0.0f;
                    } else {
                        v2 = loadBalancerScalarResponse.getResponse().getResult().isEmpty() != false ? 0.0f : Float.parseFloat((String)((LoadBalancerResponse.Data.Result)loadBalancerScalarResponse.getResponse().getResult().get(0)).getValue().get(1));
                    }
                    var8_10 = v2;
                }
                catch (Exception var9_11) {
                    GKEQPSService.logger.error((Function0)getPeakEventQPS.qps.2.INSTANCE);
                    var8_10 = 0.0f;
                }
                qps = var8_10;
                return Boxing.boxFloat((float)qps);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getQPSandStatusCodePerEndpoint(@NotNull Continuation<? super Map<String, ? extends Map<String, Float>>> $completion) {
        if (!($completion instanceof getQPSandStatusCodePerEndpoint.1)) ** GOTO lbl-1000
        var21_2 = $completion;
        if ((var21_2.label & -2147483648) != 0) {
            var21_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GKEQPSService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getQPSandStatusCodePerEndpoint((Continuation<? super Map<String, ? extends Map<String, Float>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                projectId = this.clusterMetadata.getProjectID();
                v0 = this.getUrlMap();
                if (v0 == null) {
                    return MapsKt.emptyMap();
                }
                urlMap = v0;
                query = this.buildLoadBalancerQPSPerEndpointQuery(projectId, urlMap);
                $continuation.label = 1;
                v1 = this.queryGCPMonitoring(query, (Continuation<? super LoadBalancerResponse>)$continuation);
                if (v1 == var22_4) {
                    return var22_4;
                }
                ** GOTO lbl26
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                loadBalancerScalarResponse = (LoadBalancerResponse)v1;
                endpointMap = new LinkedHashMap<K, V>();
                if (loadBalancerScalarResponse != null && (var7_10 = loadBalancerScalarResponse.getResponse()) != null && (var8_11 = var7_10.getResult()) != null) {
                    $this$filter$iv = var8_11;
                    $i$f$filter = false;
                    var11_14 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        r = (LoadBalancerResponse.Data.Result)element$iv$iv;
                        $i$a$-filter-GKEQPSService$getQPSandStatusCodePerEndpoint$2 = false;
                        if (!(r.getMetric() != null)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$forEach$iv = (List)destination$iv$iv;
                    $i$f$forEach = false;
                    for (E element$iv : $this$forEach$iv) {
                        r = (LoadBalancerResponse.Data.Result)element$iv;
                        $i$a$-forEach-GKEQPSService$getQPSandStatusCodePerEndpoint$3 = false;
                        qps = Float.parseFloat((String)r.getValue().get(1));
                        v2 = r.getMetric();
                        statusMap = (Map)endpointMap.get(String.valueOf(v2 != null ? v2.getMatched_url_path_rule() : null));
                        if (statusMap == null) {
                            var17_24 = endpointMap;
                            v3 = r.getMetric();
                            var18_25 = String.valueOf(v3 != null ? v3.getMatched_url_path_rule() : null);
                            var19_26 /* !! */  = new Pair[1];
                            v4 = r.getMetric();
                            var19_26 /* !! */ [0] = TuplesKt.to((Object)String.valueOf(v4 != null ? v4.getResponse_code() : null), (Object)Boxing.boxFloat((float)qps));
                            var19_26 /* !! */  = MapsKt.mutableMapOf((Pair[])var19_26 /* !! */ );
                            var17_24.put(var18_25, var19_26 /* !! */ );
                            continue;
                        }
                        var17_24 = statusMap;
                        v5 = r.getMetric();
                        var18_25 = String.valueOf(v5 != null ? v5.getResponse_code() : null);
                        var19_26 /* !! */  = Boxing.boxFloat((float)qps);
                        var17_24.put(var18_25, var19_26 /* !! */ );
                    }
                }
                return endpointMap;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$queryGCPMonitoring(GKEQPSService $this, String promQLQuery, Continuation $completion) {
        return $this.queryGCPMonitoring(promQLQuery, (Continuation<? super LoadBalancerResponse>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEQPSService$Companion;", "", "()V", "GCP_INGRESS", "", "HTTPS_PORT", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

