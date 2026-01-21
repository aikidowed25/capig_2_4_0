/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.plugin.onetrust;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/ConsentOptState;", "", "(Ljava/lang/String;I)V", "OPT_IN", "OPT_OUT", "NO_MATCH", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
public final class ConsentOptState
extends Enum<ConsentOptState> {
    public static final /* enum */ ConsentOptState OPT_IN = new ConsentOptState();
    public static final /* enum */ ConsentOptState OPT_OUT = new ConsentOptState();
    public static final /* enum */ ConsentOptState NO_MATCH = new ConsentOptState();
    private static final /* synthetic */ ConsentOptState[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static ConsentOptState[] values() {
        return (ConsentOptState[])$VALUES.clone();
    }

    public static ConsentOptState valueOf(String value) {
        return Enum.valueOf(ConsentOptState.class, value);
    }

    @NotNull
    public static EnumEntries<ConsentOptState> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = consentOptStateArray = new ConsentOptState[]{ConsentOptState.OPT_IN, ConsentOptState.OPT_OUT, ConsentOptState.NO_MATCH};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

