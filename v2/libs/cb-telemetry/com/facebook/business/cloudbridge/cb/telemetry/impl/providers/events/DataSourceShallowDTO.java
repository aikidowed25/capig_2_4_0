/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/DataSourceShallowDTO;", "", "id", "", "sourceType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;)V", "getId", "()Ljava/lang/String;", "getSourceType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class DataSourceShallowDTO {
    @NotNull
    private final String id;
    @NotNull
    private final DataSourceType sourceType;

    public DataSourceShallowDTO(@NotNull String id, @NotNull DataSourceType sourceType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceType, (String)"sourceType");
        this.id = id;
        this.sourceType = sourceType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final DataSourceType getSourceType() {
        return this.sourceType;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final DataSourceType component2() {
        return this.sourceType;
    }

    @NotNull
    public final DataSourceShallowDTO copy(@NotNull String id, @NotNull DataSourceType sourceType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)sourceType, (String)"sourceType");
        return new DataSourceShallowDTO(id, sourceType);
    }

    public static /* synthetic */ DataSourceShallowDTO copy$default(DataSourceShallowDTO dataSourceShallowDTO, String string, DataSourceType dataSourceType, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataSourceShallowDTO.id;
        }
        if ((n & 2) != 0) {
            dataSourceType = dataSourceShallowDTO.sourceType;
        }
        return dataSourceShallowDTO.copy(string, dataSourceType);
    }

    @NotNull
    public String toString() {
        return "DataSourceShallowDTO(id=" + this.id + ", sourceType=" + this.sourceType + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.sourceType.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceShallowDTO)) {
            return false;
        }
        DataSourceShallowDTO dataSourceShallowDTO = (DataSourceShallowDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataSourceShallowDTO.id)) {
            return false;
        }
        return this.sourceType == dataSourceShallowDTO.sourceType;
    }
}

