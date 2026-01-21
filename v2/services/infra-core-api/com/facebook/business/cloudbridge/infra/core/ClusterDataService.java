/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\rJ \u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\rJ \u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "", "createOrReplaceDataEntry", "", "name", "", "values", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataEntry", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataValue", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataValueAsBoolean", "", "getDataValueAsInt", "", "getDataValueAsLong", "", "isDataEntryAvailable", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public interface ClusterDataService {
    @Nullable
    public Object getDataEntry(@NotNull String var1, @NotNull Continuation<? super Map<String, String>> var2);

    @Nullable
    public Object getDataValue(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super String> var3);

    @Nullable
    public Object getDataValueAsInt(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Integer> var3);

    @Nullable
    public Object getDataValueAsLong(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Long> var3);

    @Nullable
    public Object getDataValueAsBoolean(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object isDataEntryAvailable(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object createOrReplaceDataEntry(@NotNull String var1, @NotNull Map<String, String> var2, @NotNull Continuation<? super Unit> var3);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object getDataValueAsInt(@NotNull ClusterDataService var0, @NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Integer> $completion) {
            if (!($completion instanceof getDataValueAsInt.1)) ** GOTO lbl-1000
            var5_4 = $completion;
            if ((var5_4.label & -2147483648) != 0) {
                var5_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.getDataValueAsInt(null, null, null, (Continuation<? super Integer>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.label = 1;
                    v0 = $this.getDataValue((String)name, (String)key, (Continuation<? super String>)$continuation);
                    if (v0 == var6_6) {
                        return var6_6;
                    }
                    ** GOTO lbl20
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl20:
                    // 2 sources

                    return StringsKt.toIntOrNull((String)((String)v0));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object getDataValueAsLong(@NotNull ClusterDataService var0, @NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Long> $completion) {
            if (!($completion instanceof getDataValueAsLong.1)) ** GOTO lbl-1000
            var5_4 = $completion;
            if ((var5_4.label & -2147483648) != 0) {
                var5_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.getDataValueAsLong(null, null, null, (Continuation<? super Long>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.label = 1;
                    v0 = $this.getDataValue((String)name, (String)key, (Continuation<? super String>)$continuation);
                    if (v0 == var6_6) {
                        return var6_6;
                    }
                    ** GOTO lbl20
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl20:
                    // 2 sources

                    return StringsKt.toLongOrNull((String)((String)v0));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object getDataValueAsBoolean(@NotNull ClusterDataService var0, @NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
            if (!($completion instanceof getDataValueAsBoolean.1)) ** GOTO lbl-1000
            var5_4 = $completion;
            if ((var5_4.label & -2147483648) != 0) {
                var5_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.getDataValueAsBoolean(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.label = 1;
                    v0 = $this.getDataValue((String)name, (String)key, (Continuation<? super String>)$continuation);
                    if (v0 == var6_6) {
                        return var6_6;
                    }
                    ** GOTO lbl20
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl20:
                    // 2 sources

                    return StringsKt.toBooleanStrictOrNull((String)((String)v0));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

