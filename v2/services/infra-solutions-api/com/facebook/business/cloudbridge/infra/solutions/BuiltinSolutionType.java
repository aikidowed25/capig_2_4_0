/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "", "(Ljava/lang/String;I)V", "CAPIG", "FSH", "Companion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class BuiltinSolutionType
extends Enum<BuiltinSolutionType> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ BuiltinSolutionType CAPIG;
    public static final /* enum */ BuiltinSolutionType FSH;
    private static final /* synthetic */ BuiltinSolutionType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static BuiltinSolutionType[] values() {
        return (BuiltinSolutionType[])$VALUES.clone();
    }

    public static BuiltinSolutionType valueOf(String value) {
        return Enum.valueOf(BuiltinSolutionType.class, value);
    }

    @NotNull
    public static EnumEntries<BuiltinSolutionType> getEntries() {
        return $ENTRIES;
    }

    static {
        CAPIG = new BuiltinSolutionType();
        FSH = new BuiltinSolutionType();
        $VALUES = builtinSolutionTypeArray = new BuiltinSolutionType[]{BuiltinSolutionType.CAPIG, BuiltinSolutionType.FSH};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "name", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nBuiltinSolutionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSolutionType.kt\ncom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n1#2:14\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final BuiltinSolutionType from(@NotNull String name) {
            BuiltinSolutionType builtinSolutionType;
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                BuiltinSolutionType[] builtinSolutionTypeArray = BuiltinSolutionType.values();
                int n = builtinSolutionTypeArray.length;
                for (int i = 0; i < n; ++i) {
                    BuiltinSolutionType builtinSolutionType2;
                    BuiltinSolutionType it = builtinSolutionType2 = builtinSolutionTypeArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    builtinSolutionType = builtinSolutionType2;
                    break block1;
                }
                builtinSolutionType = null;
            }
            return builtinSolutionType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

