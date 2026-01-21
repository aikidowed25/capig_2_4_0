/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.TelemetryResourceMetrics
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  io.fabric8.kubernetes.api.model.Node
 *  io.fabric8.kubernetes.api.model.NodeList
 *  io.fabric8.kubernetes.api.model.Quantity
 *  io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetrics
 *  io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetricsList
 *  io.fabric8.openshift.client.OpenShiftClient
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.TelemetryResourceMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.NodeResourceMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.utils.MetricsValue;
import com.facebook.business.cloudbridge.cb.telemetry.impl.utils.ResourceUtilization;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import io.fabric8.kubernetes.api.model.Node;
import io.fabric8.kubernetes.api.model.NodeList;
import io.fabric8.kubernetes.api.model.Quantity;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetrics;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetricsList;
import io.fabric8.openshift.client.OpenShiftClient;
import io.vertx.core.json.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/NodeResourceMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "kubernetesClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lio/fabric8/openshift/client/OpenShiftClient;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "getNodesResourceMetrics", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryResourceMetrics;", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nNodeResourceMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeResourceMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/NodeResourceMetricsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class NodeResourceMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final OpenShiftClient kubernetesClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public NodeResourceMetricsProvider(@NotNull CloudBridgeScopes scopes, @Named(value="Infra Core OpenShiftClient") @NotNull OpenShiftClient kubernetesClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        this.scopes = scopes;
        this.kubernetesClient = kubernetesClient;
    }

    @NotNull
    public String getName() {
        return "node_resource_metrics_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ NodeResourceMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_5 = this;
                $this$getMetrics_u24lambda_u240 = var3_5;
                $i$a$-runCatching-NodeResourceMetricsProvider$getMetrics$metric$1 = false;
                $continuation.label = 1;
                v0 = super.getNodesResourceMetrics((Continuation<? super Map<String, TelemetryResourceMetrics>>)$continuation);
                ** if (v0 != var8_4) goto lbl22
lbl21:
                // 1 sources

                return var8_4;
lbl22:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                $i$a$-runCatching-NodeResourceMetricsProvider$getMetrics$metric$1 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 2 sources

                    $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)((Map)v0));
                }
                catch (Throwable $i$a$-runCatching-NodeResourceMetricsProvider$getMetrics$metric$1) {
                    $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-NodeResourceMetricsProvider$getMetrics$metric$1));
                }
                var3_5 = $this$getMetrics_u24lambda_u240;
                v1 = Result.exceptionOrNull-impl((Object)var3_5);
                if (v1 == null) {
                    v2 = var3_5;
                } else {
                    ex = v1;
                    $i$a$-getOrElse-NodeResourceMetricsProvider$getMetrics$metric$2 = false;
                    NodeResourceMetricsProvider.logger.error(ex, (Function0)getMetrics.metric.2.1.INSTANCE);
                    v2 = "";
                }
                metric = v2;
                v3 = JsonObject.of((String)"node_resource_metrics", (Object)metric);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"of(...)");
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getNodesResourceMetrics(Continuation<? super Map<String, TelemetryResourceMetrics>> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<Map<String, TelemetryResourceMetrics>>(this){
            final /* synthetic */ NodeResourceMetricsProvider this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            /*
             * WARNING - void declaration
             */
            public final Map<String, TelemetryResourceMetrics> invoke() {
                void $this$associateTo$iv$iv;
                List list = ((NodeList)NodeResourceMetricsProvider.access$getKubernetesClient$p(this.this$0).nodes().list()).getItems();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
                Iterable $this$associate$iv = list;
                boolean $i$f$associate = false;
                int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
                Iterable iterable = $this$associate$iv;
                Map destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                boolean $i$f$associateTo = false;
                for (T element$iv$iv : $this$associateTo$iv$iv) {
                    Map map = destination$iv$iv;
                    Node node = (Node)element$iv$iv;
                    boolean bl = false;
                    Pair pair = TuplesKt.to((Object)node.getMetadata().getName(), (Object)node);
                    map.put(pair.getFirst(), pair.getSecond());
                }
                Map nodeMap = destination$iv$iv;
                Map metricsMap = new LinkedHashMap<K, V>();
                ((NodeMetricsList)NodeResourceMetricsProvider.access$getKubernetesClient$p(this.this$0).top().nodes().metrics()).getItems().stream().forEach(arg_0 -> getNodesResourceMetrics.2.invoke$lambda$1((Function1)new Function1<NodeMetrics, Unit>((Map<String, ? extends Node>)nodeMap, (Map<String, TelemetryResourceMetrics>)metricsMap){
                    final /* synthetic */ Map<String, Node> $nodeMap;
                    final /* synthetic */ Map<String, TelemetryResourceMetrics> $metricsMap;
                    {
                        this.$nodeMap = $nodeMap;
                        this.$metricsMap = $metricsMap;
                        super(1);
                    }

                    public final void invoke(NodeMetrics node) {
                        boolean canCalculate;
                        Quantity nodeCPU = (Quantity)node.getUsage().get("cpu");
                        Quantity nodeMemory = (Quantity)node.getUsage().get("memory");
                        Object object = this.$nodeMap.get(node.getMetadata().getName());
                        Quantity nodeTotalCPU = object != null && (object = object.getStatus()) != null && (object = object.getAllocatable()) != null ? (Quantity)object.get("cpu") : null;
                        Object object2 = this.$nodeMap.get(node.getMetadata().getName());
                        Quantity nodeTotalMemory = object2 != null && (object2 = object2.getStatus()) != null && (object2 = object2.getAllocatable()) != null ? (Quantity)object2.get("memory") : null;
                        boolean bl = canCalculate = nodeCPU != null && nodeMemory != null && nodeTotalCPU != null && nodeTotalMemory != null;
                        if (canCalculate) {
                            Map<String, TelemetryResourceMetrics> map = this.$metricsMap;
                            String string = node.getMetadata().getName();
                            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getName(...)");
                            String string2 = string;
                            Quantity quantity = nodeCPU;
                            Intrinsics.checkNotNull((Object)quantity);
                            String string3 = MetricsValue.INSTANCE.generateMetricsValue(quantity);
                            Quantity quantity2 = nodeMemory;
                            Intrinsics.checkNotNull((Object)quantity2);
                            String string4 = MetricsValue.INSTANCE.generateMetricsValue(quantity2);
                            Quantity quantity3 = nodeTotalCPU;
                            Intrinsics.checkNotNull((Object)quantity3);
                            double d = ResourceUtilization.INSTANCE.calculateResourceUtilization(nodeCPU, quantity3);
                            Quantity quantity4 = nodeTotalMemory;
                            Intrinsics.checkNotNull((Object)quantity4);
                            TelemetryResourceMetrics telemetryResourceMetrics = new TelemetryResourceMetrics(string3, string4, d, ResourceUtilization.INSTANCE.calculateResourceUtilization(nodeMemory, quantity4));
                            map.put(string2, telemetryResourceMetrics);
                        }
                    }
                }, arg_0));
                return metricsMap;
            }

            private static final void invoke$lambda$1(Function1 $tmp0, Object p0) {
                $tmp0.invoke(p0);
            }
        }, $completion);
    }

    public static final /* synthetic */ Object access$getNodesResourceMetrics(NodeResourceMetricsProvider $this, Continuation $completion) {
        return $this.getNodesResourceMetrics((Continuation<? super Map<String, TelemetryResourceMetrics>>)$completion);
    }

    public static final /* synthetic */ OpenShiftClient access$getKubernetesClient$p(NodeResourceMetricsProvider $this) {
        return $this.kubernetesClient;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/onebox/NodeResourceMetricsProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

