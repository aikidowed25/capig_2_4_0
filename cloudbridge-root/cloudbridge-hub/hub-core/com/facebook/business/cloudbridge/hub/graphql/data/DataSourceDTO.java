/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014JV\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;", "", "id", "", "dataSourceName", "dataSourceType", "totalEvent", "", "eventBridgeActive", "", "publishToAPI", "lastReceived", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/lang/Long;)V", "getDataSourceName", "()Ljava/lang/String;", "getDataSourceType", "getEventBridgeActive", "()Z", "getId", "getLastReceived", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPublishToAPI", "getTotalEvent", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZZLjava/lang/Long;)Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DataSourceDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String dataSourceName;
    @NotNull
    private final String dataSourceType;
    private final long totalEvent;
    private final boolean eventBridgeActive;
    private final boolean publishToAPI;
    @Nullable
    private final Long lastReceived;

    public DataSourceDTO(@NotNull String id, @NotNull String dataSourceName, @NotNull String dataSourceType, long totalEvent, boolean eventBridgeActive, boolean publishToAPI, @Nullable Long lastReceived) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)dataSourceName, (String)"dataSourceName");
        Intrinsics.checkNotNullParameter((Object)dataSourceType, (String)"dataSourceType");
        this.id = id;
        this.dataSourceName = dataSourceName;
        this.dataSourceType = dataSourceType;
        this.totalEvent = totalEvent;
        this.eventBridgeActive = eventBridgeActive;
        this.publishToAPI = publishToAPI;
        this.lastReceived = lastReceived;
    }

    public /* synthetic */ DataSourceDTO(String string, String string2, String string3, long l, boolean bl, boolean bl2, Long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            l = 0L;
        }
        if ((n & 0x10) != 0) {
            bl = true;
        }
        if ((n & 0x20) != 0) {
            bl2 = false;
        }
        if ((n & 0x40) != 0) {
            l2 = null;
        }
        this(string, string2, string3, l, bl, bl2, l2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getDataSourceName() {
        return this.dataSourceName;
    }

    @NotNull
    public final String getDataSourceType() {
        return this.dataSourceType;
    }

    public final long getTotalEvent() {
        return this.totalEvent;
    }

    public final boolean getEventBridgeActive() {
        return this.eventBridgeActive;
    }

    public final boolean getPublishToAPI() {
        return this.publishToAPI;
    }

    @Nullable
    public final Long getLastReceived() {
        return this.lastReceived;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.dataSourceName;
    }

    @NotNull
    public final String component3() {
        return this.dataSourceType;
    }

    public final long component4() {
        return this.totalEvent;
    }

    public final boolean component5() {
        return this.eventBridgeActive;
    }

    public final boolean component6() {
        return this.publishToAPI;
    }

    @Nullable
    public final Long component7() {
        return this.lastReceived;
    }

    @NotNull
    public final DataSourceDTO copy(@NotNull String id, @NotNull String dataSourceName, @NotNull String dataSourceType, long totalEvent, boolean eventBridgeActive, boolean publishToAPI, @Nullable Long lastReceived) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)dataSourceName, (String)"dataSourceName");
        Intrinsics.checkNotNullParameter((Object)dataSourceType, (String)"dataSourceType");
        return new DataSourceDTO(id, dataSourceName, dataSourceType, totalEvent, eventBridgeActive, publishToAPI, lastReceived);
    }

    public static /* synthetic */ DataSourceDTO copy$default(DataSourceDTO dataSourceDTO, String string, String string2, String string3, long l, boolean bl, boolean bl2, Long l2, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataSourceDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = dataSourceDTO.dataSourceName;
        }
        if ((n & 4) != 0) {
            string3 = dataSourceDTO.dataSourceType;
        }
        if ((n & 8) != 0) {
            l = dataSourceDTO.totalEvent;
        }
        if ((n & 0x10) != 0) {
            bl = dataSourceDTO.eventBridgeActive;
        }
        if ((n & 0x20) != 0) {
            bl2 = dataSourceDTO.publishToAPI;
        }
        if ((n & 0x40) != 0) {
            l2 = dataSourceDTO.lastReceived;
        }
        return dataSourceDTO.copy(string, string2, string3, l, bl, bl2, l2);
    }

    @NotNull
    public String toString() {
        return "DataSourceDTO(id=" + this.id + ", dataSourceName=" + this.dataSourceName + ", dataSourceType=" + this.dataSourceType + ", totalEvent=" + this.totalEvent + ", eventBridgeActive=" + this.eventBridgeActive + ", publishToAPI=" + this.publishToAPI + ", lastReceived=" + this.lastReceived + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.dataSourceName.hashCode();
        result2 = result2 * 31 + this.dataSourceType.hashCode();
        result2 = result2 * 31 + Long.hashCode(this.totalEvent);
        result2 = result2 * 31 + Boolean.hashCode(this.eventBridgeActive);
        result2 = result2 * 31 + Boolean.hashCode(this.publishToAPI);
        result2 = result2 * 31 + (this.lastReceived == null ? 0 : ((Object)this.lastReceived).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceDTO)) {
            return false;
        }
        DataSourceDTO dataSourceDTO = (DataSourceDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataSourceDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataSourceName, (Object)dataSourceDTO.dataSourceName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataSourceType, (Object)dataSourceDTO.dataSourceType)) {
            return false;
        }
        if (this.totalEvent != dataSourceDTO.totalEvent) {
            return false;
        }
        if (this.eventBridgeActive != dataSourceDTO.eventBridgeActive) {
            return false;
        }
        if (this.publishToAPI != dataSourceDTO.publishToAPI) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastReceived, (Object)dataSourceDTO.lastReceived);
    }
}

