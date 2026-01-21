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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "", "(Ljava/lang/String;I)V", "META_PIXEL", "ADVERTISER_HOSTED_PIXEL", "ADVERTISER_HOSTED_SDK", "WHATSAPP_CLOUD_API", "WEBHOOK", "FILE_PLTV", "FILE_UPLOAD", "UNKNOWN", "signals.cloudbridge.v2.libs.config.datasource-config.jar-java17"})
public final class DataSourceType
extends Enum<DataSourceType> {
    public static final /* enum */ DataSourceType META_PIXEL = new DataSourceType();
    public static final /* enum */ DataSourceType ADVERTISER_HOSTED_PIXEL = new DataSourceType();
    public static final /* enum */ DataSourceType ADVERTISER_HOSTED_SDK = new DataSourceType();
    public static final /* enum */ DataSourceType WHATSAPP_CLOUD_API = new DataSourceType();
    public static final /* enum */ DataSourceType WEBHOOK = new DataSourceType();
    public static final /* enum */ DataSourceType FILE_PLTV = new DataSourceType();
    public static final /* enum */ DataSourceType FILE_UPLOAD = new DataSourceType();
    public static final /* enum */ DataSourceType UNKNOWN = new DataSourceType();
    private static final /* synthetic */ DataSourceType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DataSourceType[] values() {
        return (DataSourceType[])$VALUES.clone();
    }

    public static DataSourceType valueOf(String value) {
        return Enum.valueOf(DataSourceType.class, value);
    }

    @NotNull
    public static EnumEntries<DataSourceType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dataSourceTypeArray = new DataSourceType[]{DataSourceType.META_PIXEL, DataSourceType.ADVERTISER_HOSTED_PIXEL, DataSourceType.ADVERTISER_HOSTED_SDK, DataSourceType.WHATSAPP_CLOUD_API, DataSourceType.WEBHOOK, DataSourceType.FILE_PLTV, DataSourceType.FILE_UPLOAD, DataSourceType.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

