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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/MMPSkanConfigMode;", "", "(Ljava/lang/String;I)V", "CONVERSION", "CUSTOM", "ENGAGEMENT", "FUNNEL", "REVENUE", "UNKNOWN", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class MMPSkanConfigMode
extends Enum<MMPSkanConfigMode> {
    public static final /* enum */ MMPSkanConfigMode CONVERSION = new MMPSkanConfigMode();
    public static final /* enum */ MMPSkanConfigMode CUSTOM = new MMPSkanConfigMode();
    public static final /* enum */ MMPSkanConfigMode ENGAGEMENT = new MMPSkanConfigMode();
    public static final /* enum */ MMPSkanConfigMode FUNNEL = new MMPSkanConfigMode();
    public static final /* enum */ MMPSkanConfigMode REVENUE = new MMPSkanConfigMode();
    public static final /* enum */ MMPSkanConfigMode UNKNOWN = new MMPSkanConfigMode();
    private static final /* synthetic */ MMPSkanConfigMode[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static MMPSkanConfigMode[] values() {
        return (MMPSkanConfigMode[])$VALUES.clone();
    }

    public static MMPSkanConfigMode valueOf(String value) {
        return Enum.valueOf(MMPSkanConfigMode.class, value);
    }

    @NotNull
    public static EnumEntries<MMPSkanConfigMode> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = mMPSkanConfigModeArray = new MMPSkanConfigMode[]{MMPSkanConfigMode.CONVERSION, MMPSkanConfigMode.CUSTOM, MMPSkanConfigMode.ENGAGEMENT, MMPSkanConfigMode.FUNNEL, MMPSkanConfigMode.REVENUE, MMPSkanConfigMode.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

