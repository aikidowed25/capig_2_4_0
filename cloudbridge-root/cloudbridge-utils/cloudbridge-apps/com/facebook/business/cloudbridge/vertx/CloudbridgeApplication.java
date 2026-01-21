/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper
 *  io.vertx.core.Deployable
 *  io.vertx.core.Future
 *  io.vertx.core.Verticle
 *  io.vertx.core.Vertx
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper;
import com.facebook.business.cloudbridge.vertx.CloudbridgeApplication;
import io.vertx.core.Deployable;
import io.vertx.core.Future;
import io.vertx.core.Verticle;
import io.vertx.core.Vertx;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeApplication;", "", "vertx", "Lio/vertx/core/Vertx;", "mainVerticle", "Lio/vertx/core/Verticle;", "bootstrap", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsImplBootstrapper;", "logLevelVerticle", "Lcom/facebook/business/cloudbridge/logging/CloudbridgeLogLevelVerticle;", "(Lio/vertx/core/Vertx;Lio/vertx/core/Verticle;Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsImplBootstrapper;Lcom/facebook/business/cloudbridge/logging/CloudbridgeLogLevelVerticle;)V", "runApp", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public final class CloudbridgeApplication {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final Verticle mainVerticle;
    @NotNull
    private final CloudbridgeMetricsImplBootstrapper bootstrap;
    @NotNull
    private final CloudbridgeLogLevelVerticle logLevelVerticle;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudbridgeApplication(@NotNull Vertx vertx2, @Named(value="main verticle") @NotNull Verticle mainVerticle, @NotNull CloudbridgeMetricsImplBootstrapper bootstrap, @NotNull CloudbridgeLogLevelVerticle logLevelVerticle) {
        Intrinsics.checkNotNullParameter((Object)vertx2, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)mainVerticle, (String)"mainVerticle");
        Intrinsics.checkNotNullParameter((Object)bootstrap, (String)"bootstrap");
        Intrinsics.checkNotNullParameter((Object)logLevelVerticle, (String)"logLevelVerticle");
        this.vertx = vertx2;
        this.mainVerticle = mainVerticle;
        this.bootstrap = bootstrap;
        this.logLevelVerticle = logLevelVerticle;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object runApp(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runApp.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeApplication this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runApp((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                CloudbridgeApplication.logger.info((Function0)runApp.2.INSTANCE);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.bootstrap.finishBootstrapping((Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (CloudbridgeApplication)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                CloudbridgeApplication.logger.info((Function0)runApp.3.INSTANCE);
                v1 = this.vertx.deployVerticle((Deployable)this.logLevelVerticle);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"deployVerticle(...)");
                $continuation.L$0 = this;
                $continuation.label = 2;
                v2 = VertxCoroutineKt.coAwait((Future)v1, (Continuation)$continuation);
                if (v2 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (CloudbridgeApplication)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                CloudbridgeApplication.logger.info((Function0)runApp.4.INSTANCE);
                var2_5 = this.vertx.deployVerticle((Deployable)this.mainVerticle);
                Intrinsics.checkNotNullExpressionValue((Object)var2_5, (String)"deployVerticle(...)");
                $continuation.L$0 = null;
                $continuation.label = 3;
                v3 = VertxCoroutineKt.coAwait((Future)var2_5, (Continuation)$continuation);
                if (v3 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl48
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl48:
                // 2 sources

                CloudbridgeApplication.logger.info((Function0)runApp.5.INSTANCE);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeApplication$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

