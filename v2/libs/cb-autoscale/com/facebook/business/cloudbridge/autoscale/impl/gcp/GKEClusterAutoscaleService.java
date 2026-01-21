/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfig
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfigList
 *  io.fabric8.kubernetes.api.model.AffinityBuilder
 *  io.fabric8.kubernetes.api.model.Container
 *  io.fabric8.kubernetes.api.model.EnvVar
 *  io.fabric8.kubernetes.api.model.PodAffinityTerm
 *  io.fabric8.kubernetes.api.model.PodAffinityTermBuilder
 *  io.fabric8.kubernetes.api.model.PodAffinityTermFluent$LabelSelectorNested
 *  io.fabric8.kubernetes.api.model.PodAntiAffinityBuilder
 *  io.fabric8.kubernetes.api.model.Quantity
 *  io.fabric8.kubernetes.api.model.apps.Deployment
 *  io.fabric8.kubernetes.api.model.apps.StatefulSet
 *  io.fabric8.kubernetes.api.model.autoscaling.v2.HorizontalPodAutoscaler
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.MixedOperation
 *  io.fabric8.kubernetes.client.dsl.NonNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  io.fabric8.kubernetes.client.dsl.RollableScalableResource
 *  io.fabric8.kubernetes.client.dsl.base.PatchContext
 *  io.fabric8.kubernetes.client.dsl.base.PatchType
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEClusterAutoscaleService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfig;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfigList;
import io.fabric8.kubernetes.api.model.AffinityBuilder;
import io.fabric8.kubernetes.api.model.Container;
import io.fabric8.kubernetes.api.model.EnvVar;
import io.fabric8.kubernetes.api.model.PodAffinityTerm;
import io.fabric8.kubernetes.api.model.PodAffinityTermBuilder;
import io.fabric8.kubernetes.api.model.PodAffinityTermFluent;
import io.fabric8.kubernetes.api.model.PodAntiAffinityBuilder;
import io.fabric8.kubernetes.api.model.Quantity;
import io.fabric8.kubernetes.api.model.apps.Deployment;
import io.fabric8.kubernetes.api.model.apps.StatefulSet;
import io.fabric8.kubernetes.api.model.autoscaling.v2.HorizontalPodAutoscaler;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.fabric8.kubernetes.client.dsl.RollableScalableResource;
import io.fabric8.kubernetes.client.dsl.base.PatchContext;
import io.fabric8.kubernetes.client.dsl.base.PatchType;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 82\u00020\u0001:\u00018B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002J.\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010$JB\u0010%\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0016H\u0096@\u00a2\u0006\u0002\u0010&J \u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002J\u001e\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010.JH\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010*2\b\u00102\u001a\u0004\u0018\u00010*2\b\u0010#\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u00010*H\u0096@\u00a2\u0006\u0002\u00104J&\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u00107R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00120\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00069"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEClusterAutoscaleService;", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "kubeClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "(Lio/fabric8/kubernetes/client/KubernetesClient;)V", "capigHPATemplate", "", "getCapigHPATemplate", "()Ljava/lang/String;", "capigHPATemplate$delegate", "Lkotlin/Lazy;", "hubHPATemplate", "getHubHPATemplate", "hubHPATemplate$delegate", "operatorConfigClient", "Lio/fabric8/kubernetes/client/dsl/MixedOperation;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfig;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/OperatorConfigList;", "Lio/fabric8/kubernetes/client/dsl/Resource;", "affinityTerm", "Lio/fabric8/kubernetes/api/model/PodAffinityTerm;", "label", "", "enableVPAForGMP", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTemplateString", "path", "setJavaOption", "Lio/fabric8/kubernetes/api/model/apps/Deployment;", "deployment", "memoryLimit", "containerName", "updateDeploymentResourceLimit", "deploymentName", "cpuLimit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeploymentResourceLimitandAntiAffinity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHPA", "template", "maxReplicaCount", "", "minReplicaCount", "updateMetricIngesterLambdaMemory", "lambdaArn", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReplicas", "resourceName", "autoscaleMaxInstances", "autoscaleMinInstances", "concurrencyLimit", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStsCPULimit", "statefulSetName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKEClusterAutoscaleService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKEClusterAutoscaleService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEClusterAutoscaleService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n774#2:307\n865#2,2:308\n774#2:310\n865#2,2:311\n774#2:313\n865#2,2:314\n1557#2:317\n1628#2,3:318\n774#2:321\n865#2,2:322\n1#3:316\n*S KotlinDebug\n*F\n+ 1 GKEClusterAutoscaleService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEClusterAutoscaleService\n*L\n145#1:307\n145#1:308,2\n194#1:310\n194#1:311,2\n245#1:313\n245#1:314,2\n260#1:317\n260#1:318,3\n175#1:321\n175#1:322,2\n*E\n"})
public final class GKEClusterAutoscaleService
implements ClusterAutoscaleService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubeClient;
    @NotNull
    private final MixedOperation<OperatorConfig, OperatorConfigList, Resource<OperatorConfig>> operatorConfigClient;
    @NotNull
    private final Lazy capigHPATemplate$delegate;
    @NotNull
    private final Lazy hubHPATemplate$delegate;
    @NotNull
    private static final String HPA_MAX_REPLICA_NUM = "MAX_REPLICAS_NUM";
    @NotNull
    private static final String HPA_MIN_REPLICA_NUM = "MIN_REPLICAS_NUM";
    @NotNull
    private static final String CAPIG_HPA_TEMPLATE = "/scaling/gke-capig-hpa-template.yaml";
    @NotNull
    private static final String HUB_HPA_TEMPLATE = "/scaling/gke-hub-hpa-template.yaml";
    @NotNull
    private static final String GMP_OPERATOR_CONFIG_NAME = "config";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GKEClusterAutoscaleService(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubeClient) {
        Intrinsics.checkNotNullParameter((Object)kubeClient, (String)"kubeClient");
        this.kubeClient = kubeClient;
        MixedOperation mixedOperation = this.kubeClient.resources(OperatorConfig.class, OperatorConfigList.class);
        Intrinsics.checkNotNull((Object)mixedOperation, (String)"null cannot be cast to non-null type io.fabric8.kubernetes.client.dsl.MixedOperation<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfig, com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfigList, io.fabric8.kubernetes.client.dsl.Resource<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.OperatorConfig>>");
        this.operatorConfigClient = mixedOperation;
        this.capigHPATemplate$delegate = LazyKt.lazy((Function0)((Function0)new Function0<String>(this){
            final /* synthetic */ GKEClusterAutoscaleService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final String invoke() {
                return GKEClusterAutoscaleService.access$getTemplateString(this.this$0, "/scaling/gke-capig-hpa-template.yaml");
            }
        }));
        this.hubHPATemplate$delegate = LazyKt.lazy((Function0)((Function0)new Function0<String>(this){
            final /* synthetic */ GKEClusterAutoscaleService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final String invoke() {
                return GKEClusterAutoscaleService.access$getTemplateString(this.this$0, "/scaling/gke-hub-hpa-template.yaml");
            }
        }));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final String getTemplateString(String path) {
        String string;
        Closeable closeable = this.getClass().getResourceAsStream(path);
        Throwable throwable = null;
        try {
            String string2;
            InputStream inputStream = (InputStream)closeable;
            boolean bl = false;
            Closeable closeable2 = new InputStreamReader(inputStream);
            Throwable throwable2 = null;
            try {
                String string3;
                InputStreamReader inputStreamReader = (InputStreamReader)closeable2;
                boolean bl2 = false;
                Closeable closeable3 = new BufferedReader(inputStreamReader);
                Throwable throwable3 = null;
                try {
                    BufferedReader bufferedReader = (BufferedReader)closeable3;
                    boolean bl3 = false;
                    string3 = bufferedReader.lines().collect(Collectors.joining(System.lineSeparator()));
                }
                catch (Throwable throwable4) {
                    throwable3 = throwable4;
                    throw throwable4;
                }
                finally {
                    CloseableKt.closeFinally((Closeable)closeable3, (Throwable)throwable3);
                }
                string2 = string3;
            }
            catch (Throwable throwable5) {
                throwable2 = throwable5;
                throw throwable5;
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable2, (Throwable)throwable2);
            }
            String string4 = string2;
            string = string4;
        }
        catch (Throwable throwable6) {
            throwable = throwable6;
            throw throwable6;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
        }
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"use(...)");
        return string;
    }

    private final String getCapigHPATemplate() {
        Lazy lazy = this.capigHPATemplate$delegate;
        return (String)lazy.getValue();
    }

    private final String getHubHPATemplate() {
        Lazy lazy = this.hubHPATemplate$delegate;
        return (String)lazy.getValue();
    }

    private final void updateHPA(String template, int maxReplicaCount, int minReplicaCount) {
        HorizontalPodAutoscaler hpa;
        String hpaTemplate = StringsKt.replace$default((String)StringsKt.replace$default((String)template, (String)HPA_MAX_REPLICA_NUM, (String)String.valueOf(maxReplicaCount), (boolean)false, (int)4, null), (String)HPA_MIN_REPLICA_NUM, (String)String.valueOf(minReplicaCount), (boolean)false, (int)4, null);
        MixedOperation mixedOperation = this.kubeClient.autoscaling().v2().horizontalPodAutoscalers();
        String string = hpaTemplate;
        Charset charset = Charsets.UTF_8;
        byte[] byArray = string.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        HorizontalPodAutoscaler hpaYaml = (HorizontalPodAutoscaler)((Resource)mixedOperation.load((InputStream)new ByteArrayInputStream(byArray))).item();
        HorizontalPodAutoscaler existingHpa = (HorizontalPodAutoscaler)((Resource)this.kubeClient.autoscaling().v2().horizontalPodAutoscalers().resource((Object)hpaYaml)).get();
        HorizontalPodAutoscaler horizontalPodAutoscaler = hpa = existingHpa == null ? (HorizontalPodAutoscaler)((Resource)this.kubeClient.autoscaling().v2().horizontalPodAutoscalers().resource((Object)hpaYaml)).create() : (HorizontalPodAutoscaler)((Resource)this.kubeClient.autoscaling().v2().horizontalPodAutoscalers().resource((Object)hpaYaml)).update();
        if (hpa == null) {
            logger.error("Failed to create/update HPA for CAPIG service");
        } else {
            logger.info("Update HPA for CAPIG service");
        }
    }

    @Nullable
    public Object updateReplicas(@NotNull String resourceName, @Nullable Integer autoscaleMaxInstances, @Nullable Integer autoscaleMinInstances, @Nullable String cpuLimit, @Nullable String memoryLimit, @Nullable Integer concurrencyLimit, @NotNull Continuation<? super Unit> $completion) {
        if (autoscaleMaxInstances == null || autoscaleMinInstances == null) {
            logger.error("autoscaleMaxInstances or autoscaleMinInstances cannot be null");
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual((Object)resourceName, (Object)"capig")) {
            this.updateHPA(this.getCapigHPATemplate(), autoscaleMaxInstances, autoscaleMinInstances);
        }
        if (Intrinsics.areEqual((Object)resourceName, (Object)"hub")) {
            this.updateHPA(this.getHubHPATemplate(), autoscaleMaxInstances, autoscaleMinInstances);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object updateDeploymentResourceLimit(@NotNull String deploymentName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull String memoryLimit, @NotNull Continuation<? super Unit> $completion) {
        Deployment deploy = (Deployment)((RollableScalableResource)((NonNamespaceOperation)this.kubeClient.apps().deployments().inNamespace("default")).withName(deploymentName)).get();
        if (deploy != null) {
            Map map;
            void $this$filterTo$iv$iv;
            List list = deploy.getSpec().getTemplate().getSpec().getContainers();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getContainers(...)");
            Iterable $this$filter$iv = list;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Container container = (Container)element$iv$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)container.getName(), (Object)containerName)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List container = (List)destination$iv$iv;
            if (((CharSequence)cpuLimit).length() > 0) {
                Map map2 = ((Container)container.get(0)).getResources().getRequests();
                Intrinsics.checkNotNullExpressionValue((Object)map2, (String)"getRequests(...)");
                map = map2;
                String string = "cpu";
                iterable = new Quantity(cpuLimit);
                map.put(string, iterable);
                Map map3 = ((Container)container.get(0)).getResources().getLimits();
                Intrinsics.checkNotNullExpressionValue((Object)map3, (String)"getLimits(...)");
                map = map3;
                string = "cpu";
                iterable = new Quantity(cpuLimit);
                map.put(string, iterable);
            }
            if (((CharSequence)memoryLimit).length() > 0) {
                Map map4 = ((Container)container.get(0)).getResources().getRequests();
                Intrinsics.checkNotNullExpressionValue((Object)map4, (String)"getRequests(...)");
                map = map4;
                String string = "memory";
                iterable = new Quantity(memoryLimit);
                map.put(string, iterable);
                Map map5 = ((Container)container.get(0)).getResources().getLimits();
                Intrinsics.checkNotNullExpressionValue((Object)map5, (String)"getLimits(...)");
                map = map5;
                string = "memory";
                iterable = new Quantity(memoryLimit);
                map.put(string, iterable);
                this.setJavaOption(deploy, memoryLimit, containerName);
            }
            deploy.getSpec().getTemplate().getSpec().setAffinity(new AffinityBuilder().build());
            ((RollableScalableResource)this.kubeClient.apps().deployments().resource((Object)deploy)).update();
        } else {
            logger.error("Deployment " + deploymentName + " doesn't exist");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateStsCPULimit(@NotNull String statefulSetName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull Continuation<? super Unit> $completion) {
        StatefulSet sts = (StatefulSet)((RollableScalableResource)((NonNamespaceOperation)this.kubeClient.apps().statefulSets().inNamespace("default")).withName(statefulSetName)).get();
        if (sts != null) {
            ((RollableScalableResource)((NonNamespaceOperation)this.kubeClient.apps().statefulSets().inNamespace("default")).withName(statefulSetName)).edit(arg_0 -> GKEClusterAutoscaleService.updateStsCPULimit$lambda$5(cpuLimit, containerName, arg_0));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object updateDeploymentResourceLimitandAntiAffinity(@NotNull String deploymentName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull String memoryLimit, @NotNull Map<String, String> label, @NotNull Continuation<? super Unit> $completion) {
        Deployment deploy = (Deployment)((RollableScalableResource)((NonNamespaceOperation)this.kubeClient.apps().deployments().inNamespace("default")).withName(deploymentName)).get();
        if (deploy != null) {
            void $this$filterTo$iv$iv;
            List list = deploy.getSpec().getTemplate().getSpec().getContainers();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getContainers(...)");
            Object $this$filter$iv = list;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Container container = (Container)element$iv$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)container.getName(), (Object)containerName)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List container = (List)destination$iv$iv;
            if (((CharSequence)cpuLimit).length() > 0) {
                Map map = ((Container)container.get(0)).getResources().getRequests();
                Intrinsics.checkNotNullExpressionValue((Object)map, (String)"getRequests(...)");
                $this$filter$iv = map;
                String string = "cpu";
                iterable = new Quantity(cpuLimit);
                $this$filter$iv.put(string, iterable);
                Map map2 = ((Container)container.get(0)).getResources().getLimits();
                Intrinsics.checkNotNullExpressionValue((Object)map2, (String)"getLimits(...)");
                $this$filter$iv = map2;
                string = "cpu";
                iterable = new Quantity(cpuLimit);
                $this$filter$iv.put(string, iterable);
            }
            if (((CharSequence)memoryLimit).length() > 0) {
                Map map = ((Container)container.get(0)).getResources().getRequests();
                Intrinsics.checkNotNullExpressionValue((Object)map, (String)"getRequests(...)");
                $this$filter$iv = map;
                String string = "memory";
                iterable = new Quantity(memoryLimit);
                $this$filter$iv.put(string, iterable);
                Map map3 = ((Container)container.get(0)).getResources().getLimits();
                Intrinsics.checkNotNullExpressionValue((Object)map3, (String)"getLimits(...)");
                $this$filter$iv = map3;
                string = "memory";
                iterable = new Quantity(memoryLimit);
                $this$filter$iv.put(string, iterable);
                this.setJavaOption(deploy, memoryLimit, containerName);
            }
            PodAffinityTerm affinity = this.affinityTerm(label);
            PodAffinityTerm[] podAffinityTermArray = new PodAffinityTerm[]{affinity};
            deploy.getSpec().getTemplate().getSpec().setAffinity(((AffinityBuilder)new AffinityBuilder().withPodAntiAffinity(((PodAntiAffinityBuilder)new PodAntiAffinityBuilder().withRequiredDuringSchedulingIgnoredDuringExecution(podAffinityTermArray)).build())).build());
            ((RollableScalableResource)this.kubeClient.apps().deployments().resource((Object)deploy)).update();
        } else {
            logger.error("Deployment " + deploymentName + " doesn't exist");
        }
        return Unit.INSTANCE;
    }

    private final PodAffinityTerm affinityTerm(Map<String, String> label) {
        PodAffinityTerm podAffinityTerm = ((PodAffinityTermBuilder)((PodAffinityTermFluent.LabelSelectorNested)((PodAffinityTermBuilder)new PodAffinityTermBuilder().withTopologyKey("kubernetes.io/hostname")).withNewLabelSelector().withMatchLabels(label)).endLabelSelector()).build();
        Intrinsics.checkNotNullExpressionValue((Object)podAffinityTerm, (String)"build(...)");
        return podAffinityTerm;
    }

    /*
     * WARNING - void declaration
     */
    private final Deployment setJavaOption(Deployment deployment, String memoryLimit, String containerName) {
        Object v3;
        List container;
        Object destination$iv$iv;
        String heapPercentage;
        block19: {
            Iterable $this$filterTo$iv$iv;
            heapPercentage = switch (memoryLimit) {
                case "1Gi" -> "55";
                case "1.5Gi" -> "55";
                case "2Gi" -> "60";
                default -> "55";
            };
            List list = deployment.getSpec().getTemplate().getSpec().getContainers();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getContainers(...)");
            Iterable $this$filter$iv = list;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo2 = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Container container2 = (Container)element$iv$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)container2.getName(), (Object)containerName)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            container = (List)destination$iv$iv;
            List list2 = ((Container)container.get(0)).getEnv();
            Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"getEnv(...)");
            $this$filterTo$iv$iv = list2;
            for (Object $i$f$filterTo2 : $this$filterTo$iv$iv) {
                EnvVar env = (EnvVar)$i$f$filterTo2;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)env.getName(), (Object)"JAVA_TOOL_OPTIONS")) continue;
                v3 = $i$f$filterTo2;
                break block19;
            }
            v3 = null;
        }
        EnvVar javaOpt = v3;
        if (javaOpt == null) {
            ((Container)container.get(0)).getEnv().add(new EnvVar("JAVA_TOOL_OPTIONS", "-XX:MaxRAMPercentage=" + heapPercentage + " -XX:InitialRAMPercentage=" + heapPercentage, null));
        } else {
            void $this$mapTo$iv$iv;
            List list = ((Container)container.get(0)).getEnv();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getEnv(...)");
            Iterable $this$map$iv = list;
            boolean $i$f$map = false;
            destination$iv$iv = $this$map$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void env;
                EnvVar bl = (EnvVar)item$iv$iv;
                Collection collection = destination$iv$iv2;
                boolean bl2 = false;
                if (Intrinsics.areEqual((Object)env.getName(), (Object)"JAVA_TOOL_OPTIONS")) {
                    env.setValue("-XX:MaxRAMPercentage=" + heapPercentage + " -XX:InitialRAMPercentage=" + heapPercentage);
                }
                collection.add(Unit.INSTANCE);
            }
            List cfr_ignored_0 = (List)destination$iv$iv2;
        }
        return deployment;
    }

    @Nullable
    public Object updateMetricIngesterLambdaMemory(@NotNull String lambdaArn, int memoryLimit, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)updateMetricIngesterLambdaMemory.2.INSTANCE);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object enableVPAForGMP(@NotNull Continuation<? super Unit> $completion) {
        Object object;
        try {
            boolean bl = false;
            OperatorConfig existingConfig = (OperatorConfig)((Resource)((NonNamespaceOperation)this.operatorConfigClient.inNamespace("gmp-public")).withName(GMP_OPERATOR_CONFIG_NAME)).get();
            if (existingConfig != null) {
                String patchJson = "{\"scaling\":{\"vpa\":{\"enabled\":true}}}";
                ((Resource)((NonNamespaceOperation)this.operatorConfigClient.inNamespace("gmp-public")).withName(GMP_OPERATOR_CONFIG_NAME)).patch(PatchContext.of((PatchType)PatchType.JSON_MERGE), patchJson);
                logger.info("Successfully enabled VPA for GMP in OperatorConfig");
            } else {
                logger.info("Skipping VPA enablement for GMP - OperatorConfig not found. This may be expected if GMP is not installed.");
            }
            object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable existingConfig) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)existingConfig));
        }
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable != null) {
            Throwable exception = throwable;
            boolean bl = false;
            logger.error(exception, (Function0)enableVPAForGMP.3.1.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final StatefulSet updateStsCPULimit$lambda$5(String $cpuLimit, String $containerName, StatefulSet d) {
        void $this$filterTo$iv$iv;
        List list = d.getSpec().getTemplate().getSpec().getContainers();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getContainers(...)");
        Iterable $this$filter$iv = list;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Container container = (Container)element$iv$iv;
            boolean bl = false;
            if (!Intrinsics.areEqual((Object)container.getName(), (Object)$containerName)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List container = (List)destination$iv$iv;
        Map map = ((Container)container.get(0)).getResources().getRequests();
        Intrinsics.checkNotNullExpressionValue((Object)map, (String)"getRequests(...)");
        Map map2 = map;
        String string = "cpu";
        iterable = new Quantity($cpuLimit);
        map2.put(string, iterable);
        Map map3 = ((Container)container.get(0)).getResources().getLimits();
        Intrinsics.checkNotNullExpressionValue((Object)map3, (String)"getLimits(...)");
        map2 = map3;
        string = "cpu";
        iterable = new Quantity($cpuLimit);
        map2.put(string, iterable);
        return d;
    }

    public static final /* synthetic */ String access$getTemplateString(GKEClusterAutoscaleService $this, String path) {
        return $this.getTemplateString(path);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEClusterAutoscaleService$Companion;", "", "()V", "CAPIG_HPA_TEMPLATE", "", "GMP_OPERATOR_CONFIG_NAME", "HPA_MAX_REPLICA_NUM", "HPA_MIN_REPLICA_NUM", "HUB_HPA_TEMPLATE", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

