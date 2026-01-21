/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.SchedulerTriggerHandler
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.scheduler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.SchedulerTriggerHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0094@\u00a2\u0006\u0002\u0010\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/scheduler/CapigSchedulerTriggerHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "schedulerTriggerHandler", "Lcom/facebook/business/cloudbridge/SchedulerTriggerHandler;", "schedulerTasks", "", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTask;", "(Lcom/facebook/business/cloudbridge/SchedulerTriggerHandler;Ljava/util/List;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapigSchedulerTriggerHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final SchedulerTriggerHandler schedulerTriggerHandler;
    @NotNull
    private final List<SchedulerTask> schedulerTasks;

    @Inject
    public CapigSchedulerTriggerHandler(@NotNull SchedulerTriggerHandler schedulerTriggerHandler, @Named(value="scheduler task list") @NotNull List<SchedulerTask> schedulerTasks) {
        Intrinsics.checkNotNullParameter((Object)schedulerTriggerHandler, (String)"schedulerTriggerHandler");
        Intrinsics.checkNotNullParameter(schedulerTasks, (String)"schedulerTasks");
        this.schedulerTriggerHandler = schedulerTriggerHandler;
        this.schedulerTasks = schedulerTasks;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigSchedulerTriggerHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                body = ctx.body().asString();
                var5_7 = body;
                bodyAsJson = (var5_7 == null || StringsKt.isBlank((CharSequence)var5_7) != false) != false ? new JsonObject() : new JsonObject(body);
                offsetTime = bodyAsJson.getInteger("offset_time", Boxing.boxInt((int)0));
                Intrinsics.checkNotNull((Object)offsetTime);
                $continuation.L$0 = ctx;
                $continuation.label = 1;
                v0 = this.schedulerTriggerHandler.triggerTask(BuiltinSolution.CAPIG, this.schedulerTasks, offsetTime.intValue(), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                ctx.response().end();
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

