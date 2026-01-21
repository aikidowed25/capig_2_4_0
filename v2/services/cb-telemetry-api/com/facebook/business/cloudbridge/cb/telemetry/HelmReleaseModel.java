/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/HelmReleaseModel;", "", "name", "", "appVersion", "status", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppVersion", "()Ljava/lang/String;", "getDescription", "getName", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class HelmReleaseModel {
    @NotNull
    private final String name;
    @NotNull
    private final String appVersion;
    @NotNull
    private final String status;
    @NotNull
    private final String description;

    public HelmReleaseModel(@NotNull String name, @NotNull String appVersion, @NotNull String status, @NotNull String description) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        this.name = name;
        this.appVersion = appVersion;
        this.status = status;
        this.description = description;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.appVersion;
    }

    @NotNull
    public final String component3() {
        return this.status;
    }

    @NotNull
    public final String component4() {
        return this.description;
    }

    @NotNull
    public final HelmReleaseModel copy(@NotNull String name, @NotNull String appVersion, @NotNull String status, @NotNull String description) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        return new HelmReleaseModel(name, appVersion, status, description);
    }

    public static /* synthetic */ HelmReleaseModel copy$default(HelmReleaseModel helmReleaseModel, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = helmReleaseModel.name;
        }
        if ((n & 2) != 0) {
            string2 = helmReleaseModel.appVersion;
        }
        if ((n & 4) != 0) {
            string3 = helmReleaseModel.status;
        }
        if ((n & 8) != 0) {
            string4 = helmReleaseModel.description;
        }
        return helmReleaseModel.copy(string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "HelmReleaseModel(name=" + this.name + ", appVersion=" + this.appVersion + ", status=" + this.status + ", description=" + this.description + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.appVersion.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + this.description.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelmReleaseModel)) {
            return false;
        }
        HelmReleaseModel helmReleaseModel = (HelmReleaseModel)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)helmReleaseModel.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appVersion, (Object)helmReleaseModel.appVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)helmReleaseModel.status)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.description, (Object)helmReleaseModel.description);
    }
}

