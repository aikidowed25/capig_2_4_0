/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.IntRange
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBO\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003JS\u0010\u0018\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\u001c\u001a\u00020\bH\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfig;", "", "buckets", "", "", "shouldSkipVersion", "", "allowedInstanceIds", "", "blockedInstanceIds", "blockedClusterTypes", "(Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAllowedInstanceIds", "()Ljava/util/List;", "getBlockedClusterTypes", "getBlockedInstanceIds", "getBuckets", "getShouldSkipVersion", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RolloutConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<Integer> buckets;
    private final boolean shouldSkipVersion;
    @NotNull
    private final List<String> allowedInstanceIds;
    @NotNull
    private final List<String> blockedInstanceIds;
    @NotNull
    private final List<String> blockedClusterTypes;
    public static final int MIN_PRE_RELEASE_INDEX = 1;
    public static final int MAX_PRE_RELEASE_INDEX = 10;

    public RolloutConfig(@JsonProperty(value="rollout_buckets") @NotNull List<Integer> buckets, @JsonProperty(value="should_skip_version") boolean shouldSkipVersion, @JsonProperty(value="rollout_capig_instance_ids") @NotNull List<String> allowedInstanceIds, @JsonProperty(value="rollout_block_instance_ids") @NotNull List<String> blockedInstanceIds, @JsonProperty(value="rollout_block_cluster_types") @NotNull List<String> blockedClusterTypes) {
        Intrinsics.checkNotNullParameter(buckets, (String)"buckets");
        Intrinsics.checkNotNullParameter(allowedInstanceIds, (String)"allowedInstanceIds");
        Intrinsics.checkNotNullParameter(blockedInstanceIds, (String)"blockedInstanceIds");
        Intrinsics.checkNotNullParameter(blockedClusterTypes, (String)"blockedClusterTypes");
        this.buckets = buckets;
        this.shouldSkipVersion = shouldSkipVersion;
        this.allowedInstanceIds = allowedInstanceIds;
        this.blockedInstanceIds = blockedInstanceIds;
        this.blockedClusterTypes = blockedClusterTypes;
    }

    public /* synthetic */ RolloutConfig(List list, boolean bl, List list2, List list3, List list4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.toList((Iterable)((Iterable)new IntRange(1, 10)));
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        if ((n & 0x10) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        this(list, bl, list2, list3, list4);
    }

    @NotNull
    public final List<Integer> getBuckets() {
        return this.buckets;
    }

    public final boolean getShouldSkipVersion() {
        return this.shouldSkipVersion;
    }

    @NotNull
    public final List<String> getAllowedInstanceIds() {
        return this.allowedInstanceIds;
    }

    @NotNull
    public final List<String> getBlockedInstanceIds() {
        return this.blockedInstanceIds;
    }

    @NotNull
    public final List<String> getBlockedClusterTypes() {
        return this.blockedClusterTypes;
    }

    @NotNull
    public final List<Integer> component1() {
        return this.buckets;
    }

    public final boolean component2() {
        return this.shouldSkipVersion;
    }

    @NotNull
    public final List<String> component3() {
        return this.allowedInstanceIds;
    }

    @NotNull
    public final List<String> component4() {
        return this.blockedInstanceIds;
    }

    @NotNull
    public final List<String> component5() {
        return this.blockedClusterTypes;
    }

    @NotNull
    public final RolloutConfig copy(@JsonProperty(value="rollout_buckets") @NotNull List<Integer> buckets, @JsonProperty(value="should_skip_version") boolean shouldSkipVersion, @JsonProperty(value="rollout_capig_instance_ids") @NotNull List<String> allowedInstanceIds, @JsonProperty(value="rollout_block_instance_ids") @NotNull List<String> blockedInstanceIds, @JsonProperty(value="rollout_block_cluster_types") @NotNull List<String> blockedClusterTypes) {
        Intrinsics.checkNotNullParameter(buckets, (String)"buckets");
        Intrinsics.checkNotNullParameter(allowedInstanceIds, (String)"allowedInstanceIds");
        Intrinsics.checkNotNullParameter(blockedInstanceIds, (String)"blockedInstanceIds");
        Intrinsics.checkNotNullParameter(blockedClusterTypes, (String)"blockedClusterTypes");
        return new RolloutConfig(buckets, shouldSkipVersion, allowedInstanceIds, blockedInstanceIds, blockedClusterTypes);
    }

    public static /* synthetic */ RolloutConfig copy$default(RolloutConfig rolloutConfig, List list, boolean bl, List list2, List list3, List list4, int n, Object object) {
        if ((n & 1) != 0) {
            list = rolloutConfig.buckets;
        }
        if ((n & 2) != 0) {
            bl = rolloutConfig.shouldSkipVersion;
        }
        if ((n & 4) != 0) {
            list2 = rolloutConfig.allowedInstanceIds;
        }
        if ((n & 8) != 0) {
            list3 = rolloutConfig.blockedInstanceIds;
        }
        if ((n & 0x10) != 0) {
            list4 = rolloutConfig.blockedClusterTypes;
        }
        return rolloutConfig.copy(list, bl, list2, list3, list4);
    }

    @NotNull
    public String toString() {
        return "RolloutConfig(buckets=" + this.buckets + ", shouldSkipVersion=" + this.shouldSkipVersion + ", allowedInstanceIds=" + this.allowedInstanceIds + ", blockedInstanceIds=" + this.blockedInstanceIds + ", blockedClusterTypes=" + this.blockedClusterTypes + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.buckets).hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.shouldSkipVersion);
        result2 = result2 * 31 + ((Object)this.allowedInstanceIds).hashCode();
        result2 = result2 * 31 + ((Object)this.blockedInstanceIds).hashCode();
        result2 = result2 * 31 + ((Object)this.blockedClusterTypes).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RolloutConfig)) {
            return false;
        }
        RolloutConfig rolloutConfig = (RolloutConfig)other;
        if (!Intrinsics.areEqual(this.buckets, rolloutConfig.buckets)) {
            return false;
        }
        if (this.shouldSkipVersion != rolloutConfig.shouldSkipVersion) {
            return false;
        }
        if (!Intrinsics.areEqual(this.allowedInstanceIds, rolloutConfig.allowedInstanceIds)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blockedInstanceIds, rolloutConfig.blockedInstanceIds)) {
            return false;
        }
        return Intrinsics.areEqual(this.blockedClusterTypes, rolloutConfig.blockedClusterTypes);
    }

    public RolloutConfig() {
        this(null, false, null, null, null, 31, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfig$Companion;", "", "()V", "MAX_PRE_RELEASE_INDEX", "", "MIN_PRE_RELEASE_INDEX", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

