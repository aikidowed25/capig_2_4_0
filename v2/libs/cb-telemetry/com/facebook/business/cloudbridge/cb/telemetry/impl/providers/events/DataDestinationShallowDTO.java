/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/DataDestinationShallowDTO;", "", "id", "", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;)V", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class DataDestinationShallowDTO {
    @NotNull
    private final String id;
    @NotNull
    private final DataDestinationType destinationType;

    public DataDestinationShallowDTO(@NotNull String id, @NotNull DataDestinationType destinationType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)destinationType, (String)"destinationType");
        this.id = id;
        this.destinationType = destinationType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final DataDestinationType component2() {
        return this.destinationType;
    }

    @NotNull
    public final DataDestinationShallowDTO copy(@NotNull String id, @NotNull DataDestinationType destinationType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)destinationType, (String)"destinationType");
        return new DataDestinationShallowDTO(id, destinationType);
    }

    public static /* synthetic */ DataDestinationShallowDTO copy$default(DataDestinationShallowDTO dataDestinationShallowDTO, String string, DataDestinationType dataDestinationType, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationShallowDTO.id;
        }
        if ((n & 2) != 0) {
            dataDestinationType = dataDestinationShallowDTO.destinationType;
        }
        return dataDestinationShallowDTO.copy(string, dataDestinationType);
    }

    @NotNull
    public String toString() {
        return "DataDestinationShallowDTO(id=" + this.id + ", destinationType=" + this.destinationType + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.destinationType.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationShallowDTO)) {
            return false;
        }
        DataDestinationShallowDTO dataDestinationShallowDTO = (DataDestinationShallowDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataDestinationShallowDTO.id)) {
            return false;
        }
        return this.destinationType == dataDestinationShallowDTO.destinationType;
    }
}

