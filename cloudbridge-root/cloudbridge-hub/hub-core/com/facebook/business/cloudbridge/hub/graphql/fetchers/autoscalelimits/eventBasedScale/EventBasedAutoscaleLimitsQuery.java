/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException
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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException;
import com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits.EventBasedAutoscaleLimitsDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.time.Duration;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00182\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001:\u0001\u0018B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ!\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EventBasedAutoscaleLimitsDTO;", "autoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "qpsService", "Lcom/facebook/business/cloudbridge/autoscale/QPSService;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;Lcom/facebook/business/cloudbridge/autoscale/QPSService;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getAutoscaleLimits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendedLimit", "", "currentQPS", "", "rateLimits", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventBasedAutoscaleLimitsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventBasedAutoscaleLimitsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,81:1\n1334#2,2:82\n*S KotlinDebug\n*F\n+ 1 EventBasedAutoscaleLimitsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery\n*L\n69#1:82,2\n*E\n"})
public class EventBasedAutoscaleLimitsQuery
implements DataFetcher<CompletionStage<DataFetcherResult<EventBasedAutoscaleLimitsDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AutoscaleManager autoscaleManager;
    @NotNull
    private final QPSService qpsService;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<EventBasedAutoscaleLimitsDTO>>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public EventBasedAutoscaleLimitsQuery(@NotNull AutoscaleManager autoscaleManager, @NotNull QPSService qpsService, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)autoscaleManager, (String)"autoscaleManager");
        Intrinsics.checkNotNullParameter((Object)qpsService, (String)"qpsService");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.autoscaleManager = autoscaleManager;
        this.qpsService = qpsService;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>>, Object>(this, null){
            int label;
            final /* synthetic */ EventBasedAutoscaleLimitsQuery this$0;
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
                        Object object3 = EventBasedAutoscaleLimitsQuery.access$getAutoscaleLimits(this.this$0, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAutoscaleLimits(Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>> $completion) {
        if (!($completion instanceof getAutoscaleLimits.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                float F$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ EventBasedAutoscaleLimitsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EventBasedAutoscaleLimitsQuery.access$getAutoscaleLimits(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                errors = new ArrayList<E>();
                if (this.autoscaleManager.getRateBasedAutoscale() == null) {
                    errors.add(new NotSupportedSGException("The current cluster doesn't support event based scaling", null, 2, null));
                    v0 = DataFetcherResult.newResult().data(null).errors(errors).build();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"build(...)");
                    return v0;
                }
                v1 = Duration.ofDays(7L);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"ofDays(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.label = 1;
                v2 = this.qpsService.getPeakEventQPS(v1, (Continuation)$continuation);
                if (v2 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl33
            }
            case 1: {
                errors = (List)$continuation.L$1;
                this = (EventBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl33:
                // 2 sources

                currentQPS = ((Number)v2).floatValue();
                v3 = this.autoscaleManager.getRateBasedAutoscale();
                Intrinsics.checkNotNull((Object)v3);
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.F$0 = currentQPS;
                $continuation.label = 2;
                v4 = v3.getRateLimit((Continuation)$continuation);
                if (v4 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl50
            }
            case 2: {
                currentQPS = $continuation.F$0;
                errors = (List)$continuation.L$1;
                this = (EventBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl50:
                // 2 sources

                currentLimit = ((Number)v4).intValue();
                v5 = this.autoscaleManager.getRateBasedAutoscale();
                Intrinsics.checkNotNull((Object)v5);
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.F$0 = currentQPS;
                $continuation.I$0 = currentLimit;
                $continuation.label = 3;
                v6 = v5.getSupportedRateLimits((Continuation)$continuation);
                if (v6 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl69
            }
            case 3: {
                currentLimit = $continuation.I$0;
                currentQPS = $continuation.F$0;
                errors = (List)$continuation.L$1;
                this = (EventBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl69:
                // 2 sources

                rateLimits = (int[])v6;
                recommendedLimit = (double)currentQPS * 1.5 > (double)currentLimit ? Boxing.boxInt((int)this.getRecommendedLimit(currentQPS, rateLimits)) : null;
                result = new EventBasedAutoscaleLimitsDTO("eventBasedAutoscaleLimits", Boxing.boxInt((int)currentLimit), rateLimits, Boxing.boxFloat((float)currentQPS), recommendedLimit);
                v7 = DataFetcherResult.newResult().data((Object)result).errors(errors).build();
                Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"build(...)");
                return v7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final int getRecommendedLimit(float currentQPS, int[] rateLimits) {
        Integer n;
        block1: {
            ArraysKt.sort((int[])rateLimits);
            int[] $this$firstOrNull$iv = rateLimits;
            boolean $i$f$firstOrNull = false;
            int n2 = $this$firstOrNull$iv.length;
            for (int i = 0; i < n2; ++i) {
                int element$iv;
                int limit = element$iv = $this$firstOrNull$iv[i];
                boolean bl = false;
                if (!((double)limit > (double)currentQPS * 1.5)) continue;
                n = element$iv;
                break block1;
            }
            n = null;
        }
        return n != null ? n : ArraysKt.last((int[])rateLimits);
    }

    @NotNull
    public CompletionStage<DataFetcherResult<EventBasedAutoscaleLimitsDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getAutoscaleLimits(EventBasedAutoscaleLimitsQuery $this, Continuation $completion) {
        return $this.getAutoscaleLimits((Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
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

