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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "", "(Ljava/lang/String;I)V", "META_CONVERSIONS_API", "PRIVATE_META_CONVERSIONS_API", "CUSTOM_HTTP_API", "AUDIENCE_STORAGE", "GOOGLE_BIGQUERY_API", "UNKNOWN", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class DataDestinationType
extends Enum<DataDestinationType> {
    public static final /* enum */ DataDestinationType META_CONVERSIONS_API = new DataDestinationType();
    public static final /* enum */ DataDestinationType PRIVATE_META_CONVERSIONS_API = new DataDestinationType();
    public static final /* enum */ DataDestinationType CUSTOM_HTTP_API = new DataDestinationType();
    public static final /* enum */ DataDestinationType AUDIENCE_STORAGE = new DataDestinationType();
    public static final /* enum */ DataDestinationType GOOGLE_BIGQUERY_API = new DataDestinationType();
    public static final /* enum */ DataDestinationType UNKNOWN = new DataDestinationType();
    private static final /* synthetic */ DataDestinationType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DataDestinationType[] values() {
        return (DataDestinationType[])$VALUES.clone();
    }

    public static DataDestinationType valueOf(String value) {
        return Enum.valueOf(DataDestinationType.class, value);
    }

    @NotNull
    public static EnumEntries<DataDestinationType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dataDestinationTypeArray = new DataDestinationType[]{DataDestinationType.META_CONVERSIONS_API, DataDestinationType.PRIVATE_META_CONVERSIONS_API, DataDestinationType.CUSTOM_HTTP_API, DataDestinationType.AUDIENCE_STORAGE, DataDestinationType.GOOGLE_BIGQUERY_API, DataDestinationType.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

