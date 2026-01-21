/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.BasicAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ;2\u00020\u0001:\u0001;Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u000bH\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rH\u00c6\u0003J}\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00108\u001a\u000209H\u00d6\u0001J\t\u0010:\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014\u00a8\u0006<"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerCustomConfigDTO;", "", "id", "", "addUrl", "addHttpMethod", "deleteUrl", "deleteHttpMethod", "addUserSchema", "deleteUserSchema", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "apiKeyAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "basicAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;", "clientCredentialsAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;)V", "getAddHttpMethod", "()Ljava/lang/String;", "getAddUrl", "getAddUserSchema", "getApiKeyAuth", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "setApiKeyAuth", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;)V", "getAuthType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "getBasicAuth", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;", "setBasicAuth", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;)V", "getClientCredentialsAuth", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "setClientCredentialsAuth", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;)V", "getDeleteHttpMethod", "getDeleteUrl", "getDeleteUserSchema", "getId", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AudienceConsumerCustomConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String addUrl;
    @NotNull
    private final String addHttpMethod;
    @NotNull
    private final String deleteUrl;
    @NotNull
    private final String deleteHttpMethod;
    @NotNull
    private final String addUserSchema;
    @NotNull
    private final String deleteUserSchema;
    @NotNull
    private final AuthType authType;
    @Nullable
    private ApiKeyAuth apiKeyAuth;
    @Nullable
    private BasicAuth basicAuth;
    @Nullable
    private ClientCredentialsAuth clientCredentialsAuth;
    @NotNull
    private static final String ID_PREFIX = "CUSTOM_";

    public AudienceConsumerCustomConfigDTO(@NotNull String id, @NotNull String addUrl, @NotNull String addHttpMethod, @NotNull String deleteUrl, @NotNull String deleteHttpMethod, @NotNull String addUserSchema, @NotNull String deleteUserSchema, @NotNull AuthType authType, @Nullable ApiKeyAuth apiKeyAuth, @Nullable BasicAuth basicAuth, @Nullable ClientCredentialsAuth clientCredentialsAuth) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)addUrl, (String)"addUrl");
        Intrinsics.checkNotNullParameter((Object)addHttpMethod, (String)"addHttpMethod");
        Intrinsics.checkNotNullParameter((Object)deleteUrl, (String)"deleteUrl");
        Intrinsics.checkNotNullParameter((Object)deleteHttpMethod, (String)"deleteHttpMethod");
        Intrinsics.checkNotNullParameter((Object)addUserSchema, (String)"addUserSchema");
        Intrinsics.checkNotNullParameter((Object)deleteUserSchema, (String)"deleteUserSchema");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        this.id = id;
        this.addUrl = addUrl;
        this.addHttpMethod = addHttpMethod;
        this.deleteUrl = deleteUrl;
        this.deleteHttpMethod = deleteHttpMethod;
        this.addUserSchema = addUserSchema;
        this.deleteUserSchema = deleteUserSchema;
        this.authType = authType;
        this.apiKeyAuth = apiKeyAuth;
        this.basicAuth = basicAuth;
        this.clientCredentialsAuth = clientCredentialsAuth;
    }

    public /* synthetic */ AudienceConsumerCustomConfigDTO(String string, String string2, String string3, String string4, String string5, String string6, String string7, AuthType authType, ApiKeyAuth apiKeyAuth, BasicAuth basicAuth, ClientCredentialsAuth clientCredentialsAuth, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x100) != 0) {
            apiKeyAuth = null;
        }
        if ((n & 0x200) != 0) {
            basicAuth = null;
        }
        if ((n & 0x400) != 0) {
            clientCredentialsAuth = null;
        }
        this(string, string2, string3, string4, string5, string6, string7, authType, apiKeyAuth, basicAuth, clientCredentialsAuth);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getAddUrl() {
        return this.addUrl;
    }

    @NotNull
    public final String getAddHttpMethod() {
        return this.addHttpMethod;
    }

    @NotNull
    public final String getDeleteUrl() {
        return this.deleteUrl;
    }

    @NotNull
    public final String getDeleteHttpMethod() {
        return this.deleteHttpMethod;
    }

    @NotNull
    public final String getAddUserSchema() {
        return this.addUserSchema;
    }

    @NotNull
    public final String getDeleteUserSchema() {
        return this.deleteUserSchema;
    }

    @NotNull
    public final AuthType getAuthType() {
        return this.authType;
    }

    @Nullable
    public final ApiKeyAuth getApiKeyAuth() {
        return this.apiKeyAuth;
    }

    public final void setApiKeyAuth(@Nullable ApiKeyAuth apiKeyAuth) {
        this.apiKeyAuth = apiKeyAuth;
    }

    @Nullable
    public final BasicAuth getBasicAuth() {
        return this.basicAuth;
    }

    public final void setBasicAuth(@Nullable BasicAuth basicAuth) {
        this.basicAuth = basicAuth;
    }

    @Nullable
    public final ClientCredentialsAuth getClientCredentialsAuth() {
        return this.clientCredentialsAuth;
    }

    public final void setClientCredentialsAuth(@Nullable ClientCredentialsAuth clientCredentialsAuth) {
        this.clientCredentialsAuth = clientCredentialsAuth;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.addUrl;
    }

    @NotNull
    public final String component3() {
        return this.addHttpMethod;
    }

    @NotNull
    public final String component4() {
        return this.deleteUrl;
    }

    @NotNull
    public final String component5() {
        return this.deleteHttpMethod;
    }

    @NotNull
    public final String component6() {
        return this.addUserSchema;
    }

    @NotNull
    public final String component7() {
        return this.deleteUserSchema;
    }

    @NotNull
    public final AuthType component8() {
        return this.authType;
    }

    @Nullable
    public final ApiKeyAuth component9() {
        return this.apiKeyAuth;
    }

    @Nullable
    public final BasicAuth component10() {
        return this.basicAuth;
    }

    @Nullable
    public final ClientCredentialsAuth component11() {
        return this.clientCredentialsAuth;
    }

    @NotNull
    public final AudienceConsumerCustomConfigDTO copy(@NotNull String id, @NotNull String addUrl, @NotNull String addHttpMethod, @NotNull String deleteUrl, @NotNull String deleteHttpMethod, @NotNull String addUserSchema, @NotNull String deleteUserSchema, @NotNull AuthType authType, @Nullable ApiKeyAuth apiKeyAuth, @Nullable BasicAuth basicAuth, @Nullable ClientCredentialsAuth clientCredentialsAuth) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)addUrl, (String)"addUrl");
        Intrinsics.checkNotNullParameter((Object)addHttpMethod, (String)"addHttpMethod");
        Intrinsics.checkNotNullParameter((Object)deleteUrl, (String)"deleteUrl");
        Intrinsics.checkNotNullParameter((Object)deleteHttpMethod, (String)"deleteHttpMethod");
        Intrinsics.checkNotNullParameter((Object)addUserSchema, (String)"addUserSchema");
        Intrinsics.checkNotNullParameter((Object)deleteUserSchema, (String)"deleteUserSchema");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        return new AudienceConsumerCustomConfigDTO(id, addUrl, addHttpMethod, deleteUrl, deleteHttpMethod, addUserSchema, deleteUserSchema, authType, apiKeyAuth, basicAuth, clientCredentialsAuth);
    }

    public static /* synthetic */ AudienceConsumerCustomConfigDTO copy$default(AudienceConsumerCustomConfigDTO audienceConsumerCustomConfigDTO, String string, String string2, String string3, String string4, String string5, String string6, String string7, AuthType authType, ApiKeyAuth apiKeyAuth, BasicAuth basicAuth, ClientCredentialsAuth clientCredentialsAuth, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerCustomConfigDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerCustomConfigDTO.addUrl;
        }
        if ((n & 4) != 0) {
            string3 = audienceConsumerCustomConfigDTO.addHttpMethod;
        }
        if ((n & 8) != 0) {
            string4 = audienceConsumerCustomConfigDTO.deleteUrl;
        }
        if ((n & 0x10) != 0) {
            string5 = audienceConsumerCustomConfigDTO.deleteHttpMethod;
        }
        if ((n & 0x20) != 0) {
            string6 = audienceConsumerCustomConfigDTO.addUserSchema;
        }
        if ((n & 0x40) != 0) {
            string7 = audienceConsumerCustomConfigDTO.deleteUserSchema;
        }
        if ((n & 0x80) != 0) {
            authType = audienceConsumerCustomConfigDTO.authType;
        }
        if ((n & 0x100) != 0) {
            apiKeyAuth = audienceConsumerCustomConfigDTO.apiKeyAuth;
        }
        if ((n & 0x200) != 0) {
            basicAuth = audienceConsumerCustomConfigDTO.basicAuth;
        }
        if ((n & 0x400) != 0) {
            clientCredentialsAuth = audienceConsumerCustomConfigDTO.clientCredentialsAuth;
        }
        return audienceConsumerCustomConfigDTO.copy(string, string2, string3, string4, string5, string6, string7, authType, apiKeyAuth, basicAuth, clientCredentialsAuth);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerCustomConfigDTO(id=" + this.id + ", addUrl=" + this.addUrl + ", addHttpMethod=" + this.addHttpMethod + ", deleteUrl=" + this.deleteUrl + ", deleteHttpMethod=" + this.deleteHttpMethod + ", addUserSchema=" + this.addUserSchema + ", deleteUserSchema=" + this.deleteUserSchema + ", authType=" + this.authType + ", apiKeyAuth=" + this.apiKeyAuth + ", basicAuth=" + this.basicAuth + ", clientCredentialsAuth=" + this.clientCredentialsAuth + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.addUrl.hashCode();
        result = result * 31 + this.addHttpMethod.hashCode();
        result = result * 31 + this.deleteUrl.hashCode();
        result = result * 31 + this.deleteHttpMethod.hashCode();
        result = result * 31 + this.addUserSchema.hashCode();
        result = result * 31 + this.deleteUserSchema.hashCode();
        result = result * 31 + this.authType.hashCode();
        result = result * 31 + (this.apiKeyAuth == null ? 0 : this.apiKeyAuth.hashCode());
        result = result * 31 + (this.basicAuth == null ? 0 : this.basicAuth.hashCode());
        result = result * 31 + (this.clientCredentialsAuth == null ? 0 : this.clientCredentialsAuth.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerCustomConfigDTO)) {
            return false;
        }
        AudienceConsumerCustomConfigDTO audienceConsumerCustomConfigDTO = (AudienceConsumerCustomConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceConsumerCustomConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addUrl, (Object)audienceConsumerCustomConfigDTO.addUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addHttpMethod, (Object)audienceConsumerCustomConfigDTO.addHttpMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deleteUrl, (Object)audienceConsumerCustomConfigDTO.deleteUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deleteHttpMethod, (Object)audienceConsumerCustomConfigDTO.deleteHttpMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addUserSchema, (Object)audienceConsumerCustomConfigDTO.addUserSchema)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deleteUserSchema, (Object)audienceConsumerCustomConfigDTO.deleteUserSchema)) {
            return false;
        }
        if (this.authType != audienceConsumerCustomConfigDTO.authType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiKeyAuth, (Object)audienceConsumerCustomConfigDTO.apiKeyAuth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.basicAuth, (Object)audienceConsumerCustomConfigDTO.basicAuth)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.clientCredentialsAuth, (Object)audienceConsumerCustomConfigDTO.clientCredentialsAuth);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002Jj\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerCustomConfigDTO$Companion;", "", "()V", "ID_PREFIX", "", "create", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerCustomConfigDTO;", "audienceConsumerId", "addUrl", "addHttpMethod", "deleteUrl", "deleteHttpMethod", "addUserSchema", "deleteUserSchema", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "apiKeyAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "basicAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;", "clientCredentialsAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AudienceConsumerCustomConfigDTO create(@NotNull String audienceConsumerId, @NotNull String addUrl, @NotNull String addHttpMethod, @NotNull String deleteUrl, @NotNull String deleteHttpMethod, @NotNull String addUserSchema, @NotNull String deleteUserSchema, @NotNull AuthType authType, @Nullable ApiKeyAuth apiKeyAuth, @Nullable BasicAuth basicAuth, @Nullable ClientCredentialsAuth clientCredentialsAuth) {
            Intrinsics.checkNotNullParameter((Object)audienceConsumerId, (String)"audienceConsumerId");
            Intrinsics.checkNotNullParameter((Object)addUrl, (String)"addUrl");
            Intrinsics.checkNotNullParameter((Object)addHttpMethod, (String)"addHttpMethod");
            Intrinsics.checkNotNullParameter((Object)deleteUrl, (String)"deleteUrl");
            Intrinsics.checkNotNullParameter((Object)deleteHttpMethod, (String)"deleteHttpMethod");
            Intrinsics.checkNotNullParameter((Object)addUserSchema, (String)"addUserSchema");
            Intrinsics.checkNotNullParameter((Object)deleteUserSchema, (String)"deleteUserSchema");
            Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
            return new AudienceConsumerCustomConfigDTO(ID_PREFIX + audienceConsumerId, addUrl, addHttpMethod, deleteUrl, deleteHttpMethod, addUserSchema, deleteUserSchema, authType, apiKeyAuth, basicAuth, clientCredentialsAuth);
        }

        public static /* synthetic */ AudienceConsumerCustomConfigDTO create$default(Companion companion, String string, String string2, String string3, String string4, String string5, String string6, String string7, AuthType authType, ApiKeyAuth apiKeyAuth, BasicAuth basicAuth, ClientCredentialsAuth clientCredentialsAuth, int n, Object object) {
            if ((n & 0x100) != 0) {
                apiKeyAuth = null;
            }
            if ((n & 0x200) != 0) {
                basicAuth = null;
            }
            if ((n & 0x400) != 0) {
                clientCredentialsAuth = null;
            }
            return companion.create(string, string2, string3, string4, string5, string6, string7, authType, apiKeyAuth, basicAuth, clientCredentialsAuth);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

