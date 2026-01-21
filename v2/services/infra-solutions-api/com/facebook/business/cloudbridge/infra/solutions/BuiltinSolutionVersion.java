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
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u00c6\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "versionNumber", "", "releasedDate", "description", "installedTime", "Ljava/time/Instant;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)V", "getDescription", "()Ljava/lang/String;", "id", "getId", "getInstalledTime", "()Ljava/time/Instant;", "getReleasedDate", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "getVersionNumber", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class BuiltinSolutionVersion {
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final String versionNumber;
    @Nullable
    private final String releasedDate;
    @Nullable
    private final String description;
    @Nullable
    private final Instant installedTime;

    public BuiltinSolutionVersion(@NotNull BuiltinSolutionType solutionType, @NotNull String versionNumber, @Nullable String releasedDate, @Nullable String description, @Nullable Instant installedTime) {
        Intrinsics.checkNotNullParameter((Object)((Object)solutionType), (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        this.solutionType = solutionType;
        this.versionNumber = versionNumber;
        this.releasedDate = releasedDate;
        this.description = description;
        this.installedTime = installedTime;
    }

    public /* synthetic */ BuiltinSolutionVersion(BuiltinSolutionType builtinSolutionType, String string, String string2, String string3, Instant instant, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            instant = null;
        }
        this(builtinSolutionType, string, string2, string3, instant);
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getVersionNumber() {
        return this.versionNumber;
    }

    @Nullable
    public final String getReleasedDate() {
        return this.releasedDate;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Instant getInstalledTime() {
        return this.installedTime;
    }

    @NotNull
    public final String getId() {
        return "Version:" + this.solutionType + "/" + this.versionNumber;
    }

    @NotNull
    public final BuiltinSolutionType component1() {
        return this.solutionType;
    }

    @NotNull
    public final String component2() {
        return this.versionNumber;
    }

    @Nullable
    public final String component3() {
        return this.releasedDate;
    }

    @Nullable
    public final String component4() {
        return this.description;
    }

    @Nullable
    public final Instant component5() {
        return this.installedTime;
    }

    @NotNull
    public final BuiltinSolutionVersion copy(@NotNull BuiltinSolutionType solutionType, @NotNull String versionNumber, @Nullable String releasedDate, @Nullable String description, @Nullable Instant installedTime) {
        Intrinsics.checkNotNullParameter((Object)((Object)solutionType), (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
        return new BuiltinSolutionVersion(solutionType, versionNumber, releasedDate, description, installedTime);
    }

    public static /* synthetic */ BuiltinSolutionVersion copy$default(BuiltinSolutionVersion builtinSolutionVersion, BuiltinSolutionType builtinSolutionType, String string, String string2, String string3, Instant instant, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolutionType = builtinSolutionVersion.solutionType;
        }
        if ((n & 2) != 0) {
            string = builtinSolutionVersion.versionNumber;
        }
        if ((n & 4) != 0) {
            string2 = builtinSolutionVersion.releasedDate;
        }
        if ((n & 8) != 0) {
            string3 = builtinSolutionVersion.description;
        }
        if ((n & 0x10) != 0) {
            instant = builtinSolutionVersion.installedTime;
        }
        return builtinSolutionVersion.copy(builtinSolutionType, string, string2, string3, instant);
    }

    @NotNull
    public String toString() {
        return "BuiltinSolutionVersion(solutionType=" + this.solutionType + ", versionNumber=" + this.versionNumber + ", releasedDate=" + this.releasedDate + ", description=" + this.description + ", installedTime=" + this.installedTime + ")";
    }

    public int hashCode() {
        int result = this.solutionType.hashCode();
        result = result * 31 + this.versionNumber.hashCode();
        result = result * 31 + (this.releasedDate == null ? 0 : this.releasedDate.hashCode());
        result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
        result = result * 31 + (this.installedTime == null ? 0 : this.installedTime.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuiltinSolutionVersion)) {
            return false;
        }
        BuiltinSolutionVersion builtinSolutionVersion = (BuiltinSolutionVersion)other;
        if (this.solutionType != builtinSolutionVersion.solutionType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.versionNumber, (Object)builtinSolutionVersion.versionNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.releasedDate, (Object)builtinSolutionVersion.releasedDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)builtinSolutionVersion.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.installedTime, (Object)builtinSolutionVersion.installedTime);
    }
}

