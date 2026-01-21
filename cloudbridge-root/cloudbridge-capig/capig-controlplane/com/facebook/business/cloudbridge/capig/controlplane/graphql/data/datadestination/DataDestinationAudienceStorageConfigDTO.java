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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationAudienceStorageConfigDTO;", "", "id", "", "storageId", "eventRetentionDays", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getEventRetentionDays", "()I", "getId", "()Ljava/lang/String;", "getStorageId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationAudienceStorageConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String storageId;
    private final int eventRetentionDays;
    @NotNull
    private static final String ID_PREFIX = "AUDIENCE_STORAGE_";

    public DataDestinationAudienceStorageConfigDTO(@NotNull String id, @NotNull String storageId, int eventRetentionDays) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)storageId, (String)"storageId");
        this.id = id;
        this.storageId = storageId;
        this.eventRetentionDays = eventRetentionDays;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getStorageId() {
        return this.storageId;
    }

    public final int getEventRetentionDays() {
        return this.eventRetentionDays;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.storageId;
    }

    public final int component3() {
        return this.eventRetentionDays;
    }

    @NotNull
    public final DataDestinationAudienceStorageConfigDTO copy(@NotNull String id, @NotNull String storageId, int eventRetentionDays) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)storageId, (String)"storageId");
        return new DataDestinationAudienceStorageConfigDTO(id, storageId, eventRetentionDays);
    }

    public static /* synthetic */ DataDestinationAudienceStorageConfigDTO copy$default(DataDestinationAudienceStorageConfigDTO dataDestinationAudienceStorageConfigDTO, String string, String string2, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = dataDestinationAudienceStorageConfigDTO.id;
        }
        if ((n2 & 2) != 0) {
            string2 = dataDestinationAudienceStorageConfigDTO.storageId;
        }
        if ((n2 & 4) != 0) {
            n = dataDestinationAudienceStorageConfigDTO.eventRetentionDays;
        }
        return dataDestinationAudienceStorageConfigDTO.copy(string, string2, n);
    }

    @NotNull
    public String toString() {
        return "DataDestinationAudienceStorageConfigDTO(id=" + this.id + ", storageId=" + this.storageId + ", eventRetentionDays=" + this.eventRetentionDays + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.storageId.hashCode();
        result = result * 31 + Integer.hashCode(this.eventRetentionDays);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationAudienceStorageConfigDTO)) {
            return false;
        }
        DataDestinationAudienceStorageConfigDTO dataDestinationAudienceStorageConfigDTO = (DataDestinationAudienceStorageConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataDestinationAudienceStorageConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.storageId, (Object)dataDestinationAudienceStorageConfigDTO.storageId)) {
            return false;
        }
        return this.eventRetentionDays == dataDestinationAudienceStorageConfigDTO.eventRetentionDays;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationAudienceStorageConfigDTO$Companion;", "", "()V", "ID_PREFIX", "", "create", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationAudienceStorageConfigDTO;", "dataDestinationId", "storageId", "eventRetentionDays", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final DataDestinationAudienceStorageConfigDTO create(@NotNull String dataDestinationId, @NotNull String storageId, int eventRetentionDays) {
            Intrinsics.checkNotNullParameter((Object)dataDestinationId, (String)"dataDestinationId");
            Intrinsics.checkNotNullParameter((Object)storageId, (String)"storageId");
            return new DataDestinationAudienceStorageConfigDTO(ID_PREFIX + dataDestinationId, storageId, eventRetentionDays);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

