/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003JG\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0001J\u0013\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\"H\u00d6\u0003J\b\u0010#\u001a\u00020\u0003H\u0016J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0017\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "id", "", "name", "type", "enabled", "", "customConfigs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)V", "getCustomConfigs", "()Ljava/util/Map;", "setCustomConfigs", "(Ljava/util/Map;)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getId", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class DataDestinationConfig
extends BaseConfigObject {
    @NotNull
    private final String id;
    @NotNull
    private String name;
    @NotNull
    private String type;
    private boolean enabled;
    @NotNull
    private Map<String, String> customConfigs;

    public DataDestinationConfig(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="TYPE") @NotNull String type, @JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="CUSTOM_CONFIGS") @NotNull Map<String, String> customConfigs) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(customConfigs, (String)"customConfigs");
        this.id = id;
        this.name = name;
        this.type = type;
        this.enabled = enabled;
        this.customConfigs = customConfigs;
    }

    public /* synthetic */ DataDestinationConfig(String string, String string2, String string3, boolean bl, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            bl = false;
        }
        if ((n & 0x10) != 0) {
            map = new LinkedHashMap();
        }
        this(string, string2, string3, bl, map);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.name = string;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setType(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.type = string;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    @NotNull
    public final Map<String, String> getCustomConfigs() {
        return this.customConfigs;
    }

    public final void setCustomConfigs(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.customConfigs = map;
    }

    @NotNull
    public String getKey() {
        return "DATA_DESTINATION_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.enabled;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.customConfigs;
    }

    @NotNull
    public final DataDestinationConfig copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="TYPE") @NotNull String type, @JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="CUSTOM_CONFIGS") @NotNull Map<String, String> customConfigs) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(customConfigs, (String)"customConfigs");
        return new DataDestinationConfig(id, name, type, enabled, customConfigs);
    }

    public static /* synthetic */ DataDestinationConfig copy$default(DataDestinationConfig dataDestinationConfig, String string, String string2, String string3, boolean bl, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationConfig.id;
        }
        if ((n & 2) != 0) {
            string2 = dataDestinationConfig.name;
        }
        if ((n & 4) != 0) {
            string3 = dataDestinationConfig.type;
        }
        if ((n & 8) != 0) {
            bl = dataDestinationConfig.enabled;
        }
        if ((n & 0x10) != 0) {
            map = dataDestinationConfig.customConfigs;
        }
        return dataDestinationConfig.copy(string, string2, string3, bl, map);
    }

    @NotNull
    public String toString() {
        return "DataDestinationConfig(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", enabled=" + this.enabled + ", customConfigs=" + this.customConfigs + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + Boolean.hashCode(this.enabled);
        result = result * 31 + ((Object)this.customConfigs).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationConfig)) {
            return false;
        }
        DataDestinationConfig dataDestinationConfig = (DataDestinationConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataDestinationConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)dataDestinationConfig.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)dataDestinationConfig.type)) {
            return false;
        }
        if (this.enabled != dataDestinationConfig.enabled) {
            return false;
        }
        return Intrinsics.areEqual(this.customConfigs, dataDestinationConfig.customConfigs);
    }
}

