/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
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
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEScalingManager;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0003\u0014\u0015\u0016B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterAutoscaleService", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;)V", "getCapigReplicas", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager$CapigResourceConfig;", "qps", "", "dataPipelineLimit", "updateCPULimitAndHPA", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHubCPULimitAndHPA", "numberOfDataPipelines", "updateStatefulsets", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CapigResourceConfig", "Companion", "InfraResourceConfig", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKEScalingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKEScalingManager.kt\ncom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,331:1\n434#2:332\n507#2,5:333\n434#2:338\n507#2,5:339\n434#2:344\n507#2,5:345\n434#2:350\n507#2,5:351\n*S KotlinDebug\n*F\n+ 1 GKEScalingManager.kt\ncom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager\n*L\n293#1:332\n293#1:333,5\n301#1:338\n301#1:339,5\n312#1:344\n312#1:345,5\n314#1:350\n314#1:351,5\n*E\n"})
public final class GKEScalingManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterAutoscaleService clusterAutoscaleService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final Map<Integer, CapigResourceConfig> qpsResourceMap;
    @NotNull
    private static final Map<Integer, InfraResourceConfig> DataPipelineResourceMap;

    @Inject
    public GKEScalingManager(@NotNull ConfigDao configDao, @NotNull ClusterAutoscaleService clusterAutoscaleService) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterAutoscaleService, (String)"clusterAutoscaleService");
        this.configDao = configDao;
        this.clusterAutoscaleService = clusterAutoscaleService;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object updateCPULimitAndHPA(int var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[SWITCH], 10[CASE]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateHubCPULimitAndHPA(int var1_1, boolean var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateHubCPULimitAndHPA.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                int I$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ GKEScalingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateHubCPULimitAndHPA(0, false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.I$0 = numberOfDataPipelines;
                $continuation.Z$0 = updateStatefulsets;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                updateStatefulsets = $continuation.Z$0;
                numberOfDataPipelines = $continuation.I$0;
                this = (GKEScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                qps = ((ScalingConfig)v0).getMaxEventPerSecond();
                v1 = GKEScalingManager.DataPipelineResourceMap.get(Boxing.boxInt((int)numberOfDataPipelines));
                if (v1 == null) {
                    throw new IllegalArgumentException("The inputted DataPipeline number is invalid");
                }
                scalingResources = v1;
                resourceConfig = this.getCapigReplicas(qps, numberOfDataPipelines);
                $continuation.L$0 = this;
                $continuation.L$1 = scalingResources;
                $continuation.L$2 = resourceConfig;
                $continuation.I$0 = numberOfDataPipelines;
                $continuation.Z$0 = updateStatefulsets;
                $continuation.I$1 = qps;
                $continuation.label = 2;
                v2 = this.clusterAutoscaleService.updateReplicas("capig", Boxing.boxInt((int)resourceConfig.getMaxReplicas()), Boxing.boxInt((int)resourceConfig.getMinReplicas()), null, null, null, (Continuation)$continuation);
                if (v2 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl52
            }
            case 2: {
                qps = $continuation.I$1;
                updateStatefulsets = $continuation.Z$0;
                numberOfDataPipelines = $continuation.I$0;
                resourceConfig = (CapigResourceConfig)$continuation.L$2;
                scalingResources = (InfraResourceConfig)$continuation.L$1;
                this = (GKEScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl52:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = scalingResources;
                $continuation.L$2 = null;
                $continuation.I$0 = numberOfDataPipelines;
                $continuation.Z$0 = updateStatefulsets;
                $continuation.I$1 = qps;
                $continuation.label = 3;
                v3 = this.clusterAutoscaleService.updateDeploymentResourceLimit("capig", "capig", resourceConfig.getCpuLimit(), resourceConfig.getMemoryLimit(), (Continuation)$continuation);
                if (v3 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl71
            }
            case 3: {
                qps = $continuation.I$1;
                updateStatefulsets = $continuation.Z$0;
                numberOfDataPipelines = $continuation.I$0;
                scalingResources = (InfraResourceConfig)$continuation.L$1;
                this = (GKEScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl71:
                // 2 sources

                if (updateStatefulsets) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = scalingResources;
                    $continuation.I$0 = numberOfDataPipelines;
                    $continuation.I$1 = qps;
                    $continuation.label = 4;
                    v4 = this.clusterAutoscaleService.updateStsCPULimit("infra-mariadb", "mariadb", scalingResources.getDbCPULimit(), (Continuation)$continuation);
                    if (v4 == var9_6) {
                        return var9_6;
                    }
                }
                ** GOTO lbl88
            }
            case 4: {
                qps = $continuation.I$1;
                numberOfDataPipelines = $continuation.I$0;
                scalingResources = (InfraResourceConfig)$continuation.L$1;
                this = (GKEScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl88:
                // 2 sources

                if (qps > 100 && numberOfDataPipelines > 200) {
                    GKEScalingManager.logger.info("Enabling VPA for GMP for high-scale configuration: qps=" + qps + ", numberOfDataPipelines=" + numberOfDataPipelines);
                    $continuation.L$0 = this;
                    $continuation.L$1 = scalingResources;
                    $continuation.label = 5;
                    v5 = this.clusterAutoscaleService.enableVPAForGMP((Continuation)$continuation);
                    if (v5 == var9_6) {
                        return var9_6;
                    }
                }
                ** GOTO lbl102
            }
            case 5: {
                scalingResources = (InfraResourceConfig)$continuation.L$1;
                this = (GKEScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl102:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = scalingResources;
                $continuation.label = 6;
                v6 = this.clusterAutoscaleService.updateReplicas("hub", Boxing.boxInt((int)scalingResources.getMaxHubReplicas()), Boxing.boxInt((int)scalingResources.getMinHubReplicas()), null, null, null, (Continuation)$continuation);
                if (v6 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl114
            }
            case 6: {
                scalingResources = (InfraResourceConfig)$continuation.L$1;
                this = (GKEScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl114:
                // 2 sources

                if (!scalingResources.getHubPodAntiAffinity()) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 7;
                v7 = this.clusterAutoscaleService.updateDeploymentResourceLimitandAntiAffinity("hub", "hub", scalingResources.getHubCPULimit(), scalingResources.getHubMemoryLimit(), MapsKt.mapOf((Pair)TuplesKt.to((Object)"app", (Object)"hub")), (Continuation)$continuation);
                if (v7 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl125
            }
            case 7: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl125:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.label = 8;
        v8 = this.clusterAutoscaleService.updateDeploymentResourceLimit("hub", "hub", scalingResources.getHubCPULimit(), scalingResources.getHubMemoryLimit(), (Continuation)$continuation);
        if (v8 == var9_6) {
            return var9_6;
        }
        ** GOTO lbl136
        {
            case 8: {
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl136:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final CapigResourceConfig getCapigReplicas(int qps2, int dataPipelineLimit) {
        String string;
        char it;
        char element$iv$iv;
        int index$iv$iv;
        void $this$filterTo$iv$iv;
        String $this$filter$iv;
        InfraResourceConfig infraResourceConfig = DataPipelineResourceMap.get(dataPipelineLimit);
        if (infraResourceConfig == null) {
            throw new IllegalArgumentException("The provided DataPipeline limit is invalid");
        }
        InfraResourceConfig resourceConfigFromDataPipelineLimit = infraResourceConfig;
        CapigResourceConfig capigResourceConfig = qpsResourceMap.get(qps2);
        if (capigResourceConfig == null) {
            throw new IllegalArgumentException("The inputted qps is invalid");
        }
        CapigResourceConfig resourceConfigFromQPS = capigResourceConfig;
        String string2 = resourceConfigFromDataPipelineLimit.getCapigCPULimit();
        boolean $i$f$filter = false;
        CharSequence charSequence = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        boolean $i$f$filterTo = false;
        int n = $this$filterTo$iv$iv.length();
        for (index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            it = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            boolean bl = false;
            if (!Character.isDigit(it)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string3 = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString(...)");
        String it2 = string3;
        boolean $i$a$-let-GKEScalingManager$getCapigReplicas$32 = false;
        double value = Double.parseDouble(it2);
        $this$filter$iv = resourceConfigFromQPS.getCpuLimit();
        double d = StringsKt.endsWith$default((String)resourceConfigFromDataPipelineLimit.getCapigCPULimit(), (String)"m", (boolean)false, (int)2, null) ? value / (double)1000 : value;
        $i$f$filter2 = false;
        CharSequence $i$a$-let-GKEScalingManager$getCapigReplicas$32 = $this$filter$iv;
        destination$iv$iv = new StringBuilder();
        $i$f$filterTo = false;
        n = $this$filterTo$iv$iv.length();
        for (index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            it = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            boolean bl = false;
            if (!Character.isDigit(it)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string4 = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toString(...)");
        String $i$f$filter2 = string = string4;
        boolean $i$a$-let-GKEScalingManager$getCapigReplicas$52 = false;
        value = Double.parseDouble((String)it);
        double d2 = StringsKt.endsWith$default((String)resourceConfigFromQPS.getCpuLimit(), (String)"m", (boolean)false, (int)2, null) ? value / (double)1000 : value;
        $this$filter$iv = resourceConfigFromDataPipelineLimit.getCapigMemoryLimit();
        String string5 = d > d2 ? resourceConfigFromDataPipelineLimit.getCapigCPULimit() : resourceConfigFromQPS.getCpuLimit();
        $i$f$filter = false;
        CharSequence $i$a$-let-GKEScalingManager$getCapigReplicas$52 = $this$filter$iv;
        destination$iv$iv = new StringBuilder();
        $i$f$filterTo = false;
        n = $this$filterTo$iv$iv2.length();
        for (index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            it = element$iv$iv = $this$filterTo$iv$iv2.charAt(index$iv$iv);
            boolean bl = false;
            if (!Character.isDigit(it)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string6 = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toString(...)");
        $this$filter$iv = resourceConfigFromQPS.getMemoryLimit();
        double d3 = Double.parseDouble(string6);
        $i$f$filter = false;
        CharSequence $this$filterTo$iv$iv2 = $this$filter$iv;
        destination$iv$iv = new StringBuilder();
        $i$f$filterTo = false;
        n = $this$filterTo$iv$iv2.length();
        for (index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            it = element$iv$iv = $this$filterTo$iv$iv2.charAt(index$iv$iv);
            boolean bl = false;
            if (!Character.isDigit(it)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string7 = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"toString(...)");
        String string8 = string7;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int n2 = 16;
        boolean bl = false;
        int n3 = Math.max(resourceConfigFromDataPipelineLimit.getMinCapigReplicas(), resourceConfigFromQPS.getMinReplicas());
        int n4 = Math.max(resourceConfigFromDataPipelineLimit.getMaxCapigReplicas(), resourceConfigFromQPS.getMaxReplicas());
        String string9 = d3 > Double.parseDouble(string8) ? resourceConfigFromDataPipelineLimit.getCapigMemoryLimit() : resourceConfigFromQPS.getMemoryLimit();
        String string10 = string5;
        return new CapigResourceConfig(string10, string9, n4, n3, bl, n2, defaultConstructorMarker);
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)100, (Object)new CapigResourceConfig("250m", "1Gi", 1, 0, false, 24, null)), TuplesKt.to((Object)200, (Object)new CapigResourceConfig("250m", "1Gi", 2, 2, false, 16, null)), TuplesKt.to((Object)400, (Object)new CapigResourceConfig("500m", "1.5Gi", 2, 2, true)), TuplesKt.to((Object)1000, (Object)new CapigResourceConfig("750m", "1.5Gi", 3, 2, true)), TuplesKt.to((Object)2000, (Object)new CapigResourceConfig("1", "2Gi", 4, 2, true)), TuplesKt.to((Object)5000, (Object)new CapigResourceConfig("2", "2Gi", 10, 3, true)), TuplesKt.to((Object)10000, (Object)new CapigResourceConfig("2", "2Gi", 60, 5, true))};
        qpsResourceMap = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)100, (Object)new InfraResourceConfig("250m", "1Gi", "250m", "1Gi", "250m", 1, 1, 1, 1, false, 512, null)), TuplesKt.to((Object)200, (Object)new InfraResourceConfig("500m", "1Gi", "500m", "1Gi", "250m", 1, 1, 2, 1, false, 512, null)), TuplesKt.to((Object)500, (Object)new InfraResourceConfig("500m", "1Gi", "1", "2Gi", "500m", 2, 2, 2, 1, false, 512, null)), TuplesKt.to((Object)1000, (Object)new InfraResourceConfig("1", "1Gi", "1.5", "2Gi", "500m", 3, 2, 4, 2, true)), TuplesKt.to((Object)2000, (Object)new InfraResourceConfig("1", "2Gi", "2", "2Gi", "1", 4, 2, 8, 2, true))};
        DataPipelineResourceMap = MapsKt.mapOf((Pair[])pairArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager$CapigResourceConfig;", "", "cpuLimit", "", "memoryLimit", "maxReplicas", "", "minReplicas", "podAntiAffinity", "", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "getCpuLimit", "()Ljava/lang/String;", "getMaxReplicas", "()I", "getMemoryLimit", "getMinReplicas", "getPodAntiAffinity", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class CapigResourceConfig {
        @NotNull
        private final String cpuLimit;
        @NotNull
        private final String memoryLimit;
        private final int maxReplicas;
        private final int minReplicas;
        private final boolean podAntiAffinity;

        public CapigResourceConfig(@NotNull String cpuLimit, @NotNull String memoryLimit, int maxReplicas, int minReplicas, boolean podAntiAffinity) {
            Intrinsics.checkNotNullParameter((Object)cpuLimit, (String)"cpuLimit");
            Intrinsics.checkNotNullParameter((Object)memoryLimit, (String)"memoryLimit");
            this.cpuLimit = cpuLimit;
            this.memoryLimit = memoryLimit;
            this.maxReplicas = maxReplicas;
            this.minReplicas = minReplicas;
            this.podAntiAffinity = podAntiAffinity;
        }

        public /* synthetic */ CapigResourceConfig(String string, String string2, int n, int n2, boolean bl, int n3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n3 & 8) != 0) {
                n2 = 1;
            }
            if ((n3 & 0x10) != 0) {
                bl = false;
            }
            this(string, string2, n, n2, bl);
        }

        @NotNull
        public final String getCpuLimit() {
            return this.cpuLimit;
        }

        @NotNull
        public final String getMemoryLimit() {
            return this.memoryLimit;
        }

        public final int getMaxReplicas() {
            return this.maxReplicas;
        }

        public final int getMinReplicas() {
            return this.minReplicas;
        }

        public final boolean getPodAntiAffinity() {
            return this.podAntiAffinity;
        }

        @NotNull
        public final String component1() {
            return this.cpuLimit;
        }

        @NotNull
        public final String component2() {
            return this.memoryLimit;
        }

        public final int component3() {
            return this.maxReplicas;
        }

        public final int component4() {
            return this.minReplicas;
        }

        public final boolean component5() {
            return this.podAntiAffinity;
        }

        @NotNull
        public final CapigResourceConfig copy(@NotNull String cpuLimit, @NotNull String memoryLimit, int maxReplicas, int minReplicas, boolean podAntiAffinity) {
            Intrinsics.checkNotNullParameter((Object)cpuLimit, (String)"cpuLimit");
            Intrinsics.checkNotNullParameter((Object)memoryLimit, (String)"memoryLimit");
            return new CapigResourceConfig(cpuLimit, memoryLimit, maxReplicas, minReplicas, podAntiAffinity);
        }

        public static /* synthetic */ CapigResourceConfig copy$default(CapigResourceConfig capigResourceConfig, String string, String string2, int n, int n2, boolean bl, int n3, Object object) {
            if ((n3 & 1) != 0) {
                string = capigResourceConfig.cpuLimit;
            }
            if ((n3 & 2) != 0) {
                string2 = capigResourceConfig.memoryLimit;
            }
            if ((n3 & 4) != 0) {
                n = capigResourceConfig.maxReplicas;
            }
            if ((n3 & 8) != 0) {
                n2 = capigResourceConfig.minReplicas;
            }
            if ((n3 & 0x10) != 0) {
                bl = capigResourceConfig.podAntiAffinity;
            }
            return capigResourceConfig.copy(string, string2, n, n2, bl);
        }

        @NotNull
        public String toString() {
            return "CapigResourceConfig(cpuLimit=" + this.cpuLimit + ", memoryLimit=" + this.memoryLimit + ", maxReplicas=" + this.maxReplicas + ", minReplicas=" + this.minReplicas + ", podAntiAffinity=" + this.podAntiAffinity + ")";
        }

        public int hashCode() {
            int result = this.cpuLimit.hashCode();
            result = result * 31 + this.memoryLimit.hashCode();
            result = result * 31 + Integer.hashCode(this.maxReplicas);
            result = result * 31 + Integer.hashCode(this.minReplicas);
            result = result * 31 + Boolean.hashCode(this.podAntiAffinity);
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CapigResourceConfig)) {
                return false;
            }
            CapigResourceConfig capigResourceConfig = (CapigResourceConfig)other;
            if (!Intrinsics.areEqual((Object)this.cpuLimit, (Object)capigResourceConfig.cpuLimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.memoryLimit, (Object)capigResourceConfig.memoryLimit)) {
                return false;
            }
            if (this.maxReplicas != capigResourceConfig.maxReplicas) {
                return false;
            }
            if (this.minReplicas != capigResourceConfig.minReplicas) {
                return false;
            }
            return this.podAntiAffinity == capigResourceConfig.podAntiAffinity;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\b\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager$Companion;", "", "()V", "DataPipelineResourceMap", "", "", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager$InfraResourceConfig;", "getDataPipelineResourceMap", "()Ljava/util/Map;", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "qpsResourceMap", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager$CapigResourceConfig;", "getQpsResourceMap", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        @NotNull
        public final Map<Integer, CapigResourceConfig> getQpsResourceMap() {
            return qpsResourceMap;
        }

        @NotNull
        public final Map<Integer, InfraResourceConfig> getDataPipelineResourceMap() {
            return DataPipelineResourceMap;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u000eH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\tH\u00c6\u0003J\t\u0010$\u001a\u00020\tH\u00c6\u0003J\t\u0010%\u001a\u00020\tH\u00c6\u0003J\t\u0010&\u001a\u00020\tH\u00c6\u0003Jm\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020\tH\u00d6\u0001J\t\u0010+\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019\u00a8\u0006,"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEScalingManager$InfraResourceConfig;", "", "hubCPULimit", "", "hubMemoryLimit", "capigCPULimit", "capigMemoryLimit", "dbCPULimit", "maxHubReplicas", "", "minHubReplicas", "maxCapigReplicas", "minCapigReplicas", "hubPodAntiAffinity", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIZ)V", "getCapigCPULimit", "()Ljava/lang/String;", "getCapigMemoryLimit", "getDbCPULimit", "getHubCPULimit", "getHubMemoryLimit", "getHubPodAntiAffinity", "()Z", "getMaxCapigReplicas", "()I", "getMaxHubReplicas", "getMinCapigReplicas", "getMinHubReplicas", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class InfraResourceConfig {
        @NotNull
        private final String hubCPULimit;
        @NotNull
        private final String hubMemoryLimit;
        @NotNull
        private final String capigCPULimit;
        @NotNull
        private final String capigMemoryLimit;
        @NotNull
        private final String dbCPULimit;
        private final int maxHubReplicas;
        private final int minHubReplicas;
        private final int maxCapigReplicas;
        private final int minCapigReplicas;
        private final boolean hubPodAntiAffinity;

        public InfraResourceConfig(@NotNull String hubCPULimit, @NotNull String hubMemoryLimit, @NotNull String capigCPULimit, @NotNull String capigMemoryLimit, @NotNull String dbCPULimit, int maxHubReplicas, int minHubReplicas, int maxCapigReplicas, int minCapigReplicas, boolean hubPodAntiAffinity) {
            Intrinsics.checkNotNullParameter((Object)hubCPULimit, (String)"hubCPULimit");
            Intrinsics.checkNotNullParameter((Object)hubMemoryLimit, (String)"hubMemoryLimit");
            Intrinsics.checkNotNullParameter((Object)capigCPULimit, (String)"capigCPULimit");
            Intrinsics.checkNotNullParameter((Object)capigMemoryLimit, (String)"capigMemoryLimit");
            Intrinsics.checkNotNullParameter((Object)dbCPULimit, (String)"dbCPULimit");
            this.hubCPULimit = hubCPULimit;
            this.hubMemoryLimit = hubMemoryLimit;
            this.capigCPULimit = capigCPULimit;
            this.capigMemoryLimit = capigMemoryLimit;
            this.dbCPULimit = dbCPULimit;
            this.maxHubReplicas = maxHubReplicas;
            this.minHubReplicas = minHubReplicas;
            this.maxCapigReplicas = maxCapigReplicas;
            this.minCapigReplicas = minCapigReplicas;
            this.hubPodAntiAffinity = hubPodAntiAffinity;
        }

        public /* synthetic */ InfraResourceConfig(String string, String string2, String string3, String string4, String string5, int n, int n2, int n3, int n4, boolean bl, int n5, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n5 & 0x40) != 0) {
                n2 = 1;
            }
            if ((n5 & 0x100) != 0) {
                n4 = 1;
            }
            if ((n5 & 0x200) != 0) {
                bl = false;
            }
            this(string, string2, string3, string4, string5, n, n2, n3, n4, bl);
        }

        @NotNull
        public final String getHubCPULimit() {
            return this.hubCPULimit;
        }

        @NotNull
        public final String getHubMemoryLimit() {
            return this.hubMemoryLimit;
        }

        @NotNull
        public final String getCapigCPULimit() {
            return this.capigCPULimit;
        }

        @NotNull
        public final String getCapigMemoryLimit() {
            return this.capigMemoryLimit;
        }

        @NotNull
        public final String getDbCPULimit() {
            return this.dbCPULimit;
        }

        public final int getMaxHubReplicas() {
            return this.maxHubReplicas;
        }

        public final int getMinHubReplicas() {
            return this.minHubReplicas;
        }

        public final int getMaxCapigReplicas() {
            return this.maxCapigReplicas;
        }

        public final int getMinCapigReplicas() {
            return this.minCapigReplicas;
        }

        public final boolean getHubPodAntiAffinity() {
            return this.hubPodAntiAffinity;
        }

        @NotNull
        public final String component1() {
            return this.hubCPULimit;
        }

        @NotNull
        public final String component2() {
            return this.hubMemoryLimit;
        }

        @NotNull
        public final String component3() {
            return this.capigCPULimit;
        }

        @NotNull
        public final String component4() {
            return this.capigMemoryLimit;
        }

        @NotNull
        public final String component5() {
            return this.dbCPULimit;
        }

        public final int component6() {
            return this.maxHubReplicas;
        }

        public final int component7() {
            return this.minHubReplicas;
        }

        public final int component8() {
            return this.maxCapigReplicas;
        }

        public final int component9() {
            return this.minCapigReplicas;
        }

        public final boolean component10() {
            return this.hubPodAntiAffinity;
        }

        @NotNull
        public final InfraResourceConfig copy(@NotNull String hubCPULimit, @NotNull String hubMemoryLimit, @NotNull String capigCPULimit, @NotNull String capigMemoryLimit, @NotNull String dbCPULimit, int maxHubReplicas, int minHubReplicas, int maxCapigReplicas, int minCapigReplicas, boolean hubPodAntiAffinity) {
            Intrinsics.checkNotNullParameter((Object)hubCPULimit, (String)"hubCPULimit");
            Intrinsics.checkNotNullParameter((Object)hubMemoryLimit, (String)"hubMemoryLimit");
            Intrinsics.checkNotNullParameter((Object)capigCPULimit, (String)"capigCPULimit");
            Intrinsics.checkNotNullParameter((Object)capigMemoryLimit, (String)"capigMemoryLimit");
            Intrinsics.checkNotNullParameter((Object)dbCPULimit, (String)"dbCPULimit");
            return new InfraResourceConfig(hubCPULimit, hubMemoryLimit, capigCPULimit, capigMemoryLimit, dbCPULimit, maxHubReplicas, minHubReplicas, maxCapigReplicas, minCapigReplicas, hubPodAntiAffinity);
        }

        public static /* synthetic */ InfraResourceConfig copy$default(InfraResourceConfig infraResourceConfig, String string, String string2, String string3, String string4, String string5, int n, int n2, int n3, int n4, boolean bl, int n5, Object object) {
            if ((n5 & 1) != 0) {
                string = infraResourceConfig.hubCPULimit;
            }
            if ((n5 & 2) != 0) {
                string2 = infraResourceConfig.hubMemoryLimit;
            }
            if ((n5 & 4) != 0) {
                string3 = infraResourceConfig.capigCPULimit;
            }
            if ((n5 & 8) != 0) {
                string4 = infraResourceConfig.capigMemoryLimit;
            }
            if ((n5 & 0x10) != 0) {
                string5 = infraResourceConfig.dbCPULimit;
            }
            if ((n5 & 0x20) != 0) {
                n = infraResourceConfig.maxHubReplicas;
            }
            if ((n5 & 0x40) != 0) {
                n2 = infraResourceConfig.minHubReplicas;
            }
            if ((n5 & 0x80) != 0) {
                n3 = infraResourceConfig.maxCapigReplicas;
            }
            if ((n5 & 0x100) != 0) {
                n4 = infraResourceConfig.minCapigReplicas;
            }
            if ((n5 & 0x200) != 0) {
                bl = infraResourceConfig.hubPodAntiAffinity;
            }
            return infraResourceConfig.copy(string, string2, string3, string4, string5, n, n2, n3, n4, bl);
        }

        @NotNull
        public String toString() {
            return "InfraResourceConfig(hubCPULimit=" + this.hubCPULimit + ", hubMemoryLimit=" + this.hubMemoryLimit + ", capigCPULimit=" + this.capigCPULimit + ", capigMemoryLimit=" + this.capigMemoryLimit + ", dbCPULimit=" + this.dbCPULimit + ", maxHubReplicas=" + this.maxHubReplicas + ", minHubReplicas=" + this.minHubReplicas + ", maxCapigReplicas=" + this.maxCapigReplicas + ", minCapigReplicas=" + this.minCapigReplicas + ", hubPodAntiAffinity=" + this.hubPodAntiAffinity + ")";
        }

        public int hashCode() {
            int result = this.hubCPULimit.hashCode();
            result = result * 31 + this.hubMemoryLimit.hashCode();
            result = result * 31 + this.capigCPULimit.hashCode();
            result = result * 31 + this.capigMemoryLimit.hashCode();
            result = result * 31 + this.dbCPULimit.hashCode();
            result = result * 31 + Integer.hashCode(this.maxHubReplicas);
            result = result * 31 + Integer.hashCode(this.minHubReplicas);
            result = result * 31 + Integer.hashCode(this.maxCapigReplicas);
            result = result * 31 + Integer.hashCode(this.minCapigReplicas);
            result = result * 31 + Boolean.hashCode(this.hubPodAntiAffinity);
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfraResourceConfig)) {
                return false;
            }
            InfraResourceConfig infraResourceConfig = (InfraResourceConfig)other;
            if (!Intrinsics.areEqual((Object)this.hubCPULimit, (Object)infraResourceConfig.hubCPULimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.hubMemoryLimit, (Object)infraResourceConfig.hubMemoryLimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.capigCPULimit, (Object)infraResourceConfig.capigCPULimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.capigMemoryLimit, (Object)infraResourceConfig.capigMemoryLimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.dbCPULimit, (Object)infraResourceConfig.dbCPULimit)) {
                return false;
            }
            if (this.maxHubReplicas != infraResourceConfig.maxHubReplicas) {
                return false;
            }
            if (this.minHubReplicas != infraResourceConfig.minHubReplicas) {
                return false;
            }
            if (this.maxCapigReplicas != infraResourceConfig.maxCapigReplicas) {
                return false;
            }
            if (this.minCapigReplicas != infraResourceConfig.minCapigReplicas) {
                return false;
            }
            return this.hubPodAntiAffinity == infraResourceConfig.hubPodAntiAffinity;
        }
    }
}

