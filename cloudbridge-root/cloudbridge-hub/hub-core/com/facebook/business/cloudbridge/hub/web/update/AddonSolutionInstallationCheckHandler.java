/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation$RESULT
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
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
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.update;

import com.facebook.business.cloudbridge.hub.web.update.AddonSolutionInstallationCheckHandler;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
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
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0094@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/update/AddonSolutionInstallationCheckHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "solutionsInstallation", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "(Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAddonSolutionInstallationCheckHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddonSolutionInstallationCheckHandler.kt\ncom/facebook/business/cloudbridge/hub/web/update/AddonSolutionInstallationCheckHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1557#2:29\n1628#2,3:30\n*S KotlinDebug\n*F\n+ 1 AddonSolutionInstallationCheckHandler.kt\ncom/facebook/business/cloudbridge/hub/web/update/AddonSolutionInstallationCheckHandler\n*L\n21#1:29\n21#1:30,3\n*E\n"})
public final class AddonSolutionInstallationCheckHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AddonSolutionsInstallation solutionsInstallation;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AddonSolutionInstallationCheckHandler(@NotNull AddonSolutionsInstallation solutionsInstallation) {
        Intrinsics.checkNotNullParameter((Object)solutionsInstallation, (String)"solutionsInstallation");
        super("Scheduler_Task_AddonSolutionInstallationCheck");
        this.solutionsInstallation = solutionsInstallation;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ AddonSolutionInstallationCheckHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.run((Continuation<? super SchedulerTaskResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                AddonSolutionInstallationCheckHandler.logger.info((Function0)run.2.INSTANCE);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.solutionsInstallation.getInstallations((Continuation)$continuation);
                if (v0 == var16_4) {
                    return var16_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (AddonSolutionInstallationCheckHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                solutions = (List)v0;
                $this$map$iv = solutions;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var8_11 = $this$mapTo$iv$iv.iterator();
lbl30:
                // 2 sources

                while (var8_11.hasNext()) {
                    item$iv$iv = var8_11.next();
                    var10_13 = (String)item$iv$iv;
                    var13_16 = destination$iv$iv;
                    $i$a$-map-AddonSolutionInstallationCheckHandler$run$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var8_11;
                    $continuation.L$3 = solutionId;
                    $continuation.L$4 = var13_16;
                    $continuation.label = 2;
                    v1 = this.solutionsInstallation.getInstallationResult(solutionId, (Continuation)$continuation);
                    if (v1 == var16_4) {
                        return var16_4;
                    }
                    ** GOTO lbl57
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AddonSolutionInstallationCheckHandler$run$3 = false;
                var13_16 = (Collection)$continuation.L$4;
                solutionId = (String)$continuation.L$3;
                var8_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (AddonSolutionInstallationCheckHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                result = (AddonSolutionsInstallation.RESULT)v1;
                AddonSolutionInstallationCheckHandler.logger.info((Function0)new Function0<Object>(solutionId, result){
                    final /* synthetic */ String $solutionId;
                    final /* synthetic */ AddonSolutionsInstallation.RESULT $result;
                    {
                        this.$solutionId = $solutionId;
                        this.$result = $result;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Addon solution " + this.$solutionId + ", installation result: " + this.$result;
                    }
                });
                var13_16.add(Unit.INSTANCE);
                ** GOTO lbl30
            }
        }
        (List)destination$iv$iv;
        return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/update/AddonSolutionInstallationCheckHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

