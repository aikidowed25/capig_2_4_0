/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomHttpConfig;", "", "endpoint", "", "httpMethod", "authType", "payloadSchemaConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "customConfigs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;Ljava/util/Map;)V", "getAuthType", "()Ljava/lang/String;", "getCustomConfigs", "()Ljava/util/Map;", "setCustomConfigs", "(Ljava/util/Map;)V", "getEndpoint", "getHttpMethod", "getPayloadSchemaConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class CustomHttpConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String endpoint;
    @NotNull
    private final String httpMethod;
    @NotNull
    private final String authType;
    @NotNull
    private final CustomSchema payloadSchemaConfig;
    @NotNull
    private Map<String, String> customConfigs;

    public CustomHttpConfig(@JsonProperty(value="URL") @NotNull String endpoint, @JsonProperty(value="HTTP_METHOD") @NotNull String httpMethod, @JsonProperty(value="AUTH_TYPE") @NotNull String authType, @JsonProperty(value="PAYLOAD_SCHEMA_CONFIG") @NotNull CustomSchema payloadSchemaConfig, @JsonProperty(value="CUSTOM_CONFIGS") @NotNull Map<String, String> customConfigs) {
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        Intrinsics.checkNotNullParameter((Object)payloadSchemaConfig, (String)"payloadSchemaConfig");
        Intrinsics.checkNotNullParameter(customConfigs, (String)"customConfigs");
        this.endpoint = endpoint;
        this.httpMethod = httpMethod;
        this.authType = authType;
        this.payloadSchemaConfig = payloadSchemaConfig;
        this.customConfigs = customConfigs;
    }

    public /* synthetic */ CustomHttpConfig(String string, String string2, String string3, CustomSchema customSchema, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = "POST";
        }
        if ((n & 8) != 0) {
            customSchema = new CustomSchema("", CustomSchema.TemplateEngine.CUSTOM.toString());
        }
        if ((n & 0x10) != 0) {
            map = new LinkedHashMap();
        }
        this(string, string2, string3, customSchema, map);
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    public final String getAuthType() {
        return this.authType;
    }

    @NotNull
    public final CustomSchema getPayloadSchemaConfig() {
        return this.payloadSchemaConfig;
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
    public final String component1() {
        return this.endpoint;
    }

    @NotNull
    public final String component2() {
        return this.httpMethod;
    }

    @NotNull
    public final String component3() {
        return this.authType;
    }

    @NotNull
    public final CustomSchema component4() {
        return this.payloadSchemaConfig;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.customConfigs;
    }

    @NotNull
    public final CustomHttpConfig copy(@JsonProperty(value="URL") @NotNull String endpoint, @JsonProperty(value="HTTP_METHOD") @NotNull String httpMethod, @JsonProperty(value="AUTH_TYPE") @NotNull String authType, @JsonProperty(value="PAYLOAD_SCHEMA_CONFIG") @NotNull CustomSchema payloadSchemaConfig, @JsonProperty(value="CUSTOM_CONFIGS") @NotNull Map<String, String> customConfigs) {
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        Intrinsics.checkNotNullParameter((Object)payloadSchemaConfig, (String)"payloadSchemaConfig");
        Intrinsics.checkNotNullParameter(customConfigs, (String)"customConfigs");
        return new CustomHttpConfig(endpoint, httpMethod, authType, payloadSchemaConfig, customConfigs);
    }

    public static /* synthetic */ CustomHttpConfig copy$default(CustomHttpConfig customHttpConfig, String string, String string2, String string3, CustomSchema customSchema, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = customHttpConfig.endpoint;
        }
        if ((n & 2) != 0) {
            string2 = customHttpConfig.httpMethod;
        }
        if ((n & 4) != 0) {
            string3 = customHttpConfig.authType;
        }
        if ((n & 8) != 0) {
            customSchema = customHttpConfig.payloadSchemaConfig;
        }
        if ((n & 0x10) != 0) {
            map = customHttpConfig.customConfigs;
        }
        return customHttpConfig.copy(string, string2, string3, customSchema, map);
    }

    @NotNull
    public String toString() {
        return "CustomHttpConfig(endpoint=" + this.endpoint + ", httpMethod=" + this.httpMethod + ", authType=" + this.authType + ", payloadSchemaConfig=" + this.payloadSchemaConfig + ", customConfigs=" + this.customConfigs + ")";
    }

    public int hashCode() {
        int result = this.endpoint.hashCode();
        result = result * 31 + this.httpMethod.hashCode();
        result = result * 31 + this.authType.hashCode();
        result = result * 31 + this.payloadSchemaConfig.hashCode();
        result = result * 31 + ((Object)this.customConfigs).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomHttpConfig)) {
            return false;
        }
        CustomHttpConfig customHttpConfig = (CustomHttpConfig)other;
        if (!Intrinsics.areEqual((Object)this.endpoint, (Object)customHttpConfig.endpoint)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.httpMethod, (Object)customHttpConfig.httpMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.authType, (Object)customHttpConfig.authType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.payloadSchemaConfig, (Object)customHttpConfig.payloadSchemaConfig)) {
            return false;
        }
        return Intrinsics.areEqual(this.customConfigs, customHttpConfig.customConfigs);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomHttpConfig$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "CUSTOM_HTTP_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

