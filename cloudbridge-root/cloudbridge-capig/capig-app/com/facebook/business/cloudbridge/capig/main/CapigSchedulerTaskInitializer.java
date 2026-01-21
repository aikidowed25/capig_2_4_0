/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cronutils.model.field.expression.Every
 *  com.cronutils.model.field.expression.FieldExpression
 *  com.cronutils.model.field.expression.FieldExpressionFactory
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskHelper
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskInitializer
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskInitializer$DefaultImpls
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService
 *  com.meta.business.cloudbridge.util.CronJobHashedHourProvider
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.main;

import com.cronutils.model.field.expression.Every;
import com.cronutils.model.field.expression.FieldExpression;
import com.cronutils.model.field.expression.FieldExpressionFactory;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskHelper;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskInitializer;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService;
import com.meta.business.cloudbridge.util.CronJobHashedHourProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigSchedulerTaskInitializer;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskInitializer;", "cronJobHashedHourProvider", "Lcom/meta/business/cloudbridge/util/CronJobHashedHourProvider;", "(Lcom/meta/business/cloudbridge/util/CronJobHashedHourProvider;)V", "getSchedulerTask", "", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTask;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigSchedulerTaskInitializer
implements SchedulerTaskInitializer {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CronJobHashedHourProvider cronJobHashedHourProvider;
    @NotNull
    private static final BuiltinSolution app = BuiltinSolution.CAPIG;

    @Inject
    public CapigSchedulerTaskInitializer(@NotNull CronJobHashedHourProvider cronJobHashedHourProvider) {
        Intrinsics.checkNotNullParameter((Object)cronJobHashedHourProvider, (String)"cronJobHashedHourProvider");
        this.cronJobHashedHourProvider = cronJobHashedHourProvider;
    }

    @NotNull
    public List<SchedulerTask> getSchedulerTask() {
        Every every = FieldExpressionFactory.every((int)30);
        Intrinsics.checkNotNullExpressionValue((Object)every, (String)"every(...)");
        return CollectionsKt.listOf((Object)new SchedulerTask("CapigProfilerTelemetry", app, "/capig/telemetry/profile/publish/metrics", SchedulerTaskHelper.getCronSchedule$default((SchedulerTaskHelper)SchedulerTaskHelper.INSTANCE, (FieldExpression)((FieldExpression)every), null, null, null, null, (int)30, null), false, false, 48, null));
    }

    @Nullable
    public Object initialize(@NotNull BuiltinSolution app, @NotNull SchedulerTaskService schedulerTaskService, @NotNull Continuation<? super Unit> $completion) {
        return SchedulerTaskInitializer.DefaultImpls.initialize((SchedulerTaskInitializer)this, (BuiltinSolution)app, (SchedulerTaskService)schedulerTaskService, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigSchedulerTaskInitializer$Companion;", "", "()V", "app", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

