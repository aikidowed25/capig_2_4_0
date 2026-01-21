/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetType
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.datamodel.dataset;

import com.facebook.business.cloudbridge.datamodels.dataset.DataSetType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;", "", "id", "", "name", "businessId", "tenantId", "type", "Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;)V", "getBusinessId", "()Ljava/lang/String;", "getId", "getName", "getTenantId", "getType", "()Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.capig-datamodels.jar-java17"})
public final class DataSetData {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String businessId;
    @NotNull
    private final String tenantId;
    @NotNull
    private final DataSetType type;

    public DataSetData(@NotNull String id, @NotNull String name, @NotNull String businessId, @NotNull String tenantId, @NotNull DataSetType type) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)businessId, (String)"businessId");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        this.id = id;
        this.name = name;
        this.businessId = businessId;
        this.tenantId = tenantId;
        this.type = type;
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
    public final String getBusinessId() {
        return this.businessId;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final DataSetType getType() {
        return this.type;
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
    public final String component3() {
        return this.businessId;
    }

    @NotNull
    public final String component4() {
        return this.tenantId;
    }

    @NotNull
    public final DataSetType component5() {
        return this.type;
    }

    @NotNull
    public final DataSetData copy(@NotNull String id, @NotNull String name, @NotNull String businessId, @NotNull String tenantId, @NotNull DataSetType type) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)businessId, (String)"businessId");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        return new DataSetData(id, name, businessId, tenantId, type);
    }

    public static /* synthetic */ DataSetData copy$default(DataSetData dataSetData, String string, String string2, String string3, String string4, DataSetType dataSetType, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataSetData.id;
        }
        if ((n & 2) != 0) {
            string2 = dataSetData.name;
        }
        if ((n & 4) != 0) {
            string3 = dataSetData.businessId;
        }
        if ((n & 8) != 0) {
            string4 = dataSetData.tenantId;
        }
        if ((n & 0x10) != 0) {
            dataSetType = dataSetData.type;
        }
        return dataSetData.copy(string, string2, string3, string4, dataSetType);
    }

    @NotNull
    public String toString() {
        return "DataSetData(id=" + this.id + ", name=" + this.name + ", businessId=" + this.businessId + ", tenantId=" + this.tenantId + ", type=" + this.type + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.businessId.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + this.type.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSetData)) {
            return false;
        }
        DataSetData dataSetData = (DataSetData)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataSetData.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)dataSetData.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.businessId, (Object)dataSetData.businessId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)dataSetData.tenantId)) {
            return false;
        }
        return this.type == dataSetData.type;
    }
}

