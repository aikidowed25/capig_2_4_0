/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService$DefaultImpls
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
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
package com.facebook.business.cloudbridge.capig.controlplane.web.audience;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "service", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCustomAudienceHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudienceHandler.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1863#2,2:36\n*S KotlinDebug\n*F\n+ 1 CustomAudienceHandler.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceHandler\n*L\n30#1:36,2\n*E\n"})
public final class CustomAudienceHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceConsumerService service;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CustomAudienceHandler(@NotNull AudienceConsumerService service, @NotNull TenantDbDao tenantDbDao, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)service, (String)"service");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        super("Scheduler_Task_CustomAudience");
        this.service = service;
        this.tenantDbDao = tenantDbDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CustomAudienceHandler this$0;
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
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                CustomAudienceHandler.logger.info((Function0)run.2.INSTANCE);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isAudiencesEnabled((Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (CustomAudienceHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) break;
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getAllTenantIds((Continuation)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                this = (CustomAudienceHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                tenantIds = (List)v1;
                $this$forEach$iv = tenantIds;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl38:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    tenantId = (String)element$iv;
                    $i$a$-forEach-CustomAudienceHandler$run$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.label = 3;
                    v2 = AudienceConsumerService.DefaultImpls.triggerConsumerJob$default((AudienceConsumerService)this.service, (String)tenantId, null, null, (Continuation)$continuation, (int)6, null);
                    if (v2 != var11_4) continue;
                    return var11_4;
                }
                break;
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-CustomAudienceHandler$run$3 = false;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (CustomAudienceHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                ** GOTO lbl38
            }
        }
        return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

