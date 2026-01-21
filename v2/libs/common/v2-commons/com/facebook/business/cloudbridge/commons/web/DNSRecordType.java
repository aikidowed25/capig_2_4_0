/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/DNSRecordType;", "", "(Ljava/lang/String;I)V", "A", "AAAA", "CNAME", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class DNSRecordType
extends Enum<DNSRecordType> {
    public static final /* enum */ DNSRecordType A = new DNSRecordType();
    public static final /* enum */ DNSRecordType AAAA = new DNSRecordType();
    public static final /* enum */ DNSRecordType CNAME = new DNSRecordType();
    private static final /* synthetic */ DNSRecordType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DNSRecordType[] values() {
        return (DNSRecordType[])$VALUES.clone();
    }

    public static DNSRecordType valueOf(String value) {
        return Enum.valueOf(DNSRecordType.class, value);
    }

    @NotNull
    public static EnumEntries<DNSRecordType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dNSRecordTypeArray = new DNSRecordType[]{DNSRecordType.A, DNSRecordType.AAAA, DNSRecordType.CNAME};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

