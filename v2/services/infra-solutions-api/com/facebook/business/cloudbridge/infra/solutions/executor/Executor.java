/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.executor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006JT\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000fJJ\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;", "", "result", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;", "executionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "taskId", "scriptUrl", "scriptParams", "", "customAttributes", "timeoutDuration", "Ljava/time/Duration;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runNoWait", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "ExecutionResult", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface Executor {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.infra.solutions.executor.Executor$Companion.$$INSTANCE;

    @Nullable
    public Object run(@NotNull String var1, @NotNull String var2, @NotNull Map<String, String> var3, @NotNull Map<String, ? extends Object> var4, @NotNull java.time.Duration var5, @NotNull Continuation<? super ExecutionResult> var6);

    @Nullable
    public Object runNoWait(@NotNull String var1, @NotNull String var2, @NotNull Map<String, String> var3, @NotNull Map<String, ? extends Object> var4, @NotNull Continuation<? super ExecutionResult> var5);

    @Nullable
    public Object result(@NotNull String var1, @NotNull Continuation<? super ExecutionResult> var2);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$Companion;", "", "()V", "genTaskId", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;

        private Companion() {
        }

        @NotNull
        public final String genTaskId() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String currentDateTime = LocalDateTime.now().format(formatter);
            return "unique-task-id-" + currentDateTime;
        }

        static {
            $$INSTANCE = new Companion();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object run$default(Executor executor, String string, String string2, Map map, Map map2, java.time.Duration duration, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: run");
            }
            if ((n & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            if ((n & 8) != 0) {
                map2 = MapsKt.emptyMap();
            }
            if ((n & 0x10) != 0) {
                long l = DurationKt.toDuration((int)20, (DurationUnit)DurationUnit.MINUTES);
                int n2 = Duration.getNanosecondsComponent-impl((long)l);
                long l2 = Duration.getInWholeSeconds-impl((long)l);
                java.time.Duration duration2 = java.time.Duration.ofSeconds(l2, n2);
                Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"toComponents-impl(...)");
                duration = duration2;
            }
            return executor.run(string, string2, map, map2, duration, (Continuation<? super ExecutionResult>)continuation);
        }

        @Nullable
        public static Object runNoWait(@NotNull Executor $this, @NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Continuation<? super ExecutionResult> $completion) {
            java.time.Duration duration = java.time.Duration.ZERO;
            Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"ZERO");
            return $this.run(taskId, scriptUrl, scriptParams, customAttributes, duration, $completion);
        }

        public static /* synthetic */ Object runNoWait$default(Executor executor, String string, String string2, Map map, Map map2, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runNoWait");
            }
            if ((n & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            if ((n & 8) != 0) {
                map2 = MapsKt.emptyMap();
            }
            return executor.runNoWait(string, string2, map, map2, (Continuation<? super ExecutionResult>)continuation);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;", "", "executionId", "", "result", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult$RESULT;", "reason", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult$RESULT;Ljava/lang/String;)V", "getExecutionId", "()Ljava/lang/String;", "getReason", "getResult", "()Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult$RESULT;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RESULT", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    public static final class ExecutionResult {
        @NotNull
        private final String executionId;
        @NotNull
        private final RESULT result;
        @Nullable
        private final String reason;

        public ExecutionResult(@NotNull String executionId, @NotNull RESULT result, @Nullable String reason) {
            Intrinsics.checkNotNullParameter((Object)executionId, (String)"executionId");
            Intrinsics.checkNotNullParameter((Object)((Object)result), (String)"result");
            this.executionId = executionId;
            this.result = result;
            this.reason = reason;
        }

        public /* synthetic */ ExecutionResult(String string, RESULT rESULT, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 2) != 0) {
                rESULT = RESULT.UNKNOWN;
            }
            if ((n & 4) != 0) {
                string2 = null;
            }
            this(string, rESULT, string2);
        }

        @NotNull
        public final String getExecutionId() {
            return this.executionId;
        }

        @NotNull
        public final RESULT getResult() {
            return this.result;
        }

        @Nullable
        public final String getReason() {
            return this.reason;
        }

        @NotNull
        public final String component1() {
            return this.executionId;
        }

        @NotNull
        public final RESULT component2() {
            return this.result;
        }

        @Nullable
        public final String component3() {
            return this.reason;
        }

        @NotNull
        public final ExecutionResult copy(@NotNull String executionId, @NotNull RESULT result, @Nullable String reason) {
            Intrinsics.checkNotNullParameter((Object)executionId, (String)"executionId");
            Intrinsics.checkNotNullParameter((Object)((Object)result), (String)"result");
            return new ExecutionResult(executionId, result, reason);
        }

        public static /* synthetic */ ExecutionResult copy$default(ExecutionResult executionResult, String string, RESULT rESULT, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = executionResult.executionId;
            }
            if ((n & 2) != 0) {
                rESULT = executionResult.result;
            }
            if ((n & 4) != 0) {
                string2 = executionResult.reason;
            }
            return executionResult.copy(string, rESULT, string2);
        }

        @NotNull
        public String toString() {
            return "ExecutionResult(executionId=" + this.executionId + ", result=" + this.result + ", reason=" + this.reason + ")";
        }

        public int hashCode() {
            int result = this.executionId.hashCode();
            result = result * 31 + this.result.hashCode();
            result = result * 31 + (this.reason == null ? 0 : this.reason.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecutionResult)) {
                return false;
            }
            ExecutionResult executionResult = (ExecutionResult)other;
            if (!Intrinsics.areEqual((Object)this.executionId, (Object)executionResult.executionId)) {
                return false;
            }
            if (this.result != executionResult.result) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.reason, (Object)executionResult.reason);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult$RESULT;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "IN_PROGRESS", "FAILED", "SUCCEEDED", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
        public static final class RESULT
        extends Enum<RESULT> {
            public static final /* enum */ RESULT UNKNOWN = new RESULT();
            public static final /* enum */ RESULT IN_PROGRESS = new RESULT();
            public static final /* enum */ RESULT FAILED = new RESULT();
            public static final /* enum */ RESULT SUCCEEDED = new RESULT();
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
                $VALUES = rESULTArray = new RESULT[]{RESULT.UNKNOWN, RESULT.IN_PROGRESS, RESULT.FAILED, RESULT.SUCCEEDED};
                $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            }
        }
    }
}

