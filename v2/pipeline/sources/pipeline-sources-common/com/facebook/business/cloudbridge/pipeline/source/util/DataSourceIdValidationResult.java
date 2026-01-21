/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdValidationResult;", "", "(Ljava/lang/String;I)V", "OK", "ID_MISSING", "ID_NOT_ONBOARDED", "TENANT_INACTIVE", "DATA_SOURCE_DISABLED", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class DataSourceIdValidationResult
extends Enum<DataSourceIdValidationResult> {
    public static final /* enum */ DataSourceIdValidationResult OK = new DataSourceIdValidationResult();
    public static final /* enum */ DataSourceIdValidationResult ID_MISSING = new DataSourceIdValidationResult();
    public static final /* enum */ DataSourceIdValidationResult ID_NOT_ONBOARDED = new DataSourceIdValidationResult();
    public static final /* enum */ DataSourceIdValidationResult TENANT_INACTIVE = new DataSourceIdValidationResult();
    public static final /* enum */ DataSourceIdValidationResult DATA_SOURCE_DISABLED = new DataSourceIdValidationResult();
    private static final /* synthetic */ DataSourceIdValidationResult[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DataSourceIdValidationResult[] values() {
        return (DataSourceIdValidationResult[])$VALUES.clone();
    }

    public static DataSourceIdValidationResult valueOf(String value) {
        return Enum.valueOf(DataSourceIdValidationResult.class, value);
    }

    @NotNull
    public static EnumEntries<DataSourceIdValidationResult> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dataSourceIdValidationResultArray = new DataSourceIdValidationResult[]{DataSourceIdValidationResult.OK, DataSourceIdValidationResult.ID_MISSING, DataSourceIdValidationResult.ID_NOT_ONBOARDED, DataSourceIdValidationResult.TENANT_INACTIVE, DataSourceIdValidationResult.DATA_SOURCE_DISABLED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

