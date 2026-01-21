/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckTelemetryPayload
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.CapigHealthCheckTelemetryHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.HealthCheckTelemetryService;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckTelemetryPayload;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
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
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/CapigHealthCheckTelemetryHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "healthCheckTelemetryService", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/HealthCheckTelemetryService;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/HealthCheckTelemetryService;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapigHealthCheckTelemetryHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final HealthCheckTelemetryService healthCheckTelemetryService;
    @NotNull
    private final TelemetryPublisher telemetryPublisher;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    public static final String FLAG_SET_NAME = "cloudbridge_healthcheck_job";
    @NotNull
    public static final String DISABLE_HEALTH_CHECK = "disable_health_check";
    @NotNull
    public static final String SKIP_HEALTH_CHECK = "skip_health_check";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CapigHealthCheckTelemetryHandler(@NotNull ConfigAccessor configAccessor, @NotNull HealthCheckTelemetryService healthCheckTelemetryService, @NotNull TelemetryPublisher telemetryPublisher, @NotNull TenantDbDao tenantDbDao, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)healthCheckTelemetryService, (String)"healthCheckTelemetryService");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        super("Scheduler_Task_CapigTelemetryHealth");
        this.configAccessor = configAccessor;
        this.healthCheckTelemetryService = healthCheckTelemetryService;
        this.telemetryPublisher = telemetryPublisher;
        this.tenantDbDao = tenantDbDao;
        this.flags = flags;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CapigHealthCheckTelemetryHandler this$0;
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
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAllTenantIds((Continuation)$continuation);
                ** if (v0 != var6_4) goto lbl19
lbl18:
                // 1 sources

                return var6_4;
lbl19:
                // 1 sources

                ** GOTO lbl26
            }
            case 1: {
                this = (CapigHealthCheckTelemetryHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                tenantIds = (List)v0;
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.healthCheckTelemetryService.getMessage(tenantIds, (Continuation<? super TelemetryMessage<HealthCheckTelemetryPayload>>)$continuation);
                ** if (v1 != var6_4) goto lbl32
lbl31:
                // 1 sources

                return var6_4;
lbl32:
                // 1 sources

                ** GOTO lbl39
            }
            case 2: {
                this = (CapigHealthCheckTelemetryHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                message = JsonObject.mapFrom((Object)v1);
                $continuation.L$0 = this;
                $continuation.L$1 = message;
                $continuation.label = 3;
                v2 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                ** if (v2 != var6_4) goto lbl46
lbl45:
                // 1 sources

                return var6_4;
lbl46:
                // 1 sources

                ** GOTO lbl54
            }
            case 3: {
                message = (JsonObject)$continuation.L$1;
                this = (CapigHealthCheckTelemetryHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl54:
                // 2 sources

                if (!((SolutionsHubConfig)v2).getShouldUseActiveTelemetry()) ** GOTO lbl69
                Intrinsics.checkNotNull((Object)message);
                $continuation.L$0 = message;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v3 = this.telemetryPublisher.publish(message, (Continuation)$continuation);
                ** if (v3 != var6_4) goto lbl62
lbl61:
                // 1 sources

                return var6_4;
lbl62:
                // 1 sources

                ** GOTO lbl69
            }
            case 4: {
                message = (JsonObject)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl69:
                    // 3 sources

                    v4 = Json.encodePrettily((Object)message);
                    Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"encodePrettily(...)");
                    return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, v4);
                }
                catch (Throwable e) {
                    errorMessage = "Failed to get capig health check telemetry with exception  " + e.getMessage();
                    CapigHealthCheckTelemetryHandler.logger.error(e, (Function0)new Function0<Object>(errorMessage){
                        final /* synthetic */ String $errorMessage;
                        {
                            this.$errorMessage = $errorMessage;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage;
                        }
                    });
                    return new SchedulerTaskResult(SchedulerTaskStatus.FAILED, errorMessage);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/CapigHealthCheckTelemetryHandler$Companion;", "", "()V", "DISABLE_HEALTH_CHECK", "", "FLAG_SET_NAME", "SKIP_HEALTH_CHECK", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

