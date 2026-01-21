/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.cloudbridge.plugin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/cloudbridge/plugin/PluginType;", "", "(Ljava/lang/String;I)V", "META_CAPI", "META_DFCA", "PARTNER_INTEGRATION", "GOOGLE_BIGQUERY", "signals.cloudbridge.cloudbridge-root.plugin-manager.jar-java17"})
public final class PluginType
extends Enum<PluginType> {
    public static final /* enum */ PluginType META_CAPI = new PluginType();
    public static final /* enum */ PluginType META_DFCA = new PluginType();
    public static final /* enum */ PluginType PARTNER_INTEGRATION = new PluginType();
    public static final /* enum */ PluginType GOOGLE_BIGQUERY = new PluginType();
    private static final /* synthetic */ PluginType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static PluginType[] values() {
        return (PluginType[])$VALUES.clone();
    }

    public static PluginType valueOf(String value) {
        return Enum.valueOf(PluginType.class, value);
    }

    @NotNull
    public static EnumEntries<PluginType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = pluginTypeArray = new PluginType[]{PluginType.META_CAPI, PluginType.META_DFCA, PluginType.PARTNER_INTEGRATION, PluginType.GOOGLE_BIGQUERY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

