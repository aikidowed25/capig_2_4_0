/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.FeatureMigrationProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/FeatureMigrationProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class FeatureMigrationProvider
implements MetricsProvider {
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public FeatureMigrationProvider(@NotNull ClusterDataService clusterDataService, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.clusterDataService = clusterDataService;
        this.configDao = configDao;
    }

    @NotNull
    public String getName() {
        return "feature_migration_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FeatureMigrationProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_5 = this;
                $this$getMetrics_u24lambda_u240 = (FeatureMigrationProvider)var3_5;
                $i$a$-runCatching-FeatureMigrationProvider$getMetrics$cloudSchedulerEnabledMetric$1 = false;
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = $this$getMetrics_u24lambda_u240.clusterDataService.getDataValueAsBoolean("EVENT_BRIDGE_SCHEDULER_CONFIG", "SCHEDULER_ENABLED", (Continuation)$continuation);
                ** if (v0 != var8_4) goto lbl23
lbl22:
                // 1 sources

                return var8_4;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-FeatureMigrationProvider$getMetrics$cloudSchedulerEnabledMetric$1 = false;
                this = (FeatureMigrationProvider)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    v1 = (Boolean)v0;
                    var4_6 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(v1 != null ? v1 : false)));
                }
                catch (Throwable var5_9) {
                    var4_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var5_9));
                }
                $continuation.L$0 = var3_5 = var4_6;
                $continuation.label = 2;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(EventBridgeSchedulerConfig.class), (Continuation)$continuation);
                if (v2 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl47
            }
            case 2: {
                var3_5 = $continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                var4_6 = Boxing.boxBoolean((boolean)((EventBridgeSchedulerConfig)v2).getSchedulerEnabled());
                cloudSchedulerEnabledMetric = (Boolean)(Result.isFailure-impl((Object)var3_5) != false ? var4_6 : var3_5);
                v3 = JsonObject.of((String)"cloud_scheduler_enabled", (Object)Boxing.boxBoolean((boolean)(cloudSchedulerEnabledMetric != false)));
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"of(...)");
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

