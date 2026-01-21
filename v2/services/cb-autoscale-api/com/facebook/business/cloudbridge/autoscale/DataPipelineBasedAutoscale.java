/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\rJ\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale;", "", "getDataPipelineLimit", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSupportedDataPipelineLimits", "", "reconcile", "", "setDataPipelineLimit", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale$Result;", "limit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
public interface DataPipelineBasedAutoscale {
    @Nullable
    public Object getDataPipelineLimit(@NotNull Continuation<? super Integer> var1);

    @Nullable
    public Object getSupportedDataPipelineLimits(@NotNull Continuation<? super int[]> var1);

    @Nullable
    public Object setDataPipelineLimit(int var1, @NotNull Continuation<? super Result> var2);

    @Nullable
    public Object reconcile(@NotNull Continuation<? super Unit> var1);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale$Result;", "", "status", "", "errors", "", "", "(ZLjava/util/List;)V", "getErrors", "()Ljava/util/List;", "getStatus", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
    public static final class Result {
        private final boolean status;
        @NotNull
        private final List<String> errors;

        public Result(boolean status, @NotNull List<String> errors) {
            Intrinsics.checkNotNullParameter(errors, (String)"errors");
            this.status = status;
            this.errors = errors;
        }

        public /* synthetic */ Result(boolean bl, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 2) != 0) {
                list = CollectionsKt.emptyList();
            }
            this(bl, list);
        }

        public final boolean getStatus() {
            return this.status;
        }

        @NotNull
        public final List<String> getErrors() {
            return this.errors;
        }

        public final boolean component1() {
            return this.status;
        }

        @NotNull
        public final List<String> component2() {
            return this.errors;
        }

        @NotNull
        public final Result copy(boolean status, @NotNull List<String> errors) {
            Intrinsics.checkNotNullParameter(errors, (String)"errors");
            return new Result(status, errors);
        }

        public static /* synthetic */ Result copy$default(Result result, boolean bl, List list, int n, Object object) {
            if ((n & 1) != 0) {
                bl = result.status;
            }
            if ((n & 2) != 0) {
                list = result.errors;
            }
            return result.copy(bl, list);
        }

        @NotNull
        public String toString() {
            return "Result(status=" + this.status + ", errors=" + this.errors + ")";
        }

        public int hashCode() {
            int result = Boolean.hashCode(this.status);
            result = result * 31 + ((Object)this.errors).hashCode();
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
            if (this.status != result.status) {
                return false;
            }
            return Intrinsics.areEqual(this.errors, result.errors);
        }
    }
}

