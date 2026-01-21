/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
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

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.CertMetricsProvider;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/CertMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "certificateInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CertificateInsightDriver;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CertificateInsightDriver;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCertMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/CertMetricsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class CertMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CertificateInsightDriver certificateInsightDriver;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CertMetricsProvider(@NotNull CertificateInsightDriver certificateInsightDriver) {
        Intrinsics.checkNotNullParameter((Object)certificateInsightDriver, (String)"certificateInsightDriver");
        this.certificateInsightDriver = certificateInsightDriver;
    }

    @NotNull
    public String getName() {
        return "cert_time_till_deletion_metrics_provider";
    }

    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        Object object;
        Object $this$getMetrics_u24lambda_u242;
        Object object2;
        Object $this$getMetrics_u24lambda_u240;
        Object object3 = this;
        try {
            $this$getMetrics_u24lambda_u240 = object3;
            boolean bl = false;
            $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)((CertMetricsProvider)$this$getMetrics_u24lambda_u240).certificateInsightDriver.getDaysBeforeExpiration());
        }
        catch (Throwable bl) {
            $this$getMetrics_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object3 = $this$getMetrics_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object3);
        if (throwable == null) {
            object2 = object3;
        } else {
            Throwable ex = throwable;
            boolean bl = false;
            logger.error(ex, (Function0)getMetrics.certExpirationMetric.2.1.INSTANCE);
            object2 = "";
        }
        Object certExpirationMetric2 = object2;
        Pair[] pairArray = this;
        try {
            $this$getMetrics_u24lambda_u242 = pairArray;
            boolean bl = false;
            $this$getMetrics_u24lambda_u242 = Result.constructor-impl((Object)((CertMetricsProvider)$this$getMetrics_u24lambda_u242).certificateInsightDriver.getActivationStatus());
        }
        catch (Throwable bl) {
            $this$getMetrics_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        pairArray = $this$getMetrics_u24lambda_u242;
        Throwable throwable2 = Result.exceptionOrNull-impl((Object)pairArray);
        if (throwable2 == null) {
            object = pairArray;
        } else {
            Throwable ex = throwable2;
            boolean bl = false;
            logger.error(ex, (Function0)getMetrics.certActivationMetric.2.1.INSTANCE);
            object = "";
        }
        Pair[] certActivationMetric2 = object;
        pairArray = new Pair[]{TuplesKt.to((Object)"cert_time_till_deletion", (Object)certExpirationMetric2), TuplesKt.to((Object)"cert_status", (Object)certActivationMetric2)};
        return new JsonObject(MapsKt.mapOf((Pair[])pairArray));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/CertMetricsProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

