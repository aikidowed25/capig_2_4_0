/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.CoarseCVRule;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J4\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseCVConfig;", "", "postbackSequenceIndex", "", "coarseCvRules", "", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseCVRule;", "updateTime", "(Ljava/lang/Integer;Ljava/util/List;I)V", "getCoarseCvRules", "()Ljava/util/List;", "getPostbackSequenceIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUpdateTime", "()I", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/List;I)Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseCVConfig;", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class CoarseCVConfig {
    @Nullable
    private final Integer postbackSequenceIndex;
    @NotNull
    private final List<CoarseCVRule> coarseCvRules;
    private final int updateTime;

    public CoarseCVConfig(@JsonProperty(value="postback_sequence_index") @Nullable Integer postbackSequenceIndex, @JsonProperty(value="coarse_cv_rules") @NotNull List<CoarseCVRule> coarseCvRules, @JsonProperty(value="update_time") int updateTime) {
        Intrinsics.checkNotNullParameter(coarseCvRules, (String)"coarseCvRules");
        this.postbackSequenceIndex = postbackSequenceIndex;
        this.coarseCvRules = coarseCvRules;
        this.updateTime = updateTime;
    }

    @Nullable
    public final Integer getPostbackSequenceIndex() {
        return this.postbackSequenceIndex;
    }

    @NotNull
    public final List<CoarseCVRule> getCoarseCvRules() {
        return this.coarseCvRules;
    }

    public final int getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    public final Integer component1() {
        return this.postbackSequenceIndex;
    }

    @NotNull
    public final List<CoarseCVRule> component2() {
        return this.coarseCvRules;
    }

    public final int component3() {
        return this.updateTime;
    }

    @NotNull
    public final CoarseCVConfig copy(@JsonProperty(value="postback_sequence_index") @Nullable Integer postbackSequenceIndex, @JsonProperty(value="coarse_cv_rules") @NotNull List<CoarseCVRule> coarseCvRules, @JsonProperty(value="update_time") int updateTime) {
        Intrinsics.checkNotNullParameter(coarseCvRules, (String)"coarseCvRules");
        return new CoarseCVConfig(postbackSequenceIndex, coarseCvRules, updateTime);
    }

    public static /* synthetic */ CoarseCVConfig copy$default(CoarseCVConfig coarseCVConfig, Integer n, List list, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = coarseCVConfig.postbackSequenceIndex;
        }
        if ((n3 & 2) != 0) {
            list = coarseCVConfig.coarseCvRules;
        }
        if ((n3 & 4) != 0) {
            n2 = coarseCVConfig.updateTime;
        }
        return coarseCVConfig.copy(n, list, n2);
    }

    @NotNull
    public String toString() {
        return "CoarseCVConfig(postbackSequenceIndex=" + this.postbackSequenceIndex + ", coarseCvRules=" + this.coarseCvRules + ", updateTime=" + this.updateTime + ")";
    }

    public int hashCode() {
        int result = this.postbackSequenceIndex == null ? 0 : ((Object)this.postbackSequenceIndex).hashCode();
        result = result * 31 + ((Object)this.coarseCvRules).hashCode();
        result = result * 31 + Integer.hashCode(this.updateTime);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoarseCVConfig)) {
            return false;
        }
        CoarseCVConfig coarseCVConfig = (CoarseCVConfig)other;
        if (!Intrinsics.areEqual((Object)this.postbackSequenceIndex, (Object)coarseCVConfig.postbackSequenceIndex)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.coarseCvRules, coarseCVConfig.coarseCvRules)) {
            return false;
        }
        return this.updateTime == coarseCVConfig.updateTime;
    }
}

