/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ServiceSecurityConfig
 *  io.fabric8.kubernetes.api.model.Pod
 *  io.fabric8.kubernetes.api.model.PodList
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.FilterWatchListDeletable
 *  io.vertx.core.Future
 *  io.vertx.core.Vertx
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonArray
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.GkeEventMetricsCollectionService;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ServiceSecurityConfig;
import io.fabric8.kubernetes.api.model.Pod;
import io.fabric8.kubernetes.api.model.PodList;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.FilterWatchListDeletable;
import io.vertx.core.Future;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonArray;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001,B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0015JD\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00112\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\u001bH\u0082@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010 JL\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0017\"\u0004\b\u0000\u0010\u00182\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00170\u001bH\u0082@\u00a2\u0006\u0002\u0010%J\r\u0010&\u001a\u00020'H\u0000\u00a2\u0006\u0002\b(J\u000e\u0010)\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010 J\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\"\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/GkeEventMetricsCollectionService;", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsCollectionService;", "kubeClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "clusterSecretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "eventMetricsService", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "vertx", "Lio/vertx/core/Vertx;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "(Lio/fabric8/kubernetes/client/KubernetesClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "collectEventNameCounters", "", "", "", "pods", "Lio/fabric8/kubernetes/api/model/PodList;", "(Lio/fabric8/kubernetes/api/model/PodList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectGenericMetricsFromPods", "", "T", "metricType", "processResponse", "Lkotlin/Function1;", "Lio/vertx/core/json/JsonArray;", "(Lio/fabric8/kubernetes/api/model/PodList;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectMetrics", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectMetricsFromSinglePod", "pod", "Lio/fabric8/kubernetes/api/model/Pod;", "apiKey", "(Lio/fabric8/kubernetes/api/model/Pod;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createWebClient", "Lio/vertx/ext/web/client/WebClient;", "createWebClient$signals_cloudbridge_v2_libs_cb_event_metrics_jar_java17", "getApiKey", "getEventNameCounterFromPod", "(Lio/fabric8/kubernetes/api/model/Pod;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-event-metrics.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGkeEventMetricsCollectionService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GkeEventMetricsCollectionService.kt\ncom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/GkeEventMetricsCollectionService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1187#2,2:227\n1261#2,4:229\n*S KotlinDebug\n*F\n+ 1 GkeEventMetricsCollectionService.kt\ncom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/GkeEventMetricsCollectionService\n*L\n179#1:227,2\n179#1:229,4\n*E\n"})
public final class GkeEventMetricsCollectionService
implements EventMetricsCollectionService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubeClient;
    @NotNull
    private final ClusterSecretService clusterSecretService;
    @NotNull
    private final EventMetricsService eventMetricsService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final WebClientFactory webClientFactory;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final int PORT = 8080;
    @NotNull
    private static final String METRICS_ENDPOINT = "/internal/eventMetrics";
    @NotNull
    private static final String APP_LABEL = "capig";
    @NotNull
    private static final String METRICS_DOMAINS = "Domains";
    @NotNull
    private static final String METRICS_EVENT_NAME_COUNTER = "EventNameCounter";

    @Inject
    public GkeEventMetricsCollectionService(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubeClient, @NotNull ClusterSecretService clusterSecretService, @NotNull EventMetricsService eventMetricsService, @NotNull ConfigDao configDao, @NotNull Vertx vertx, @Named(value="WebClientFactory Internal") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)kubeClient, (String)"kubeClient");
        Intrinsics.checkNotNullParameter((Object)clusterSecretService, (String)"clusterSecretService");
        Intrinsics.checkNotNullParameter((Object)eventMetricsService, (String)"eventMetricsService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        this.kubeClient = kubeClient;
        this.clusterSecretService = clusterSecretService;
        this.eventMetricsService = eventMetricsService;
        this.configDao = configDao;
        this.vertx = vertx;
        this.webClientFactory = webClientFactory;
    }

    @NotNull
    public final WebClient createWebClient$signals_cloudbridge_v2_libs_cb_event_metrics_jar_java17() {
        return WebClientFactory.build$default((WebClientFactory)this.webClientFactory, null, (Function1)createWebClient.1.INSTANCE, (int)1, null);
    }

    @Nullable
    public Object collectMetrics(@NotNull Continuation<? super Unit> $completion) {
        PodList pods = (PodList)((FilterWatchListDeletable)this.kubeClient.pods().withLabel("app", APP_LABEL)).list();
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, pods, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ GkeEventMetricsCollectionService this$0;
            final /* synthetic */ PodList $pods;
            {
                this.this$0 = $receiver;
                this.$pods = $pods;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        domainsDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this.this$0, this.$pods, null){
                            int label;
                            final /* synthetic */ GkeEventMetricsCollectionService this$0;
                            final /* synthetic */ PodList $pods;
                            {
                                this.this$0 = $receiver;
                                this.$pods = $pods;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        PodList podList = this.$pods;
                                        Intrinsics.checkNotNull((Object)podList);
                                        this.label = 1;
                                        Object object3 = GkeEventMetricsCollectionService.access$collectGenericMetricsFromPods(this.this$0, podList, "Domains", collectMetrics.domainsDeferred.1.INSTANCE, (Continuation)this);
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super List<String>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        eventNameCounterDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends Integer>>, Object>(this.this$0, this.$pods, null){
                            int label;
                            final /* synthetic */ GkeEventMetricsCollectionService this$0;
                            final /* synthetic */ PodList $pods;
                            {
                                this.this$0 = $receiver;
                                this.$pods = $pods;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        PodList podList = this.$pods;
                                        Intrinsics.checkNotNull((Object)podList);
                                        this.label = 1;
                                        Object object3 = GkeEventMetricsCollectionService.access$collectEventNameCounters(this.this$0, podList, (Continuation)this);
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, Integer>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.L$0 = eventNameCounterDeferred;
                        this.label = 1;
                        v0 = domainsDeferred.await((Continuation)this);
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl18
                    }
                    case 1: {
                        eventNameCounterDeferred = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl18:
                        // 2 sources

                        domains = (List)v0;
                        this.L$0 = domains;
                        this.label = 2;
                        v1 = eventNameCounterDeferred.await((Continuation)this);
                        if (v1 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl29
                    }
                    case 2: {
                        domains = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl29:
                        // 2 sources

                        eventNameCounter = (Map)v1;
                        this.L$0 = domains;
                        this.L$1 = eventNameCounter;
                        this.label = 3;
                        v2 = GkeEventMetricsCollectionService.access$getEventMetricsService$p(this.this$0).saveAllEventMetrics(domains, eventNameCounter, (Continuation)this);
                        if (v2 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl42
                    }
                    case 3: {
                        eventNameCounter = (Map)this.L$1;
                        domains = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl42:
                        // 2 sources

                        GkeEventMetricsCollectionService.Companion.getLogger().info((Function0)new Function0<Object>((List<String>)domains, (Map<String, Integer>)eventNameCounter){
                            final /* synthetic */ List<String> $domains;
                            final /* synthetic */ Map<String, Integer> $eventNameCounter;
                            {
                                this.$domains = $domains;
                                this.$eventNameCounter = $eventNameCounter;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Saved " + this.$domains.size() + " domains and " + this.$eventNameCounter.size() + " event name counters to database";
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final <T> Object collectGenericMetricsFromPods(PodList pods, String metricType, Function1<? super JsonArray, ? extends List<? extends T>> processResponse, Continuation<? super List<? extends T>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends T>>, Object>(this, pods, metricType, processResponse, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ GkeEventMetricsCollectionService this$0;
            final /* synthetic */ PodList $pods;
            final /* synthetic */ String $metricType;
            final /* synthetic */ Function1<JsonArray, List<T>> $processResponse;
            {
                this.this$0 = $receiver;
                this.$pods = $pods;
                this.$metricType = $metricType;
                this.$processResponse = $processResponse;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var18_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        this.L$0 = $this$coroutineScope;
                        this.label = 1;
                        v0 = GkeEventMetricsCollectionService.access$getApiKey(this.this$0, (Continuation)this);
                        if (v0 == var18_2) {
                            return var18_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        apiKey = (String)v0;
                        v1 = this.$pods.getItems();
                        Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getItems(...)");
                        $this$filter$iv = v1;
                        $i$f$filter = false;
                        var7_8 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            it = (Pod)element$iv$iv;
                            $i$a$-filter-GkeEventMetricsCollectionService$collectGenericMetricsFromPods$2$metricsResults$1 = false;
                            if (!(it.getStatus().getPodIP() != null)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        var6_7 = this.this$0;
                        var7_8 = this.$metricType;
                        var8_9 = this.$processResponse;
                        $i$f$map = false;
                        var10_11 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var15_18 = (Pod)item$iv$iv;
                            var17_20 = destination$iv$iv;
                            $i$a$-map-GkeEventMetricsCollectionService$collectGenericMetricsFromPods$2$metricsResults$2 = false;
                            var17_20.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends T>>, Object>(var6_7, (Pod)pod, (String)var7_8, apiKey, var8_9, null){
                                int label;
                                final /* synthetic */ GkeEventMetricsCollectionService this$0;
                                final /* synthetic */ Pod $pod;
                                final /* synthetic */ String $metricType;
                                final /* synthetic */ String $apiKey;
                                final /* synthetic */ Function1<JsonArray, List<T>> $processResponse;
                                {
                                    this.this$0 = $receiver;
                                    this.$pod = $pod;
                                    this.$metricType = $metricType;
                                    this.$apiKey = $apiKey;
                                    this.$processResponse = $processResponse;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - void declaration
                                 * Enabled force condition propagation
                                 * Lifted jumps to return sites
                                 */
                                public final Object invokeSuspend(Object object) {
                                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)object);
                                            Pod pod = this.$pod;
                                            Intrinsics.checkNotNull((Object)pod);
                                            this.label = 1;
                                            Object object3 = GkeEventMetricsCollectionService.access$collectMetricsFromSinglePod(this.this$0, pod, this.$metricType, this.$apiKey, this.$processResponse, (Continuation)this);
                                            if (object3 != object2) return object3;
                                            return object2;
                                        }
                                        case 1: {
                                            void $result;
                                            ResultKt.throwOnFailure((Object)$result);
                                            Object object3 = $result;
                                            return object3;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super List<? extends T>> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        this.L$0 = null;
                        this.label = 2;
                        v2 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
                        if (v2 == var18_2) {
                            return var18_2;
                        }
                        ** GOTO lbl55
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl55:
                        // 2 sources

                        metricsResults = (List)v2;
                        return CollectionsKt.toList((Iterable)CollectionsKt.toSet((Iterable)CollectionsKt.flatten((Iterable)metricsResults)));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<? extends T>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final <T> Object collectMetricsFromSinglePod(Pod var1_1, String var2_2, String var3_3, Function1<? super JsonArray, ? extends List<? extends T>> var4_4, Continuation<? super List<? extends T>> $completion) {
        if (!($completion instanceof collectMetricsFromSinglePod.1)) ** GOTO lbl-1000
        var11_6 = $completion;
        if ((var11_6.label & -2147483648) != 0) {
            var11_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ GkeEventMetricsCollectionService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GkeEventMetricsCollectionService.access$collectMetricsFromSinglePod(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = pod.getStatus().getPodIP();
                if (v0 == null) {
                    return CollectionsKt.emptyList();
                }
                podIP = v0;
                httpClient = this.createWebClient$signals_cloudbridge_v2_libs_cb_event_metrics_jar_java17();
                v1 = httpClient.get(8080, podIP, "/internal/eventMetrics").addQueryParam("metrics", metricType).putHeader("Authorization", "Bearer " + (String)apiKey).send();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"send(...)");
                $continuation.L$0 = metricType;
                $continuation.L$1 = processResponse;
                $continuation.L$2 = podIP;
                $continuation.label = 1;
                v2 = VertxCoroutineKt.coAwait((Future)v1, $continuation);
                ** if (v2 != var12_8) goto lbl28
lbl27:
                // 1 sources

                return var12_8;
lbl28:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                podIP = (String)$continuation.L$2;
                processResponse = (Function1)$continuation.L$1;
                metricType = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl37:
                    // 2 sources

                    if ((response = (HttpResponse)v2).statusCode() == 200) {
                        var9_13 = response.bodyAsJsonArray();
                        Intrinsics.checkNotNullExpressionValue((Object)var9_13, (String)"bodyAsJsonArray(...)");
                        v3 = (List)processResponse.invoke((Object)var9_13);
                    } else {
                        GkeEventMetricsCollectionService.logger.warn((Function0)new Function0<Object>((HttpResponse<Buffer>)response, metricType, podIP){
                            final /* synthetic */ HttpResponse<Buffer> $response;
                            final /* synthetic */ String $metricType;
                            final /* synthetic */ String $podIP;
                            {
                                this.$response = $response;
                                this.$metricType = $metricType;
                                this.$podIP = $podIP;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Non-200 response (" + this.$response.statusCode() + ") for " + this.$metricType + " from pod " + this.$podIP;
                            }
                        });
                        v3 = CollectionsKt.emptyList();
                    }
                    var7_10 = v3;
                }
                catch (Exception e) {
                    GkeEventMetricsCollectionService.logger.warn((Throwable)e, (Function0)new Function0<Object>(metricType, podIP){
                        final /* synthetic */ String $metricType;
                        final /* synthetic */ String $podIP;
                        {
                            this.$metricType = $metricType;
                            this.$podIP = $podIP;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to get " + this.$metricType + " from pod " + this.$podIP;
                        }
                    });
                    var7_10 = CollectionsKt.emptyList();
                }
                return var7_10;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getEventNameCounterFromPod(Pod var1_1, Continuation<? super Map<String, Integer>> $completion) {
        if (!($completion instanceof getEventNameCounterFromPod.1)) ** GOTO lbl-1000
        var20_3 = $completion;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GkeEventMetricsCollectionService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GkeEventMetricsCollectionService.access$getEventNameCounterFromPod(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = pod.getStatus().getPodIP();
                if (v0 == null) {
                    return MapsKt.emptyMap();
                }
                podIP = v0;
                httpClient = this.createWebClient$signals_cloudbridge_v2_libs_cb_event_metrics_jar_java17();
                $continuation.L$0 = podIP;
                $continuation.L$1 = httpClient;
                $continuation.label = 1;
                v1 = this.getApiKey((Continuation<? super String>)$continuation);
                ** if (v1 != var21_5) goto lbl25
lbl24:
                // 1 sources

                return var21_5;
lbl25:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                httpClient = (WebClient)$continuation.L$1;
                podIP = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                apiKey = (String)v1;
                v2 = httpClient.get(8080, podIP, "/internal/eventMetrics").addQueryParam("metrics", "EventNameCounter").putHeader("Authorization", "Bearer " + apiKey).send();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"send(...)");
                $continuation.L$0 = podIP;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v3 = VertxCoroutineKt.coAwait((Future)v2, (Continuation)$continuation);
                ** if (v3 != var21_5) goto lbl42
lbl41:
                // 1 sources

                return var21_5;
lbl42:
                // 1 sources

                ** GOTO lbl49
            }
            case 2: {
                podIP = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl49:
                    // 2 sources

                    if ((response = (HttpResponse)v3).statusCode() == 200) {
                        jsonObject = response.bodyAsJsonObject();
                        Intrinsics.checkNotNull((Object)jsonObject);
                        $this$associate$iv = (Iterable)jsonObject;
                        $i$f$associate = false;
                        capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                        var11_15 = $this$associate$iv;
                        destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                        $i$f$associateTo = false;
                        for (T element$iv$iv : $this$associateTo$iv$iv) {
                            var16_20 = destination$iv$iv;
                            it = (Map.Entry)element$iv$iv;
                            $i$a$-associate-GkeEventMetricsCollectionService$getEventNameCounterFromPod$2 = false;
                            v4 = it.getKey();
                            v5 = it.getValue();
                            Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.Int");
                            var17_21 = TuplesKt.to(v4, (Object)((Integer)v5));
                            var16_20.put(var17_21.getFirst(), var17_21.getSecond());
                        }
                        v6 = destination$iv$iv;
                    } else {
                        v6 = MapsKt.emptyMap();
                    }
                    var4_7 = v6;
                }
                catch (Exception e) {
                    GkeEventMetricsCollectionService.logger.warn((Throwable)e, (Function0)new Function0<Object>(podIP){
                        final /* synthetic */ String $podIP;
                        {
                            this.$podIP = $podIP;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to get EventNameCounter from pod " + this.$podIP;
                        }
                    });
                    var4_7 = MapsKt.emptyMap();
                }
                return var4_7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object collectEventNameCounters(PodList pods, Continuation<? super Map<String, Integer>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, Integer>>, Object>(pods, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ PodList $pods;
            final /* synthetic */ GkeEventMetricsCollectionService this$0;
            {
                this.$pods = $pods;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var20_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        v0 = this.$pods.getItems();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getItems(...)");
                        $this$filter$iv = v0;
                        $i$f$filter = false;
                        var6_7 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            it = (Pod)element$iv$iv;
                            $i$a$-filter-GkeEventMetricsCollectionService$collectEventNameCounters$2$counterResults$1 = false;
                            if (!(it.getStatus().getPodIP() != null)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        $i$f$filter = this.this$0;
                        $i$f$map = false;
                        destination$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                            $i$a$-filter-GkeEventMetricsCollectionService$collectEventNameCounters$2$counterResults$1 = (Pod)item$iv$iv;
                            var19_23 = destination$iv$iv;
                            $i$a$-map-GkeEventMetricsCollectionService$collectEventNameCounters$2$counterResults$2 = false;
                            var19_23.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends Integer>>, Object>($i$f$filter, (Pod)pod, null){
                                int label;
                                final /* synthetic */ GkeEventMetricsCollectionService this$0;
                                final /* synthetic */ Pod $pod;
                                {
                                    this.this$0 = $receiver;
                                    this.$pod = $pod;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - void declaration
                                 * Enabled force condition propagation
                                 * Lifted jumps to return sites
                                 */
                                public final Object invokeSuspend(Object object) {
                                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)object);
                                            Pod pod = this.$pod;
                                            Intrinsics.checkNotNull((Object)pod);
                                            this.label = 1;
                                            Object object3 = GkeEventMetricsCollectionService.access$getEventNameCounterFromPod(this.this$0, pod, (Continuation)this);
                                            if (object3 != object2) return object3;
                                            return object2;
                                        }
                                        case 1: {
                                            void $result;
                                            ResultKt.throwOnFailure((Object)$result);
                                            Object object3 = $result;
                                            return object3;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, Integer>> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        this.label = 1;
                        v1 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
                        if (v1 == var20_2) {
                            return var20_2;
                        }
                        ** GOTO lbl41
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl41:
                        // 2 sources

                        counterResults = (List)v1;
                        mergedCounters = new LinkedHashMap<K, V>();
                        $this$forEach$iv = counterResults;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            podCounters = (Map)element$iv;
                            $i$a$-forEach-GkeEventMetricsCollectionService$collectEventNameCounters$2$1 = false;
                            $this$forEach$iv = podCounters;
                            $i$f$forEach = false;
                            var13_22 = $this$forEach$iv.entrySet().iterator();
                            while (var13_22.hasNext()) {
                                var15_26 = element$iv = var13_22.next();
                                $i$a$-forEach-GkeEventMetricsCollectionService$collectEventNameCounters$2$1$1 = false;
                                key = (String)var15_26.getKey();
                                value = ((Number)var15_26.getValue()).intValue();
                                mergedCounters.put(key, Boxing.boxInt((int)(((Number)mergedCounters.getOrDefault(key, Boxing.boxInt((int)0))).intValue() + value)));
                            }
                        }
                        return mergedCounters;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, Integer>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getApiKey(Continuation<? super String> $completion) {
        if (!($completion instanceof getApiKey.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GkeEventMetricsCollectionService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GkeEventMetricsCollectionService.access$getApiKey(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.clusterSecretService.isSecretAvailable("scheduler-api-key", (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GkeEventMetricsCollectionService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) break;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.clusterSecretService.getSecretValue("scheduler-api-key", "api-key", (Continuation)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return v1;
            }
        }
        $continuation.L$0 = null;
        $continuation.label = 3;
        v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ServiceSecurityConfig.class), (Continuation)$continuation);
        if (v2 == var4_4) {
            return var4_4;
        }
        ** GOTO lbl42
        {
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl42:
                // 2 sources

                return ((ServiceSecurityConfig)v2).getSchedulerApiKey();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$collectGenericMetricsFromPods(GkeEventMetricsCollectionService $this, PodList pods, String metricType, Function1 processResponse, Continuation $completion) {
        return $this.collectGenericMetricsFromPods(pods, metricType, processResponse, $completion);
    }

    public static final /* synthetic */ Object access$collectEventNameCounters(GkeEventMetricsCollectionService $this, PodList pods, Continuation $completion) {
        return $this.collectEventNameCounters(pods, (Continuation<? super Map<String, Integer>>)$completion);
    }

    public static final /* synthetic */ EventMetricsService access$getEventMetricsService$p(GkeEventMetricsCollectionService $this) {
        return $this.eventMetricsService;
    }

    public static final /* synthetic */ Object access$getApiKey(GkeEventMetricsCollectionService $this, Continuation $completion) {
        return $this.getApiKey((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$collectMetricsFromSinglePod(GkeEventMetricsCollectionService $this, Pod pod, String metricType, String apiKey, Function1 processResponse, Continuation $completion) {
        return $this.collectMetricsFromSinglePod(pod, metricType, apiKey, processResponse, $completion);
    }

    public static final /* synthetic */ Object access$getEventNameCounterFromPod(GkeEventMetricsCollectionService $this, Pod pod, Continuation $completion) {
        return $this.getEventNameCounterFromPod(pod, (Continuation<? super Map<String, Integer>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/GkeEventMetricsCollectionService$Companion;", "", "()V", "APP_LABEL", "", "METRICS_DOMAINS", "METRICS_ENDPOINT", "METRICS_EVENT_NAME_COUNTER", "PORT", "", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-event-metrics.jar-java17"})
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

