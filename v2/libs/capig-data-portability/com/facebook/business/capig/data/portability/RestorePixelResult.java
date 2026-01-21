/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.data.portability;

import com.facebook.business.capig.data.portability.RestoreStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/capig/data/portability/RestorePixelResult;", "", "pixelId", "", "restoreStatus", "Lcom/facebook/business/capig/data/portability/RestoreStatus;", "(Ljava/lang/String;Lcom/facebook/business/capig/data/portability/RestoreStatus;)V", "getPixelId", "()Ljava/lang/String;", "getRestoreStatus", "()Lcom/facebook/business/capig/data/portability/RestoreStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
public final class RestorePixelResult {
    @NotNull
    private final String pixelId;
    @NotNull
    private final RestoreStatus restoreStatus;

    public RestorePixelResult(@JsonProperty(value="pixelId") @NotNull String pixelId, @JsonProperty(value="restoreStatus") @NotNull RestoreStatus restoreStatus) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)((Object)restoreStatus), (String)"restoreStatus");
        this.pixelId = pixelId;
        this.restoreStatus = restoreStatus;
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @NotNull
    public final RestoreStatus getRestoreStatus() {
        return this.restoreStatus;
    }

    @NotNull
    public final String component1() {
        return this.pixelId;
    }

    @NotNull
    public final RestoreStatus component2() {
        return this.restoreStatus;
    }

    @NotNull
    public final RestorePixelResult copy(@JsonProperty(value="pixelId") @NotNull String pixelId, @JsonProperty(value="restoreStatus") @NotNull RestoreStatus restoreStatus) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)((Object)restoreStatus), (String)"restoreStatus");
        return new RestorePixelResult(pixelId, restoreStatus);
    }

    public static /* synthetic */ RestorePixelResult copy$default(RestorePixelResult restorePixelResult, String string, RestoreStatus restoreStatus, int n, Object object) {
        if ((n & 1) != 0) {
            string = restorePixelResult.pixelId;
        }
        if ((n & 2) != 0) {
            restoreStatus = restorePixelResult.restoreStatus;
        }
        return restorePixelResult.copy(string, restoreStatus);
    }

    @NotNull
    public String toString() {
        return "RestorePixelResult(pixelId=" + this.pixelId + ", restoreStatus=" + this.restoreStatus + ")";
    }

    public int hashCode() {
        int result = this.pixelId.hashCode();
        result = result * 31 + this.restoreStatus.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestorePixelResult)) {
            return false;
        }
        RestorePixelResult restorePixelResult = (RestorePixelResult)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)restorePixelResult.pixelId)) {
            return false;
        }
        return this.restoreStatus == restorePixelResult.restoreStatus;
    }
}

