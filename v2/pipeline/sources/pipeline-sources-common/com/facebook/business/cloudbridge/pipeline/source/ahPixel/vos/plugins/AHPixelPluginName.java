/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginName;", "", "(Ljava/lang/String;I)V", "FIRST_PARTY_COOKIE", "AUTOMATIC_ADVANCED_MATCHING", "AUTOMATIC_ADVANCED_MATCHING_FOR_PARTNER_INTEGRATION", "AUTOMATIC_FORK_META_PIXEL_EVENT", "EST_RULE_ENGINE", "IWL_PARAMETERS", "IWL_BOOTSTRAPPER", "TEST_EVENT_SESSION", "JS_TIME_PROFILING", "UNHASH_CONTACT_DATA", "EVENT_FILTER", "CUSTOM_INTEGRITY_SCRIPT", "AUTOMATIC_PARAMETERS", "CONSENT_STATUS", "CLIENT_HINTS", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AHPixelPluginName
extends Enum<AHPixelPluginName> {
    public static final /* enum */ AHPixelPluginName FIRST_PARTY_COOKIE = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName AUTOMATIC_ADVANCED_MATCHING = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName AUTOMATIC_ADVANCED_MATCHING_FOR_PARTNER_INTEGRATION = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName AUTOMATIC_FORK_META_PIXEL_EVENT = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName EST_RULE_ENGINE = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName IWL_PARAMETERS = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName IWL_BOOTSTRAPPER = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName TEST_EVENT_SESSION = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName JS_TIME_PROFILING = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName UNHASH_CONTACT_DATA = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName EVENT_FILTER = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName CUSTOM_INTEGRITY_SCRIPT = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName AUTOMATIC_PARAMETERS = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName CONSENT_STATUS = new AHPixelPluginName();
    public static final /* enum */ AHPixelPluginName CLIENT_HINTS = new AHPixelPluginName();
    private static final /* synthetic */ AHPixelPluginName[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AHPixelPluginName[] values() {
        return (AHPixelPluginName[])$VALUES.clone();
    }

    public static AHPixelPluginName valueOf(String value) {
        return Enum.valueOf(AHPixelPluginName.class, value);
    }

    @NotNull
    public static EnumEntries<AHPixelPluginName> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = aHPixelPluginNameArray = new AHPixelPluginName[]{AHPixelPluginName.FIRST_PARTY_COOKIE, AHPixelPluginName.AUTOMATIC_ADVANCED_MATCHING, AHPixelPluginName.AUTOMATIC_ADVANCED_MATCHING_FOR_PARTNER_INTEGRATION, AHPixelPluginName.AUTOMATIC_FORK_META_PIXEL_EVENT, AHPixelPluginName.EST_RULE_ENGINE, AHPixelPluginName.IWL_PARAMETERS, AHPixelPluginName.IWL_BOOTSTRAPPER, AHPixelPluginName.TEST_EVENT_SESSION, AHPixelPluginName.JS_TIME_PROFILING, AHPixelPluginName.UNHASH_CONTACT_DATA, AHPixelPluginName.EVENT_FILTER, AHPixelPluginName.CUSTOM_INTEGRITY_SCRIPT, AHPixelPluginName.AUTOMATIC_PARAMETERS, AHPixelPluginName.CONSENT_STATUS, AHPixelPluginName.CLIENT_HINTS};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

