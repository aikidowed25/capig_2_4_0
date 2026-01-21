/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationConfig
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationResult
 *  com.facebook.business.cloudbridge.cdn.CDNService
 *  com.facebook.business.cloudbridge.commons.update.RolloutConfigResponse
 *  com.facebook.business.cloudbridge.commons.update.UpdateChecker
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.DelayKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CDNInvalidationConfig;
import com.facebook.business.cloudbridge.cdn.CDNInvalidationResult;
import com.facebook.business.cloudbridge.cdn.CDNService;
import com.facebook.business.cloudbridge.cdn.IndependentPixelVersionUpdateHandler;
import com.facebook.business.cloudbridge.commons.update.RolloutConfigResponse;
import com.facebook.business.cloudbridge.commons.update.UpdateChecker;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/cdn/IndependentPixelVersionUpdateHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "cdnService", "Lcom/facebook/business/cloudbridge/cdn/CDNService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "updateChecker", "Lcom/facebook/business/cloudbridge/commons/update/UpdateChecker;", "(Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/cdn/CDNService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/commons/update/UpdateChecker;)V", "handleIndependentPixelVersionUpdate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishInfraTelemetry", "status", "", "message", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
@SourceDebugExtension(value={"SMAP\nIndependentPixelVersionUpdateHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndependentPixelVersionUpdateHandler.kt\ncom/facebook/business/cloudbridge/cdn/IndependentPixelVersionUpdateHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class IndependentPixelVersionUpdateHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final CDNService cdnService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final UpdateChecker updateChecker;

    @Inject
    public IndependentPixelVersionUpdateHandler(@NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull CDNService cdnService, @NotNull ConfigDao configDao, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull UpdateChecker updateChecker) {
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)cdnService, (String)"cdnService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)updateChecker, (String)"updateChecker");
        super("Scheduler_Task_CDNInvalidation");
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.cdnService = cdnService;
        this.configDao = configDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.updateChecker = updateChecker;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ IndependentPixelVersionUpdateHandler this$0;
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
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.handleIndependentPixelVersionUpdate((Continuation<? super Unit>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object handleIndependentPixelVersionUpdate(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleIndependentPixelVersionUpdate.1)) ** GOTO lbl-1000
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
                final /* synthetic */ IndependentPixelVersionUpdateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleIndependentPixelVersionUpdate((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (IndependentPixelVersionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(CDNInvalidationConfig.class), (Continuation)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                this = (IndependentPixelVersionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                var5_6 = currentJSVersion = ((CDNInvalidationConfig)v1).getIndependentPixelJsVersion();
                var7_7 = this.updateChecker;
                $i$a$-takeIf-IndependentPixelVersionUpdateHandler$handleIndependentPixelVersionUpdate$updateResponse$1 = false;
                var8_9 = !StringsKt.isBlank((CharSequence)currentJSVersion);
                v2 = var8_9 != false ? var5_6 : null;
                if (v2 == null) {
                    v2 = "0.0.0";
                }
                $continuation.L$0 = this;
                $continuation.L$1 = currentJSVersion;
                $continuation.label = 3;
                v3 = var7_7.isEligibleForUpdate(v2, (Continuation)$continuation);
                if (v3 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl53
            }
            case 3: {
                currentJSVersion = (String)$continuation.L$1;
                this = (IndependentPixelVersionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl53:
                // 2 sources

                updateResponse = (RolloutConfigResponse)v3;
                targetVersion = new Ref.ObjectRef();
                targetVersion.element = updateResponse.getTargetVersion();
                if (Intrinsics.areEqual((Object)targetVersion.element, (Object)"dev_next")) {
                    formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
                    targetVersion.element = targetVersion.element + LocalDate.now().format(formatter);
                }
                if (Intrinsics.areEqual((Object)targetVersion.element, (Object)currentJSVersion)) break;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CDNInvalidationConfig.class), (Function1)new Function1<CDNInvalidationConfig, CDNInvalidationConfig>((Ref.ObjectRef<String>)targetVersion){
                    final /* synthetic */ Ref.ObjectRef<String> $targetVersion;
                    {
                        this.$targetVersion = $targetVersion;
                        super(1);
                    }

                    public final CDNInvalidationConfig invoke(CDNInvalidationConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return it.copy((String)this.$targetVersion.element);
                    }
                }, (Continuation)$continuation);
                if (v4 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl71
            }
            case 4: {
                this = (IndependentPixelVersionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl71:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.label = 5;
                v5 = DelayKt.delay((long)Duration.ofMinutes(1L).toMillis(), (Continuation)$continuation);
                if (v5 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl81
            }
            case 5: {
                this = (IndependentPixelVersionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl81:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.label = 6;
                v6 = this.cdnService.invalidateCDN((Continuation)$continuation);
                if (v6 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl91
            }
            case 6: {
                this = (IndependentPixelVersionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl91:
                // 2 sources

                cdnInvalidationResult = (CDNInvalidationResult)v6;
                $continuation.L$0 = null;
                $continuation.label = 7;
                v7 = this.publishInfraTelemetry(cdnInvalidationResult.getCdnInvalidationStatus().toString(), cdnInvalidationResult.getErrorMessage(), (Continuation<? super Unit>)$continuation);
                if (v7 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl101
            }
            case 7: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl101:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object publishInfraTelemetry(String status, String message, Continuation<? super Unit> $completion) {
        Object object = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "CDN_INVALIDATION", status, message), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$publishInfraTelemetry(IndependentPixelVersionUpdateHandler $this, String status, String message, Continuation $completion) {
        return $this.publishInfraTelemetry(status, message, (Continuation<? super Unit>)$completion);
    }
}

