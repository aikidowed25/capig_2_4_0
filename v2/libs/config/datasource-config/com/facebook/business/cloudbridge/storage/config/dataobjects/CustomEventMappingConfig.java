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
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingFieldMap;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "mappingId", "", "mappingName", "mappingType", "status", "examplePayload", "externalToInternalMap", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingFieldMap;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getExamplePayload", "()Ljava/lang/String;", "getExternalToInternalMap", "()Ljava/util/List;", "getMappingId", "getMappingName", "getMappingType", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.datasource-config.jar-java17"})
public final class CustomEventMappingConfig
extends BaseConfigObject {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String mappingId;
    @NotNull
    private final String mappingName;
    @NotNull
    private final String mappingType;
    @NotNull
    private final String status;
    @NotNull
    private final String examplePayload;
    @NotNull
    private final List<CustomEventMappingFieldMap> externalToInternalMap;
    @NotNull
    private static final String CONFIG_KEY = "CUSTOM_DATA_SOURCE_MAPPING_CONFIG";

    public CustomEventMappingConfig(@JsonProperty(value="MAPPING_ID") @NotNull String mappingId, @JsonProperty(value="MAPPING_NAME") @NotNull String mappingName, @JsonProperty(value="MAPPING_TYPE") @NotNull String mappingType, @JsonProperty(value="STATUS") @NotNull String status, @JsonProperty(value="EXAMPLE_PAYLOAD") @NotNull String examplePayload, @JsonProperty(value="EXTERNAL_TO_INTERNAL_MAP") @NotNull List<CustomEventMappingFieldMap> externalToInternalMap) {
        Intrinsics.checkNotNullParameter((Object)mappingId, (String)"mappingId");
        Intrinsics.checkNotNullParameter((Object)mappingName, (String)"mappingName");
        Intrinsics.checkNotNullParameter((Object)mappingType, (String)"mappingType");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)examplePayload, (String)"examplePayload");
        Intrinsics.checkNotNullParameter(externalToInternalMap, (String)"externalToInternalMap");
        this.mappingId = mappingId;
        this.mappingName = mappingName;
        this.mappingType = mappingType;
        this.status = status;
        this.examplePayload = examplePayload;
        this.externalToInternalMap = externalToInternalMap;
    }

    @NotNull
    public final String getMappingId() {
        return this.mappingId;
    }

    @NotNull
    public final String getMappingName() {
        return this.mappingName;
    }

    @NotNull
    public final String getMappingType() {
        return this.mappingType;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getExamplePayload() {
        return this.examplePayload;
    }

    @NotNull
    public final List<CustomEventMappingFieldMap> getExternalToInternalMap() {
        return this.externalToInternalMap;
    }

    @NotNull
    public String getKey() {
        return CONFIG_KEY;
    }

    @NotNull
    public final String component1() {
        return this.mappingId;
    }

    @NotNull
    public final String component2() {
        return this.mappingName;
    }

    @NotNull
    public final String component3() {
        return this.mappingType;
    }

    @NotNull
    public final String component4() {
        return this.status;
    }

    @NotNull
    public final String component5() {
        return this.examplePayload;
    }

    @NotNull
    public final List<CustomEventMappingFieldMap> component6() {
        return this.externalToInternalMap;
    }

    @NotNull
    public final CustomEventMappingConfig copy(@JsonProperty(value="MAPPING_ID") @NotNull String mappingId, @JsonProperty(value="MAPPING_NAME") @NotNull String mappingName, @JsonProperty(value="MAPPING_TYPE") @NotNull String mappingType, @JsonProperty(value="STATUS") @NotNull String status, @JsonProperty(value="EXAMPLE_PAYLOAD") @NotNull String examplePayload, @JsonProperty(value="EXTERNAL_TO_INTERNAL_MAP") @NotNull List<CustomEventMappingFieldMap> externalToInternalMap) {
        Intrinsics.checkNotNullParameter((Object)mappingId, (String)"mappingId");
        Intrinsics.checkNotNullParameter((Object)mappingName, (String)"mappingName");
        Intrinsics.checkNotNullParameter((Object)mappingType, (String)"mappingType");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)examplePayload, (String)"examplePayload");
        Intrinsics.checkNotNullParameter(externalToInternalMap, (String)"externalToInternalMap");
        return new CustomEventMappingConfig(mappingId, mappingName, mappingType, status, examplePayload, externalToInternalMap);
    }

    public static /* synthetic */ CustomEventMappingConfig copy$default(CustomEventMappingConfig customEventMappingConfig, String string, String string2, String string3, String string4, String string5, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = customEventMappingConfig.mappingId;
        }
        if ((n & 2) != 0) {
            string2 = customEventMappingConfig.mappingName;
        }
        if ((n & 4) != 0) {
            string3 = customEventMappingConfig.mappingType;
        }
        if ((n & 8) != 0) {
            string4 = customEventMappingConfig.status;
        }
        if ((n & 0x10) != 0) {
            string5 = customEventMappingConfig.examplePayload;
        }
        if ((n & 0x20) != 0) {
            list = customEventMappingConfig.externalToInternalMap;
        }
        return customEventMappingConfig.copy(string, string2, string3, string4, string5, list);
    }

    @NotNull
    public String toString() {
        return "CustomEventMappingConfig(mappingId=" + this.mappingId + ", mappingName=" + this.mappingName + ", mappingType=" + this.mappingType + ", status=" + this.status + ", examplePayload=" + this.examplePayload + ", externalToInternalMap=" + this.externalToInternalMap + ")";
    }

    public int hashCode() {
        int result = this.mappingId.hashCode();
        result = result * 31 + this.mappingName.hashCode();
        result = result * 31 + this.mappingType.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + this.examplePayload.hashCode();
        result = result * 31 + ((Object)this.externalToInternalMap).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomEventMappingConfig)) {
            return false;
        }
        CustomEventMappingConfig customEventMappingConfig = (CustomEventMappingConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.mappingId, (Object)customEventMappingConfig.mappingId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.mappingName, (Object)customEventMappingConfig.mappingName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.mappingType, (Object)customEventMappingConfig.mappingType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)customEventMappingConfig.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.examplePayload, (Object)customEventMappingConfig.examplePayload)) {
            return false;
        }
        return Intrinsics.areEqual(this.externalToInternalMap, customEventMappingConfig.externalToInternalMap);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingConfig$Companion;", "", "()V", "CONFIG_KEY", "", "getCONFIG_KEY", "()Ljava/lang/String;", "signals.cloudbridge.v2.libs.config.datasource-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getCONFIG_KEY() {
            return CONFIG_KEY;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

