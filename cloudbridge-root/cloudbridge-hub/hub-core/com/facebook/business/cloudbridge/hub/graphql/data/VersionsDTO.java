/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.VersionDTO;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u00a2\u0006\u0002\u0010\tJ\r\u0010\u0011\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ6\u0010\u0014\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionsDTO;", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionTypeDTO;", "currentRunningVersion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "allVersions", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;[Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;)V", "getAllVersions", "()[Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "[Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "getCurrentRunningVersion", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "component1", "component2", "component3", "copy", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;[Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;)Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionsDTO;", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class VersionsDTO {
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final VersionDTO currentRunningVersion;
    @NotNull
    private final VersionDTO[] allVersions;

    public VersionsDTO(@NotNull BuiltinSolutionType solutionType, @NotNull VersionDTO currentRunningVersion, @NotNull VersionDTO[] allVersions) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)currentRunningVersion, (String)"currentRunningVersion");
        Intrinsics.checkNotNullParameter((Object)allVersions, (String)"allVersions");
        this.solutionType = solutionType;
        this.currentRunningVersion = currentRunningVersion;
        this.allVersions = allVersions;
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final VersionDTO getCurrentRunningVersion() {
        return this.currentRunningVersion;
    }

    @NotNull
    public final VersionDTO[] getAllVersions() {
        return this.allVersions;
    }

    @NotNull
    public final BuiltinSolutionType component1() {
        return this.solutionType;
    }

    @NotNull
    public final VersionDTO component2() {
        return this.currentRunningVersion;
    }

    @NotNull
    public final VersionDTO[] component3() {
        return this.allVersions;
    }

    @NotNull
    public final VersionsDTO copy(@NotNull BuiltinSolutionType solutionType, @NotNull VersionDTO currentRunningVersion, @NotNull VersionDTO[] allVersions) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)currentRunningVersion, (String)"currentRunningVersion");
        Intrinsics.checkNotNullParameter((Object)allVersions, (String)"allVersions");
        return new VersionsDTO(solutionType, currentRunningVersion, allVersions);
    }

    public static /* synthetic */ VersionsDTO copy$default(VersionsDTO versionsDTO, BuiltinSolutionType builtinSolutionType, VersionDTO versionDTO, VersionDTO[] versionDTOArray, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolutionType = versionsDTO.solutionType;
        }
        if ((n & 2) != 0) {
            versionDTO = versionsDTO.currentRunningVersion;
        }
        if ((n & 4) != 0) {
            versionDTOArray = versionsDTO.allVersions;
        }
        return versionsDTO.copy(builtinSolutionType, versionDTO, versionDTOArray);
    }

    @NotNull
    public String toString() {
        return "VersionsDTO(solutionType=" + this.solutionType + ", currentRunningVersion=" + this.currentRunningVersion + ", allVersions=" + Arrays.toString(this.allVersions) + ")";
    }

    public int hashCode() {
        int result2 = this.solutionType.hashCode();
        result2 = result2 * 31 + this.currentRunningVersion.hashCode();
        result2 = result2 * 31 + Arrays.hashCode(this.allVersions);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionsDTO)) {
            return false;
        }
        VersionsDTO versionsDTO = (VersionsDTO)other;
        if (this.solutionType != versionsDTO.solutionType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentRunningVersion, (Object)versionsDTO.currentRunningVersion)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.allVersions, (Object)versionsDTO.allVersions);
    }
}

