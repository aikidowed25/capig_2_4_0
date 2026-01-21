/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns
 *  com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.pipelinehealth;

import com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns;
import com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl;
import com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\bH\u0002J\u001e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/config/access/pipelinehealth/PipelineHealthMetricsDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/pipelinehealth/PipelineHealthMetricsDbDao;", "accessPatterns", "Lcom/facebook/business/cloudbridge/config/access/PipelineHealthMetricsAccessPatterns;", "clock", "Ljava/time/Clock;", "(Lcom/facebook/business/cloudbridge/config/access/PipelineHealthMetricsAccessPatterns;Ljava/time/Clock;)V", "deleteOldMetrics", "", "pipelineId", "", "days", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTodayMetrics", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryLatestMetrics", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineHealthMetricsConfig;", "queryMetricsLookback", "", "startDaysAgoSeconds", "", "upsertMetrics", "todayMetrics", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineHealthMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class PipelineHealthMetricsDaoImpl
implements PipelineHealthMetricsDbDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PipelineHealthMetricsAccessPatterns accessPatterns;
    @NotNull
    private final Clock clock;
    private static final long HOURS_IN_DAY = 24L;
    private static final long SECONDS_IN_DAY = 86400L;

    @Inject
    public PipelineHealthMetricsDaoImpl(@NotNull PipelineHealthMetricsAccessPatterns accessPatterns, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)accessPatterns, (String)"accessPatterns");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this.accessPatterns = accessPatterns;
        this.clock = clock;
    }

    public /* synthetic */ PipelineHealthMetricsDaoImpl(PipelineHealthMetricsAccessPatterns pipelineHealthMetricsAccessPatterns, Clock clock, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            Clock clock2 = Clock.systemUTC();
            Intrinsics.checkNotNullExpressionValue((Object)clock2, (String)"systemUTC(...)");
            clock = clock2;
        }
        this(pipelineHealthMetricsAccessPatterns, clock);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object upsertMetrics(@NotNull String var1_1, @NotNull PipelineHealthMetricsConfig var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof upsertMetrics.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.upsertMetrics(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (todayMetrics.getTimestamp() > Instant.now(this.clock).getEpochSecond()) {
                    throw new IllegalArgumentException("Timestamp is in the future");
                }
                if (todayMetrics.getTimestamp() < this.startDaysAgoSeconds(0)) {
                    throw new IllegalArgumentException("Timestamp is not from the current day");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = todayMetrics;
                $continuation.label = 1;
                v0 = this.deleteTodayMetrics((String)pipelineId, (Continuation<? super Unit>)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl28
            }
            case 1: {
                todayMetrics = (PipelineHealthMetricsConfig)$continuation.L$1;
                this = (PipelineHealthMetricsDaoImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                this.accessPatterns.putPipelineHealthMetrics(todayMetrics);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object queryLatestMetrics(@NotNull String pipelineId, @NotNull Continuation<? super PipelineHealthMetricsConfig> $completion) {
        return this.accessPatterns.getLatestPipelineHealthMetrics(pipelineId, true);
    }

    @Nullable
    public Object queryMetricsLookback(@NotNull String pipelineId, int days, @NotNull Continuation<? super List<PipelineHealthMetricsConfig>> $completion) {
        long lookBackSeconds = Instant.now(this.clock).getEpochSecond() - this.startDaysAgoSeconds(days);
        List metrics = this.accessPatterns.getPipelineHealthMetricsWithLookBack(pipelineId, lookBackSeconds, false);
        return metrics;
    }

    @Nullable
    public Object deleteTodayMetrics(@NotNull String pipelineId, @NotNull Continuation<? super Unit> $completion) {
        this.accessPatterns.deletePipelineHealthMetricsNewerThan(pipelineId, this.startDaysAgoSeconds(0));
        return Unit.INSTANCE;
    }

    @Nullable
    public Object deleteOldMetrics(@NotNull String pipelineId, int days, @NotNull Continuation<? super Integer> $completion) {
        if (days < 0) {
            return Boxing.boxInt((int)0);
        }
        return Boxing.boxInt((int)this.accessPatterns.deletePipelineHealthMetricsOlderThan(pipelineId, this.startDaysAgoSeconds(days)));
    }

    private final long startDaysAgoSeconds(int days) {
        LocalDate date = LocalDate.now(this.clock).minus(days, ChronoUnit.DAYS);
        return date.atStartOfDay(this.clock.getZone()).toEpochSecond();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/config/access/pipelinehealth/PipelineHealthMetricsDaoImpl$Companion;", "", "()V", "HOURS_IN_DAY", "", "SECONDS_IN_DAY", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

