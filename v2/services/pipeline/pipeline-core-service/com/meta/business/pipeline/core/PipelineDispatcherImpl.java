/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineStatus
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineStatus;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.pipeline.core.PipelineDispatcherImpl;
import com.meta.business.pipeline.core.PipelineService;
import io.micrometer.core.instrument.Timer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/meta/business/pipeline/core/PipelineDispatcherImpl;", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "pipelineService", "Lcom/meta/business/pipeline/core/PipelineService;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/meta/business/pipeline/core/PipelineService;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "pipelineDispatchTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "dispatch", "", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPipelinesForDataSource", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "tenantId", "", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDispatch", "event", "processPipeline", "pipelineConfig", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineDispatcherImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineDispatcherImpl.kt\ncom/meta/business/pipeline/core/PipelineDispatcherImpl\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n59#2,2:108\n61#2:113\n62#2,2:115\n66#2:118\n55#3,3:110\n59#3:117\n1#4:114\n1#4:121\n1863#5,2:119\n*S KotlinDebug\n*F\n+ 1 PipelineDispatcherImpl.kt\ncom/meta/business/pipeline/core/PipelineDispatcherImpl\n*L\n29#1:108,2\n29#1:113\n29#1:115,2\n29#1:118\n29#1:110,3\n29#1:117\n29#1:114\n45#1:119,2\n*E\n"})
public final class PipelineDispatcherImpl
implements PipelineDispatcher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PipelineService pipelineService;
    @NotNull
    private final PipelineDbDaoCacheWrapper pipelineDbDao;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final CloudbridgeMetricsTracker pipelineDispatchTracker;

    @Inject
    public PipelineDispatcherImpl(@NotNull PipelineService pipelineService, @NotNull PipelineDbDaoCacheWrapper pipelineDbDao, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)pipelineService, (String)"pipelineService");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.pipelineService = pipelineService;
        this.pipelineDbDao = pipelineDbDao;
        this.metrics = metrics;
        this.pipelineDispatchTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"pipeline_dispatch", (boolean)false, (int)2, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object dispatch(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof dispatch.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineDispatcherImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.dispatch(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.pipelineDispatchTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-PipelineDispatcherImpl$dispatch$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.handleDispatch((PipelineDataRequestVO)data, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-PipelineDispatcherImpl$dispatch$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    ** GOTO lbl84
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-PipelineDispatcherImpl$dispatch$2 = false;
        $continuation.label = 2;
        v1 = this.handleDispatch((PipelineDataRequestVO)data, (Continuation<? super Unit>)$continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-PipelineDispatcherImpl$dispatch$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object handleDispatch(PipelineDataRequestVO var1_1, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 9[WHILELOOP]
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
    private final Object fetchPipelinesForDataSource(String var1_1, String var2_2, Continuation<? super List<PipelineConfig>> $completion) {
        if (!($completion instanceof fetchPipelinesForDataSource.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineDispatcherImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineDispatcherImpl.access$fetchPipelinesForDataSource(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (Intrinsics.areEqual((Object)tenantId, (Object)"DefaultSystemTenant")) {
                    return CollectionsKt.listOf((Object)new PipelineConfig("DefaultPrivateCAPIPipelineID", null, null, null, null, null, null, CollectionsKt.listOf((Object)new DestinationConfig("DefaultPrivateCAPIDestinationID", "PRIVATE_META_CONVERSIONS_API", null, 4, null)), null, 382, null));
                }
                var4_7 = this;
                $this$fetchPipelinesForDataSource_u24lambda_u244 = var4_7;
                $i$a$-runCatching-PipelineDispatcherImpl$fetchPipelinesForDataSource$2 = false;
                $continuation.L$0 = tenantId;
                $continuation.L$1 = dataSourceId;
                $continuation.label = 1;
                v0 = $this$fetchPipelinesForDataSource_u24lambda_u244.pipelineDbDao.getPipelinesForDataSource(tenantId, dataSourceId, (Continuation)$continuation);
                ** if (v0 != var10_6) goto lbl26
lbl25:
                // 1 sources

                return var10_6;
lbl26:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                $i$a$-runCatching-PipelineDispatcherImpl$fetchPipelinesForDataSource$2 = false;
                dataSourceId = (String)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl35:
                    // 2 sources

                    var5_8 = Result.constructor-impl((Object)((List)v0));
                }
                catch (Throwable $i$a$-runCatching-PipelineDispatcherImpl$fetchPipelinesForDataSource$2) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-PipelineDispatcherImpl$fetchPipelinesForDataSource$2));
                }
                var4_7 = var5_8;
                v1 = Result.exceptionOrNull-impl((Object)var4_7);
                if (v1 != null) {
                    ex = var5_8 = v1;
                    $i$a$-onFailure-PipelineDispatcherImpl$fetchPipelinesForDataSource$3 = false;
                    PipelineDispatcherImpl.Companion.getLogger().error((Throwable)ex, (Function0)new Function0<Object>(tenantId, dataSourceId){
                        final /* synthetic */ String $tenantId;
                        final /* synthetic */ String $dataSourceId;
                        {
                            this.$tenantId = $tenantId;
                            this.$dataSourceId = $dataSourceId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error fetching pipelines: tenantId=" + this.$tenantId + ", dataSourceId=" + this.$dataSourceId;
                        }
                    });
                }
                if ((v2 = (List)(Result.isFailure-impl((Object)var4_7) != false ? null : var4_7)) == null) {
                    v2 = CollectionsKt.emptyList();
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processPipeline(PipelineDataRequestVO var1_1, PipelineConfig var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processPipeline.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineDispatcherImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineDispatcherImpl.access$processPipeline(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.pipelineDispatchTracker.getMeters().usageCounter().increment();
                if (PipelineStatus.valueOf((String)pipelineConfig.getStatus()) == PipelineStatus.DEACTIVATED) {
                    PipelineDispatcherImpl.Companion.getLogger().debug((Function0)new Function0<Object>(pipelineConfig){
                        final /* synthetic */ PipelineConfig $pipelineConfig;
                        {
                            this.$pipelineConfig = $pipelineConfig;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Pipeline " + this.$pipelineConfig.getId() + " is deactivated, skipping event processing.";
                        }
                    });
                    return Unit.INSTANCE;
                }
                var4_7 = this;
                $this$processPipeline_u24lambda_u246 = (PipelineDispatcherImpl)var4_7;
                $i$a$-runCatching-PipelineDispatcherImpl$processPipeline$3 = false;
                enrichedEvent = PipelineDataRequestVO.copy$default((PipelineDataRequestVO)event, null, null, null, null, null, null, null, (long)0L, null, (PipelineConfig)pipelineConfig, null, null, (int)3583, null);
                $continuation.L$0 = pipelineConfig;
                $continuation.label = 1;
                v0 = $this$processPipeline_u24lambda_u246.pipelineService.emit(enrichedEvent, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var10_6) goto lbl28
lbl27:
                // 1 sources

                return var10_6;
lbl28:
                // 1 sources

                ** GOTO lbl36
            }
            case 1: {
                $i$a$-runCatching-PipelineDispatcherImpl$processPipeline$3 = false;
                pipelineConfig = (PipelineConfig)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl36:
                    // 2 sources

                    var5_8 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-PipelineDispatcherImpl$processPipeline$3) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-PipelineDispatcherImpl$processPipeline$3));
                }
                var4_7 = var5_8;
                v1 = Result.exceptionOrNull-impl((Object)var4_7);
                if (v1 != null) {
                    ex = var5_8 = v1;
                    $i$a$-onFailure-PipelineDispatcherImpl$processPipeline$4 = false;
                    PipelineDispatcherImpl.Companion.getLogger().error((Throwable)ex, (Function0)new Function0<Object>(pipelineConfig){
                        final /* synthetic */ PipelineConfig $pipelineConfig;
                        {
                            this.$pipelineConfig = $pipelineConfig;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error processing pipeline: pipelineId=" + this.$pipelineConfig.getId();
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$handleDispatch(PipelineDispatcherImpl $this, PipelineDataRequestVO event, Continuation $completion) {
        return $this.handleDispatch(event, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$fetchPipelinesForDataSource(PipelineDispatcherImpl $this, String tenantId, String dataSourceId, Continuation $completion) {
        return $this.fetchPipelinesForDataSource(tenantId, dataSourceId, (Continuation<? super List<PipelineConfig>>)$completion);
    }

    public static final /* synthetic */ Object access$processPipeline(PipelineDispatcherImpl $this, PipelineDataRequestVO event, PipelineConfig pipelineConfig, Continuation $completion) {
        return $this.processPipeline(event, pipelineConfig, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/meta/business/pipeline/core/PipelineDispatcherImpl$Companion;", "Lmu/KLogging;", "()V", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
    public static final class Companion
    extends KLogging {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

