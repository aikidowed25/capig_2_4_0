/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandler
 *  com.facebook.business.cloudbridge.jobs.JobExecutionService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.Job
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.jobs;

import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.jobs.JobExecutionService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R<\u0010\t\u001a*\u0012\u0004\u0012\u00020\u000b\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobExecutionService;", "Lcom/facebook/business/cloudbridge/jobs/JobExecutionService;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "fileEventsHandler", "Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler;", "pipelineHealthMetricsService", "Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;", "(Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler;Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;)V", "jobMapping", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "getJobMapping", "()Ljava/util/Map;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigJobExecutionService
extends JobExecutionService {
    @NotNull
    private final FileEventsHandler fileEventsHandler;
    @NotNull
    private final PipelineHealthMetricsService pipelineHealthMetricsService;
    @NotNull
    private final Map<JobName, Function2<String, Continuation<? super Unit>, Object>> jobMapping;

    @Inject
    public CapigJobExecutionService(@NotNull InfraTelemetryPublisher telemetryPublisher, @NotNull FileEventsHandler fileEventsHandler, @NotNull PipelineHealthMetricsService pipelineHealthMetricsService) {
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)fileEventsHandler, (String)"fileEventsHandler");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthMetricsService, (String)"pipelineHealthMetricsService");
        super(telemetryPublisher);
        this.fileEventsHandler = fileEventsHandler;
        this.pipelineHealthMetricsService = pipelineHealthMetricsService;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)JobName.OFFLINE_DATASOURCE, (Object)new Function2<String, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ CapigJobExecutionService this$0;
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
                        FileEventsHandler fileEventsHandler = CapigJobExecutionService.access$getFileEventsHandler$p(this.this$0);
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
                        this.label = 1;
                        Object object3 = fileEventsHandler.handle(string, true).join((Continuation)this);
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

            public final Object invoke(String p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), TuplesKt.to((Object)JobName.PIPELINE_HEALTH_METRICS, (Object)new Function2<String, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ CapigJobExecutionService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        Job job = CapigJobExecutionService.access$getPipelineHealthMetricsService$p(this.this$0).runPipelineHealthMetricsForAll();
                        if (job == null) break;
                        this.label = 1;
                        Object object3 = job.join((Continuation)this);
                        if (object3 == object2) {
                            return object2;
                        }
                        break;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        break;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(String p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        })};
        this.jobMapping = MapsKt.mapOf((Pair[])pairArray);
    }

    @NotNull
    public Map<JobName, Function2<String, Continuation<? super Unit>, Object>> getJobMapping() {
        return this.jobMapping;
    }

    public static final /* synthetic */ FileEventsHandler access$getFileEventsHandler$p(CapigJobExecutionService $this) {
        return $this.fileEventsHandler;
    }

    public static final /* synthetic */ PipelineHealthMetricsService access$getPipelineHealthMetricsService$p(CapigJobExecutionService $this) {
        return $this.pipelineHealthMetricsService;
    }
}

