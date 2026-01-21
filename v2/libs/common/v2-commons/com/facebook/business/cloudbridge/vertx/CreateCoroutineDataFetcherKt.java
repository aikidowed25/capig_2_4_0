/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.future.FutureKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aX\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u000521\u0010\u0006\u001a-\b\u0001\u0012\u0013\u0012\u00110\b\u00a2\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0007\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"}, d2={"createCoroutineDataFetcher", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "T", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "block", "Lkotlin/Function2;", "Lgraphql/schema/DataFetchingEnvironment;", "Lkotlin/ParameterName;", "name", "env", "Lkotlin/coroutines/Continuation;", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lkotlin/jvm/functions/Function2;)Lgraphql/schema/DataFetcher;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CreateCoroutineDataFetcherKt {
    @NotNull
    public static final <T> DataFetcher<CompletionStage<T>> createCoroutineDataFetcher(@NotNull CloudBridgeScopes scopes, @NotNull Function2<? super DataFetchingEnvironment, ? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter(block, (String)"block");
        return arg_0 -> CreateCoroutineDataFetcherKt.createCoroutineDataFetcher$lambda$0(scopes, block, arg_0);
    }

    private static final CompletionStage createCoroutineDataFetcher$lambda$0(CloudBridgeScopes $scopes, Function2 $block, DataFetchingEnvironment env) {
        Intrinsics.checkNotNullParameter((Object)env, (String)"env");
        return FutureKt.asCompletableFuture((Deferred)BuildersKt.async$default((CoroutineScope)$scopes.newScope("CoroutineGraphQLDataFetcher"), null, null, (Function2)new Function2<CoroutineScope, Continuation<? super T>, Object>($block, env, null){
            int label;
            final /* synthetic */ Function2<DataFetchingEnvironment, Continuation<? super T>, Object> $block;
            final /* synthetic */ DataFetchingEnvironment $env;
            {
                this.$block = $block;
                this.$env = $env;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = this.$block.invoke((Object)this.$env, (Object)((Object)this));
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super T> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (int)3, null));
    }
}

