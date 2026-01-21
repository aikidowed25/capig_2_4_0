/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.ArraysKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\r\u001a\u00020\u0005J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateVersionLabel;", "", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "baseVersion", "", "updateVersion", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Ljava/lang/String;)V", "getBaseVersion", "()Ljava/lang/String;", "getSolution", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "getUpdateVersion", "buildLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class UpdateVersionLabel {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BuiltinSolution solution;
    @NotNull
    private final String baseVersion;
    @NotNull
    private final String updateVersion;
    @NotNull
    public static final String LABEL = "_UPDATE_VERSION";

    public UpdateVersionLabel(@NotNull BuiltinSolution solution, @NotNull String baseVersion, @NotNull String updateVersion) {
        Intrinsics.checkNotNullParameter((Object)solution, (String)"solution");
        Intrinsics.checkNotNullParameter((Object)baseVersion, (String)"baseVersion");
        Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
        this.solution = solution;
        this.baseVersion = baseVersion;
        this.updateVersion = updateVersion;
    }

    @NotNull
    public final BuiltinSolution getSolution() {
        return this.solution;
    }

    @NotNull
    public final String getBaseVersion() {
        return this.baseVersion;
    }

    @NotNull
    public final String getUpdateVersion() {
        return this.updateVersion;
    }

    @NotNull
    public final String buildLabel() {
        Object[] objectArray = new String[]{this.solution.getSolutionType().name(), this.baseVersion, this.updateVersion};
        return ArraysKt.joinToString$default((Object[])objectArray, (CharSequence)"/", null, null, (int)0, null, null, (int)62, null);
    }

    @NotNull
    public final BuiltinSolution component1() {
        return this.solution;
    }

    @NotNull
    public final String component2() {
        return this.baseVersion;
    }

    @NotNull
    public final String component3() {
        return this.updateVersion;
    }

    @NotNull
    public final UpdateVersionLabel copy(@NotNull BuiltinSolution solution, @NotNull String baseVersion, @NotNull String updateVersion) {
        Intrinsics.checkNotNullParameter((Object)solution, (String)"solution");
        Intrinsics.checkNotNullParameter((Object)baseVersion, (String)"baseVersion");
        Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
        return new UpdateVersionLabel(solution, baseVersion, updateVersion);
    }

    public static /* synthetic */ UpdateVersionLabel copy$default(UpdateVersionLabel updateVersionLabel, BuiltinSolution builtinSolution, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolution = updateVersionLabel.solution;
        }
        if ((n & 2) != 0) {
            string = updateVersionLabel.baseVersion;
        }
        if ((n & 4) != 0) {
            string2 = updateVersionLabel.updateVersion;
        }
        return updateVersionLabel.copy(builtinSolution, string, string2);
    }

    @NotNull
    public String toString() {
        return "UpdateVersionLabel(solution=" + this.solution + ", baseVersion=" + this.baseVersion + ", updateVersion=" + this.updateVersion + ")";
    }

    public int hashCode() {
        int result = this.solution.hashCode();
        result = result * 31 + this.baseVersion.hashCode();
        result = result * 31 + this.updateVersion.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateVersionLabel)) {
            return false;
        }
        UpdateVersionLabel updateVersionLabel = (UpdateVersionLabel)other;
        if (this.solution != updateVersionLabel.solution) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.baseVersion, (Object)updateVersionLabel.baseVersion)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updateVersion, (Object)updateVersionLabel.updateVersion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateVersionLabel$Companion;", "", "()V", "LABEL", "", "parseLabel", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateVersionLabel;", "label", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nUpdateVersionLabel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateVersionLabel.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateVersionLabel$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,39:1\n1137#2,2:40\n*S KotlinDebug\n*F\n+ 1 UpdateVersionLabel.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateVersionLabel$Companion\n*L\n17#1:40,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final UpdateVersionLabel parseLabel(@NotNull String label) {
            Object object;
            Intrinsics.checkNotNullParameter((Object)label, (String)"label");
            Object object2 = this;
            try {
                BuiltinSolution element$iv;
                List parts;
                block4: {
                    Companion $this$parseLabel_u24lambda_u241 = object2;
                    boolean bl = false;
                    String[] stringArray = new String[]{"/"};
                    parts = StringsKt.split$default((CharSequence)label, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
                    BuiltinSolution[] $this$first$iv = BuiltinSolution.values();
                    boolean $i$f$first = false;
                    int n = $this$first$iv.length;
                    for (int i = 0; i < n; ++i) {
                        BuiltinSolution builtinSolution = element$iv = $this$first$iv[i];
                        boolean bl2 = false;
                        if (!Intrinsics.areEqual((Object)builtinSolution.getSolutionType().name(), parts.get(0))) {
                            continue;
                        }
                        break block4;
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                BuiltinSolution solution = element$iv;
                object = Result.constructor-impl((Object)new UpdateVersionLabel(solution, (String)parts.get(1), (String)parts.get(2)));
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            object2 = object;
            return (UpdateVersionLabel)(Result.isFailure-impl((Object)object2) ? null : object2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

