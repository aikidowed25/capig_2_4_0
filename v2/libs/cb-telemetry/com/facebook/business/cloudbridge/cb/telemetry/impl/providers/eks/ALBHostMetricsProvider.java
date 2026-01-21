/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.eks;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/eks/ALBHostMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "(Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nALBHostMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ALBHostMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/eks/ALBHostMetricsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
public final class ALBHostMetricsProvider
implements MetricsProvider {
    @NotNull
    private final IngressDomainService ingressDomainService;

    @Inject
    public ALBHostMetricsProvider(@NotNull IngressDomainService ingressDomainService) {
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        this.ingressDomainService = ingressDomainService;
    }

    @NotNull
    public String getName() {
        return "alb_hostname_metrics_provider";
    }

    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        Object object;
        Object object2 = this;
        try {
            ALBHostMetricsProvider $this$getMetrics_u24lambda_u240 = object2;
            boolean bl = false;
            object = Result.constructor-impl((Object)$this$getMetrics_u24lambda_u240.ingressDomainService.getALBUrl());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        object = "ALB_NOT_AVAILABLE";
        String metric2 = (String)(Result.isFailure-impl((Object)object2) ? object : object2);
        JsonObject jsonObject = JsonObject.of((String)"alb_hostname", (Object)metric2);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"of(...)");
        return jsonObject;
    }
}

