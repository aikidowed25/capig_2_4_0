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
package com.meta.business.cloudbridge.pipeline.observers;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "PURCHASE_EVENT_MISSING_VALUE", "PURCHASE_EVENT_WITH_INVALID_VALUE", "SDK_VERSION_OUTDATED", "SERVER_VERSION_OUTDATED", "MISS_EVENT_NAME", "Companion", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDiagnosticCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,45:1\n37#2,2:46\n*S KotlinDebug\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode\n*L\n38#1:46,2\n*E\n"})
public final class DiagnosticEventCode
extends Enum<DiagnosticEventCode> {
    @NotNull
    public static final Companion Companion;
    private final int code;
    @NotNull
    private static final DiagnosticEventCode[] VALUES;
    public static final /* enum */ DiagnosticEventCode PURCHASE_EVENT_MISSING_VALUE;
    public static final /* enum */ DiagnosticEventCode PURCHASE_EVENT_WITH_INVALID_VALUE;
    public static final /* enum */ DiagnosticEventCode SDK_VERSION_OUTDATED;
    public static final /* enum */ DiagnosticEventCode SERVER_VERSION_OUTDATED;
    public static final /* enum */ DiagnosticEventCode MISS_EVENT_NAME;
    private static final /* synthetic */ DiagnosticEventCode[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DiagnosticEventCode(int code) {
        this.code = code;
    }

    public final int getCode() {
        return this.code;
    }

    public static DiagnosticEventCode[] values() {
        return (DiagnosticEventCode[])$VALUES.clone();
    }

    public static DiagnosticEventCode valueOf(String value) {
        return Enum.valueOf(DiagnosticEventCode.class, value);
    }

    @NotNull
    public static EnumEntries<DiagnosticEventCode> getEntries() {
        return $ENTRIES;
    }

    static {
        PURCHASE_EVENT_MISSING_VALUE = new DiagnosticEventCode(106);
        PURCHASE_EVENT_WITH_INVALID_VALUE = new DiagnosticEventCode(107);
        SDK_VERSION_OUTDATED = new DiagnosticEventCode(110);
        SERVER_VERSION_OUTDATED = new DiagnosticEventCode(111);
        MISS_EVENT_NAME = new DiagnosticEventCode(200);
        $VALUES = diagnosticEventCodeArray = new DiagnosticEventCode[]{DiagnosticEventCode.PURCHASE_EVENT_MISSING_VALUE, DiagnosticEventCode.PURCHASE_EVENT_WITH_INVALID_VALUE, DiagnosticEventCode.SDK_VERSION_OUTDATED, DiagnosticEventCode.SERVER_VERSION_OUTDATED, DiagnosticEventCode.MISS_EVENT_NAME};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
        Collection $this$toTypedArray$iv = (Collection)DiagnosticEventCode.getEntries();
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        VALUES = thisCollection$iv.toArray(new DiagnosticEventCode[0]);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006\u00a8\u0006\f"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode$Companion;", "", "()V", "VALUES", "", "Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode;", "[Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode;", "fromInt", "value", "", "fromName", "", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDiagnosticCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,45:1\n1310#2,2:46\n1310#2,2:48\n*S KotlinDebug\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode$Companion\n*L\n40#1:46,2\n42#1:48,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final DiagnosticEventCode fromInt(int value) {
            DiagnosticEventCode diagnosticEventCode;
            block1: {
                DiagnosticEventCode[] $this$firstOrNull$iv = VALUES;
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    DiagnosticEventCode element$iv;
                    DiagnosticEventCode it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!(it.getCode() == value)) continue;
                    diagnosticEventCode = element$iv;
                    break block1;
                }
                diagnosticEventCode = null;
            }
            return diagnosticEventCode;
        }

        @Nullable
        public final DiagnosticEventCode fromName(@NotNull String value) {
            DiagnosticEventCode diagnosticEventCode;
            block1: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                DiagnosticEventCode[] $this$firstOrNull$iv = VALUES;
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    DiagnosticEventCode element$iv;
                    DiagnosticEventCode it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)value)) continue;
                    diagnosticEventCode = element$iv;
                    break block1;
                }
                diagnosticEventCode = null;
            }
            return diagnosticEventCode;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

