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
 */
package com.facebook.business.cloudbridge.infra.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BuildType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEV", "ALPHA", "BETA", "PROD", "UNKNOWN", "Companion", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class BuildType
extends Enum<BuildType> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String value;
    public static final /* enum */ BuildType DEV;
    public static final /* enum */ BuildType ALPHA;
    public static final /* enum */ BuildType BETA;
    public static final /* enum */ BuildType PROD;
    public static final /* enum */ BuildType UNKNOWN;
    private static final /* synthetic */ BuildType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private BuildType(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static BuildType[] values() {
        return (BuildType[])$VALUES.clone();
    }

    public static BuildType valueOf(String value) {
        return Enum.valueOf(BuildType.class, value);
    }

    @NotNull
    public static EnumEntries<BuildType> getEntries() {
        return $ENTRIES;
    }

    static {
        DEV = new BuildType("dev");
        ALPHA = new BuildType("alpha");
        BETA = new BuildType("beta");
        PROD = new BuildType("prod");
        UNKNOWN = new BuildType("unknown");
        $VALUES = buildTypeArray = new BuildType[]{BuildType.DEV, BuildType.ALPHA, BuildType.BETA, BuildType.PROD, BuildType.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BuildType$Companion;", "", "()V", "fromString", "Lcom/facebook/business/cloudbridge/infra/core/BuildType;", "value", "", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nBuildType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildType.kt\ncom/facebook/business/cloudbridge/infra/core/BuildType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n1310#2,2:18\n*S KotlinDebug\n*F\n+ 1 BuildType.kt\ncom/facebook/business/cloudbridge/infra/core/BuildType$Companion\n*L\n13#1:18,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BuildType fromString(@NotNull String value) {
            BuildType buildType;
            BuildType buildType2;
            block2: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                BuildType[] $this$firstOrNull$iv = BuildType.values();
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    BuildType element$iv;
                    BuildType it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getValue(), (Object)value)) continue;
                    buildType2 = element$iv;
                    break block2;
                }
                buildType2 = buildType = null;
            }
            if (buildType2 == null) {
                buildType = UNKNOWN;
            }
            return buildType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

