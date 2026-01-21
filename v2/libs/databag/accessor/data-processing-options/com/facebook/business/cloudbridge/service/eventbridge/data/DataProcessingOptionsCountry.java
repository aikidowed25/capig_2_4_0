/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonValue
 *  com.fasterxml.jackson.databind.annotation.JsonDeserialize
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountryDeserializer;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@JsonDeserialize(using=DataProcessingOptionsCountryDeserializer.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "", "countryCode", "", "(Ljava/lang/String;II)V", "getCountryCode", "()I", "GEO_LOCATION", "UNITED_STATES", "signals.cloudbridge.v2.libs.databag.accessor.data-processing-options.jar-java17"})
public final class DataProcessingOptionsCountry
extends Enum<DataProcessingOptionsCountry> {
    @JsonValue
    private final int countryCode;
    public static final /* enum */ DataProcessingOptionsCountry GEO_LOCATION = new DataProcessingOptionsCountry(0);
    public static final /* enum */ DataProcessingOptionsCountry UNITED_STATES = new DataProcessingOptionsCountry(1);
    private static final /* synthetic */ DataProcessingOptionsCountry[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DataProcessingOptionsCountry(int countryCode) {
        this.countryCode = countryCode;
    }

    public final int getCountryCode() {
        return this.countryCode;
    }

    public static DataProcessingOptionsCountry[] values() {
        return (DataProcessingOptionsCountry[])$VALUES.clone();
    }

    public static DataProcessingOptionsCountry valueOf(String value) {
        return Enum.valueOf(DataProcessingOptionsCountry.class, value);
    }

    @NotNull
    public static EnumEntries<DataProcessingOptionsCountry> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dataProcessingOptionsCountryArray = new DataProcessingOptionsCountry[]{DataProcessingOptionsCountry.GEO_LOCATION, DataProcessingOptionsCountry.UNITED_STATES};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

