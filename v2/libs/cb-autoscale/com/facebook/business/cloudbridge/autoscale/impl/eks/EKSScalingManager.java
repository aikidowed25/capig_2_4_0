/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClientWrapper;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSScalingManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSScalingManager;", "", "eksClientWrapper", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getDataPipelineResourceMap", "", "", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSScalingManager$ResourceConfig;", "getQpsResourceMap", "getTargetInstanceLimit", "qps", "numberOfDataPipelines", "updateByDataPipelineLimit", "", "dataPipelineLimit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateByQPS", "Companion", "ResourceConfig", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class EKSScalingManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final EKSClientWrapper eksClientWrapper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final Map<Integer, ResourceConfig> qpsResourceMapWithALB;
    @NotNull
    private static final Map<Integer, ResourceConfig> qpsResourceMapWithNLB;
    @NotNull
    private static final Map<Integer, ResourceConfig> DataPipelineResourceMapWithALB;
    @NotNull
    private static final Map<Integer, ResourceConfig> DataPipelineResourceMapWithNLB;
    @NotNull
    private static final KLogger logger;

    @Inject
    public EKSScalingManager(@NotNull EKSClientWrapper eksClientWrapper, @NotNull ClusterMetadata clusterMetadata, @NotNull IngressDomainService ingressDomainService, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)eksClientWrapper, (String)"eksClientWrapper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.eksClientWrapper = eksClientWrapper;
        this.clusterMetadata = clusterMetadata;
        this.ingressDomainService = ingressDomainService;
        this.configDao = configDao;
    }

    @NotNull
    public final Map<Integer, ResourceConfig> getQpsResourceMap() {
        return this.ingressDomainService.isALBInUse() ? qpsResourceMapWithALB : qpsResourceMapWithNLB;
    }

    @NotNull
    public final Map<Integer, ResourceConfig> getDataPipelineResourceMap() {
        return this.ingressDomainService.isALBInUse() ? DataPipelineResourceMapWithALB : DataPipelineResourceMapWithNLB;
    }

    private final int getTargetInstanceLimit(int qps2, int numberOfDataPipelines) {
        Map<Integer, ResourceConfig> qpsResourceMap = this.getQpsResourceMap();
        Map<Integer, ResourceConfig> DataPipelineResourceMap = this.getDataPipelineResourceMap();
        ResourceConfig resourceConfig = DataPipelineResourceMap.get(numberOfDataPipelines);
        if (resourceConfig == null) {
            throw new IllegalArgumentException("The inputted DataPipeline limit is invalid");
        }
        ResourceConfig maximumInstancesFromDataPipelineLimit = resourceConfig;
        ResourceConfig resourceConfig2 = qpsResourceMap.get(qps2);
        if (resourceConfig2 == null) {
            throw new IllegalArgumentException("The inputted event per second limit is invalid");
        }
        ResourceConfig maximumInstancesFromQPS = resourceConfig2;
        return Math.max(maximumInstancesFromDataPipelineLimit.getNodeLimitPerNodeGroup(), maximumInstancesFromQPS.getNodeLimitPerNodeGroup());
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateByQPS(int var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateByQPS.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSScalingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateByQPS(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.I$0 = qps;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl20
lbl19:
                // 1 sources

                return var7_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                qps = $continuation.I$0;
                this = (EKSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                dataPipelineLimit = ((ScalingConfig)v0).getMaxDataPipelineLimit();
                nodeLimitPerNodeGroup = this.getTargetInstanceLimit(qps, dataPipelineLimit);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.eksClientWrapper.updateMinAndMaxInstancesInASG(this.clusterMetadata.getClusterName(), nodeLimitPerNodeGroup, (Continuation<? super Boolean>)$continuation);
                ** if (v1 != var7_5) goto lbl35
lbl34:
                // 1 sources

                return var7_5;
lbl35:
                // 1 sources

                ** GOTO lbl44
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    EKSScalingManager.logger.error((Throwable)e, (Function0)updateByQPS.2.INSTANCE);
                }
lbl44:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateByDataPipelineLimit(int var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateByDataPipelineLimit.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSScalingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateByDataPipelineLimit(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.I$0 = dataPipelineLimit;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl20
lbl19:
                // 1 sources

                return var7_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                dataPipelineLimit = $continuation.I$0;
                this = (EKSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                qps = ((ScalingConfig)v0).getMaxEventPerSecond();
                nodeLimitPerNodeGroup = this.getTargetInstanceLimit(qps, dataPipelineLimit);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.eksClientWrapper.updateMinAndMaxInstancesInASG(this.clusterMetadata.getClusterName(), nodeLimitPerNodeGroup, (Continuation<? super Boolean>)$continuation);
                ** if (v1 != var7_5) goto lbl35
lbl34:
                // 1 sources

                return var7_5;
lbl35:
                // 1 sources

                ** GOTO lbl44
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    EKSScalingManager.logger.error((Throwable)e, (Function0)updateByDataPipelineLimit.2.INSTANCE);
                }
lbl44:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)1000, (Object)new ResourceConfig(1)), TuplesKt.to((Object)2000, (Object)new ResourceConfig(2)), TuplesKt.to((Object)4000, (Object)new ResourceConfig(3)), TuplesKt.to((Object)8000, (Object)new ResourceConfig(5))};
        qpsResourceMapWithALB = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)200, (Object)new ResourceConfig(1)), TuplesKt.to((Object)400, (Object)new ResourceConfig(2)), TuplesKt.to((Object)800, (Object)new ResourceConfig(4)), TuplesKt.to((Object)2000, (Object)new ResourceConfig(10)), TuplesKt.to((Object)4000, (Object)new ResourceConfig(20))};
        qpsResourceMapWithNLB = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)100, (Object)new ResourceConfig(1)), TuplesKt.to((Object)1000, (Object)new ResourceConfig(2)), TuplesKt.to((Object)2000, (Object)new ResourceConfig(4))};
        DataPipelineResourceMapWithALB = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)100, (Object)new ResourceConfig(1)), TuplesKt.to((Object)400, (Object)new ResourceConfig(2)), TuplesKt.to((Object)800, (Object)new ResourceConfig(4))};
        DataPipelineResourceMapWithNLB = MapsKt.mapOf((Pair[])pairArray);
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSScalingManager$Companion;", "", "()V", "DataPipelineResourceMapWithALB", "", "", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSScalingManager$ResourceConfig;", "getDataPipelineResourceMapWithALB", "()Ljava/util/Map;", "DataPipelineResourceMapWithNLB", "getDataPipelineResourceMapWithNLB", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "qpsResourceMapWithALB", "getQpsResourceMapWithALB", "qpsResourceMapWithNLB", "getQpsResourceMapWithNLB", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Map<Integer, ResourceConfig> getQpsResourceMapWithALB() {
            return qpsResourceMapWithALB;
        }

        @NotNull
        public final Map<Integer, ResourceConfig> getQpsResourceMapWithNLB() {
            return qpsResourceMapWithNLB;
        }

        @NotNull
        public final Map<Integer, ResourceConfig> getDataPipelineResourceMapWithALB() {
            return DataPipelineResourceMapWithALB;
        }

        @NotNull
        public final Map<Integer, ResourceConfig> getDataPipelineResourceMapWithNLB() {
            return DataPipelineResourceMapWithNLB;
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSScalingManager$ResourceConfig;", "", "nodeLimitPerNodeGroup", "", "(I)V", "getNodeLimitPerNodeGroup", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class ResourceConfig {
        private final int nodeLimitPerNodeGroup;

        public ResourceConfig(int nodeLimitPerNodeGroup) {
            this.nodeLimitPerNodeGroup = nodeLimitPerNodeGroup;
        }

        public final int getNodeLimitPerNodeGroup() {
            return this.nodeLimitPerNodeGroup;
        }

        public final int component1() {
            return this.nodeLimitPerNodeGroup;
        }

        @NotNull
        public final ResourceConfig copy(int nodeLimitPerNodeGroup) {
            return new ResourceConfig(nodeLimitPerNodeGroup);
        }

        public static /* synthetic */ ResourceConfig copy$default(ResourceConfig resourceConfig, int n, int n2, Object object) {
            if ((n2 & 1) != 0) {
                n = resourceConfig.nodeLimitPerNodeGroup;
            }
            return resourceConfig.copy(n);
        }

        @NotNull
        public String toString() {
            return "ResourceConfig(nodeLimitPerNodeGroup=" + this.nodeLimitPerNodeGroup + ")";
        }

        public int hashCode() {
            return Integer.hashCode(this.nodeLimitPerNodeGroup);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceConfig)) {
                return false;
            }
            ResourceConfig resourceConfig = (ResourceConfig)other;
            return this.nodeLimitPerNodeGroup == resourceConfig.nodeLimitPerNodeGroup;
        }
    }
}

