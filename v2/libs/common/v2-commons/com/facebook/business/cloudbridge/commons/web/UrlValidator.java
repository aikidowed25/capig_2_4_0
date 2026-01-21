/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.UrlValidator;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/UrlValidator;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lio/vertx/ext/web/client/WebClient;)V", "isUrlAccessible", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class UrlValidator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public UrlValidator(@NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.webClient = webClient;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isUrlAccessible(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isUrlAccessible.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UrlValidator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isUrlAccessible(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$isUrlAccessible_u24lambda_u240 = var3_6;
                $i$a$-runCatching-UrlValidator$isUrlAccessible$2 = false;
                var6_10 = $this$isUrlAccessible_u24lambda_u240.webClient.headAbs(url).send();
                Intrinsics.checkNotNullExpressionValue((Object)var6_10, (String)"send(...)");
                $continuation.L$0 = url;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var6_10, (Continuation)$continuation);
                ** if (v0 != var10_5) goto lbl25
lbl24:
                // 1 sources

                return var10_5;
lbl25:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-UrlValidator$isUrlAccessible$2 = false;
                url = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl33:
                    // 2 sources

                    response = (HttpResponse)v0;
                    status = response.statusCode();
                    UrlValidator.logger.info((Function0)new Function0<Object>(url, status){
                        final /* synthetic */ String $url;
                        final /* synthetic */ int $status;
                        {
                            this.$url = $url;
                            this.$status = $status;
                            super(0);
                        }

                        public final Object invoke() {
                            return "access Url: " + this.$url + ", status: " + this.$status;
                        }
                    });
                    $this$isUrlAccessible_u24lambda_u240 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(status >= HttpResponseStatus.OK.code() && status < 300)));
                }
                catch (Throwable $i$a$-runCatching-UrlValidator$isUrlAccessible$2) {
                    $this$isUrlAccessible_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-UrlValidator$isUrlAccessible$2));
                }
                var3_6 = $this$isUrlAccessible_u24lambda_u240;
                v1 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v1 == null) {
                    v2 = var3_6;
                } else {
                    ex = v1;
                    $i$a$-getOrElse-UrlValidator$isUrlAccessible$3 = false;
                    UrlValidator.logger.error((Function0)new Function0<Object>(url, ex){
                        final /* synthetic */ String $url;
                        final /* synthetic */ Throwable $ex;
                        {
                            this.$url = $url;
                            this.$ex = $ex;
                            super(0);
                        }

                        public final Object invoke() {
                            return "failed to access Url: " + this.$url + ", reason: " + this.$ex;
                        }
                    });
                    v2 = Boxing.boxBoolean((boolean)false);
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/UrlValidator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

