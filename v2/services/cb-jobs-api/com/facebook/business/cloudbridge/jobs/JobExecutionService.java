/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.TimeoutKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.jobs.JobExecutionService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.time.Clock;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tR:\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0006X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/jobs/JobExecutionService;", "", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "jobMapping", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "getJobMapping", "()Ljava/util/Map;", "executeJob", "jobNameString", "jobDurationMaxMinutes", "", "jobParamsJsonString", "Companion", "signals.cloudbridge.v2.services.cb-jobs-api.jar-java17"})
public abstract class JobExecutionService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final InfraTelemetryPublisher telemetryPublisher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public JobExecutionService(@NotNull InfraTelemetryPublisher telemetryPublisher) {
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        this.telemetryPublisher = telemetryPublisher;
    }

    @NotNull
    public abstract Map<JobName, Function2<String, Continuation<? super Unit>, Object>> getJobMapping();

    public final void executeJob(@Nullable String jobNameString, long jobDurationMaxMinutes, @NotNull String jobParamsJsonString) {
        Intrinsics.checkNotNullParameter((Object)jobParamsJsonString, (String)"jobParamsJsonString");
        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(jobNameString, this, jobDurationMaxMinutes, jobParamsJsonString, null){
            Object L$0;
            int label;
            final /* synthetic */ String $jobNameString;
            final /* synthetic */ JobExecutionService this$0;
            final /* synthetic */ long $jobDurationMaxMinutes;
            final /* synthetic */ String $jobParamsJsonString;
            {
                this.$jobNameString = $jobNameString;
                this.this$0 = $receiver;
                this.$jobDurationMaxMinutes = $jobDurationMaxMinutes;
                this.$jobParamsJsonString = $jobParamsJsonString;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var2_3 = this.$jobNameString;
                        var3_5 = this.this$0;
                        var4_6 = this.$jobDurationMaxMinutes;
                        var6_8 = this.$jobParamsJsonString;
                        $i$a$-runCatching-JobExecutionService$executeJob$1$1 = false;
                        JobExecutionService.access$getLogger$cp().debug("Executing job: " + (String)var2_3);
                        v0 = var2_3;
                        if (v0 == null) ** GOTO lbl22
                        it = v0;
                        $i$a$-let-JobExecutionService$executeJob$1$1$jobName$1 = false;
                        v1 = JobName.Companion.from((String)it);
                        v0 = v1;
                        if (v1 != null) ** GOTO lbl23
lbl22:
                        // 2 sources

                        throw new IllegalArgumentException("Aborting job run as valid job name is not provided");
lbl23:
                        // 1 sources

                        jobName = v0;
                        if (!var3_5.getJobMapping().containsKey(jobName)) {
                            throw new IllegalArgumentException("Job execution method not defined in job mapping for " + (String)var2_3);
                        }
                        method = var3_5.getJobMapping().get(jobName);
                        this.label = 1;
                        v2 = TimeoutKt.withTimeout-KLykuaI((long)DurationKt.toDuration((long)var4_6, (DurationUnit)DurationUnit.MINUTES), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(method, var6_8, null){
                            int label;
                            final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $method;
                            final /* synthetic */ String $jobParamsJsonString;
                            {
                                this.$method = $method;
                                this.$jobParamsJsonString = $jobParamsJsonString;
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
                                        Function2<String, Continuation<? super Unit>, Object> function2 = this.$method;
                                        Intrinsics.checkNotNull(function2);
                                        this.label = 1;
                                        Object object3 = function2.invoke((Object)this.$jobParamsJsonString, (Object)((Object)this));
                                        if (object3 != object2) return Unit.INSTANCE;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)this);
                        ** if (v2 != var13_2) goto lbl31
lbl30:
                        // 1 sources

                        return var13_2;
lbl31:
                        // 1 sources

                        ** GOTO lbl38
                    }
                    case 1: {
                        $i$a$-runCatching-JobExecutionService$executeJob$1$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl38:
                            // 2 sources

                            $i$a$-runCatching-JobExecutionService$executeJob$1$1 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable var8_17) {
                            $i$a$-runCatching-JobExecutionService$executeJob$1$1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var8_17));
                        }
                        var2_3 = $i$a$-runCatching-JobExecutionService$executeJob$1$1;
                        var3_5 = this.this$0;
                        var4_7 = this.$jobNameString;
                        v3 = Result.exceptionOrNull-impl((Object)var2_3);
                        if (v3 == null) break;
                        ex = var5_19 = v3;
                        $i$a$-onFailure-JobExecutionService$executeJob$1$2 = false;
                        JobExecutionService.access$getLogger$cp().error(ex, (Function0)new Function0<Object>(var4_7){
                            final /* synthetic */ String $jobNameString;
                            {
                                this.$jobNameString = $jobNameString;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to execute job " + this.$jobNameString;
                            }
                        });
                        sessionId = String.valueOf(Clock.systemUTC().millis());
                        this.L$0 = var2_3;
                        this.label = 2;
                        v4 = JobExecutionService.access$getTelemetryPublisher$p(var3_5).log(new InfraEvent(sessionId, "JobExecution:" + var4_7, "failed", "Error message: " + ex.getMessage()), (Continuation)this);
                        if (v4 == var13_2) {
                            return var13_2;
                        }
                        break;
                    }
                    case 2: {
                        $i$a$-onFailure-JobExecutionService$executeJob$1$2 = false;
                        var2_4 = this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
                        break;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getTelemetryPublisher$p(JobExecutionService $this) {
        return $this.telemetryPublisher;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/jobs/JobExecutionService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.cb-jobs-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

