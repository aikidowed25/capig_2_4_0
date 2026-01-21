/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.noop;

import com.facebook.business.cloudbridge.autoscale.QPSService;
import java.time.Duration;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J&\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t0\tH\u0096@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/noop/NoopQPSService;", "Lcom/facebook/business/cloudbridge/autoscale/QPSService;", "()V", "getPeakEventQPS", "", "timeInterval", "Ljava/time/Duration;", "(Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQPSandStatusCodePerEndpoint", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class NoopQPSService
implements QPSService {
    @Inject
    public NoopQPSService() {
    }

    @Nullable
    public Object getPeakEventQPS(@NotNull Duration timeInterval, @NotNull Continuation<? super Float> $completion) {
        return Boxing.boxFloat((float)0.0f);
    }

    @Nullable
    public Object getQPSandStatusCodePerEndpoint(@NotNull Continuation<? super Map<String, ? extends Map<String, Float>>> $completion) {
        return MapsKt.emptyMap();
    }
}

