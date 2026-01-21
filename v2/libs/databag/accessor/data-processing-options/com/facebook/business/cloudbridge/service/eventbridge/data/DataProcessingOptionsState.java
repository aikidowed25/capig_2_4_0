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

import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsStateDeserializer;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@JsonDeserialize(using=DataProcessingOptionsStateDeserializer.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "", "stateCode", "", "(Ljava/lang/String;II)V", "getStateCode", "()I", "GEO_LOCATION", "CALIFORNIA", "signals.cloudbridge.v2.libs.databag.accessor.data-processing-options.jar-java17"})
public final class DataProcessingOptionsState
extends Enum<DataProcessingOptionsState> {
    @JsonValue
    private final int stateCode;
    public static final /* enum */ DataProcessingOptionsState GEO_LOCATION = new DataProcessingOptionsState(0);
    public static final /* enum */ DataProcessingOptionsState CALIFORNIA = new DataProcessingOptionsState(1000);
    private static final /* synthetic */ DataProcessingOptionsState[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DataProcessingOptionsState(int stateCode) {
        this.stateCode = stateCode;
    }

    public final int getStateCode() {
        return this.stateCode;
    }

    public static DataProcessingOptionsState[] values() {
        return (DataProcessingOptionsState[])$VALUES.clone();
    }

    public static DataProcessingOptionsState valueOf(String value) {
        return Enum.valueOf(DataProcessingOptionsState.class, value);
    }

    @NotNull
    public static EnumEntries<DataProcessingOptionsState> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dataProcessingOptionsStateArray = new DataProcessingOptionsState[]{DataProcessingOptionsState.GEO_LOCATION, DataProcessingOptionsState.CALIFORNIA};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

