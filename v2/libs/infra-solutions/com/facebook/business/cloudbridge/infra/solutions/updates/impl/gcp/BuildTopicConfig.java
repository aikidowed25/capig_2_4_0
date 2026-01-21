/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0015\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig;", "", "topics", "", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig$BuildTopic;", "(Ljava/util/List;)V", "getTopics", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "BuildTopic", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class BuildTopicConfig {
    @NotNull
    private final List<BuildTopic> topics;

    public BuildTopicConfig(@JsonProperty(value="topics") @NotNull List<BuildTopic> topics) {
        Intrinsics.checkNotNullParameter(topics, (String)"topics");
        this.topics = topics;
    }

    public /* synthetic */ BuildTopicConfig(List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(list);
    }

    @NotNull
    public final List<BuildTopic> getTopics() {
        return this.topics;
    }

    @NotNull
    public final List<BuildTopic> component1() {
        return this.topics;
    }

    @NotNull
    public final BuildTopicConfig copy(@JsonProperty(value="topics") @NotNull List<BuildTopic> topics) {
        Intrinsics.checkNotNullParameter(topics, (String)"topics");
        return new BuildTopicConfig(topics);
    }

    public static /* synthetic */ BuildTopicConfig copy$default(BuildTopicConfig buildTopicConfig, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = buildTopicConfig.topics;
        }
        return buildTopicConfig.copy(list);
    }

    @NotNull
    public String toString() {
        return "BuildTopicConfig(topics=" + this.topics + ")";
    }

    public int hashCode() {
        return ((Object)this.topics).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildTopicConfig)) {
            return false;
        }
        BuildTopicConfig buildTopicConfig = (BuildTopicConfig)other;
        return Intrinsics.areEqual(this.topics, buildTopicConfig.topics);
    }

    public BuildTopicConfig() {
        this(null, 1, null);
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u00c2\u0003J5\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00068F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig$BuildTopic;", "", "buildType", "", "topic", "_buckets", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "buckets", "getBuckets", "()Ljava/util/Map;", "getBuildType", "()Ljava/lang/String;", "getTopic", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class BuildTopic {
        @NotNull
        private final String buildType;
        @NotNull
        private final String topic;
        @Nullable
        private final Map<String, String> _buckets;

        public BuildTopic(@JsonProperty(value="build") @NotNull String buildType, @JsonProperty(value="topic") @NotNull String topic, @JsonProperty(value="buckets") @Nullable Map<String, String> _buckets) {
            Intrinsics.checkNotNullParameter((Object)buildType, (String)"buildType");
            Intrinsics.checkNotNullParameter((Object)topic, (String)"topic");
            this.buildType = buildType;
            this.topic = topic;
            this._buckets = _buckets;
        }

        public /* synthetic */ BuildTopic(String string, String string2, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = "";
            }
            if ((n & 2) != 0) {
                string2 = "";
            }
            if ((n & 4) != 0) {
                map = null;
            }
            this(string, string2, map);
        }

        @NotNull
        public final String getBuildType() {
            return this.buildType;
        }

        @NotNull
        public final String getTopic() {
            return this.topic;
        }

        @NotNull
        public final Map<String, String> getBuckets() {
            Map map = this._buckets;
            if (map == null) {
                map = MapsKt.emptyMap();
            }
            return map;
        }

        @NotNull
        public final String component1() {
            return this.buildType;
        }

        @NotNull
        public final String component2() {
            return this.topic;
        }

        private final Map<String, String> component3() {
            return this._buckets;
        }

        @NotNull
        public final BuildTopic copy(@JsonProperty(value="build") @NotNull String buildType, @JsonProperty(value="topic") @NotNull String topic, @JsonProperty(value="buckets") @Nullable Map<String, String> _buckets) {
            Intrinsics.checkNotNullParameter((Object)buildType, (String)"buildType");
            Intrinsics.checkNotNullParameter((Object)topic, (String)"topic");
            return new BuildTopic(buildType, topic, _buckets);
        }

        public static /* synthetic */ BuildTopic copy$default(BuildTopic buildTopic, String string, String string2, Map map, int n, Object object) {
            if ((n & 1) != 0) {
                string = buildTopic.buildType;
            }
            if ((n & 2) != 0) {
                string2 = buildTopic.topic;
            }
            if ((n & 4) != 0) {
                map = buildTopic._buckets;
            }
            return buildTopic.copy(string, string2, map);
        }

        @NotNull
        public String toString() {
            return "BuildTopic(buildType=" + this.buildType + ", topic=" + this.topic + ", _buckets=" + this._buckets + ")";
        }

        public int hashCode() {
            int result = this.buildType.hashCode();
            result = result * 31 + this.topic.hashCode();
            result = result * 31 + (this._buckets == null ? 0 : ((Object)this._buckets).hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BuildTopic)) {
                return false;
            }
            BuildTopic buildTopic = (BuildTopic)other;
            if (!Intrinsics.areEqual((Object)this.buildType, (Object)buildTopic.buildType)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.topic, (Object)buildTopic.topic)) {
                return false;
            }
            return Intrinsics.areEqual(this._buckets, buildTopic._buckets);
        }

        public BuildTopic() {
            this(null, null, null, 7, null);
        }
    }
}

