/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "solutionName", "", "humanReadableName", "namespace", "(Ljava/lang/String;ILcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHumanReadableName", "()Ljava/lang/String;", "getNamespace", "getSolutionName", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "HUB", "CAPIG", "Companion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class BuiltinSolution
extends Enum<BuiltinSolution> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final String solutionName;
    @NotNull
    private final String humanReadableName;
    @NotNull
    private final String namespace;
    public static final /* enum */ BuiltinSolution HUB;
    public static final /* enum */ BuiltinSolution CAPIG;
    private static final /* synthetic */ BuiltinSolution[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private BuiltinSolution(BuiltinSolutionType solutionType, String solutionName, String humanReadableName, String namespace) {
        this.solutionType = solutionType;
        this.solutionName = solutionName;
        this.humanReadableName = humanReadableName;
        this.namespace = namespace;
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getSolutionName() {
        return this.solutionName;
    }

    @NotNull
    public final String getHumanReadableName() {
        return this.humanReadableName;
    }

    @NotNull
    public final String getNamespace() {
        return this.namespace;
    }

    public static BuiltinSolution[] values() {
        return (BuiltinSolution[])$VALUES.clone();
    }

    public static BuiltinSolution valueOf(String value) {
        return Enum.valueOf(BuiltinSolution.class, value);
    }

    @NotNull
    public static EnumEntries<BuiltinSolution> getEntries() {
        return $ENTRIES;
    }

    static {
        HUB = new BuiltinSolution(BuiltinSolutionType.FSH, "hub", "Solutions Installer", "cloudbridge");
        CAPIG = new BuiltinSolution(BuiltinSolutionType.CAPIG, "capig", "Conversions API Gateway", "capig");
        $VALUES = builtinSolutionArray = new BuiltinSolution[]{BuiltinSolution.HUB, BuiltinSolution.CAPIG};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution$Companion;", "", "()V", "fromSolutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nBuiltinSolution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSolution.kt\ncom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,34:1\n1137#2,2:35\n*S KotlinDebug\n*F\n+ 1 BuiltinSolution.kt\ncom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution$Companion\n*L\n30#1:35,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BuiltinSolution fromSolutionType(@Nullable BuiltinSolutionType solutionType) {
            BuiltinSolution element$iv;
            block2: {
                BuiltinSolution[] $this$first$iv = BuiltinSolution.values();
                boolean $i$f$first = false;
                int n = $this$first$iv.length;
                for (int i = 0; i < n; ++i) {
                    BuiltinSolution it = element$iv = $this$first$iv[i];
                    boolean bl = false;
                    if (!(solutionType == it.getSolutionType())) {
                        continue;
                    }
                    break block2;
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
            return element$iv;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

