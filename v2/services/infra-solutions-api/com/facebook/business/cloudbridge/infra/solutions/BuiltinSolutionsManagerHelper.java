/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManagerHelper;", "", "()V", "SNAPSHOT_SUFFIX", "", "displayTimeToDateTime", "Ljava/time/LocalDateTime;", "displayTime", "normalizeVersionNumber", "versionNumber", "nowTimestamp", "timestampToDisplayTime", "timestamp", "toSolutionDisplayTime", "time", "Ljava/time/Instant;", "registerSolution", "", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBuiltinSolutionsManagerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSolutionsManagerHelper.kt\ncom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManagerHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class BuiltinSolutionsManagerHelper {
    @NotNull
    public static final BuiltinSolutionsManagerHelper INSTANCE = new BuiltinSolutionsManagerHelper();
    @NotNull
    private static final String SNAPSHOT_SUFFIX = "-SNAPSHOT";

    private BuiltinSolutionsManagerHelper() {
    }

    @NotNull
    public final String nowTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT).withZone(ZoneId.systemDefault());
        String string = formatter.format(Instant.now());
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"format(...)");
        return string;
    }

    @NotNull
    public final String toSolutionDisplayTime(@NotNull Instant time) {
        Intrinsics.checkNotNullParameter((Object)time, (String)"time");
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT).withZone(ZoneId.systemDefault());
        String string = formatter.format(time);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"format(...)");
        return string;
    }

    @NotNull
    public final String normalizeVersionNumber(@NotNull String versionNumber) {
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        return StringsKt.substringBefore$default((String)versionNumber, (String)SNAPSHOT_SUFFIX, null, (int)2, null);
    }

    @NotNull
    public final LocalDateTime displayTimeToDateTime(@Nullable String displayTime) {
        Object object;
        Object $this$displayTimeToDateTime_u24lambda_u240;
        Object object2 = this;
        try {
            $this$displayTimeToDateTime_u24lambda_u240 = object2;
            boolean bl = false;
            DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT).withZone(ZoneId.systemDefault());
            $this$displayTimeToDateTime_u24lambda_u240 = Result.constructor-impl((Object)LocalDateTime.parse(displayTime, formatter));
        }
        catch (Throwable bl) {
            $this$displayTimeToDateTime_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$displayTimeToDateTime_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            object = LocalDateTime.now();
        }
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getOrElse(...)");
        return (LocalDateTime)object;
    }

    @NotNull
    public final String timestampToDisplayTime(@Nullable String timestamp) {
        Object object;
        Object $this$timestampToDisplayTime_u24lambda_u242;
        Object object2 = this;
        try {
            $this$timestampToDisplayTime_u24lambda_u242 = object2;
            boolean bl = false;
            DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT).withZone(ZoneId.systemDefault());
            $this$timestampToDisplayTime_u24lambda_u242 = Result.constructor-impl((Object)formatter.format(Instant.parse(timestamp)));
        }
        catch (Throwable bl) {
            $this$timestampToDisplayTime_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$timestampToDisplayTime_u24lambda_u242;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            object = timestamp;
            if (object == null) {
                object = "";
            }
        }
        return (String)object;
    }

    @Nullable
    public final Object registerSolution(@NotNull BuiltinSolutionsManager $this$registerSolution, @NotNull BuiltinSolution solution, @NotNull String versionNumber, @NotNull Continuation<? super Unit> $completion) {
        Object object = $this$registerSolution.registerSolution(solution, new BuiltinSolutionVersion(solution.getSolutionType(), this.normalizeVersionNumber(versionNumber), null, null, Instant.now(), 12, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}

