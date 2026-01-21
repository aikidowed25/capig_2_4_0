/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.TelemetryPodMetrics
 *  com.facebook.business.cloudbridge.cb.telemetry.TelemetryResourceMetrics
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver
 *  dagger.assisted.Assisted
 *  dagger.assisted.AssistedInject
 *  io.fabric8.kubernetes.api.model.ContainerStatus
 *  io.fabric8.kubernetes.api.model.Node
 *  io.fabric8.kubernetes.api.model.NodeList
 *  io.fabric8.kubernetes.api.model.Pod
 *  io.fabric8.kubernetes.api.model.PodCondition
 *  io.fabric8.kubernetes.api.model.PodList
 *  io.fabric8.kubernetes.api.model.PodSpec
 *  io.fabric8.kubernetes.api.model.PodStatus
 *  io.fabric8.kubernetes.api.model.Quantity
 *  io.fabric8.kubernetes.api.model.metrics.v1beta1.ContainerMetrics
 *  io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetrics
 *  io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetricsList
 *  io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.TelemetryPodMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.TelemetryResourceMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.utils.MetricsValue;
import com.facebook.business.cloudbridge.cb.telemetry.impl.utils.ResourceUtilization;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import io.fabric8.kubernetes.api.model.ContainerStatus;
import io.fabric8.kubernetes.api.model.Node;
import io.fabric8.kubernetes.api.model.NodeList;
import io.fabric8.kubernetes.api.model.Pod;
import io.fabric8.kubernetes.api.model.PodCondition;
import io.fabric8.kubernetes.api.model.PodList;
import io.fabric8.kubernetes.api.model.PodSpec;
import io.fabric8.kubernetes.api.model.PodStatus;
import io.fabric8.kubernetes.api.model.Quantity;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.ContainerMetrics;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetrics;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetricsList;
import io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation;
import io.fabric8.openshift.client.OpenShiftClient;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0002J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\b\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NamespacedPodsMeticsDriver;", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/PodsMetricsDriver;", "kubernetesClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "namespaces", "", "", "(Lio/fabric8/openshift/client/OpenShiftClient;[Ljava/lang/String;)V", "[Ljava/lang/String;", "accept", "", "pod", "Lio/fabric8/kubernetes/api/model/Pod;", "Lio/fabric8/kubernetes/api/model/metrics/v1beta1/PodMetrics;", "getPodsMetrics", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryPodMetrics;", "getPodsResourceMetrics", "Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryResourceMetrics;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nNamespacedPodsMeticsDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NamespacedPodsMeticsDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NamespacedPodsMeticsDriver\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1310#2,2:129\n1310#2,2:131\n774#3:133\n865#3,2:134\n1863#3:136\n1863#3,2:138\n1864#3:140\n1187#3,2:141\n1261#3,4:143\n774#3:147\n865#3,2:148\n1187#3,2:150\n1261#3,4:152\n1863#3:156\n1863#3,2:157\n1864#3:159\n1#4:137\n*S KotlinDebug\n*F\n+ 1 NamespacedPodsMeticsDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NamespacedPodsMeticsDriver\n*L\n27#1:129,2\n31#1:131,2\n41#1:133\n41#1:134,2\n42#1:136\n64#1:138,2\n42#1:140\n79#1:141,2\n79#1:143,4\n87#1:147\n87#1:148,2\n88#1:150,2\n88#1:152,4\n91#1:156\n96#1:157,2\n91#1:159\n*E\n"})
public final class NamespacedPodsMeticsDriver
implements PodsMetricsDriver {
    @NotNull
    private final OpenShiftClient kubernetesClient;
    @NotNull
    private final String[] namespaces;

    @AssistedInject
    public NamespacedPodsMeticsDriver(@Named(value="Infra Core OpenShiftClient") @NotNull OpenShiftClient kubernetesClient, @Assisted @NotNull String[] namespaces) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        Intrinsics.checkNotNullParameter((Object)namespaces, (String)"namespaces");
        this.kubernetesClient = kubernetesClient;
        this.namespaces = namespaces;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean accept(Pod pod) {
        String element$iv;
        block3: {
            if (this.namespaces.length == 0) {
                return true;
            }
            boolean bl = false;
            if (bl) return true;
            String[] $this$firstOrNull$iv = this.namespaces;
            boolean $i$f$firstOrNull = false;
            int n = 0;
            int n2 = $this$firstOrNull$iv.length;
            while (n < n2) {
                String it = element$iv = $this$firstOrNull$iv[n];
                boolean bl2 = false;
                if (!Intrinsics.areEqual((Object)pod.getMetadata().getNamespace(), (Object)it)) {
                    ++n;
                    continue;
                }
                break block3;
            }
            return false;
        }
        String string = element$iv;
        if (string == null) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean accept(PodMetrics pod) {
        String element$iv;
        block3: {
            if (this.namespaces.length == 0) {
                return true;
            }
            boolean bl = false;
            if (bl) return true;
            String[] $this$firstOrNull$iv = this.namespaces;
            boolean $i$f$firstOrNull = false;
            int n = 0;
            int n2 = $this$firstOrNull$iv.length;
            while (n < n2) {
                String it = element$iv = $this$firstOrNull$iv[n];
                boolean bl2 = false;
                if (!Intrinsics.areEqual((Object)pod.getMetadata().getNamespace(), (Object)it)) {
                    ++n;
                    continue;
                }
                break block3;
            }
            return false;
        }
        String string = element$iv;
        if (string == null) return false;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, TelemetryPodMetrics> getPodsMetrics() {
        void $this$filterTo$iv$iv;
        Map podMap = new LinkedHashMap();
        List list = ((PodList)((AnyNamespaceOperation)this.kubernetesClient.pods().inAnyNamespace()).list()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
        Iterable $this$filter$iv = list;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Pod it = (Pod)element$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull((Object)it);
            if (!this.accept(it)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$forEach$iv = (List)destination$iv$iv;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Object object;
            Pod pod = (Pod)element$iv;
            boolean bl = false;
            PodStatus podStatus = pod.getStatus();
            String podStatus2 = podStatus != null ? podStatus.getPhase() : null;
            String podReadiness = null;
            podReadiness = "";
            long podAgeSeconds = 0L;
            if (!(Intrinsics.areEqual((Object)podStatus2, (Object)"Succeeded") && Intrinsics.areEqual((Object)podStatus2, (Object)"Failed") && Intrinsics.areEqual((Object)podStatus2, (Object)"Unknown"))) {
                String podStartTime;
                PodCondition podCondition;
                Object object2 = pod.getStatus();
                if (object2 != null && (object2 = (object = object2.getConditions())) != null) {
                    Object v3;
                    block8: {
                        Intrinsics.checkNotNull((Object)object2);
                        Iterable iterable2 = (Iterable)object;
                        for (Object t : iterable2) {
                            PodCondition it = (PodCondition)t;
                            boolean bl2 = false;
                            if (!Intrinsics.areEqual((Object)it.getType(), (Object)"Ready")) continue;
                            v3 = t;
                            break block8;
                        }
                        v3 = null;
                    }
                    podCondition = v3;
                } else {
                    podCondition = null;
                }
                PodCondition isReady = podCondition;
                PodCondition podCondition2 = isReady;
                podReadiness = Intrinsics.areEqual((Object)(podCondition2 != null ? podCondition2.getStatus() : null), (Object)"True") ? "Ready" : "NotReady";
                PodStatus podStatus3 = pod.getStatus();
                String string = podStartTime = podStatus3 != null ? podStatus3.getStartTime() : null;
                if (podStartTime != null && !Intrinsics.areEqual((Object)podStartTime, (Object)"")) {
                    ZonedDateTime now;
                    ZonedDateTime podStartDate = ZonedDateTime.parse(podStartTime);
                    LocalDateTime currentDate = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue((Object)ZonedDateTime.of(currentDate, ZoneId.of("UTC")), (String)"of(...)");
                    podAgeSeconds = ChronoUnit.SECONDS.between(podStartDate, now);
                }
            }
            List list2 = pod.getStatus().getContainerStatuses();
            Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"getContainerStatuses(...)");
            Iterable $this$forEach$iv2 = list2;
            boolean $i$f$forEach2 = false;
            object = $this$forEach$iv2.iterator();
            while (object.hasNext()) {
                Object element$iv2 = object.next();
                ContainerStatus container = (ContainerStatus)element$iv2;
                boolean bl3 = false;
                podMap.put(pod.getMetadata().getName() + "-" + container.getName(), new TelemetryPodMetrics(podStatus2, container.getRestartCount(), Long.valueOf(podAgeSeconds), podReadiness));
            }
        }
        return podMap;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, TelemetryResourceMetrics> getPodsResourceMetrics() {
        void $this$associateTo$iv$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$associateTo$iv$iv2;
        List list = ((NodeList)this.kubernetesClient.nodes().list()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
        Iterable $this$associate$iv = list;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        Iterable iterable = $this$associate$iv;
        Object destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv2) {
            Map map = destination$iv$iv;
            Node node = (Node)element$iv$iv;
            boolean bl = false;
            node = TuplesKt.to((Object)node.getMetadata().getName(), (Object)node);
            map.put(node.getFirst(), node.getSecond());
        }
        Map nodeMap = destination$iv$iv;
        List list2 = ((PodList)((AnyNamespaceOperation)this.kubernetesClient.pods().inAnyNamespace()).list()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"getItems(...)");
        Iterable $this$filter$iv = list2;
        boolean $i$f$filter = false;
        $this$associateTo$iv$iv2 = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Pod it = (Pod)element$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull((Object)it);
            if (!this.accept(it)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$associate$iv2 = (List)destination$iv$iv;
        boolean $i$f$associate2 = false;
        int capacity$iv2 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv2, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv2;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        boolean $i$f$associateTo2 = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map bl = destination$iv$iv2;
            Pod pod = (Pod)element$iv$iv;
            boolean bl2 = false;
            PodSpec podSpec = pod.getSpec();
            Pair pair = TuplesKt.to((Object)pod.getMetadata().getName(), (Object)(podSpec != null ? podSpec.getNodeName() : null));
            bl.put(pair.getFirst(), pair.getSecond());
        }
        Map podToNode = destination$iv$iv2;
        Map metricsMap = new LinkedHashMap();
        List list3 = ((PodMetricsList)this.kubernetesClient.top().pods().metrics()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list3, (String)"getItems(...)");
        Iterable $this$forEach$iv = list3;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            PodMetrics podMetrics = (PodMetrics)element$iv;
            boolean bl = false;
            Intrinsics.checkNotNull((Object)podMetrics);
            if (!this.accept(podMetrics)) continue;
            List list4 = podMetrics.getContainers();
            Intrinsics.checkNotNullExpressionValue((Object)list4, (String)"getContainers(...)");
            Iterable $this$forEach$iv2 = list4;
            boolean $i$f$forEach2 = false;
            for (Object element$iv2 : $this$forEach$iv2) {
                Quantity nodeTotalMemory;
                ContainerMetrics container = (ContainerMetrics)element$iv2;
                boolean bl3 = false;
                Quantity containerCPU = (Quantity)container.getUsage().get("cpu");
                Quantity containerMemory = (Quantity)container.getUsage().get("memory");
                Object object = (Node)nodeMap.get(podToNode.get(podMetrics.getMetadata().getName()));
                Quantity nodeTotalCPU = object != null && (object = object.getStatus()) != null && (object = object.getAllocatable()) != null ? (Quantity)object.get("cpu") : null;
                Object object2 = (Node)nodeMap.get(podToNode.get(podMetrics.getMetadata().getName()));
                Quantity quantity = nodeTotalMemory = object2 != null && (object2 = object2.getStatus()) != null && (object2 = object2.getAllocatable()) != null ? (Quantity)object2.get("memory") : null;
                boolean canCalculate = containerCPU != null && containerMemory != null && nodeTotalCPU != null && nodeTotalMemory != null;
                if (!canCalculate) continue;
                String string = podMetrics.getMetadata().getName() + "-" + container.getName();
                Quantity quantity2 = containerCPU;
                Intrinsics.checkNotNull((Object)quantity2);
                String string2 = MetricsValue.INSTANCE.generateMetricsValue(quantity2);
                Quantity quantity3 = containerMemory;
                Intrinsics.checkNotNull((Object)quantity3);
                String string3 = MetricsValue.INSTANCE.generateMetricsValue(quantity3);
                Quantity quantity4 = nodeTotalCPU;
                Intrinsics.checkNotNull((Object)quantity4);
                double d = ResourceUtilization.INSTANCE.calculateResourceUtilization(containerCPU, quantity4);
                Quantity quantity5 = nodeTotalMemory;
                Intrinsics.checkNotNull((Object)quantity5);
                metricsMap.put(string, new TelemetryResourceMetrics(string2, string3, d, ResourceUtilization.INSTANCE.calculateResourceUtilization(containerMemory, quantity5)));
            }
        }
        return metricsMap;
    }
}

