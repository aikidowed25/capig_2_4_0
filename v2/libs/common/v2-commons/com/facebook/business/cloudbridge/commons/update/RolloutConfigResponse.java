/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.update;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/commons/update/RolloutConfigResponse;", "", "updateAvailable", "", "targetVersion", "", "(ZLjava/lang/String;)V", "getTargetVersion", "()Ljava/lang/String;", "getUpdateAvailable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class RolloutConfigResponse {
    private final boolean updateAvailable;
    @NotNull
    private final String targetVersion;

    public RolloutConfigResponse(@JsonProperty(value="update_available") boolean updateAvailable, @JsonProperty(value="target_version") @NotNull String targetVersion) {
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        this.updateAvailable = updateAvailable;
        this.targetVersion = targetVersion;
    }

    public /* synthetic */ RolloutConfigResponse(boolean bl, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        this(bl, string);
    }

    public final boolean getUpdateAvailable() {
        return this.updateAvailable;
    }

    @NotNull
    public final String getTargetVersion() {
        return this.targetVersion;
    }

    public final boolean component1() {
        return this.updateAvailable;
    }

    @NotNull
    public final String component2() {
        return this.targetVersion;
    }

    @NotNull
    public final RolloutConfigResponse copy(@JsonProperty(value="update_available") boolean updateAvailable, @JsonProperty(value="target_version") @NotNull String targetVersion) {
        Intrinsics.checkNotNullParameter((Object)targetVersion, (String)"targetVersion");
        return new RolloutConfigResponse(updateAvailable, targetVersion);
    }

    public static /* synthetic */ RolloutConfigResponse copy$default(RolloutConfigResponse rolloutConfigResponse, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = rolloutConfigResponse.updateAvailable;
        }
        if ((n & 2) != 0) {
            string = rolloutConfigResponse.targetVersion;
        }
        return rolloutConfigResponse.copy(bl, string);
    }

    @NotNull
    public String toString() {
        return "RolloutConfigResponse(updateAvailable=" + this.updateAvailable + ", targetVersion=" + this.targetVersion + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.updateAvailable);
        result = result * 31 + this.targetVersion.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RolloutConfigResponse)) {
            return false;
        }
        RolloutConfigResponse rolloutConfigResponse = (RolloutConfigResponse)other;
        if (this.updateAvailable != rolloutConfigResponse.updateAvailable) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.targetVersion, (Object)rolloutConfigResponse.targetVersion);
    }

    public RolloutConfigResponse() {
        this(false, null, 3, null);
    }
}

