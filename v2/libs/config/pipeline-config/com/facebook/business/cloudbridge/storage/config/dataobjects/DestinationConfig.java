/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J3\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DestinationConfig;", "", "id", "", "type", "customConfigs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCustomConfigs", "()Ljava/util/Map;", "getId", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class DestinationConfig {
    @NotNull
    private final String id;
    @NotNull
    private final String type;
    @NotNull
    private final Map<String, String> customConfigs;

    public DestinationConfig(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="TYPE") @NotNull String type, @JsonProperty(value="CUSTOM_CONFIGS") @NotNull Map<String, String> customConfigs) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(customConfigs, (String)"customConfigs");
        this.id = id;
        this.type = type;
        this.customConfigs = customConfigs;
    }

    public /* synthetic */ DestinationConfig(String string, String string2, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            map = new LinkedHashMap();
        }
        this(string, string2, map);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final Map<String, String> getCustomConfigs() {
        return this.customConfigs;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.customConfigs;
    }

    @NotNull
    public final DestinationConfig copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="TYPE") @NotNull String type, @JsonProperty(value="CUSTOM_CONFIGS") @NotNull Map<String, String> customConfigs) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(customConfigs, (String)"customConfigs");
        return new DestinationConfig(id, type, customConfigs);
    }

    public static /* synthetic */ DestinationConfig copy$default(DestinationConfig destinationConfig, String string, String string2, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = destinationConfig.id;
        }
        if ((n & 2) != 0) {
            string2 = destinationConfig.type;
        }
        if ((n & 4) != 0) {
            map = destinationConfig.customConfigs;
        }
        return destinationConfig.copy(string, string2, map);
    }

    @NotNull
    public String toString() {
        return "DestinationConfig(id=" + this.id + ", type=" + this.type + ", customConfigs=" + this.customConfigs + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + ((Object)this.customConfigs).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationConfig)) {
            return false;
        }
        DestinationConfig destinationConfig = (DestinationConfig)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)destinationConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)destinationConfig.type)) {
            return false;
        }
        return Intrinsics.areEqual(this.customConfigs, destinationConfig.customConfigs);
    }
}

