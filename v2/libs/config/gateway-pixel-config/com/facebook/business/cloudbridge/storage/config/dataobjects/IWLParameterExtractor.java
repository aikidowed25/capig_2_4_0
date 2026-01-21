/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "CONSTANT_VALUE", "CSS", "GLOBAL_VARIABLE", "GTM", "JSON_LD", "META_TAG", "OPEN_GRAPH", "RDFA", "SCHEMA_DOT_ORG", "URI", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class IWLParameterExtractor
extends Enum<IWLParameterExtractor> {
    @NotNull
    private final String type;
    public static final /* enum */ IWLParameterExtractor CONSTANT_VALUE = new IWLParameterExtractor("CONSTANT_VALUE");
    public static final /* enum */ IWLParameterExtractor CSS = new IWLParameterExtractor("CSS");
    public static final /* enum */ IWLParameterExtractor GLOBAL_VARIABLE = new IWLParameterExtractor("GLOBAL_VARIABLE");
    public static final /* enum */ IWLParameterExtractor GTM = new IWLParameterExtractor("GTM");
    public static final /* enum */ IWLParameterExtractor JSON_LD = new IWLParameterExtractor("JSON_LD");
    public static final /* enum */ IWLParameterExtractor META_TAG = new IWLParameterExtractor("META_TAG");
    public static final /* enum */ IWLParameterExtractor OPEN_GRAPH = new IWLParameterExtractor("OPEN_GRAPH");
    public static final /* enum */ IWLParameterExtractor RDFA = new IWLParameterExtractor("RDFA");
    public static final /* enum */ IWLParameterExtractor SCHEMA_DOT_ORG = new IWLParameterExtractor("SCHEMA_DOT_ORG");
    public static final /* enum */ IWLParameterExtractor URI = new IWLParameterExtractor("URI");
    private static final /* synthetic */ IWLParameterExtractor[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private IWLParameterExtractor(String type) {
        this.type = type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public static IWLParameterExtractor[] values() {
        return (IWLParameterExtractor[])$VALUES.clone();
    }

    public static IWLParameterExtractor valueOf(String value) {
        return Enum.valueOf(IWLParameterExtractor.class, value);
    }

    @NotNull
    public static EnumEntries<IWLParameterExtractor> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = iWLParameterExtractorArray = new IWLParameterExtractor[]{IWLParameterExtractor.CONSTANT_VALUE, IWLParameterExtractor.CSS, IWLParameterExtractor.GLOBAL_VARIABLE, IWLParameterExtractor.GTM, IWLParameterExtractor.JSON_LD, IWLParameterExtractor.META_TAG, IWLParameterExtractor.OPEN_GRAPH, IWLParameterExtractor.RDFA, IWLParameterExtractor.SCHEMA_DOT_ORG, IWLParameterExtractor.URI};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

