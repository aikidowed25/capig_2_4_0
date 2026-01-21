/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cloudflare.cloudflareclient;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/RequestType;", "", "(Ljava/lang/String;I)V", "GET", "POST", "DELETE", "PUT", "PATCH", "signals.cloudbridge.v2.libs.cb-cloudflare.jar-java17"})
public final class RequestType
extends Enum<RequestType> {
    public static final /* enum */ RequestType GET = new RequestType();
    public static final /* enum */ RequestType POST = new RequestType();
    public static final /* enum */ RequestType DELETE = new RequestType();
    public static final /* enum */ RequestType PUT = new RequestType();
    public static final /* enum */ RequestType PATCH = new RequestType();
    private static final /* synthetic */ RequestType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static RequestType[] values() {
        return (RequestType[])$VALUES.clone();
    }

    public static RequestType valueOf(String value) {
        return Enum.valueOf(RequestType.class, value);
    }

    @NotNull
    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = requestTypeArray = new RequestType[]{RequestType.GET, RequestType.POST, RequestType.DELETE, RequestType.PUT, RequestType.PATCH};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

