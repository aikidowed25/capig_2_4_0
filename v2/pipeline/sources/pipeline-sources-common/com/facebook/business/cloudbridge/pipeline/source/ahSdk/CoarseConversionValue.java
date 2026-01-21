/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseConversionValue;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "HIGH", "LOW", "MEDIUM", "NONE", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class CoarseConversionValue
extends Enum<CoarseConversionValue> {
    @NotNull
    private final String value;
    public static final /* enum */ CoarseConversionValue HIGH = new CoarseConversionValue("high");
    public static final /* enum */ CoarseConversionValue LOW = new CoarseConversionValue("low");
    public static final /* enum */ CoarseConversionValue MEDIUM = new CoarseConversionValue("medium");
    public static final /* enum */ CoarseConversionValue NONE = new CoarseConversionValue("none");
    private static final /* synthetic */ CoarseConversionValue[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private CoarseConversionValue(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static CoarseConversionValue[] values() {
        return (CoarseConversionValue[])$VALUES.clone();
    }

    public static CoarseConversionValue valueOf(String value) {
        return Enum.valueOf(CoarseConversionValue.class, value);
    }

    @NotNull
    public static EnumEntries<CoarseConversionValue> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = coarseConversionValueArray = new CoarseConversionValue[]{CoarseConversionValue.HIGH, CoarseConversionValue.LOW, CoarseConversionValue.MEDIUM, CoarseConversionValue.NONE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

