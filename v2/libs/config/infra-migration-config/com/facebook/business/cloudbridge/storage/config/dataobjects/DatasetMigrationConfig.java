/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.datamodels.dataset.DataSetType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J\b\u0010\u001e\u001a\u00020\u0003H\u0017J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "id", "", "name", "dataSetType", "Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;", "dataSetAlreadyPresent", "", "datasetMigrationResult", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;ZLcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;)V", "getDataSetAlreadyPresent", "()Z", "getDataSetType", "()Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;", "getDatasetMigrationResult", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class DatasetMigrationConfig
extends BaseConfigObject {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final DataSetType dataSetType;
    private final boolean dataSetAlreadyPresent;
    @NotNull
    private final EntityMigrationResult datasetMigrationResult;

    public DatasetMigrationConfig(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="DATASET_TYPE") @NotNull DataSetType dataSetType, @JsonProperty(value="DATASET_ALREADY_PRESENT") boolean dataSetAlreadyPresent, @JsonProperty(value="DATASET_MIGRATION_STATUS") @NotNull EntityMigrationResult datasetMigrationResult) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)dataSetType, (String)"dataSetType");
        Intrinsics.checkNotNullParameter((Object)datasetMigrationResult, (String)"datasetMigrationResult");
        this.id = id;
        this.name = name;
        this.dataSetType = dataSetType;
        this.dataSetAlreadyPresent = dataSetAlreadyPresent;
        this.datasetMigrationResult = datasetMigrationResult;
    }

    public /* synthetic */ DatasetMigrationConfig(String string, String string2, DataSetType dataSetType, boolean bl, EntityMigrationResult entityMigrationResult, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            bl = false;
        }
        if ((n & 0x10) != 0) {
            entityMigrationResult = new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, "", null, 4, null);
        }
        this(string, string2, dataSetType, bl, entityMigrationResult);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final DataSetType getDataSetType() {
        return this.dataSetType;
    }

    public final boolean getDataSetAlreadyPresent() {
        return this.dataSetAlreadyPresent;
    }

    @NotNull
    public final EntityMigrationResult getDatasetMigrationResult() {
        return this.datasetMigrationResult;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "DATASET_MIGRATION_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final DataSetType component3() {
        return this.dataSetType;
    }

    public final boolean component4() {
        return this.dataSetAlreadyPresent;
    }

    @NotNull
    public final EntityMigrationResult component5() {
        return this.datasetMigrationResult;
    }

    @NotNull
    public final DatasetMigrationConfig copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="DATASET_TYPE") @NotNull DataSetType dataSetType, @JsonProperty(value="DATASET_ALREADY_PRESENT") boolean dataSetAlreadyPresent, @JsonProperty(value="DATASET_MIGRATION_STATUS") @NotNull EntityMigrationResult datasetMigrationResult) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)dataSetType, (String)"dataSetType");
        Intrinsics.checkNotNullParameter((Object)datasetMigrationResult, (String)"datasetMigrationResult");
        return new DatasetMigrationConfig(id, name, dataSetType, dataSetAlreadyPresent, datasetMigrationResult);
    }

    public static /* synthetic */ DatasetMigrationConfig copy$default(DatasetMigrationConfig datasetMigrationConfig, String string, String string2, DataSetType dataSetType, boolean bl, EntityMigrationResult entityMigrationResult, int n, Object object) {
        if ((n & 1) != 0) {
            string = datasetMigrationConfig.id;
        }
        if ((n & 2) != 0) {
            string2 = datasetMigrationConfig.name;
        }
        if ((n & 4) != 0) {
            dataSetType = datasetMigrationConfig.dataSetType;
        }
        if ((n & 8) != 0) {
            bl = datasetMigrationConfig.dataSetAlreadyPresent;
        }
        if ((n & 0x10) != 0) {
            entityMigrationResult = datasetMigrationConfig.datasetMigrationResult;
        }
        return datasetMigrationConfig.copy(string, string2, dataSetType, bl, entityMigrationResult);
    }

    @NotNull
    public String toString() {
        return "DatasetMigrationConfig(id=" + this.id + ", name=" + this.name + ", dataSetType=" + this.dataSetType + ", dataSetAlreadyPresent=" + this.dataSetAlreadyPresent + ", datasetMigrationResult=" + this.datasetMigrationResult + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.dataSetType.hashCode();
        result = result * 31 + Boolean.hashCode(this.dataSetAlreadyPresent);
        result = result * 31 + this.datasetMigrationResult.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatasetMigrationConfig)) {
            return false;
        }
        DatasetMigrationConfig datasetMigrationConfig = (DatasetMigrationConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)datasetMigrationConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)datasetMigrationConfig.name)) {
            return false;
        }
        if (this.dataSetType != datasetMigrationConfig.dataSetType) {
            return false;
        }
        if (this.dataSetAlreadyPresent != datasetMigrationConfig.dataSetAlreadyPresent) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.datasetMigrationResult, (Object)datasetMigrationConfig.datasetMigrationResult);
    }
}

