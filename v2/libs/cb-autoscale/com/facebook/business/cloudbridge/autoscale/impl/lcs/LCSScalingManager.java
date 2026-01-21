/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSScalingManager;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0003\u0014\u0015\u0016B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ$\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterAutoscaleService", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;)V", "getCapigResourceConfig", "", "", "qps", "", "dataPipelineLimit", "getIngesterLambdaMemory", "updateCapigReplicas", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHubReplicas", "CapigResourceConfig", "Companion", "DataPipelineResourceConfig", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class LCSScalingManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterAutoscaleService clusterAutoscaleService;
    @NotNull
    private final MeterConfig meterConfig;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final Map<Integer, CapigResourceConfig> qpsResourceMap;
    @NotNull
    private static final Map<Integer, DataPipelineResourceConfig> DataPipelineResourceMap;

    @Inject
    public LCSScalingManager(@NotNull ConfigDao configDao, @NotNull ClusterAutoscaleService clusterAutoscaleService, @NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterAutoscaleService, (String)"clusterAutoscaleService");
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        this.configDao = configDao;
        this.clusterAutoscaleService = clusterAutoscaleService;
        this.meterConfig = meterConfig;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateCapigReplicas(int var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCapigReplicas.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ LCSScalingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateCapigReplicas(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.I$0 = qps;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                qps = $continuation.I$0;
                this = (LCSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                dataPipelineLimit = ((ScalingConfig)v0).getMaxDataPipelineLimit();
                resourceConfig = this.getCapigResourceConfig(qps, dataPipelineLimit);
                v1 = resourceConfig.get("maxReplicas");
                v2 = resourceConfig.get("minReplicas");
                v3 = resourceConfig.get("concurrency");
                $continuation.L$0 = this;
                $continuation.I$0 = qps;
                $continuation.I$1 = dataPipelineLimit;
                $continuation.label = 2;
                v4 = this.clusterAutoscaleService.updateReplicas("capig", v1 != null ? Boxing.boxInt((int)Integer.parseInt(v1)) : null, v2 != null ? Boxing.boxInt((int)Integer.parseInt(v2)) : null, resourceConfig.get("cpuLimit"), resourceConfig.get("memoryLimit"), v3 != null ? Boxing.boxInt((int)Integer.parseInt(v3)) : null, (Continuation)$continuation);
                if (v4 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl43
            }
            case 2: {
                dataPipelineLimit = $continuation.I$1;
                qps = $continuation.I$0;
                this = (LCSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl43:
                // 2 sources

                memory = this.getIngesterLambdaMemory(qps, dataPipelineLimit);
                lambdaArn = this.meterConfig.getMetricsIngesterLambdaArn();
                if (lambdaArn == null) break;
                $continuation.L$0 = null;
                $continuation.label = 3;
                v5 = this.clusterAutoscaleService.updateMetricIngesterLambdaMemory(lambdaArn, memory, (Continuation)$continuation);
                if (v5 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl55
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl55:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateHubReplicas(int var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateHubReplicas.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ LCSScalingManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateHubReplicas(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.I$0 = dataPipelineLimit;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                dataPipelineLimit = $continuation.I$0;
                this = (LCSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                qps = ((ScalingConfig)v0).getMaxEventPerSecond();
                v1 = LCSScalingManager.DataPipelineResourceMap.get(Boxing.boxInt((int)dataPipelineLimit));
                if (v1 == null) {
                    throw new IllegalArgumentException("The provided DataPipeline limit is invalid");
                }
                dataPipelineLimitConfig = v1;
                resourceConfig = this.getCapigResourceConfig(qps, dataPipelineLimit);
                v2 = resourceConfig.get("maxReplicas");
                v3 = resourceConfig.get("minReplicas");
                v4 = resourceConfig.get("concurrency");
                $continuation.L$0 = this;
                $continuation.L$1 = dataPipelineLimitConfig;
                $continuation.I$0 = dataPipelineLimit;
                $continuation.I$1 = qps;
                $continuation.label = 2;
                v5 = this.clusterAutoscaleService.updateReplicas("capig", v2 != null ? Boxing.boxInt((int)Integer.parseInt(v2)) : null, v3 != null ? Boxing.boxInt((int)Integer.parseInt(v3)) : null, resourceConfig.get("cpuLimit"), resourceConfig.get("memoryLimit"), v4 != null ? Boxing.boxInt((int)Integer.parseInt(v4)) : null, (Continuation)$continuation);
                if (v5 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl49
            }
            case 2: {
                qps = $continuation.I$1;
                dataPipelineLimit = $continuation.I$0;
                dataPipelineLimitConfig = (DataPipelineResourceConfig)$continuation.L$1;
                this = (LCSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl49:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.I$0 = dataPipelineLimit;
                $continuation.I$1 = qps;
                $continuation.label = 3;
                v6 = this.clusterAutoscaleService.updateReplicas("hub", Boxing.boxInt((int)dataPipelineLimitConfig.getMaxHubReplicas()), Boxing.boxInt((int)dataPipelineLimitConfig.getMinHubReplicas()), dataPipelineLimitConfig.getHubCPULimit(), dataPipelineLimitConfig.getHubMemoryLimit(), Boxing.boxInt((int)20), (Continuation)$continuation);
                if (v6 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl64
            }
            case 3: {
                qps = $continuation.I$1;
                dataPipelineLimit = $continuation.I$0;
                this = (LCSScalingManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl64:
                // 2 sources

                memory = this.getIngesterLambdaMemory(qps, dataPipelineLimit);
                lambdaArn = this.meterConfig.getMetricsIngesterLambdaArn();
                if (lambdaArn == null) break;
                $continuation.L$0 = null;
                $continuation.label = 4;
                v7 = this.clusterAutoscaleService.updateMetricIngesterLambdaMemory(lambdaArn, memory, (Continuation)$continuation);
                if (v7 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl76
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl76:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Map<String, String> getCapigResourceConfig(int qps2, int dataPipelineLimit) {
        DataPipelineResourceConfig dataPipelineResourceConfig = DataPipelineResourceMap.get(dataPipelineLimit);
        if (dataPipelineResourceConfig == null) {
            throw new IllegalArgumentException("The provided DataPipeline limit is invalid");
        }
        DataPipelineResourceConfig resourceConfigFromDataPipelineLimit = dataPipelineResourceConfig;
        CapigResourceConfig capigResourceConfig = qpsResourceMap.get(qps2);
        if (capigResourceConfig == null) {
            throw new IllegalArgumentException("The inputted qps is invalid");
        }
        CapigResourceConfig resourceConfigFromQPS = capigResourceConfig;
        Pair[] pairArray = new Pair[5];
        pairArray[0] = TuplesKt.to((Object)"minReplicas", (Object)String.valueOf(Math.max(resourceConfigFromDataPipelineLimit.getMinCapigReplicas(), resourceConfigFromQPS.getMinReplicas())));
        pairArray[1] = TuplesKt.to((Object)"maxReplicas", (Object)String.valueOf(Math.max(resourceConfigFromDataPipelineLimit.getMaxCapigReplicas(), resourceConfigFromQPS.getMaxReplicas())));
        String[] stringArray = new String[]{" "};
        double d = Double.parseDouble((String)CollectionsKt.first((List)StringsKt.split$default((CharSequence)resourceConfigFromDataPipelineLimit.getCapigCPULimit(), (String[])stringArray, (boolean)false, (int)0, (int)6, null)));
        stringArray = new String[]{" "};
        pairArray[2] = TuplesKt.to((Object)"cpuLimit", (Object)(d > Double.parseDouble((String)CollectionsKt.first((List)StringsKt.split$default((CharSequence)resourceConfigFromQPS.getCpuLimit(), (String[])stringArray, (boolean)false, (int)0, (int)6, null))) ? resourceConfigFromDataPipelineLimit.getCapigCPULimit() : resourceConfigFromQPS.getCpuLimit()));
        stringArray = new String[]{" "};
        double d2 = Double.parseDouble((String)CollectionsKt.first((List)StringsKt.split$default((CharSequence)resourceConfigFromDataPipelineLimit.getCapigMemoryLimit(), (String[])stringArray, (boolean)false, (int)0, (int)6, null)));
        stringArray = new String[]{" "};
        pairArray[3] = TuplesKt.to((Object)"memoryLimit", (Object)(d2 > Double.parseDouble((String)CollectionsKt.first((List)StringsKt.split$default((CharSequence)resourceConfigFromQPS.getMemoryLimit(), (String[])stringArray, (boolean)false, (int)0, (int)6, null))) ? resourceConfigFromDataPipelineLimit.getCapigMemoryLimit() : resourceConfigFromQPS.getMemoryLimit()));
        pairArray[4] = TuplesKt.to((Object)"concurrency", (Object)String.valueOf(Math.max(resourceConfigFromDataPipelineLimit.getCapigConcurrencyLimit(), resourceConfigFromQPS.getConcurrency())));
        return MapsKt.mapOf((Pair[])pairArray);
    }

    private final int getIngesterLambdaMemory(int qps2, int dataPipelineLimit) {
        DataPipelineResourceConfig dataPipelineResourceConfig = DataPipelineResourceMap.get(dataPipelineLimit);
        if (dataPipelineResourceConfig == null) {
            throw new IllegalArgumentException("The provided DataPipeline limit is invalid");
        }
        DataPipelineResourceConfig resourceConfigFromDataPipelineLimit = dataPipelineResourceConfig;
        CapigResourceConfig capigResourceConfig = qpsResourceMap.get(qps2);
        if (capigResourceConfig == null) {
            throw new IllegalArgumentException("The inputted qps is invalid");
        }
        CapigResourceConfig resourceConfigFromQPS = capigResourceConfig;
        return Math.max(resourceConfigFromDataPipelineLimit.getMetricsIngestLambdaMemory(), resourceConfigFromQPS.getMetricsIngestLambdaMemory());
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)100, (Object)new CapigResourceConfig(2, 1, "0.25 vCPU", "1 GB", 75, 256)), TuplesKt.to((Object)200, (Object)new CapigResourceConfig(4, 2, "0.25 vCPU", "1 GB", 75, 512)), TuplesKt.to((Object)400, (Object)new CapigResourceConfig(8, 4, "0.25 vCPU", "1 GB", 75, 512)), TuplesKt.to((Object)800, (Object)new CapigResourceConfig(16, 4, "0.5 vCPU", "1 GB", 150, 1024)), TuplesKt.to((Object)1000, (Object)new CapigResourceConfig(25, 5, "1 vCPU", "2 GB", 200, 1536))};
        qpsResourceMap = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)100, (Object)new DataPipelineResourceConfig(1, 1, 1, 1, "0.25 vCPU", "1 GB", 75, "0.25 vCPU", "1 GB", 256)), TuplesKt.to((Object)200, (Object)new DataPipelineResourceConfig(2, 1, 2, 1, "0.25 vCPU", "1 GB", 75, "0.25 vCPU", "1 GB", 512)), TuplesKt.to((Object)300, (Object)new DataPipelineResourceConfig(3, 1, 4, 2, "0.5 vCPU", "1 GB", 150, "0.5 vCPU", "1 GB", 1024)), TuplesKt.to((Object)400, (Object)new DataPipelineResourceConfig(4, 2, 8, 2, "1 vCPU", "2 GB", 200, "1 vCPU", "2 GB", 1536))};
        DataPipelineResourceMap = MapsKt.mapOf((Pair[])pairArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager$CapigResourceConfig;", "", "maxReplicas", "", "minReplicas", "cpuLimit", "", "memoryLimit", "concurrency", "metricsIngestLambdaMemory", "(IILjava/lang/String;Ljava/lang/String;II)V", "getConcurrency", "()I", "getCpuLimit", "()Ljava/lang/String;", "getMaxReplicas", "getMemoryLimit", "getMetricsIngestLambdaMemory", "getMinReplicas", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class CapigResourceConfig {
        private final int maxReplicas;
        private final int minReplicas;
        @NotNull
        private final String cpuLimit;
        @NotNull
        private final String memoryLimit;
        private final int concurrency;
        private final int metricsIngestLambdaMemory;

        public CapigResourceConfig(int maxReplicas, int minReplicas, @NotNull String cpuLimit, @NotNull String memoryLimit, int concurrency, int metricsIngestLambdaMemory) {
            Intrinsics.checkNotNullParameter((Object)cpuLimit, (String)"cpuLimit");
            Intrinsics.checkNotNullParameter((Object)memoryLimit, (String)"memoryLimit");
            this.maxReplicas = maxReplicas;
            this.minReplicas = minReplicas;
            this.cpuLimit = cpuLimit;
            this.memoryLimit = memoryLimit;
            this.concurrency = concurrency;
            this.metricsIngestLambdaMemory = metricsIngestLambdaMemory;
        }

        public /* synthetic */ CapigResourceConfig(int n, int n2, String string, String string2, int n3, int n4, int n5, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n5 & 2) != 0) {
                n2 = 1;
            }
            if ((n5 & 0x20) != 0) {
                n4 = 256;
            }
            this(n, n2, string, string2, n3, n4);
        }

        public final int getMaxReplicas() {
            return this.maxReplicas;
        }

        public final int getMinReplicas() {
            return this.minReplicas;
        }

        @NotNull
        public final String getCpuLimit() {
            return this.cpuLimit;
        }

        @NotNull
        public final String getMemoryLimit() {
            return this.memoryLimit;
        }

        public final int getConcurrency() {
            return this.concurrency;
        }

        public final int getMetricsIngestLambdaMemory() {
            return this.metricsIngestLambdaMemory;
        }

        public final int component1() {
            return this.maxReplicas;
        }

        public final int component2() {
            return this.minReplicas;
        }

        @NotNull
        public final String component3() {
            return this.cpuLimit;
        }

        @NotNull
        public final String component4() {
            return this.memoryLimit;
        }

        public final int component5() {
            return this.concurrency;
        }

        public final int component6() {
            return this.metricsIngestLambdaMemory;
        }

        @NotNull
        public final CapigResourceConfig copy(int maxReplicas, int minReplicas, @NotNull String cpuLimit, @NotNull String memoryLimit, int concurrency, int metricsIngestLambdaMemory) {
            Intrinsics.checkNotNullParameter((Object)cpuLimit, (String)"cpuLimit");
            Intrinsics.checkNotNullParameter((Object)memoryLimit, (String)"memoryLimit");
            return new CapigResourceConfig(maxReplicas, minReplicas, cpuLimit, memoryLimit, concurrency, metricsIngestLambdaMemory);
        }

        public static /* synthetic */ CapigResourceConfig copy$default(CapigResourceConfig capigResourceConfig, int n, int n2, String string, String string2, int n3, int n4, int n5, Object object) {
            if ((n5 & 1) != 0) {
                n = capigResourceConfig.maxReplicas;
            }
            if ((n5 & 2) != 0) {
                n2 = capigResourceConfig.minReplicas;
            }
            if ((n5 & 4) != 0) {
                string = capigResourceConfig.cpuLimit;
            }
            if ((n5 & 8) != 0) {
                string2 = capigResourceConfig.memoryLimit;
            }
            if ((n5 & 0x10) != 0) {
                n3 = capigResourceConfig.concurrency;
            }
            if ((n5 & 0x20) != 0) {
                n4 = capigResourceConfig.metricsIngestLambdaMemory;
            }
            return capigResourceConfig.copy(n, n2, string, string2, n3, n4);
        }

        @NotNull
        public String toString() {
            return "CapigResourceConfig(maxReplicas=" + this.maxReplicas + ", minReplicas=" + this.minReplicas + ", cpuLimit=" + this.cpuLimit + ", memoryLimit=" + this.memoryLimit + ", concurrency=" + this.concurrency + ", metricsIngestLambdaMemory=" + this.metricsIngestLambdaMemory + ")";
        }

        public int hashCode() {
            int result = Integer.hashCode(this.maxReplicas);
            result = result * 31 + Integer.hashCode(this.minReplicas);
            result = result * 31 + this.cpuLimit.hashCode();
            result = result * 31 + this.memoryLimit.hashCode();
            result = result * 31 + Integer.hashCode(this.concurrency);
            result = result * 31 + Integer.hashCode(this.metricsIngestLambdaMemory);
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
            if (this.maxReplicas != capigResourceConfig.maxReplicas) {
                return false;
            }
            if (this.minReplicas != capigResourceConfig.minReplicas) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.cpuLimit, (Object)capigResourceConfig.cpuLimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.memoryLimit, (Object)capigResourceConfig.memoryLimit)) {
                return false;
            }
            if (this.concurrency != capigResourceConfig.concurrency) {
                return false;
            }
            return this.metricsIngestLambdaMemory == capigResourceConfig.metricsIngestLambdaMemory;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\b\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager$Companion;", "", "()V", "DataPipelineResourceMap", "", "", "Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager$DataPipelineResourceConfig;", "getDataPipelineResourceMap", "()Ljava/util/Map;", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "qpsResourceMap", "Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager$CapigResourceConfig;", "getQpsResourceMap", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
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
        public final Map<Integer, DataPipelineResourceConfig> getDataPipelineResourceMap() {
            return DataPipelineResourceMap;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\bH\u00c6\u0003J\t\u0010$\u001a\u00020\bH\u00c6\u0003Jm\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001J\t\u0010*\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager$DataPipelineResourceConfig;", "", "maxHubReplicas", "", "minHubReplicas", "maxCapigReplicas", "minCapigReplicas", "capigCPULimit", "", "capigMemoryLimit", "capigConcurrencyLimit", "hubCPULimit", "hubMemoryLimit", "metricsIngestLambdaMemory", "(IIIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getCapigCPULimit", "()Ljava/lang/String;", "getCapigConcurrencyLimit", "()I", "getCapigMemoryLimit", "getHubCPULimit", "getHubMemoryLimit", "getMaxCapigReplicas", "getMaxHubReplicas", "getMetricsIngestLambdaMemory", "getMinCapigReplicas", "getMinHubReplicas", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
    public static final class DataPipelineResourceConfig {
        private final int maxHubReplicas;
        private final int minHubReplicas;
        private final int maxCapigReplicas;
        private final int minCapigReplicas;
        @NotNull
        private final String capigCPULimit;
        @NotNull
        private final String capigMemoryLimit;
        private final int capigConcurrencyLimit;
        @NotNull
        private final String hubCPULimit;
        @NotNull
        private final String hubMemoryLimit;
        private final int metricsIngestLambdaMemory;

        public DataPipelineResourceConfig(int maxHubReplicas, int minHubReplicas, int maxCapigReplicas, int minCapigReplicas, @NotNull String capigCPULimit, @NotNull String capigMemoryLimit, int capigConcurrencyLimit, @NotNull String hubCPULimit, @NotNull String hubMemoryLimit, int metricsIngestLambdaMemory) {
            Intrinsics.checkNotNullParameter((Object)capigCPULimit, (String)"capigCPULimit");
            Intrinsics.checkNotNullParameter((Object)capigMemoryLimit, (String)"capigMemoryLimit");
            Intrinsics.checkNotNullParameter((Object)hubCPULimit, (String)"hubCPULimit");
            Intrinsics.checkNotNullParameter((Object)hubMemoryLimit, (String)"hubMemoryLimit");
            this.maxHubReplicas = maxHubReplicas;
            this.minHubReplicas = minHubReplicas;
            this.maxCapigReplicas = maxCapigReplicas;
            this.minCapigReplicas = minCapigReplicas;
            this.capigCPULimit = capigCPULimit;
            this.capigMemoryLimit = capigMemoryLimit;
            this.capigConcurrencyLimit = capigConcurrencyLimit;
            this.hubCPULimit = hubCPULimit;
            this.hubMemoryLimit = hubMemoryLimit;
            this.metricsIngestLambdaMemory = metricsIngestLambdaMemory;
        }

        public /* synthetic */ DataPipelineResourceConfig(int n, int n2, int n3, int n4, String string, String string2, int n5, String string3, String string4, int n6, int n7, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n7 & 2) != 0) {
                n2 = 1;
            }
            if ((n7 & 8) != 0) {
                n4 = 1;
            }
            if ((n7 & 0x200) != 0) {
                n6 = 256;
            }
            this(n, n2, n3, n4, string, string2, n5, string3, string4, n6);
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

        @NotNull
        public final String getCapigCPULimit() {
            return this.capigCPULimit;
        }

        @NotNull
        public final String getCapigMemoryLimit() {
            return this.capigMemoryLimit;
        }

        public final int getCapigConcurrencyLimit() {
            return this.capigConcurrencyLimit;
        }

        @NotNull
        public final String getHubCPULimit() {
            return this.hubCPULimit;
        }

        @NotNull
        public final String getHubMemoryLimit() {
            return this.hubMemoryLimit;
        }

        public final int getMetricsIngestLambdaMemory() {
            return this.metricsIngestLambdaMemory;
        }

        public final int component1() {
            return this.maxHubReplicas;
        }

        public final int component2() {
            return this.minHubReplicas;
        }

        public final int component3() {
            return this.maxCapigReplicas;
        }

        public final int component4() {
            return this.minCapigReplicas;
        }

        @NotNull
        public final String component5() {
            return this.capigCPULimit;
        }

        @NotNull
        public final String component6() {
            return this.capigMemoryLimit;
        }

        public final int component7() {
            return this.capigConcurrencyLimit;
        }

        @NotNull
        public final String component8() {
            return this.hubCPULimit;
        }

        @NotNull
        public final String component9() {
            return this.hubMemoryLimit;
        }

        public final int component10() {
            return this.metricsIngestLambdaMemory;
        }

        @NotNull
        public final DataPipelineResourceConfig copy(int maxHubReplicas, int minHubReplicas, int maxCapigReplicas, int minCapigReplicas, @NotNull String capigCPULimit, @NotNull String capigMemoryLimit, int capigConcurrencyLimit, @NotNull String hubCPULimit, @NotNull String hubMemoryLimit, int metricsIngestLambdaMemory) {
            Intrinsics.checkNotNullParameter((Object)capigCPULimit, (String)"capigCPULimit");
            Intrinsics.checkNotNullParameter((Object)capigMemoryLimit, (String)"capigMemoryLimit");
            Intrinsics.checkNotNullParameter((Object)hubCPULimit, (String)"hubCPULimit");
            Intrinsics.checkNotNullParameter((Object)hubMemoryLimit, (String)"hubMemoryLimit");
            return new DataPipelineResourceConfig(maxHubReplicas, minHubReplicas, maxCapigReplicas, minCapigReplicas, capigCPULimit, capigMemoryLimit, capigConcurrencyLimit, hubCPULimit, hubMemoryLimit, metricsIngestLambdaMemory);
        }

        public static /* synthetic */ DataPipelineResourceConfig copy$default(DataPipelineResourceConfig dataPipelineResourceConfig, int n, int n2, int n3, int n4, String string, String string2, int n5, String string3, String string4, int n6, int n7, Object object) {
            if ((n7 & 1) != 0) {
                n = dataPipelineResourceConfig.maxHubReplicas;
            }
            if ((n7 & 2) != 0) {
                n2 = dataPipelineResourceConfig.minHubReplicas;
            }
            if ((n7 & 4) != 0) {
                n3 = dataPipelineResourceConfig.maxCapigReplicas;
            }
            if ((n7 & 8) != 0) {
                n4 = dataPipelineResourceConfig.minCapigReplicas;
            }
            if ((n7 & 0x10) != 0) {
                string = dataPipelineResourceConfig.capigCPULimit;
            }
            if ((n7 & 0x20) != 0) {
                string2 = dataPipelineResourceConfig.capigMemoryLimit;
            }
            if ((n7 & 0x40) != 0) {
                n5 = dataPipelineResourceConfig.capigConcurrencyLimit;
            }
            if ((n7 & 0x80) != 0) {
                string3 = dataPipelineResourceConfig.hubCPULimit;
            }
            if ((n7 & 0x100) != 0) {
                string4 = dataPipelineResourceConfig.hubMemoryLimit;
            }
            if ((n7 & 0x200) != 0) {
                n6 = dataPipelineResourceConfig.metricsIngestLambdaMemory;
            }
            return dataPipelineResourceConfig.copy(n, n2, n3, n4, string, string2, n5, string3, string4, n6);
        }

        @NotNull
        public String toString() {
            return "DataPipelineResourceConfig(maxHubReplicas=" + this.maxHubReplicas + ", minHubReplicas=" + this.minHubReplicas + ", maxCapigReplicas=" + this.maxCapigReplicas + ", minCapigReplicas=" + this.minCapigReplicas + ", capigCPULimit=" + this.capigCPULimit + ", capigMemoryLimit=" + this.capigMemoryLimit + ", capigConcurrencyLimit=" + this.capigConcurrencyLimit + ", hubCPULimit=" + this.hubCPULimit + ", hubMemoryLimit=" + this.hubMemoryLimit + ", metricsIngestLambdaMemory=" + this.metricsIngestLambdaMemory + ")";
        }

        public int hashCode() {
            int result = Integer.hashCode(this.maxHubReplicas);
            result = result * 31 + Integer.hashCode(this.minHubReplicas);
            result = result * 31 + Integer.hashCode(this.maxCapigReplicas);
            result = result * 31 + Integer.hashCode(this.minCapigReplicas);
            result = result * 31 + this.capigCPULimit.hashCode();
            result = result * 31 + this.capigMemoryLimit.hashCode();
            result = result * 31 + Integer.hashCode(this.capigConcurrencyLimit);
            result = result * 31 + this.hubCPULimit.hashCode();
            result = result * 31 + this.hubMemoryLimit.hashCode();
            result = result * 31 + Integer.hashCode(this.metricsIngestLambdaMemory);
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataPipelineResourceConfig)) {
                return false;
            }
            DataPipelineResourceConfig dataPipelineResourceConfig = (DataPipelineResourceConfig)other;
            if (this.maxHubReplicas != dataPipelineResourceConfig.maxHubReplicas) {
                return false;
            }
            if (this.minHubReplicas != dataPipelineResourceConfig.minHubReplicas) {
                return false;
            }
            if (this.maxCapigReplicas != dataPipelineResourceConfig.maxCapigReplicas) {
                return false;
            }
            if (this.minCapigReplicas != dataPipelineResourceConfig.minCapigReplicas) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.capigCPULimit, (Object)dataPipelineResourceConfig.capigCPULimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.capigMemoryLimit, (Object)dataPipelineResourceConfig.capigMemoryLimit)) {
                return false;
            }
            if (this.capigConcurrencyLimit != dataPipelineResourceConfig.capigConcurrencyLimit) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.hubCPULimit, (Object)dataPipelineResourceConfig.hubCPULimit)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.hubMemoryLimit, (Object)dataPipelineResourceConfig.hubMemoryLimit)) {
                return false;
            }
            return this.metricsIngestLambdaMemory == dataPipelineResourceConfig.metricsIngestLambdaMemory;
        }
    }
}

