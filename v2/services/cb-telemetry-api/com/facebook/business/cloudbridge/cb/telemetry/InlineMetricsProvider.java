/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u000b\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0003H\u0016R&\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/InlineMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "name", "", "getMetricsLambda", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lio/vertx/core/json/JsonObject;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "getMetrics", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class InlineMetricsProvider
implements MetricsProvider {
    @NotNull
    private final String name;
    @NotNull
    private final Function1<Continuation<? super JsonObject>, Object> getMetricsLambda;

    public InlineMetricsProvider(@NotNull String name, @NotNull Function1<? super Continuation<? super JsonObject>, ? extends Object> getMetricsLambda) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(getMetricsLambda, (String)"getMetricsLambda");
        this.name = name;
        this.getMetricsLambda = getMetricsLambda;
    }

    @Override
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        return this.getMetricsLambda.invoke($completion);
    }
}

