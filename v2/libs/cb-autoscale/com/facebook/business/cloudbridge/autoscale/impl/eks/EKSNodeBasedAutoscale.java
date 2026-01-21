/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale
 *  com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale$AutoscaleLimits
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.eks.model.Nodegroup
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClientWrapper;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSNodeBasedAutoscale;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.eks.model.Nodegroup;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSNodeBasedAutoscale;", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale;", "eksClientWrapper", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClientWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "applyScaleInProtection", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMinAndMaxInstanceLimits", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale$AutoscaleLimits;", "setMaxInstanceLimits", "", "limits", "(Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale$AutoscaleLimits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateScaleInProtection", "Companion", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEKSNodeBasedAutoscale.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EKSNodeBasedAutoscale.kt\ncom/facebook/business/cloudbridge/autoscale/impl/eks/EKSNodeBasedAutoscale\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1557#2:92\n1628#2,3:93\n1863#2,2:96\n*S KotlinDebug\n*F\n+ 1 EKSNodeBasedAutoscale.kt\ncom/facebook/business/cloudbridge/autoscale/impl/eks/EKSNodeBasedAutoscale\n*L\n31#1:92\n31#1:93,3\n34#1:96,2\n*E\n"})
public final class EKSNodeBasedAutoscale
implements NodeBasedAutoscale {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final EKSClientWrapper eksClientWrapper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public EKSNodeBasedAutoscale(@NotNull EKSClientWrapper eksClientWrapper, @NotNull ClusterMetadata clusterMetadata, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)eksClientWrapper, (String)"eksClientWrapper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.eksClientWrapper = eksClientWrapper;
        this.clusterMetadata = clusterMetadata;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateScaleInProtection(Continuation<? super Unit> $completion) {
        block22: {
            block17: {
                block21: {
                    block20: {
                        block19: {
                            block18: {
                                if (!($completion instanceof updateScaleInProtection.1)) ** GOTO lbl-1000
                                var16_2 = $completion;
                                if ((var16_2.label & -2147483648) != 0) {
                                    var16_2.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        /* synthetic */ Object result;
                                        final /* synthetic */ EKSNodeBasedAutoscale this$0;
                                        int label;
                                        {
                                            this.this$0 = this$0;
                                            super($completion);
                                        }

                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object $result) {
                                            this.result = $result;
                                            this.label |= Integer.MIN_VALUE;
                                            return EKSNodeBasedAutoscale.access$updateScaleInProtection(this.this$0, (Continuation)this);
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var17_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        $continuation.L$0 = this;
                                        $continuation.label = 1;
                                        v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                                        if (v0 == var17_4) {
                                            return var17_4;
                                        }
                                        ** GOTO lbl22
                                    }
                                    case 1: {
                                        this = (EKSNodeBasedAutoscale)$continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl22:
                                        // 2 sources

                                        if (scaleInProtectionApplied = ((SolutionsHubConfig)v0).getScaleInProtectionApplied()) break block17;
                                        $continuation.L$0 = this;
                                        $continuation.label = 2;
                                        v1 = this.eksClientWrapper.getNodegroupList(this.clusterMetadata.getClusterName(), (Continuation<? super List<Nodegroup>>)$continuation);
                                        if (v1 == var17_4) {
                                            return var17_4;
                                        }
                                        ** GOTO lbl33
                                    }
                                    case 2: {
                                        this = (EKSNodeBasedAutoscale)$continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl33:
                                        // 2 sources

                                        v2 = nodegroupList = (List)v1;
                                        if (v2 == null) break block18;
                                        $this$map$iv = v2;
                                        $i$f$map = false;
                                        var7_10 = $this$map$iv;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        $i$f$mapTo = false;
                                        var10_15 = $this$mapTo$iv$iv.iterator();
lbl41:
                                        // 2 sources

                                        while (var10_15.hasNext()) {
                                            item$iv$iv = var10_15.next();
                                            var12_18 = (Nodegroup)item$iv$iv;
                                            var14_21 = destination$iv$iv;
                                            $i$a$-map-EKSNodeBasedAutoscale$updateScaleInProtection$asgNames$1 = false;
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = destination$iv$iv;
                                            $continuation.L$2 = var10_15;
                                            $continuation.L$3 = var14_21;
                                            $continuation.label = 3;
                                            v3 = this.eksClientWrapper.getASGName((Nodegroup)it, (Continuation<? super String>)$continuation);
                                            if (v3 == var17_4) {
                                                return var17_4;
                                            }
                                            ** GOTO lbl66
                                        }
                                        break;
                                    }
                                    case 3: {
                                        $i$f$map = false;
                                        $i$f$mapTo = false;
                                        $i$a$-map-EKSNodeBasedAutoscale$updateScaleInProtection$asgNames$1 = false;
                                        var14_21 = (Collection)$continuation.L$3;
                                        var10_15 = (Iterator<T>)$continuation.L$2;
                                        destination$iv$iv = (Collection)$continuation.L$1;
                                        this = (EKSNodeBasedAutoscale)$continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v3 = $result;
lbl66:
                                        // 2 sources

                                        var14_21.add((String)v3);
                                        ** GOTO lbl41
                                    }
                                }
                                v4 = (List)destination$iv$iv;
                                break block19;
                            }
                            v4 = null;
                        }
                        asgNames = v4;
                        asgsWithScaleInProtection = new Ref.IntRef();
                        v5 = asgNames;
                        if (v5 == null) break block20;
                        $this$forEach$iv = v5;
                        $i$f$forEach = false;
                        var8_12 = $this$forEach$iv.iterator();
lbl82:
                        // 3 sources

                        while (var8_12.hasNext()) {
                            element$iv = var8_12.next();
                            it = (String)element$iv;
                            $i$a$-forEach-EKSNodeBasedAutoscale$updateScaleInProtection$2 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = asgNames;
                            $continuation.L$2 = asgsWithScaleInProtection;
                            $continuation.L$3 = var8_12;
                            $continuation.label = 4;
                            v6 = this.eksClientWrapper.updateScaleInProtection(it, (Continuation<? super Integer>)$continuation);
                            if (v6 == var17_4) {
                                return var17_4;
                            }
                            ** GOTO lbl105
                        }
                        {
                            break;
                            case 4: {
                                $i$f$forEach = false;
                                $i$a$-forEach-EKSNodeBasedAutoscale$updateScaleInProtection$2 = false;
                                var8_12 = (Iterator<T>)$continuation.L$3;
                                asgsWithScaleInProtection = (Ref.IntRef)$continuation.L$2;
                                asgNames = (List)$continuation.L$1;
                                this = (EKSNodeBasedAutoscale)$continuation.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v6 = $result;
lbl105:
                                // 2 sources

                                if ((scaleInProtectedInstanceCount = ((Number)v6).intValue()) <= 0) ** GOTO lbl82
                                var13_20 = asgsWithScaleInProtection.element;
                                asgsWithScaleInProtection.element = var13_20 + 1;
                                ** GOTO lbl82
                            }
                        }
                    }
                    v7 = asgNames != null ? asgsWithScaleInProtection.element == asgNames.size() : false;
                    if (!v7) break block21;
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 5;
                    v8 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Function1)updateScaleInProtection.3.INSTANCE, (Continuation)$continuation);
                    if (v8 == var17_4) {
                        return var17_4;
                    }
                    ** GOTO lbl125
                    {
                        case 5: {
                            ResultKt.throwOnFailure((Object)$result);
                            v8 = $result;
lbl125:
                            // 2 sources

                            EKSNodeBasedAutoscale.logger.info("Applied scale in protection");
                            break block22;
                        }
                    }
                }
                EKSNodeBasedAutoscale.logger.error("Could not apply scale in protection");
                break block22;
            }
            EKSNodeBasedAutoscale.logger.debug("Scale In Protection is already applied");
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object applyScaleInProtection(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof applyScaleInProtection.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ EKSNodeBasedAutoscale this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.applyScaleInProtection((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (this.clusterMetadata.getClusterType() == ClusterType.AWS_EKS) {
                    $continuation.label = 1;
                    v0 = this.updateScaleInProtection((Continuation<? super Unit>)$continuation);
                    ** if (v0 != var5_4) goto lbl19
lbl18:
                    // 1 sources

                    return var5_4;
                }
lbl19:
                // 3 sources

                ** GOTO lbl28
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
                }
                catch (RuntimeException e) {
                    EKSNodeBasedAutoscale.logger.error("Current infrastructure mostly does not have the autoscaling related permissions.", (Throwable)e);
                }
lbl28:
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
    public Object getMinAndMaxInstanceLimits(@NotNull Continuation<? super NodeBasedAutoscale.AutoscaleLimits> $completion) {
        if (!($completion instanceof getMinAndMaxInstanceLimits.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EKSNodeBasedAutoscale this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMinAndMaxInstanceLimits((Continuation<? super NodeBasedAutoscale.AutoscaleLimits>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.eksClientWrapper.getMinAndMaxInstanceLimits(this.clusterMetadata.getClusterName(), (Continuation<? super int[]>)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (EKSNodeBasedAutoscale)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                limits = (int[])v0;
                $continuation.L$0 = limits;
                $continuation.label = 2;
                v1 = this.eksClientWrapper.getCurrentInstances(this.clusterMetadata.getClusterName(), (Continuation<? super int[]>)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                limits = (int[])$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                current = (int[])v1;
                return new NodeBasedAutoscale.AutoscaleLimits(Boxing.boxInt((int)limits[0]), Boxing.boxInt((int)limits[1]), current);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object setMaxInstanceLimits(@NotNull NodeBasedAutoscale.AutoscaleLimits limits, @NotNull Continuation<? super Boolean> $completion) {
        if (limits.getMaximumInstances() == null) {
            throw new IllegalArgumentException("limits.maximumInstances can not be null");
        }
        String string = this.clusterMetadata.getClusterName();
        Integer n = limits.getMaximumInstances();
        Intrinsics.checkNotNull((Object)n);
        return this.eksClientWrapper.updateMinAndMaxInstancesInASG(string, n, $completion);
    }

    public static final /* synthetic */ Object access$updateScaleInProtection(EKSNodeBasedAutoscale $this, Continuation $completion) {
        return $this.updateScaleInProtection((Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSNodeBasedAutoscale$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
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

