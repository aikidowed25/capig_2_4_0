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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0016"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "NO_EVENT_RECEIVED", "CONFIGURED_EVENT_NOT_RECEIVED", "MISSING_PARAMETER", "SDK_NEEDS_UPGRADE", "SKAN_CONFIG_NOT_VALID", "META_DATASET_NOT_ASSOCIATED_WITH_APP", "DESTINATION_NOT_LINKED", "PIXEL_OPENBRIDGE_INSTANCE_ID_MISMATCH", "NO_EVENT_SENT", "CAPI_ACCESS_TOKEN_ISSUE", "CUSTOM_AUDIENCE_INACTIVE", "CAPI_EVENT_MATCH_QUALITY_LOW", "CAPI_EVENT_MATCH_QUALITY_UNAVAILABLE", "PUBLISH_ERROR_RATE_HIGH", "Companion", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDiagnosticCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,45:1\n37#2,2:46\n*S KotlinDebug\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode\n*L\n21#1:46,2\n*E\n"})
public final class DiagnosticCode
extends Enum<DiagnosticCode> {
    @NotNull
    public static final Companion Companion;
    private final int code;
    @NotNull
    private static final DiagnosticCode[] VALUES;
    public static final /* enum */ DiagnosticCode NO_EVENT_RECEIVED;
    public static final /* enum */ DiagnosticCode CONFIGURED_EVENT_NOT_RECEIVED;
    public static final /* enum */ DiagnosticCode MISSING_PARAMETER;
    public static final /* enum */ DiagnosticCode SDK_NEEDS_UPGRADE;
    public static final /* enum */ DiagnosticCode SKAN_CONFIG_NOT_VALID;
    public static final /* enum */ DiagnosticCode META_DATASET_NOT_ASSOCIATED_WITH_APP;
    public static final /* enum */ DiagnosticCode DESTINATION_NOT_LINKED;
    public static final /* enum */ DiagnosticCode PIXEL_OPENBRIDGE_INSTANCE_ID_MISMATCH;
    public static final /* enum */ DiagnosticCode NO_EVENT_SENT;
    public static final /* enum */ DiagnosticCode CAPI_ACCESS_TOKEN_ISSUE;
    public static final /* enum */ DiagnosticCode CUSTOM_AUDIENCE_INACTIVE;
    public static final /* enum */ DiagnosticCode CAPI_EVENT_MATCH_QUALITY_LOW;
    public static final /* enum */ DiagnosticCode CAPI_EVENT_MATCH_QUALITY_UNAVAILABLE;
    public static final /* enum */ DiagnosticCode PUBLISH_ERROR_RATE_HIGH;
    private static final /* synthetic */ DiagnosticCode[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DiagnosticCode(int code) {
        this.code = code;
    }

    public final int getCode() {
        return this.code;
    }

    public static DiagnosticCode[] values() {
        return (DiagnosticCode[])$VALUES.clone();
    }

    public static DiagnosticCode valueOf(String value) {
        return Enum.valueOf(DiagnosticCode.class, value);
    }

    @NotNull
    public static EnumEntries<DiagnosticCode> getEntries() {
        return $ENTRIES;
    }

    static {
        NO_EVENT_RECEIVED = new DiagnosticCode(100);
        CONFIGURED_EVENT_NOT_RECEIVED = new DiagnosticCode(101);
        MISSING_PARAMETER = new DiagnosticCode(102);
        SDK_NEEDS_UPGRADE = new DiagnosticCode(103);
        SKAN_CONFIG_NOT_VALID = new DiagnosticCode(104);
        META_DATASET_NOT_ASSOCIATED_WITH_APP = new DiagnosticCode(108);
        DESTINATION_NOT_LINKED = new DiagnosticCode(109);
        PIXEL_OPENBRIDGE_INSTANCE_ID_MISMATCH = new DiagnosticCode(112);
        NO_EVENT_SENT = new DiagnosticCode(113);
        CAPI_ACCESS_TOKEN_ISSUE = new DiagnosticCode(201);
        CUSTOM_AUDIENCE_INACTIVE = new DiagnosticCode(203);
        CAPI_EVENT_MATCH_QUALITY_LOW = new DiagnosticCode(204);
        CAPI_EVENT_MATCH_QUALITY_UNAVAILABLE = new DiagnosticCode(205);
        PUBLISH_ERROR_RATE_HIGH = new DiagnosticCode(206);
        $VALUES = diagnosticCodeArray = new DiagnosticCode[]{DiagnosticCode.NO_EVENT_RECEIVED, DiagnosticCode.CONFIGURED_EVENT_NOT_RECEIVED, DiagnosticCode.MISSING_PARAMETER, DiagnosticCode.SDK_NEEDS_UPGRADE, DiagnosticCode.SKAN_CONFIG_NOT_VALID, DiagnosticCode.META_DATASET_NOT_ASSOCIATED_WITH_APP, DiagnosticCode.DESTINATION_NOT_LINKED, DiagnosticCode.PIXEL_OPENBRIDGE_INSTANCE_ID_MISMATCH, DiagnosticCode.NO_EVENT_SENT, DiagnosticCode.CAPI_ACCESS_TOKEN_ISSUE, DiagnosticCode.CUSTOM_AUDIENCE_INACTIVE, DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_LOW, DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_UNAVAILABLE, DiagnosticCode.PUBLISH_ERROR_RATE_HIGH};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
        Collection $this$toTypedArray$iv = (Collection)DiagnosticCode.getEntries();
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        VALUES = thisCollection$iv.toArray(new DiagnosticCode[0]);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006\u00a8\u0006\f"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode$Companion;", "", "()V", "VALUES", "", "Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode;", "[Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode;", "fromInt", "value", "", "fromName", "", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDiagnosticCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,45:1\n1310#2,2:46\n1310#2,2:48\n*S KotlinDebug\n*F\n+ 1 DiagnosticCode.kt\ncom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode$Companion\n*L\n23#1:46,2\n25#1:48,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final DiagnosticCode fromInt(int value) {
            DiagnosticCode diagnosticCode;
            block1: {
                DiagnosticCode[] $this$firstOrNull$iv = VALUES;
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    DiagnosticCode element$iv;
                    DiagnosticCode it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!(it.getCode() == value)) continue;
                    diagnosticCode = element$iv;
                    break block1;
                }
                diagnosticCode = null;
            }
            return diagnosticCode;
        }

        @Nullable
        public final DiagnosticCode fromName(@NotNull String value) {
            DiagnosticCode diagnosticCode;
            block1: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                DiagnosticCode[] $this$firstOrNull$iv = VALUES;
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    DiagnosticCode element$iv;
                    DiagnosticCode it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)value)) continue;
                    diagnosticCode = element$iv;
                    break block1;
                }
                diagnosticCode = null;
            }
            return diagnosticCode;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

