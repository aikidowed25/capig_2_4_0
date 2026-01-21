/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.AuthMethod;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.CustomHeader;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0012J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0006H\u00c6\u0003J\t\u0010)\u001a\u00020\bH\u00c6\u0003J\t\u0010*\u001a\u00020\nH\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u00c6\u0003Jm\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u00c6\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00103\u001a\u000204H\u00d6\u0001J\t\u00105\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001e\u00a8\u00067"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO;", "", "id", "", "endpoint", "httpMethod", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "payloadSchemaConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "payloadSchema", "schemaEngine", "authMethod", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;", "customHeaders", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/CustomHeader;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;Ljava/util/List;)V", "getAuthMethod", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;", "setAuthMethod", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;)V", "getAuthType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "getCustomHeaders", "()Ljava/util/List;", "setCustomHeaders", "(Ljava/util/List;)V", "getEndpoint", "()Ljava/lang/String;", "getHttpMethod", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;", "getId", "getPayloadSchema", "getPayloadSchemaConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "getSchemaEngine", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationHttpConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String endpoint;
    @NotNull
    private final HttpMethod httpMethod;
    @NotNull
    private final AuthType authType;
    @NotNull
    private final CustomSchema payloadSchemaConfig;
    @NotNull
    private final String payloadSchema;
    @NotNull
    private final String schemaEngine;
    @Nullable
    private AuthMethod authMethod;
    @Nullable
    private List<CustomHeader> customHeaders;
    @NotNull
    private static final String ID_PREFIX = "CUSTOM_HTTP_API_";

    public DataDestinationHttpConfigDTO(@NotNull String id, @NotNull String endpoint, @NotNull HttpMethod httpMethod, @NotNull AuthType authType, @NotNull CustomSchema payloadSchemaConfig, @NotNull String payloadSchema, @NotNull String schemaEngine, @Nullable AuthMethod authMethod, @Nullable List<CustomHeader> customHeaders) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        Intrinsics.checkNotNullParameter((Object)payloadSchemaConfig, (String)"payloadSchemaConfig");
        Intrinsics.checkNotNullParameter((Object)payloadSchema, (String)"payloadSchema");
        Intrinsics.checkNotNullParameter((Object)schemaEngine, (String)"schemaEngine");
        this.id = id;
        this.endpoint = endpoint;
        this.httpMethod = httpMethod;
        this.authType = authType;
        this.payloadSchemaConfig = payloadSchemaConfig;
        this.payloadSchema = payloadSchema;
        this.schemaEngine = schemaEngine;
        this.authMethod = authMethod;
        this.customHeaders = customHeaders;
    }

    public /* synthetic */ DataDestinationHttpConfigDTO(String string, String string2, HttpMethod httpMethod, AuthType authType, CustomSchema customSchema, String string3, String string4, AuthMethod authMethod, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x80) != 0) {
            authMethod = null;
        }
        if ((n & 0x100) != 0) {
            list = null;
        }
        this(string, string2, httpMethod, authType, customSchema, string3, string4, authMethod, list);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final HttpMethod getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    public final AuthType getAuthType() {
        return this.authType;
    }

    @NotNull
    public final CustomSchema getPayloadSchemaConfig() {
        return this.payloadSchemaConfig;
    }

    @NotNull
    public final String getPayloadSchema() {
        return this.payloadSchema;
    }

    @NotNull
    public final String getSchemaEngine() {
        return this.schemaEngine;
    }

    @Nullable
    public final AuthMethod getAuthMethod() {
        return this.authMethod;
    }

    public final void setAuthMethod(@Nullable AuthMethod authMethod) {
        this.authMethod = authMethod;
    }

    @Nullable
    public final List<CustomHeader> getCustomHeaders() {
        return this.customHeaders;
    }

    public final void setCustomHeaders(@Nullable List<CustomHeader> list) {
        this.customHeaders = list;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.endpoint;
    }

    @NotNull
    public final HttpMethod component3() {
        return this.httpMethod;
    }

    @NotNull
    public final AuthType component4() {
        return this.authType;
    }

    @NotNull
    public final CustomSchema component5() {
        return this.payloadSchemaConfig;
    }

    @NotNull
    public final String component6() {
        return this.payloadSchema;
    }

    @NotNull
    public final String component7() {
        return this.schemaEngine;
    }

    @Nullable
    public final AuthMethod component8() {
        return this.authMethod;
    }

    @Nullable
    public final List<CustomHeader> component9() {
        return this.customHeaders;
    }

    @NotNull
    public final DataDestinationHttpConfigDTO copy(@NotNull String id, @NotNull String endpoint, @NotNull HttpMethod httpMethod, @NotNull AuthType authType, @NotNull CustomSchema payloadSchemaConfig, @NotNull String payloadSchema, @NotNull String schemaEngine, @Nullable AuthMethod authMethod, @Nullable List<CustomHeader> customHeaders) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        Intrinsics.checkNotNullParameter((Object)payloadSchemaConfig, (String)"payloadSchemaConfig");
        Intrinsics.checkNotNullParameter((Object)payloadSchema, (String)"payloadSchema");
        Intrinsics.checkNotNullParameter((Object)schemaEngine, (String)"schemaEngine");
        return new DataDestinationHttpConfigDTO(id, endpoint, httpMethod, authType, payloadSchemaConfig, payloadSchema, schemaEngine, authMethod, customHeaders);
    }

    public static /* synthetic */ DataDestinationHttpConfigDTO copy$default(DataDestinationHttpConfigDTO dataDestinationHttpConfigDTO, String string, String string2, HttpMethod httpMethod, AuthType authType, CustomSchema customSchema, String string3, String string4, AuthMethod authMethod, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationHttpConfigDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = dataDestinationHttpConfigDTO.endpoint;
        }
        if ((n & 4) != 0) {
            httpMethod = dataDestinationHttpConfigDTO.httpMethod;
        }
        if ((n & 8) != 0) {
            authType = dataDestinationHttpConfigDTO.authType;
        }
        if ((n & 0x10) != 0) {
            customSchema = dataDestinationHttpConfigDTO.payloadSchemaConfig;
        }
        if ((n & 0x20) != 0) {
            string3 = dataDestinationHttpConfigDTO.payloadSchema;
        }
        if ((n & 0x40) != 0) {
            string4 = dataDestinationHttpConfigDTO.schemaEngine;
        }
        if ((n & 0x80) != 0) {
            authMethod = dataDestinationHttpConfigDTO.authMethod;
        }
        if ((n & 0x100) != 0) {
            list = dataDestinationHttpConfigDTO.customHeaders;
        }
        return dataDestinationHttpConfigDTO.copy(string, string2, httpMethod, authType, customSchema, string3, string4, authMethod, list);
    }

    @NotNull
    public String toString() {
        return "DataDestinationHttpConfigDTO(id=" + this.id + ", endpoint=" + this.endpoint + ", httpMethod=" + this.httpMethod + ", authType=" + this.authType + ", payloadSchemaConfig=" + this.payloadSchemaConfig + ", payloadSchema=" + this.payloadSchema + ", schemaEngine=" + this.schemaEngine + ", authMethod=" + this.authMethod + ", customHeaders=" + this.customHeaders + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.endpoint.hashCode();
        result = result * 31 + this.httpMethod.hashCode();
        result = result * 31 + this.authType.hashCode();
        result = result * 31 + this.payloadSchemaConfig.hashCode();
        result = result * 31 + this.payloadSchema.hashCode();
        result = result * 31 + this.schemaEngine.hashCode();
        result = result * 31 + (this.authMethod == null ? 0 : this.authMethod.hashCode());
        result = result * 31 + (this.customHeaders == null ? 0 : ((Object)this.customHeaders).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationHttpConfigDTO)) {
            return false;
        }
        DataDestinationHttpConfigDTO dataDestinationHttpConfigDTO = (DataDestinationHttpConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataDestinationHttpConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.endpoint, (Object)dataDestinationHttpConfigDTO.endpoint)) {
            return false;
        }
        if (this.httpMethod != dataDestinationHttpConfigDTO.httpMethod) {
            return false;
        }
        if (this.authType != dataDestinationHttpConfigDTO.authType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.payloadSchemaConfig, (Object)dataDestinationHttpConfigDTO.payloadSchemaConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.payloadSchema, (Object)dataDestinationHttpConfigDTO.payloadSchema)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.schemaEngine, (Object)dataDestinationHttpConfigDTO.schemaEngine)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.authMethod, (Object)dataDestinationHttpConfigDTO.authMethod)) {
            return false;
        }
        return Intrinsics.areEqual(this.customHeaders, dataDestinationHttpConfigDTO.customHeaders);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JL\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO$Companion;", "", "()V", "ID_PREFIX", "", "create", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO;", "dataDestinationId", "endpoint", "httpMethod", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "payloadSchemaConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "authMethod", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;", "customHeaders", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/CustomHeader;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final DataDestinationHttpConfigDTO create(@NotNull String dataDestinationId, @NotNull String endpoint, @NotNull HttpMethod httpMethod, @NotNull AuthType authType, @NotNull CustomSchema payloadSchemaConfig, @Nullable AuthMethod authMethod, @Nullable List<CustomHeader> customHeaders) {
            Intrinsics.checkNotNullParameter((Object)dataDestinationId, (String)"dataDestinationId");
            Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
            Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
            Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
            Intrinsics.checkNotNullParameter((Object)payloadSchemaConfig, (String)"payloadSchemaConfig");
            return new DataDestinationHttpConfigDTO(ID_PREFIX + dataDestinationId, endpoint, httpMethod, authType, payloadSchemaConfig, payloadSchemaConfig.getSchema(), payloadSchemaConfig.getEngine(), authMethod, customHeaders);
        }

        public static /* synthetic */ DataDestinationHttpConfigDTO create$default(Companion companion, String string, String string2, HttpMethod httpMethod, AuthType authType, CustomSchema customSchema, AuthMethod authMethod, List list, int n, Object object) {
            if ((n & 0x20) != 0) {
                authMethod = null;
            }
            if ((n & 0x40) != 0) {
                list = null;
            }
            return companion.create(string, string2, httpMethod, authType, customSchema, authMethod, list);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

