/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core;

import com.meta.business.pipeline.core.ShutdownManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005\u00a2\u0006\u0002\u0010\u0002J)\u0010\b\u001a\u00020\u00072\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\fR*\u0010\u0003\u001a\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/meta/business/pipeline/core/ShutdownManager;", "", "()V", "toClose", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "registerClosable", "closable", "(Lkotlin/jvm/functions/Function1;)V", "shutdownAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nShutdownManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShutdownManager.kt\ncom/meta/business/pipeline/core/ShutdownManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1557#2:24\n1628#2,2:25\n1630#2:28\n295#2,2:29\n1#3:27\n*S KotlinDebug\n*F\n+ 1 ShutdownManager.kt\ncom/meta/business/pipeline/core/ShutdownManager\n*L\n15#1:24\n15#1:25,2\n15#1:28\n19#1:29,2\n*E\n"})
public final class ShutdownManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<Function1<Continuation<? super Unit>, Object>> toClose = new ArrayList();

    public final void registerClosable(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> closable) {
        Intrinsics.checkNotNullParameter(closable, (String)"closable");
        this.toClose.add(closable);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object shutdownAll(@NotNull Continuation<? super Unit> $completion) {
        block14: {
            if (!($completion instanceof shutdownAll.1)) ** GOTO lbl-1000
            var18_2 = $completion;
            if ((var18_2.label & -2147483648) != 0) {
                var18_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ ShutdownManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.shutdownAll((Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var19_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$map$iv = CollectionsKt.reversed((Iterable)this.toClose);
                    $i$f$map = false;
                    var5_7 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    var8_11 = $this$mapTo$iv$iv.iterator();
lbl18:
                    // 2 sources

                    while (var8_11.hasNext()) {
                        item$iv$iv = var8_11.next();
                        var10_14 = (Function1)item$iv$iv;
                        var16_22 = destination$iv$iv;
                        $i$a$-map-ShutdownManager$shutdownAll$2 = false;
                        var12_16 = this;
                        (ShutdownManager)var12_16;
                        $i$a$-runCatching-ShutdownManager$shutdownAll$2$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = destination$iv$iv;
                        $continuation.L$2 = var8_11;
                        $continuation.L$3 = var16_22;
                        $continuation.label = 1;
                        v0 = close.invoke((Object)$continuation);
                        ** if (v0 != var19_4) goto lbl38
lbl37:
                        // 1 sources

                        return var19_4;
lbl38:
                        // 1 sources

                        ** GOTO lbl53
                    }
                    break;
                }
                case 1: {
                    $i$f$map = false;
                    $i$f$mapTo = false;
                    $i$a$-map-ShutdownManager$shutdownAll$2 = false;
                    $i$a$-runCatching-ShutdownManager$shutdownAll$2$1 = false;
                    var16_22 = (Collection)$continuation.L$3;
                    var8_11 = (Iterator<T>)$continuation.L$2;
                    destination$iv$iv = (Collection)$continuation.L$1;
                    this = (ShutdownManager)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl53:
                        // 2 sources

                        var13_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable $i$a$-runCatching-ShutdownManager$shutdownAll$2$1) {
                        var13_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-ShutdownManager$shutdownAll$2$1));
                    }
                    var12_16 = var13_17;
                    v1 = Result.exceptionOrNull-impl((Object)var12_16);
                    if (v1 != null) {
                        it = var13_17 = v1;
                        $i$a$-onFailure-ShutdownManager$shutdownAll$2$2 = false;
                        ShutdownManager.Companion.getLogger().error((Throwable)it, (Function0)shutdownAll.2.2.1.INSTANCE);
                    }
                    var16_22.add(Result.box-impl((Object)var12_16));
                    ** GOTO lbl18
                }
            }
            $this$firstOrNull$iv = (List)destination$iv$iv;
            $i$f$firstOrNull = false;
            for (E element$iv : $this$firstOrNull$iv) {
                it = ((Result)element$iv).unbox-impl();
                $i$a$-firstOrNull-ShutdownManager$shutdownAll$3 = false;
                if (!Result.isFailure-impl((Object)it)) continue;
                v2 = element$iv;
                break block14;
            }
            v2 = null;
        }
        var2_23 = v2;
        if (var2_23 != null) {
            var3_5 = var2_23.unbox-impl();
            ResultKt.throwOnFailure((Object)var3_5);
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/meta/business/pipeline/core/ShutdownManager$Companion;", "Lmu/KLogging;", "()V", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
    public static final class Companion
    extends KLogging {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

