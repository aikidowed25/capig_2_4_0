/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/eventMetricsCollection/NoopEventMetricsCollectionService;", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsCollectionService;", "()V", "collectMetrics", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-event-metrics.jar-java17"})
public final class NoopEventMetricsCollectionService
implements EventMetricsCollectionService {
    @Inject
    public NoopEventMetricsCollectionService() {
    }

    @Nullable
    public Object collectMetrics(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }
}

