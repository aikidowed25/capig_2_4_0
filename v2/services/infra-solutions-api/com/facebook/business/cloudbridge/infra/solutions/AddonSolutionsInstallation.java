/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u0013J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "", "clearInstallationResult", "", "solutionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstallationResult", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;", "getInstallations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSolutionInstallable", "", "resolveInstallerLocation", "setInstallationComplete", "startInstallation", "solutionName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RESULT", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface AddonSolutionsInstallation {
    @Nullable
    public Object resolveInstallerLocation(@NotNull String var1, @NotNull Continuation<? super String> var2);

    @Nullable
    public Object isSolutionInstallable(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object getInstallationResult(@NotNull String var1, @NotNull Continuation<? super RESULT> var2);

    @Nullable
    public Object clearInstallationResult(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object setInstallationComplete(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object startInstallation(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super RESULT> var3);

    @Nullable
    public Object getInstallations(@NotNull Continuation<? super List<String>> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object isSolutionInstallable(@NotNull AddonSolutionsInstallation var0, @NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
            if (!($completion instanceof isSolutionInstallable.1)) ** GOTO lbl-1000
            var4_3 = $completion;
            if ((var4_3.label & -2147483648) != 0) {
                var4_3.label -= -2147483648;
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
                        return DefaultImpls.isSolutionInstallable(null, null, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.label = 1;
                    v0 = $this.resolveInstallerLocation((String)solutionId, (Continuation<? super String>)$continuation);
                    if (v0 == var5_5) {
                        return var5_5;
                    }
                    ** GOTO lbl20
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl20:
                    // 2 sources

                    return Boxing.boxBoolean((boolean)(v0 != null));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;", "", "(Ljava/lang/String;I)V", "ERROR", "RUNNING", "TIMEOUT", "COMPLETE", "Companion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    public static final class RESULT
    extends Enum<RESULT> {
        @NotNull
        public static final Companion Companion;
        public static final /* enum */ RESULT ERROR;
        public static final /* enum */ RESULT RUNNING;
        public static final /* enum */ RESULT TIMEOUT;
        public static final /* enum */ RESULT COMPLETE;
        private static final /* synthetic */ RESULT[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static RESULT[] values() {
            return (RESULT[])$VALUES.clone();
        }

        public static RESULT valueOf(String value) {
            return Enum.valueOf(RESULT.class, value);
        }

        @NotNull
        public static EnumEntries<RESULT> getEntries() {
            return $ENTRIES;
        }

        static {
            ERROR = new RESULT();
            RUNNING = new RESULT();
            TIMEOUT = new RESULT();
            COMPLETE = new RESULT();
            $VALUES = rESULTArray = new RESULT[]{RESULT.ERROR, RESULT.RUNNING, RESULT.TIMEOUT, RESULT.COMPLETE};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            Companion = new Companion(null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT$Companion;", "", "()V", "parse", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;", "value", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
        @SourceDebugExtension(value={"SMAP\nAddonSolutionsInstallation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddonSolutionsInstallation.kt\ncom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,89:1\n1310#2,2:90\n*S KotlinDebug\n*F\n+ 1 AddonSolutionsInstallation.kt\ncom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT$Companion\n*L\n13#1:90,2\n*E\n"})
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final RESULT parse(@NotNull String value) {
                RESULT rESULT;
                RESULT rESULT2;
                block2: {
                    Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                    RESULT[] $this$firstOrNull$iv = RESULT.values();
                    boolean $i$f$firstOrNull = false;
                    int n = $this$firstOrNull$iv.length;
                    for (int i = 0; i < n; ++i) {
                        RESULT element$iv;
                        RESULT it = element$iv = $this$firstOrNull$iv[i];
                        boolean bl = false;
                        if (!StringsKt.equals((String)it.name(), (String)value, (boolean)true)) continue;
                        rESULT2 = element$iv;
                        break block2;
                    }
                    rESULT2 = rESULT = null;
                }
                if (rESULT2 == null) {
                    rESULT = ERROR;
                }
                return rESULT;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

