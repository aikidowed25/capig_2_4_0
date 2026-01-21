/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.HelmReleaseModel
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.HelmReleaseModel;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.HelmMetricsInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.HelmMetricsProvider;
import io.vertx.core.json.JsonObject;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/HelmMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "helmMetricsInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/HelmMetricsInsightDriver;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/HelmMetricsInsightDriver;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHelmMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelmMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/HelmMetricsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
public final class HelmMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final HelmMetricsInsightDriver helmMetricsInsightDriver;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public HelmMetricsProvider(@NotNull HelmMetricsInsightDriver helmMetricsInsightDriver) {
        Intrinsics.checkNotNullParameter((Object)helmMetricsInsightDriver, (String)"helmMetricsInsightDriver");
        this.helmMetricsInsightDriver = helmMetricsInsightDriver;
    }

    @NotNull
    public String getName() {
        return "helm_metrics_provider";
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
                /* synthetic */ Object result;
                final /* synthetic */ HelmMetricsProvider this$0;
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
                $this$getMetrics_u24lambda_u240 = var3_5;
                $i$a$-runCatching-HelmMetricsProvider$getMetrics$helmStatusMetrics$1 = false;
                $continuation.label = 1;
                v0 = $this$getMetrics_u24lambda_u240.helmMetricsInsightDriver.getAllHelmStatusMetric((Continuation<? super List<HelmReleaseModel>>)$continuation);
                ** if (v0 != var8_4) goto lbl22
lbl21:
                // 1 sources

                return var8_4;
lbl22:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                $i$a$-runCatching-HelmMetricsProvider$getMetrics$helmStatusMetrics$1 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 2 sources

                    $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)((List)v0));
                }
                catch (Throwable $i$a$-runCatching-HelmMetricsProvider$getMetrics$helmStatusMetrics$1) {
                    $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-HelmMetricsProvider$getMetrics$helmStatusMetrics$1));
                }
                var3_5 = $this$getMetrics_u24lambda_u240;
                v1 = Result.exceptionOrNull-impl((Object)var3_5);
                if (v1 == null) {
                    v2 = var3_5;
                } else {
                    ex = v1;
                    $i$a$-getOrElse-HelmMetricsProvider$getMetrics$helmStatusMetrics$2 = false;
                    HelmMetricsProvider.logger.error(ex, (Function0)getMetrics.helmStatusMetrics.2.1.INSTANCE);
                    v2 = "";
                }
                helmStatusMetrics = v2;
                return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"helm_status_metrics", (Object)helmStatusMetrics)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/HelmMetricsProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

