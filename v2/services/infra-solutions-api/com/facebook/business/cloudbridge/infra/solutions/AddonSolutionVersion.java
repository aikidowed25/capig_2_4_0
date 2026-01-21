/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_EMPTY)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionVersion;", "", "solutionId", "", "solutionName", "versionNumber", "installedTime", "Ljava/time/Instant;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)V", "getInstalledTime", "()Ljava/time/Instant;", "getSolutionId", "()Ljava/lang/String;", "getSolutionName", "getVersionNumber", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class AddonSolutionVersion {
    @NotNull
    private final String solutionId;
    @NotNull
    private final String solutionName;
    @NotNull
    private final String versionNumber;
    @Nullable
    private final Instant installedTime;

    public AddonSolutionVersion(@JsonProperty(value="solutionId") @NotNull String solutionId, @JsonProperty(value="solutionName") @NotNull String solutionName, @JsonProperty(value="version") @NotNull String versionNumber, @JsonProperty(value="installedTime") @Nullable Instant installedTime) {
        Intrinsics.checkNotNullParameter((Object)solutionId, (String)"solutionId");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        this.solutionId = solutionId;
        this.solutionName = solutionName;
        this.versionNumber = versionNumber;
        this.installedTime = installedTime;
    }

    public /* synthetic */ AddonSolutionVersion(String string, String string2, String string3, Instant instant, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            instant = null;
        }
        this(string, string2, string3, instant);
    }

    @NotNull
    public final String getSolutionId() {
        return this.solutionId;
    }

    @NotNull
    public final String getSolutionName() {
        return this.solutionName;
    }

    @NotNull
    public final String getVersionNumber() {
        return this.versionNumber;
    }

    @Nullable
    public final Instant getInstalledTime() {
        return this.installedTime;
    }

    @NotNull
    public final String component1() {
        return this.solutionId;
    }

    @NotNull
    public final String component2() {
        return this.solutionName;
    }

    @NotNull
    public final String component3() {
        return this.versionNumber;
    }

    @Nullable
    public final Instant component4() {
        return this.installedTime;
    }

    @NotNull
    public final AddonSolutionVersion copy(@JsonProperty(value="solutionId") @NotNull String solutionId, @JsonProperty(value="solutionName") @NotNull String solutionName, @JsonProperty(value="version") @NotNull String versionNumber, @JsonProperty(value="installedTime") @Nullable Instant installedTime) {
        Intrinsics.checkNotNullParameter((Object)solutionId, (String)"solutionId");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        return new AddonSolutionVersion(solutionId, solutionName, versionNumber, installedTime);
    }

    public static /* synthetic */ AddonSolutionVersion copy$default(AddonSolutionVersion addonSolutionVersion, String string, String string2, String string3, Instant instant, int n, Object object) {
        if ((n & 1) != 0) {
            string = addonSolutionVersion.solutionId;
        }
        if ((n & 2) != 0) {
            string2 = addonSolutionVersion.solutionName;
        }
        if ((n & 4) != 0) {
            string3 = addonSolutionVersion.versionNumber;
        }
        if ((n & 8) != 0) {
            instant = addonSolutionVersion.installedTime;
        }
        return addonSolutionVersion.copy(string, string2, string3, instant);
    }

    @NotNull
    public String toString() {
        return "AddonSolutionVersion(solutionId=" + this.solutionId + ", solutionName=" + this.solutionName + ", versionNumber=" + this.versionNumber + ", installedTime=" + this.installedTime + ")";
    }

    public int hashCode() {
        int result = this.solutionId.hashCode();
        result = result * 31 + this.solutionName.hashCode();
        result = result * 31 + this.versionNumber.hashCode();
        result = result * 31 + (this.installedTime == null ? 0 : this.installedTime.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddonSolutionVersion)) {
            return false;
        }
        AddonSolutionVersion addonSolutionVersion = (AddonSolutionVersion)other;
        if (!Intrinsics.areEqual((Object)this.solutionId, (Object)addonSolutionVersion.solutionId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.solutionName, (Object)addonSolutionVersion.solutionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.versionNumber, (Object)addonSolutionVersion.versionNumber)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.installedTime, (Object)addonSolutionVersion.installedTime);
    }
}

