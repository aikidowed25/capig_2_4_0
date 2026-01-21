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
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010#\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019Jb\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\nH\u00c6\u0001\u00a2\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersions;", "", "id", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "solutionName", "currentVersion", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "allVersions", "", "pendingVersionUpdate", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "previousVersionUpdates", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;[Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;[Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;)V", "getAllVersions", "()[Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "[Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "getCurrentVersion", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "getId", "()Ljava/lang/String;", "getPendingVersionUpdate", "()Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "getPreviousVersionUpdates", "()[Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "[Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "getSolutionName", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;[Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;[Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;)Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersions;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class SolutionVersions {
    @NotNull
    private final String id;
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final String solutionName;
    @NotNull
    private final BuiltinSolutionVersion currentVersion;
    @NotNull
    private final BuiltinSolutionVersion[] allVersions;
    @Nullable
    private final SolutionVersionUpdate pendingVersionUpdate;
    @NotNull
    private final SolutionVersionUpdate[] previousVersionUpdates;

    public SolutionVersions(@NotNull String id, @NotNull BuiltinSolutionType solutionType, @NotNull String solutionName, @NotNull BuiltinSolutionVersion currentVersion, @NotNull BuiltinSolutionVersion[] allVersions, @Nullable SolutionVersionUpdate pendingVersionUpdate, @NotNull SolutionVersionUpdate[] previousVersionUpdates) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)((Object)solutionType), (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)currentVersion, (String)"currentVersion");
        Intrinsics.checkNotNullParameter((Object)allVersions, (String)"allVersions");
        Intrinsics.checkNotNullParameter((Object)previousVersionUpdates, (String)"previousVersionUpdates");
        this.id = id;
        this.solutionType = solutionType;
        this.solutionName = solutionName;
        this.currentVersion = currentVersion;
        this.allVersions = allVersions;
        this.pendingVersionUpdate = pendingVersionUpdate;
        this.previousVersionUpdates = previousVersionUpdates;
    }

    public /* synthetic */ SolutionVersions(String string, BuiltinSolutionType builtinSolutionType, String string2, BuiltinSolutionVersion builtinSolutionVersion, BuiltinSolutionVersion[] builtinSolutionVersionArray, SolutionVersionUpdate solutionVersionUpdate, SolutionVersionUpdate[] solutionVersionUpdateArray, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            solutionVersionUpdate = null;
        }
        if ((n & 0x40) != 0) {
            solutionVersionUpdateArray = new SolutionVersionUpdate[]{};
        }
        this(string, builtinSolutionType, string2, builtinSolutionVersion, builtinSolutionVersionArray, solutionVersionUpdate, solutionVersionUpdateArray);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getSolutionName() {
        return this.solutionName;
    }

    @NotNull
    public final BuiltinSolutionVersion getCurrentVersion() {
        return this.currentVersion;
    }

    @NotNull
    public final BuiltinSolutionVersion[] getAllVersions() {
        return this.allVersions;
    }

    @Nullable
    public final SolutionVersionUpdate getPendingVersionUpdate() {
        return this.pendingVersionUpdate;
    }

    @NotNull
    public final SolutionVersionUpdate[] getPreviousVersionUpdates() {
        return this.previousVersionUpdates;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType component2() {
        return this.solutionType;
    }

    @NotNull
    public final String component3() {
        return this.solutionName;
    }

    @NotNull
    public final BuiltinSolutionVersion component4() {
        return this.currentVersion;
    }

    @NotNull
    public final BuiltinSolutionVersion[] component5() {
        return this.allVersions;
    }

    @Nullable
    public final SolutionVersionUpdate component6() {
        return this.pendingVersionUpdate;
    }

    @NotNull
    public final SolutionVersionUpdate[] component7() {
        return this.previousVersionUpdates;
    }

    @NotNull
    public final SolutionVersions copy(@NotNull String id, @NotNull BuiltinSolutionType solutionType, @NotNull String solutionName, @NotNull BuiltinSolutionVersion currentVersion, @NotNull BuiltinSolutionVersion[] allVersions, @Nullable SolutionVersionUpdate pendingVersionUpdate, @NotNull SolutionVersionUpdate[] previousVersionUpdates) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)((Object)solutionType), (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)currentVersion, (String)"currentVersion");
        Intrinsics.checkNotNullParameter((Object)allVersions, (String)"allVersions");
        Intrinsics.checkNotNullParameter((Object)previousVersionUpdates, (String)"previousVersionUpdates");
        return new SolutionVersions(id, solutionType, solutionName, currentVersion, allVersions, pendingVersionUpdate, previousVersionUpdates);
    }

    public static /* synthetic */ SolutionVersions copy$default(SolutionVersions solutionVersions, String string, BuiltinSolutionType builtinSolutionType, String string2, BuiltinSolutionVersion builtinSolutionVersion, BuiltinSolutionVersion[] builtinSolutionVersionArray, SolutionVersionUpdate solutionVersionUpdate, SolutionVersionUpdate[] solutionVersionUpdateArray, int n, Object object) {
        if ((n & 1) != 0) {
            string = solutionVersions.id;
        }
        if ((n & 2) != 0) {
            builtinSolutionType = solutionVersions.solutionType;
        }
        if ((n & 4) != 0) {
            string2 = solutionVersions.solutionName;
        }
        if ((n & 8) != 0) {
            builtinSolutionVersion = solutionVersions.currentVersion;
        }
        if ((n & 0x10) != 0) {
            builtinSolutionVersionArray = solutionVersions.allVersions;
        }
        if ((n & 0x20) != 0) {
            solutionVersionUpdate = solutionVersions.pendingVersionUpdate;
        }
        if ((n & 0x40) != 0) {
            solutionVersionUpdateArray = solutionVersions.previousVersionUpdates;
        }
        return solutionVersions.copy(string, builtinSolutionType, string2, builtinSolutionVersion, builtinSolutionVersionArray, solutionVersionUpdate, solutionVersionUpdateArray);
    }

    @NotNull
    public String toString() {
        return "SolutionVersions(id=" + this.id + ", solutionType=" + this.solutionType + ", solutionName=" + this.solutionName + ", currentVersion=" + this.currentVersion + ", allVersions=" + Arrays.toString(this.allVersions) + ", pendingVersionUpdate=" + this.pendingVersionUpdate + ", previousVersionUpdates=" + Arrays.toString(this.previousVersionUpdates) + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.solutionType.hashCode();
        result = result * 31 + this.solutionName.hashCode();
        result = result * 31 + this.currentVersion.hashCode();
        result = result * 31 + Arrays.hashCode(this.allVersions);
        result = result * 31 + (this.pendingVersionUpdate == null ? 0 : this.pendingVersionUpdate.hashCode());
        result = result * 31 + Arrays.hashCode(this.previousVersionUpdates);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolutionVersions)) {
            return false;
        }
        SolutionVersions solutionVersions = (SolutionVersions)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)solutionVersions.id)) {
            return false;
        }
        if (this.solutionType != solutionVersions.solutionType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.solutionName, (Object)solutionVersions.solutionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentVersion, (Object)solutionVersions.currentVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.allVersions, (Object)solutionVersions.allVersions)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pendingVersionUpdate, (Object)solutionVersions.pendingVersionUpdate)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.previousVersionUpdates, (Object)solutionVersions.previousVersionUpdates);
    }
}

