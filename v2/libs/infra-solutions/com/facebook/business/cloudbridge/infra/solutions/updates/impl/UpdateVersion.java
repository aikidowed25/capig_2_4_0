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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u0006\u0010\u0011\u001a\u00020\rJ\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateVersion;", "", "version", "", "location", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "getVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isEmpty", "toString", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class UpdateVersion {
    @NotNull
    private final String version;
    @NotNull
    private final String location;

    public UpdateVersion(@NotNull String version, @NotNull String location) {
        Intrinsics.checkNotNullParameter((Object)version, (String)"version");
        Intrinsics.checkNotNullParameter((Object)location, (String)"location");
        this.version = version;
        this.location = location;
    }

    public /* synthetic */ UpdateVersion(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        this(string, string2);
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public final boolean isEmpty() {
        return ((CharSequence)this.version).length() == 0;
    }

    @NotNull
    public final String component1() {
        return this.version;
    }

    @NotNull
    public final String component2() {
        return this.location;
    }

    @NotNull
    public final UpdateVersion copy(@NotNull String version, @NotNull String location) {
        Intrinsics.checkNotNullParameter((Object)version, (String)"version");
        Intrinsics.checkNotNullParameter((Object)location, (String)"location");
        return new UpdateVersion(version, location);
    }

    public static /* synthetic */ UpdateVersion copy$default(UpdateVersion updateVersion, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = updateVersion.version;
        }
        if ((n & 2) != 0) {
            string2 = updateVersion.location;
        }
        return updateVersion.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "UpdateVersion(version=" + this.version + ", location=" + this.location + ")";
    }

    public int hashCode() {
        int result = this.version.hashCode();
        result = result * 31 + this.location.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateVersion)) {
            return false;
        }
        UpdateVersion updateVersion = (UpdateVersion)other;
        if (!Intrinsics.areEqual((Object)this.version, (Object)updateVersion.version)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.location, (Object)updateVersion.location);
    }

    public UpdateVersion() {
        this(null, null, 3, null);
    }
}

