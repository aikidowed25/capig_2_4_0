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
package com.facebook.business.cloudbridge.versioning;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/versioning/SdkCustomHttpStatus;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "SDK_CONFIG_NOT_FOUND", "DATASET_ID_NOT_FOUND", "TENANT_ID_NOT_FOUND", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class SdkCustomHttpStatus
extends Enum<SdkCustomHttpStatus> {
    @NotNull
    public static final Companion Companion;
    private final int code;
    @NotNull
    private static final SdkCustomHttpStatus[] VALUES;
    public static final /* enum */ SdkCustomHttpStatus SDK_CONFIG_NOT_FOUND;
    public static final /* enum */ SdkCustomHttpStatus DATASET_ID_NOT_FOUND;
    public static final /* enum */ SdkCustomHttpStatus TENANT_ID_NOT_FOUND;
    private static final /* synthetic */ SdkCustomHttpStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private SdkCustomHttpStatus(int code) {
        this.code = code;
    }

    public final int getCode() {
        return this.code;
    }

    public static SdkCustomHttpStatus[] values() {
        return (SdkCustomHttpStatus[])$VALUES.clone();
    }

    public static SdkCustomHttpStatus valueOf(String value) {
        return Enum.valueOf(SdkCustomHttpStatus.class, value);
    }

    @NotNull
    public static EnumEntries<SdkCustomHttpStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        SDK_CONFIG_NOT_FOUND = new SdkCustomHttpStatus(601);
        DATASET_ID_NOT_FOUND = new SdkCustomHttpStatus(602);
        TENANT_ID_NOT_FOUND = new SdkCustomHttpStatus(603);
        $VALUES = sdkCustomHttpStatusArray = new SdkCustomHttpStatus[]{SdkCustomHttpStatus.SDK_CONFIG_NOT_FOUND, SdkCustomHttpStatus.DATASET_ID_NOT_FOUND, SdkCustomHttpStatus.TENANT_ID_NOT_FOUND};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
        VALUES = SdkCustomHttpStatus.values();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/versioning/SdkCustomHttpStatus$Companion;", "", "()V", "VALUES", "", "Lcom/facebook/business/cloudbridge/versioning/SdkCustomHttpStatus;", "[Lcom/facebook/business/cloudbridge/versioning/SdkCustomHttpStatus;", "fromInt", "value", "", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nSdkCustomHttpStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SdkCustomHttpStatus.kt\ncom/facebook/business/cloudbridge/versioning/SdkCustomHttpStatus$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,14:1\n1310#2,2:15\n*S KotlinDebug\n*F\n+ 1 SdkCustomHttpStatus.kt\ncom/facebook/business/cloudbridge/versioning/SdkCustomHttpStatus$Companion\n*L\n11#1:15,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final SdkCustomHttpStatus fromInt(int value) {
            SdkCustomHttpStatus sdkCustomHttpStatus;
            block1: {
                SdkCustomHttpStatus[] $this$firstOrNull$iv = VALUES;
                boolean $i$f$firstOrNull = false;
                int n = $this$firstOrNull$iv.length;
                for (int i = 0; i < n; ++i) {
                    SdkCustomHttpStatus element$iv;
                    SdkCustomHttpStatus it = element$iv = $this$firstOrNull$iv[i];
                    boolean bl = false;
                    if (!(it.getCode() == value)) continue;
                    sdkCustomHttpStatus = element$iv;
                    break block1;
                }
                sdkCustomHttpStatus = null;
            }
            return sdkCustomHttpStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

