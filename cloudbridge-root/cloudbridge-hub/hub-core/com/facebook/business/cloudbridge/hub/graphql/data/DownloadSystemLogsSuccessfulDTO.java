/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.DownloadSystemLogsStatusDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/DownloadSystemLogsSuccessfulDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/DownloadSystemLogsStatusDTO;", "systemLogs", "", "(Ljava/lang/String;)V", "getSystemLogs", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DownloadSystemLogsSuccessfulDTO
extends DownloadSystemLogsStatusDTO {
    @NotNull
    private final String systemLogs;

    public DownloadSystemLogsSuccessfulDTO(@NotNull String systemLogs) {
        Intrinsics.checkNotNullParameter((Object)systemLogs, (String)"systemLogs");
        super(null);
        this.systemLogs = systemLogs;
    }

    @NotNull
    public final String getSystemLogs() {
        return this.systemLogs;
    }

    @NotNull
    public final String component1() {
        return this.systemLogs;
    }

    @NotNull
    public final DownloadSystemLogsSuccessfulDTO copy(@NotNull String systemLogs) {
        Intrinsics.checkNotNullParameter((Object)systemLogs, (String)"systemLogs");
        return new DownloadSystemLogsSuccessfulDTO(systemLogs);
    }

    public static /* synthetic */ DownloadSystemLogsSuccessfulDTO copy$default(DownloadSystemLogsSuccessfulDTO downloadSystemLogsSuccessfulDTO, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = downloadSystemLogsSuccessfulDTO.systemLogs;
        }
        return downloadSystemLogsSuccessfulDTO.copy(string);
    }

    @NotNull
    public String toString() {
        return "DownloadSystemLogsSuccessfulDTO(systemLogs=" + this.systemLogs + ")";
    }

    public int hashCode() {
        return this.systemLogs.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadSystemLogsSuccessfulDTO)) {
            return false;
        }
        DownloadSystemLogsSuccessfulDTO downloadSystemLogsSuccessfulDTO = (DownloadSystemLogsSuccessfulDTO)other;
        return Intrinsics.areEqual((Object)this.systemLogs, (Object)downloadSystemLogsSuccessfulDTO.systemLogs);
    }
}

