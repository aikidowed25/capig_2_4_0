/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.lock;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JS\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/lock/LockService;", "", "withLock", "T", "lockKey", "", "attemptCount", "", "retryDelay", "Lkotlin/time/Duration;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "withLock-1Y68eR8", "(Ljava/lang/String;IJLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.lock.jar-java17"})
public interface LockService {
    @Nullable
    public <T> Object withLock-1Y68eR8(@NotNull String var1, int var2, long var3, @NotNull Function1<? super Continuation<? super T>, ? extends Object> var5, @NotNull Continuation<? super T> var6);

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object withLock-1Y68eR8$default(LockService lockService, String string, int n, long l, Function1 function1, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withLock-1Y68eR8");
            }
            if ((n2 & 2) != 0) {
                n = 30;
            }
            if ((n2 & 4) != 0) {
                l = DurationKt.toDuration((int)10, (DurationUnit)DurationUnit.SECONDS);
            }
            return lockService.withLock-1Y68eR8(string, n, l, function1, continuation);
        }
    }
}

