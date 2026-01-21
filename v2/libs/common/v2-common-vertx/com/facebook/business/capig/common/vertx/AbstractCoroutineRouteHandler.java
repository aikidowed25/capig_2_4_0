/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.CoroutineStart
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.common.vertx;

import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.ext.web.RoutingContext;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u00a4@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "()V", "handle", "", "ctx", "handleCoro", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.v2-common-vertx.jar-java17"})
public abstract class AbstractCoroutineRouteHandler
implements Handler<RoutingContext> {
    @Nullable
    protected abstract Object handleCoro(@NotNull RoutingContext var1, @NotNull Continuation<? super Unit> var2);

    public final void handle(@NotNull RoutingContext ctx) {
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Vertx vertx = ctx.vertx();
        Intrinsics.checkNotNullExpressionValue((Object)vertx, (String)"vertx(...)");
        CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)VertxCoroutineKt.dispatcher((Vertx)vertx)));
        BuildersKt.launch$default((CoroutineScope)scope, null, (CoroutineStart)CoroutineStart.UNDISPATCHED, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, ctx, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ AbstractCoroutineRouteHandler this$0;
            final /* synthetic */ RoutingContext $ctx;
            {
                this.this$0 = $receiver;
                this.$ctx = $ctx;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var3_4 /* !! */  = $this$launch = (CoroutineScope)this.L$0;
                        var4_5 = this.this$0;
                        var5_6 = this.$ctx;
                        $i$a$-runCatching-AbstractCoroutineRouteHandler$handle$1$1 = false;
                        this.label = 1;
                        v0 = var4_5.handleCoro(var5_6, (Continuation<? super Unit>)this);
                        ** if (v0 != var8_2) goto lbl16
lbl15:
                        // 1 sources

                        return var8_2;
lbl16:
                        // 1 sources

                        ** GOTO lbl23
                    }
                    case 1: {
                        $i$a$-runCatching-AbstractCoroutineRouteHandler$handle$1$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl23:
                            // 2 sources

                            var6_10 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable var7_9) {
                            var6_10 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_9));
                        }
                        var3_4 /* !! */  = var6_10;
                        var4_5 = this.$ctx;
                        v1 = Result.exceptionOrNull-impl((Object)var3_4 /* !! */ );
                        if (v1 != null) {
                            it = v1;
                            $i$a$-getOrElse-AbstractCoroutineRouteHandler$handle$1$2 = false;
                            var4_5.fail(it);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }
}

