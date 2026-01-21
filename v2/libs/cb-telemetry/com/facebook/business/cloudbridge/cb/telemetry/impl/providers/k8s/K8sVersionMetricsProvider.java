/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  io.fabric8.kubernetes.api.model.Node
 *  io.fabric8.kubernetes.api.model.NodeList
 *  io.fabric8.openshift.client.OpenShiftClient
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sVersionMetricsProvider;
import io.fabric8.kubernetes.api.model.Node;
import io.fabric8.kubernetes.api.model.NodeList;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u000e\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sVersionMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "kubernetesClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "(Lio/fabric8/openshift/client/OpenShiftClient;)V", "getK8sVersion", "", "", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nK8sVersionMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 K8sVersionMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sVersionMetricsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1#2:46\n1187#3,2:47\n1261#3,4:49\n*S KotlinDebug\n*F\n+ 1 K8sVersionMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sVersionMetricsProvider\n*L\n35#1:47,2\n35#1:49,4\n*E\n"})
public final class K8sVersionMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OpenShiftClient kubernetesClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public K8sVersionMetricsProvider(@Named(value="Infra Core OpenShiftClient") @NotNull OpenShiftClient kubernetesClient) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        this.kubernetesClient = kubernetesClient;
    }

    @NotNull
    public String getName() {
        return "k8s_versions_map_metrics_provider";
    }

    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        Object object;
        Object $this$getMetrics_u24lambda_u240;
        Object object2 = this;
        try {
            $this$getMetrics_u24lambda_u240 = object2;
            boolean bl = false;
            $this$getMetrics_u24lambda_u240 = Result.constructor-impl(super.getK8sVersion());
        }
        catch (Throwable bl) {
            $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getMetrics_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable ex = throwable;
            boolean bl = false;
            logger.error(ex, (Function0)getMetrics.metric.2.1.INSTANCE);
            object = "";
        }
        Object metric2 = object;
        JsonObject jsonObject = JsonObject.of((String)"k8s_versions_map", (Object)metric2);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"of(...)");
        return jsonObject;
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, String> getK8sVersion() {
        void $this$associateTo$iv$iv;
        List list = ((NodeList)this.kubernetesClient.nodes().list()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
        Iterable $this$associate$iv = list;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        Iterable iterable = $this$associate$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv;
            Node node = (Node)element$iv$iv;
            boolean bl = false;
            Pair pair = TuplesKt.to((Object)("node-" + node.getMetadata().getName()), (Object)node.getStatus().getNodeInfo().getKubeletVersion());
            map.put(pair.getFirst(), pair.getSecond());
        }
        Map k8sNodeVersions = destination$iv$iv;
        Map k8sClusterVersion = MapsKt.mapOf((Pair)TuplesKt.to((Object)"kube-apiserver-version", (Object)this.kubernetesClient.getVersion().getGitVersion()));
        return MapsKt.plus((Map)k8sNodeVersions, (Map)k8sClusterVersion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sVersionMetricsProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

