/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  graphql.ExecutionResult
 *  graphql.execution.instrumentation.InstrumentationContext
 *  io.micrometer.core.instrument.Timer$Sample
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import graphql.ExecutionResult;
import graphql.execution.instrumentation.InstrumentationContext;
import io.micrometer.core.instrument.Timer;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J!\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00018\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016\u00a2\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/metrics/CloudbridgeQueryMetricsInstrumentationContext;", "T", "Lgraphql/execution/instrumentation/InstrumentationContext;", "tracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;)V", "sample", "Lio/micrometer/core/instrument/Timer$Sample;", "onCompleted", "", "result", "t", "", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "onDispatched", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class CloudbridgeQueryMetricsInstrumentationContext<T>
implements InstrumentationContext<T> {
    @NotNull
    private final CloudbridgeMetricsTracker tracker;
    private Timer.Sample sample;

    public CloudbridgeQueryMetricsInstrumentationContext(@NotNull CloudbridgeMetricsTracker tracker) {
        Intrinsics.checkNotNullParameter((Object)tracker, (String)"tracker");
        this.tracker = tracker;
    }

    public void onDispatched() {
        this.sample = this.tracker.getMeters().timer().start();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onCompleted(@Nullable T result, @Nullable Throwable t) {
        block5: {
            block4: {
                MetersTimer metersTimer = this.tracker.getMeters().timer();
                Timer.Sample sample = this.sample;
                if (sample == null) {
                    Intrinsics.throwUninitializedPropertyAccessException((String)"sample");
                    sample = null;
                }
                metersTimer.stop(sample);
                if (t != null) break block4;
                if (!(result instanceof ExecutionResult)) break block5;
                List list = ((ExecutionResult)result).getErrors();
                boolean bl = list != null ? !((Collection)list).isEmpty() : false;
                if (!bl) break block5;
            }
            this.tracker.getMeters().errorCounter().increment();
            return;
        }
        this.tracker.getMeters().usageCounter().increment();
    }
}

