/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSetSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.dataset.health;

import com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSetSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthValue;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSetSpecificConfigObject;", "dataSetHealth", "Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;", "(Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;)V", "getDataSetHealth", "()Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;", "setDataSetHealth", "getKey", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class DataSetHealthValue
extends DataSetSpecificConfigObject {
    @Nullable
    private DataSetHealthCheck dataSetHealth;

    public DataSetHealthValue(@Nullable DataSetHealthCheck dataSetHealth) {
        this.dataSetHealth = dataSetHealth;
    }

    public /* synthetic */ DataSetHealthValue(DataSetHealthCheck dataSetHealthCheck, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            dataSetHealthCheck = null;
        }
        this(dataSetHealthCheck);
    }

    @JsonProperty(value="dataSetHealth")
    @Nullable
    public final DataSetHealthCheck getDataSetHealth() {
        return this.dataSetHealth;
    }

    public final void setDataSetHealth(@Nullable DataSetHealthCheck dataSetHealthCheck) {
        this.dataSetHealth = dataSetHealthCheck;
    }

    @NotNull
    public String getKey() {
        return "DATASET_HEALTH_VALUE";
    }

    public DataSetHealthValue() {
        this(null, 1, null);
    }
}

