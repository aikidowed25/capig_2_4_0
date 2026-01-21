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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "", "(Ljava/lang/String;I)V", "NONE", "API_KEY", "BASIC", "CLIENT_CREDENTIALS", "JSON_WEB_TOKEN", "BEARER_TOKEN", "UNKNOWN", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class AuthType
extends Enum<AuthType> {
    public static final /* enum */ AuthType NONE = new AuthType();
    public static final /* enum */ AuthType API_KEY = new AuthType();
    public static final /* enum */ AuthType BASIC = new AuthType();
    public static final /* enum */ AuthType CLIENT_CREDENTIALS = new AuthType();
    public static final /* enum */ AuthType JSON_WEB_TOKEN = new AuthType();
    public static final /* enum */ AuthType BEARER_TOKEN = new AuthType();
    public static final /* enum */ AuthType UNKNOWN = new AuthType();
    private static final /* synthetic */ AuthType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AuthType[] values() {
        return (AuthType[])$VALUES.clone();
    }

    public static AuthType valueOf(String value) {
        return Enum.valueOf(AuthType.class, value);
    }

    @NotNull
    public static EnumEntries<AuthType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = authTypeArray = new AuthType[]{AuthType.NONE, AuthType.API_KEY, AuthType.BASIC, AuthType.CLIENT_CREDENTIALS, AuthType.JSON_WEB_TOKEN, AuthType.BEARER_TOKEN, AuthType.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

