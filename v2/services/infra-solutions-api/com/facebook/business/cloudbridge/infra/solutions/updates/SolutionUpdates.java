/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJV\u0010\t\u001a\u00020\u00032F\u0010\n\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u00a6@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;", "", "update", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates$Result;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "versionNumber", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAutomatic", "isAllowed", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface SolutionUpdates {
    @Nullable
    public Object update(@NotNull BuiltinSolution var1, @NotNull String var2, @NotNull Continuation<? super Result> var3);

    @Nullable
    public Object updateAutomatic(@NotNull Function3<? super BuiltinSolution, ? super String, ? super Continuation<? super Boolean>, ? extends Object> var1, @NotNull Continuation<? super Result> var2);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates$Result;", "", "result", "", "reason", "", "(ZLjava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getResult", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    public static final class Result {
        private final boolean result;
        @Nullable
        private final String reason;

        public Result(boolean result, @Nullable String reason) {
            this.result = result;
            this.reason = reason;
        }

        public /* synthetic */ Result(boolean bl, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 2) != 0) {
                string = null;
            }
            this(bl, string);
        }

        public final boolean getResult() {
            return this.result;
        }

        @Nullable
        public final String getReason() {
            return this.reason;
        }

        public final boolean component1() {
            return this.result;
        }

        @Nullable
        public final String component2() {
            return this.reason;
        }

        @NotNull
        public final Result copy(boolean result, @Nullable String reason) {
            return new Result(result, reason);
        }

        public static /* synthetic */ Result copy$default(Result result, boolean bl, String string, int n, Object object) {
            if ((n & 1) != 0) {
                bl = result.result;
            }
            if ((n & 2) != 0) {
                string = result.reason;
            }
            return result.copy(bl, string);
        }

        @NotNull
        public String toString() {
            return "Result(result=" + this.result + ", reason=" + this.reason + ")";
        }

        public int hashCode() {
            int result = Boolean.hashCode(this.result);
            result = result * 31 + (this.reason == null ? 0 : this.reason.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result)other;
            if (this.result != result.result) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.reason, (Object)result.reason);
        }
    }
}

