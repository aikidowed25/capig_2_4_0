/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale$Result
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException
 *  graphql.execution.DataFetcherResult
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.dataPipelineBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException;
import com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits.DataPipelineBasedAutoscaleLimitsDTO;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsMutator;
import graphql.execution.DataFetcherResult;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsMutator;", "", "autoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "(Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;)V", "updateAutoscaleDataPipelinesLimits", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/DataPipelineBasedAutoscaleLimitsDTO;", "numberOfDataPipeline", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataPipelineBasedAutoscaleLimitsMutator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataPipelineBasedAutoscaleLimitsMutator.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsMutator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1557#2:67\n1628#2,3:68\n*S KotlinDebug\n*F\n+ 1 DataPipelineBasedAutoscaleLimitsMutator.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsMutator\n*L\n61#1:67\n61#1:68,3\n*E\n"})
public final class DataPipelineBasedAutoscaleLimitsMutator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AutoscaleManager autoscaleManager;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DataPipelineBasedAutoscaleLimitsMutator(@NotNull AutoscaleManager autoscaleManager) {
        Intrinsics.checkNotNullParameter((Object)autoscaleManager, (String)"autoscaleManager");
        this.autoscaleManager = autoscaleManager;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateAutoscaleDataPipelinesLimits(int var1_1, @NotNull Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>> $completion) {
        block11: {
            if (!($completion instanceof updateAutoscaleDataPipelinesLimits.1)) ** GOTO lbl-1000
            var21_3 = $completion;
            if ((var21_3.label & -2147483648) != 0) {
                var21_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    int I$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ DataPipelineBasedAutoscaleLimitsMutator this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.updateAutoscaleDataPipelinesLimits(0, (Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var27_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    errors = new ArrayList<E>();
                    if (this.autoscaleManager.getDataPipelineBasedAutoscale() == null) {
                        errors.add(new NotSupportedSGException("The current cluster doesn't support data pipeline based scaling>", null, 2, null));
                        v0 = DataFetcherResult.newResult().data(null).errors(errors).build();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"build(...)");
                        return v0;
                    }
                    DataPipelineBasedAutoscaleLimitsMutator.logger.info((Function0)new Function0<Object>(numberOfDataPipeline){
                        final /* synthetic */ int $numberOfDataPipeline;
                        {
                            this.$numberOfDataPipeline = $numberOfDataPipeline;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Setting the maximum DataPipeline number the system can support to " + this.$numberOfDataPipeline;
                        }
                    });
                    v1 = this.autoscaleManager.getDataPipelineBasedAutoscale();
                    Intrinsics.checkNotNull((Object)v1);
                    $continuation.L$0 = this;
                    $continuation.I$0 = numberOfDataPipeline;
                    $continuation.label = 1;
                    v2 = v1.setDataPipelineLimit(numberOfDataPipeline, (Continuation)$continuation);
                    if (v2 == var27_5) {
                        return var27_5;
                    }
                    ** GOTO lbl34
                }
                case 1: {
                    numberOfDataPipeline = $continuation.I$0;
                    this = (DataPipelineBasedAutoscaleLimitsMutator)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl34:
                    // 2 sources

                    if (!(result = (DataPipelineBasedAutoscale.Result)v2).getStatus()) break;
                    var18_8 = Boxing.boxInt((int)numberOfDataPipeline);
                    var17_9 = "gkeAutoscaleDataPipelineLimits";
                    v3 = this.autoscaleManager.getDataPipelineBasedAutoscale();
                    Intrinsics.checkNotNull((Object)v3);
                    $continuation.L$0 = var17_9;
                    $continuation.L$1 = var18_8;
                    $continuation.label = 2;
                    v4 = v3.getSupportedDataPipelineLimits((Continuation)$continuation);
                    if (v4 == var27_5) {
                        return var27_5;
                    }
                    ** GOTO lbl51
                }
                case 2: {
                    var18_8 = (Integer)$continuation.L$1;
                    var17_9 = (String)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl51:
                    // 2 sources

                    var19_10 = v4;
                    var22_11 = null;
                    var23_12 = null;
                    var24_13 = (int[])var19_10;
                    var25_14 = var18_8;
                    var26_15 = var17_9;
                    data = new DataPipelineBasedAutoscaleLimitsDTO(var26_15, var25_14, var24_13, var23_12, var22_11);
                    var5_18 = DataFetcherResult.newResult().data((Object)data).errors(CollectionsKt.emptyList()).build();
                    Intrinsics.checkNotNull((Object)var5_18);
                    v5 = var5_18;
                    break block11;
                }
            }
            data = result.getErrors();
            var15_20 = DataFetcherResult.newResult().data(null);
            $i$f$map = false;
            var8_22 = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                var13_27 = (String)item$iv$iv;
                var16_29 = destination$iv$iv;
                $i$a$-map-DataPipelineBasedAutoscaleLimitsMutator$updateAutoscaleDataPipelinesLimits$3 = false;
                var16_29.add(new InternalServerSGException((String)it, null, 2, null));
            }
            var5_19 = var15_20.errors((List)destination$iv$iv).build();
            Intrinsics.checkNotNull((Object)var5_19);
            v5 = var5_19;
        }
        return v5;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsMutator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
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

