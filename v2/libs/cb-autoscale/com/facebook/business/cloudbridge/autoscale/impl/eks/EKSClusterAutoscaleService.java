/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  io.fabric8.kubernetes.api.model.autoscaling.v1.HorizontalPodAutoscaler
 *  io.fabric8.kubernetes.api.model.autoscaling.v1.HorizontalPodAutoscalerSpec
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.NonNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClusterAutoscaleService;
import io.fabric8.kubernetes.api.model.autoscaling.v1.HorizontalPodAutoscaler;
import io.fabric8.kubernetes.api.model.autoscaling.v1.HorizontalPodAutoscalerSpec;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\r\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0002J.\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0012JB\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u0019JH\u0010\u001a\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0096@\u00a2\u0006\u0002\u0010\u001dJ&\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClusterAutoscaleService;", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "kubeClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "(Lio/fabric8/kubernetes/client/KubernetesClient;)V", "enableVPAForGMP", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMaxReplicaCount", "", "resourceName", "", "autoscaleMaxInstances", "updateDeploymentResourceLimit", "deploymentName", "containerName", "cpuLimit", "memoryLimit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeploymentResourceLimitandAntiAffinity", "label", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetricIngesterLambdaMemory", "lambdaArn", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReplicas", "autoscaleMinInstances", "concurrencyLimit", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStsCPULimit", "statefulSetName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class EKSClusterAutoscaleService
implements ClusterAutoscaleService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubeClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String NGINX_INGRESS_HPA = "infra-ingressnginx-controller";
    @NotNull
    private static final Map<String, Integer> multiplicationFactorMap;

    @Inject
    public EKSClusterAutoscaleService(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubeClient) {
        Intrinsics.checkNotNullParameter((Object)kubeClient, (String)"kubeClient");
        this.kubeClient = kubeClient;
    }

    private final int getMaxReplicaCount(String resourceName, int autoscaleMaxInstances) {
        Integer n = multiplicationFactorMap.get(resourceName);
        int multiplicationFactor = n != null ? n : 1;
        return multiplicationFactor * autoscaleMaxInstances;
    }

    @Nullable
    public Object updateReplicas(@NotNull String resourceName, @Nullable Integer autoscaleMaxInstances, @Nullable Integer autoscaleMinInstances, @Nullable String cpuLimit, @Nullable String memoryLimit, @Nullable Integer concurrencyLimit, @NotNull Continuation<? super Unit> $completion) {
        boolean bl;
        HorizontalPodAutoscalerSpec horizontalPodAutoscalerSpec;
        if (autoscaleMaxInstances == null) {
            logger.error("autoscaleMaxInstances cannot be null");
            return Unit.INSTANCE;
        }
        int replicaCount = this.getMaxReplicaCount(resourceName, autoscaleMaxInstances);
        String hpaName = Intrinsics.areEqual((Object)resourceName, (Object)"nginx") ? NGINX_INGRESS_HPA : resourceName;
        HorizontalPodAutoscaler horizontalPodAutoscaler = (HorizontalPodAutoscaler)((Resource)((NonNamespaceOperation)this.kubeClient.autoscaling().v1().horizontalPodAutoscalers().inNamespace("default")).withName(hpaName)).get();
        if (horizontalPodAutoscaler != null && (horizontalPodAutoscalerSpec = horizontalPodAutoscaler.getSpec()) != null) {
            Integer n = horizontalPodAutoscalerSpec.getMaxReplicas();
            bl = n != null && replicaCount == n;
        } else {
            bl = false;
        }
        if (!bl) {
            HorizontalPodAutoscaler horizontalPodAutoscaler2 = horizontalPodAutoscaler;
            logger.info("MaxReplicas before update: " + (horizontalPodAutoscaler2 != null && (horizontalPodAutoscaler2 = horizontalPodAutoscaler2.getSpec()) != null ? horizontalPodAutoscaler2.getMaxReplicas() : null));
            HorizontalPodAutoscaler horizontalPodAutoscaler3 = horizontalPodAutoscaler;
            Object object = horizontalPodAutoscaler3 != null ? horizontalPodAutoscaler3.getSpec() : null;
            if (object != null) {
                object.setMaxReplicas(Boxing.boxInt((int)replicaCount));
            }
            ((Resource)this.kubeClient.autoscaling().v1().horizontalPodAutoscalers().resource((Object)horizontalPodAutoscaler)).update();
            HorizontalPodAutoscaler horizontalPodAutoscaler4 = horizontalPodAutoscaler;
            logger.info("MaxReplicas after update: " + (horizontalPodAutoscaler4 != null && (horizontalPodAutoscaler4 = horizontalPodAutoscaler4.getSpec()) != null ? horizontalPodAutoscaler4.getMaxReplicas() : null));
        } else {
            logger.info("MaxReplicas are already set to the correct value");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateDeploymentResourceLimit(@NotNull String deploymentName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull String memoryLimit, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateStsCPULimit(@NotNull String statefulSetName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateDeploymentResourceLimitandAntiAffinity(@NotNull String deploymentName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull String memoryLimit, @NotNull Map<String, String> label, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateMetricIngesterLambdaMemory(@NotNull String lambdaArn, int memoryLimit, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)updateMetricIngesterLambdaMemory.2.INSTANCE);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object enableVPAForGMP(@NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)enableVPAForGMP.2.INSTANCE);
        return Unit.INSTANCE;
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"nginx", (Object)2), TuplesKt.to((Object)"capig", (Object)15)};
        multiplicationFactorMap = MapsKt.mutableMapOf((Pair[])pairArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClusterAutoscaleService$Companion;", "", "()V", "NGINX_INGRESS_HPA", "", "logger", "Lmu/KLogger;", "multiplicationFactorMap", "", "", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

