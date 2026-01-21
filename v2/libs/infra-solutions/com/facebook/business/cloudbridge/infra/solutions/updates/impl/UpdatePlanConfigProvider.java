/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdatePlanConfig;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdatePlanConfigProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateUrlProvider;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfigProvider;", "", "updateUrlProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider;Lio/vertx/ext/web/client/WebClient;)V", "get", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdatePlanUrl", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class UpdatePlanConfigProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UpdateUrlProvider updateUrlProvider;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final UpdatePlanConfig emptyConfig = new UpdatePlanConfig(null, null, 3, null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public UpdatePlanConfigProvider(@NotNull UpdateUrlProvider updateUrlProvider, @NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)updateUrlProvider, (String)"updateUrlProvider");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.updateUrlProvider = updateUrlProvider;
        this.webClient = webClient;
    }

    @Nullable
    public final Object getUpdatePlanUrl(@NotNull BuiltinSolutionType solutionType, @NotNull Continuation<? super String> $completion) {
        return this.updateUrlProvider.getSolutionUpdateUrl(solutionType, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object get(@NotNull BuiltinSolution var1_1, @NotNull Continuation<? super UpdatePlanConfig> $completion) {
        if (!($completion instanceof get.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UpdatePlanConfigProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.get(null, (Continuation<? super UpdatePlanConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$get_u24lambda_u240 = var3_6;
                $i$a$-runCatching-UpdatePlanConfigProvider$get$2 = false;
                $continuation.L$0 = $this$get_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$get_u24lambda_u240.getUpdatePlanUrl(solution.getSolutionType(), (Continuation<? super String>)$continuation);
                ** if (v0 != var10_5) goto lbl23
lbl22:
                // 1 sources

                return var10_5;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-UpdatePlanConfigProvider$get$2 = false;
                $this$get_u24lambda_u240 = (UpdatePlanConfigProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                updatePlanUrl = (String)v0;
                UpdatePlanConfigProvider.logger.info((Function0)new Function0<Object>(updatePlanUrl){
                    final /* synthetic */ String $updatePlanUrl;
                    {
                        this.$updatePlanUrl = $updatePlanUrl;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Fetch UpdatePlan config from " + this.$updatePlanUrl;
                    }
                });
                v1 = $this$get_u24lambda_u240.webClient.getAbs(updatePlanUrl).putHeader("content-type", "text/plain").send();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"send(...)");
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = VertxCoroutineKt.coAwait((Future)v1, (Continuation)$continuation);
                ** if (v2 != var10_5) goto lbl40
lbl39:
                // 1 sources

                return var10_5;
lbl40:
                // 1 sources

                ** GOTO lbl47
            }
            case 2: {
                $i$a$-runCatching-UpdatePlanConfigProvider$get$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl47:
                    // 2 sources

                    if ((response = (HttpResponse)v2).statusCode() == HttpResponseStatus.OK.code()) {
                        v3 = (UpdatePlanConfig)response.bodyAsJsonObject().mapTo(UpdatePlanConfig.class);
                    } else {
                        UpdatePlanConfigProvider.logger.error((Function0)new Function0<Object>((HttpResponse<Buffer>)response){
                            final /* synthetic */ HttpResponse<Buffer> $response;
                            {
                                this.$response = $response;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to fetch UpdatePlan config due to http error: " + this.$response.statusCode();
                            }
                        });
                        v3 = UpdatePlanConfigProvider.emptyConfig;
                    }
                    $this$get_u24lambda_u240 = Result.constructor-impl((Object)v3);
                }
                catch (Throwable $i$a$-runCatching-UpdatePlanConfigProvider$get$2) {
                    $this$get_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-UpdatePlanConfigProvider$get$2));
                }
                var3_6 = $this$get_u24lambda_u240;
                v4 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v4 == null) {
                    v5 = var3_6;
                } else {
                    ex = v4;
                    $i$a$-getOrElse-UpdatePlanConfigProvider$get$3 = false;
                    UpdatePlanConfigProvider.logger.error(ex, (Function0)get.3.1.INSTANCE);
                    v5 = UpdatePlanConfigProvider.emptyConfig;
                }
                return v5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfigProvider$Companion;", "", "()V", "emptyConfig", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdatePlanConfig;", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

