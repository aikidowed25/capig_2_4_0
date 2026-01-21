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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/FileEventTaskStateDTO;", "", "latestState", "", "startTime", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "getLatestState", "()Ljava/lang/String;", "getStartTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/facebook/business/cloudbridge/hub/graphql/data/FileEventTaskStateDTO;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FileEventTaskStateDTO {
    @NotNull
    private final String latestState;
    @Nullable
    private final Long startTime;

    public FileEventTaskStateDTO(@NotNull String latestState, @Nullable Long startTime) {
        Intrinsics.checkNotNullParameter((Object)latestState, (String)"latestState");
        this.latestState = latestState;
        this.startTime = startTime;
    }

    public /* synthetic */ FileEventTaskStateDTO(String string, Long l, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            l = null;
        }
        this(string, l);
    }

    @NotNull
    public final String getLatestState() {
        return this.latestState;
    }

    @Nullable
    public final Long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String component1() {
        return this.latestState;
    }

    @Nullable
    public final Long component2() {
        return this.startTime;
    }

    @NotNull
    public final FileEventTaskStateDTO copy(@NotNull String latestState, @Nullable Long startTime) {
        Intrinsics.checkNotNullParameter((Object)latestState, (String)"latestState");
        return new FileEventTaskStateDTO(latestState, startTime);
    }

    public static /* synthetic */ FileEventTaskStateDTO copy$default(FileEventTaskStateDTO fileEventTaskStateDTO, String string, Long l, int n, Object object) {
        if ((n & 1) != 0) {
            string = fileEventTaskStateDTO.latestState;
        }
        if ((n & 2) != 0) {
            l = fileEventTaskStateDTO.startTime;
        }
        return fileEventTaskStateDTO.copy(string, l);
    }

    @NotNull
    public String toString() {
        return "FileEventTaskStateDTO(latestState=" + this.latestState + ", startTime=" + this.startTime + ")";
    }

    public int hashCode() {
        int result2 = this.latestState.hashCode();
        result2 = result2 * 31 + (this.startTime == null ? 0 : ((Object)this.startTime).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileEventTaskStateDTO)) {
            return false;
        }
        FileEventTaskStateDTO fileEventTaskStateDTO = (FileEventTaskStateDTO)other;
        if (!Intrinsics.areEqual((Object)this.latestState, (Object)fileEventTaskStateDTO.latestState)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.startTime, (Object)fileEventTaskStateDTO.startTime);
    }
}

