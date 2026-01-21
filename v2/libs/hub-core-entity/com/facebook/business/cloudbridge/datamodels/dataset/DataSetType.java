/*
 * Decompiled with CFR 0.152.
 */
package com.facebook.business.cloudbridge.datamodels.dataset;

public enum DataSetType {
    PIXEL("PIXEL"),
    INDEPENDENT_PIXEL("INDEPENDENT_PIXEL"),
    ADVERTISER_HOSTED_SDK("ADVERTISER_HOSTED_SDK"),
    EMPTY("EMPTY"),
    UNKNOWN("UNKNOWN");

    public final String type;

    private DataSetType(String type) {
        this.type = type;
    }

    public static DataSetType getDataSetType(String value) {
        for (DataSetType dataSetType : DataSetType.values()) {
            if (!value.equals(dataSetType.type)) continue;
            return dataSetType;
        }
        return UNKNOWN;
    }
}

