/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage;
import com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits.DataPipelineBasedAutoscaleLimitsDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00172\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001:\u0001\u0017B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ!\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/DataPipelineBasedAutoscaleLimitsDTO;", "autoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "partnerUsageDbDao", "Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getAutoscaleDataPipelinesLimits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendedLimit", "", "tenantCount", "supportDataPipelineLimits", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataPipelineBasedAutoscaleLimitsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataPipelineBasedAutoscaleLimitsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,83:1\n1334#2,2:84\n*S KotlinDebug\n*F\n+ 1 DataPipelineBasedAutoscaleLimitsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery\n*L\n71#1:84,2\n*E\n"})
public class DataPipelineBasedAutoscaleLimitsQuery
implements DataFetcher<CompletionStage<DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AutoscaleManager autoscaleManager;
    @NotNull
    private final PartnerUsageDbDao partnerUsageDbDao;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DataPipelineBasedAutoscaleLimitsQuery(@NotNull AutoscaleManager autoscaleManager, @NotNull PartnerUsageDbDao partnerUsageDbDao, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)autoscaleManager, (String)"autoscaleManager");
        Intrinsics.checkNotNullParameter((Object)partnerUsageDbDao, (String)"partnerUsageDbDao");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.autoscaleManager = autoscaleManager;
        this.partnerUsageDbDao = partnerUsageDbDao;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>, Object>(this, null){
            int label;
            final /* synthetic */ DataPipelineBasedAutoscaleLimitsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = DataPipelineBasedAutoscaleLimitsQuery.access$getAutoscaleDataPipelinesLimits(this.this$0, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAutoscaleDataPipelinesLimits(Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>> $completion) {
        if (!($completion instanceof getAutoscaleDataPipelinesLimits.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ DataPipelineBasedAutoscaleLimitsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataPipelineBasedAutoscaleLimitsQuery.access$getAutoscaleDataPipelinesLimits(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                errors = new ArrayList<E>();
                if (this.autoscaleManager.getDataPipelineBasedAutoscale() == null) {
                    errors.add(new NotSupportedSGException("The current cluster doesn't support tenant based scaling", null, 2, null));
                    v0 = DataFetcherResult.newResult().data(null).errors(errors).build();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"build(...)");
                    return v0;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.label = 1;
                v1 = this.partnerUsageDbDao.get("capig-partner-id", (Continuation)$continuation);
                if (v1 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl31
            }
            case 1: {
                errors = (List)$continuation.L$1;
                this = (DataPipelineBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                v2 = (PartnerUsage)v1;
                v3 = v2 != null ? v2.getTotalPipelineCount() : null;
                dataPipelineCount = v3 == null ? 0 : v3;
                v4 = this.autoscaleManager.getDataPipelineBasedAutoscale();
                Intrinsics.checkNotNull((Object)v4);
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.I$0 = dataPipelineCount;
                $continuation.label = 2;
                v5 = v4.getDataPipelineLimit((Continuation)$continuation);
                if (v5 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl50
            }
            case 2: {
                dataPipelineCount = $continuation.I$0;
                errors = (List)$continuation.L$1;
                this = (DataPipelineBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl50:
                // 2 sources

                currentLimit = ((Number)v5).intValue();
                v6 = this.autoscaleManager.getDataPipelineBasedAutoscale();
                Intrinsics.checkNotNull((Object)v6);
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.I$0 = dataPipelineCount;
                $continuation.I$1 = currentLimit;
                $continuation.label = 3;
                v7 = v6.getSupportedDataPipelineLimits((Continuation)$continuation);
                if (v7 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl69
            }
            case 3: {
                currentLimit = $continuation.I$1;
                dataPipelineCount = $continuation.I$0;
                errors = (List)$continuation.L$1;
                this = (DataPipelineBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl69:
                // 2 sources

                supportDataPipelineLimits = (int[])v7;
                recommendedLimit = dataPipelineCount > currentLimit ? Boxing.boxInt((int)this.getRecommendedLimit(dataPipelineCount, supportDataPipelineLimits)) : null;
                result = new DataPipelineBasedAutoscaleLimitsDTO("gkeAutoscaleDataPipelineLimits", Boxing.boxInt((int)currentLimit), supportDataPipelineLimits, Boxing.boxInt((int)dataPipelineCount), recommendedLimit);
                v8 = DataFetcherResult.newResult().data((Object)result).errors(errors).build();
                Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"build(...)");
                return v8;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final int getRecommendedLimit(int tenantCount, int[] supportDataPipelineLimits) {
        Integer n;
        block1: {
            ArraysKt.sort((int[])supportDataPipelineLimits);
            int[] $this$firstOrNull$iv = supportDataPipelineLimits;
            boolean $i$f$firstOrNull = false;
            int n2 = $this$firstOrNull$iv.length;
            for (int i = 0; i < n2; ++i) {
                int element$iv;
                int limit = element$iv = $this$firstOrNull$iv[i];
                boolean bl = false;
                if (!(limit > tenantCount)) continue;
                n = element$iv;
                break block1;
            }
            n = null;
        }
        return n != null ? n : ArraysKt.last((int[])supportDataPipelineLimits);
    }

    @NotNull
    public CompletionStage<DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getAutoscaleDataPipelinesLimits(DataPipelineBasedAutoscaleLimitsQuery $this, Continuation $completion) {
        return $this.getAutoscaleDataPipelinesLimits((Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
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

