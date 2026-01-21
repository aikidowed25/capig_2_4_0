/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineHealthDetailDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003JD\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthDTO;", "", "pipelineId", "", "score", "", "details", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthDetailDTO;", "errors", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;)V", "getDetails", "()Ljava/util/List;", "getErrors", "getPipelineId", "()Ljava/lang/String;", "getScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthDTO;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineHealthDTO {
    @NotNull
    private final String pipelineId;
    @Nullable
    private final Double score;
    @NotNull
    private final List<PipelineHealthDetailDTO> details;
    @NotNull
    private final List<String> errors;

    public PipelineHealthDTO(@NotNull String pipelineId, @Nullable Double score, @NotNull List<PipelineHealthDetailDTO> details, @NotNull List<String> errors) {
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        Intrinsics.checkNotNullParameter(details, (String)"details");
        Intrinsics.checkNotNullParameter(errors, (String)"errors");
        this.pipelineId = pipelineId;
        this.score = score;
        this.details = details;
        this.errors = errors;
    }

    public /* synthetic */ PipelineHealthDTO(String string, Double d, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(string, d, list, list2);
    }

    @NotNull
    public final String getPipelineId() {
        return this.pipelineId;
    }

    @Nullable
    public final Double getScore() {
        return this.score;
    }

    @NotNull
    public final List<PipelineHealthDetailDTO> getDetails() {
        return this.details;
    }

    @NotNull
    public final List<String> getErrors() {
        return this.errors;
    }

    @NotNull
    public final String component1() {
        return this.pipelineId;
    }

    @Nullable
    public final Double component2() {
        return this.score;
    }

    @NotNull
    public final List<PipelineHealthDetailDTO> component3() {
        return this.details;
    }

    @NotNull
    public final List<String> component4() {
        return this.errors;
    }

    @NotNull
    public final PipelineHealthDTO copy(@NotNull String pipelineId, @Nullable Double score, @NotNull List<PipelineHealthDetailDTO> details, @NotNull List<String> errors) {
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        Intrinsics.checkNotNullParameter(details, (String)"details");
        Intrinsics.checkNotNullParameter(errors, (String)"errors");
        return new PipelineHealthDTO(pipelineId, score, details, errors);
    }

    public static /* synthetic */ PipelineHealthDTO copy$default(PipelineHealthDTO pipelineHealthDTO, String string, Double d, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineHealthDTO.pipelineId;
        }
        if ((n & 2) != 0) {
            d = pipelineHealthDTO.score;
        }
        if ((n & 4) != 0) {
            list = pipelineHealthDTO.details;
        }
        if ((n & 8) != 0) {
            list2 = pipelineHealthDTO.errors;
        }
        return pipelineHealthDTO.copy(string, d, list, list2);
    }

    @NotNull
    public String toString() {
        return "PipelineHealthDTO(pipelineId=" + this.pipelineId + ", score=" + this.score + ", details=" + this.details + ", errors=" + this.errors + ")";
    }

    public int hashCode() {
        int result = this.pipelineId.hashCode();
        result = result * 31 + (this.score == null ? 0 : ((Object)this.score).hashCode());
        result = result * 31 + ((Object)this.details).hashCode();
        result = result * 31 + ((Object)this.errors).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineHealthDTO)) {
            return false;
        }
        PipelineHealthDTO pipelineHealthDTO = (PipelineHealthDTO)other;
        if (!Intrinsics.areEqual((Object)this.pipelineId, (Object)pipelineHealthDTO.pipelineId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.score, (Object)pipelineHealthDTO.score)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.details, pipelineHealthDTO.details)) {
            return false;
        }
        return Intrinsics.areEqual(this.errors, pipelineHealthDTO.errors);
    }
}

