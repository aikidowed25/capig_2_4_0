/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.plugins;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PipelineUsingMetaCapiPluginDTO;", "", "pipelineName", "", "pipelinePath", "accountName", "accountPath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountName", "()Ljava/lang/String;", "getAccountPath", "getPipelineName", "getPipelinePath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PipelineUsingMetaCapiPluginDTO {
    @NotNull
    private final String pipelineName;
    @NotNull
    private final String pipelinePath;
    @NotNull
    private final String accountName;
    @NotNull
    private final String accountPath;

    public PipelineUsingMetaCapiPluginDTO(@NotNull String pipelineName, @NotNull String pipelinePath, @NotNull String accountName, @NotNull String accountPath) {
        Intrinsics.checkNotNullParameter((Object)pipelineName, (String)"pipelineName");
        Intrinsics.checkNotNullParameter((Object)pipelinePath, (String)"pipelinePath");
        Intrinsics.checkNotNullParameter((Object)accountName, (String)"accountName");
        Intrinsics.checkNotNullParameter((Object)accountPath, (String)"accountPath");
        this.pipelineName = pipelineName;
        this.pipelinePath = pipelinePath;
        this.accountName = accountName;
        this.accountPath = accountPath;
    }

    @NotNull
    public final String getPipelineName() {
        return this.pipelineName;
    }

    @NotNull
    public final String getPipelinePath() {
        return this.pipelinePath;
    }

    @NotNull
    public final String getAccountName() {
        return this.accountName;
    }

    @NotNull
    public final String getAccountPath() {
        return this.accountPath;
    }

    @NotNull
    public final String component1() {
        return this.pipelineName;
    }

    @NotNull
    public final String component2() {
        return this.pipelinePath;
    }

    @NotNull
    public final String component3() {
        return this.accountName;
    }

    @NotNull
    public final String component4() {
        return this.accountPath;
    }

    @NotNull
    public final PipelineUsingMetaCapiPluginDTO copy(@NotNull String pipelineName, @NotNull String pipelinePath, @NotNull String accountName, @NotNull String accountPath) {
        Intrinsics.checkNotNullParameter((Object)pipelineName, (String)"pipelineName");
        Intrinsics.checkNotNullParameter((Object)pipelinePath, (String)"pipelinePath");
        Intrinsics.checkNotNullParameter((Object)accountName, (String)"accountName");
        Intrinsics.checkNotNullParameter((Object)accountPath, (String)"accountPath");
        return new PipelineUsingMetaCapiPluginDTO(pipelineName, pipelinePath, accountName, accountPath);
    }

    public static /* synthetic */ PipelineUsingMetaCapiPluginDTO copy$default(PipelineUsingMetaCapiPluginDTO pipelineUsingMetaCapiPluginDTO, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineUsingMetaCapiPluginDTO.pipelineName;
        }
        if ((n & 2) != 0) {
            string2 = pipelineUsingMetaCapiPluginDTO.pipelinePath;
        }
        if ((n & 4) != 0) {
            string3 = pipelineUsingMetaCapiPluginDTO.accountName;
        }
        if ((n & 8) != 0) {
            string4 = pipelineUsingMetaCapiPluginDTO.accountPath;
        }
        return pipelineUsingMetaCapiPluginDTO.copy(string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "PipelineUsingMetaCapiPluginDTO(pipelineName=" + this.pipelineName + ", pipelinePath=" + this.pipelinePath + ", accountName=" + this.accountName + ", accountPath=" + this.accountPath + ")";
    }

    public int hashCode() {
        int result2 = this.pipelineName.hashCode();
        result2 = result2 * 31 + this.pipelinePath.hashCode();
        result2 = result2 * 31 + this.accountName.hashCode();
        result2 = result2 * 31 + this.accountPath.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineUsingMetaCapiPluginDTO)) {
            return false;
        }
        PipelineUsingMetaCapiPluginDTO pipelineUsingMetaCapiPluginDTO = (PipelineUsingMetaCapiPluginDTO)other;
        if (!Intrinsics.areEqual((Object)this.pipelineName, (Object)pipelineUsingMetaCapiPluginDTO.pipelineName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pipelinePath, (Object)pipelineUsingMetaCapiPluginDTO.pipelinePath)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accountName, (Object)pipelineUsingMetaCapiPluginDTO.accountName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.accountPath, (Object)pipelineUsingMetaCapiPluginDTO.accountPath);
    }
}

