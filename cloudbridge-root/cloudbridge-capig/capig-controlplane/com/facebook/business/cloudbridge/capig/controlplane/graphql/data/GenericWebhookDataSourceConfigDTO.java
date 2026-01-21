/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.model.ApiKeyAuth
 *  com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.ApiKeyAuth;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="GenericWebhookDataSourceConfig")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u00c6\u0003J`\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0006\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GenericWebhookDataSourceConfigDTO;", "", "dataSourceId", "", "webhookName", "webhookUrl", "isActive", "", "template", "authenticationType", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "apiKeyAuth", "Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)V", "getApiKeyAuth", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "getAuthenticationType", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "getDataSourceId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTemplate", "getWebhookName", "getWebhookUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GenericWebhookDataSourceConfigDTO;", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class GenericWebhookDataSourceConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String dataSourceId;
    @Nullable
    private final String webhookName;
    @Nullable
    private final String webhookUrl;
    @Nullable
    private final Boolean isActive;
    @Nullable
    private final String template;
    @Nullable
    private final WebhookAuthenticationType authenticationType;
    @Nullable
    private final ApiKeyAuth apiKeyAuth;

    public GenericWebhookDataSourceConfigDTO(@NotNull String dataSourceId, @Nullable String webhookName, @Nullable String webhookUrl, @Nullable Boolean isActive, @Nullable String template, @Nullable WebhookAuthenticationType authenticationType, @Nullable ApiKeyAuth apiKeyAuth) {
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        this.dataSourceId = dataSourceId;
        this.webhookName = webhookName;
        this.webhookUrl = webhookUrl;
        this.isActive = isActive;
        this.template = template;
        this.authenticationType = authenticationType;
        this.apiKeyAuth = apiKeyAuth;
    }

    @NotNull
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    @Nullable
    public final String getWebhookName() {
        return this.webhookName;
    }

    @Nullable
    public final String getWebhookUrl() {
        return this.webhookUrl;
    }

    @Nullable
    public final Boolean isActive() {
        return this.isActive;
    }

    @Nullable
    public final String getTemplate() {
        return this.template;
    }

    @Nullable
    public final WebhookAuthenticationType getAuthenticationType() {
        return this.authenticationType;
    }

    @Nullable
    public final ApiKeyAuth getApiKeyAuth() {
        return this.apiKeyAuth;
    }

    @NotNull
    public final String component1() {
        return this.dataSourceId;
    }

    @Nullable
    public final String component2() {
        return this.webhookName;
    }

    @Nullable
    public final String component3() {
        return this.webhookUrl;
    }

    @Nullable
    public final Boolean component4() {
        return this.isActive;
    }

    @Nullable
    public final String component5() {
        return this.template;
    }

    @Nullable
    public final WebhookAuthenticationType component6() {
        return this.authenticationType;
    }

    @Nullable
    public final ApiKeyAuth component7() {
        return this.apiKeyAuth;
    }

    @NotNull
    public final GenericWebhookDataSourceConfigDTO copy(@NotNull String dataSourceId, @Nullable String webhookName, @Nullable String webhookUrl, @Nullable Boolean isActive, @Nullable String template, @Nullable WebhookAuthenticationType authenticationType, @Nullable ApiKeyAuth apiKeyAuth) {
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        return new GenericWebhookDataSourceConfigDTO(dataSourceId, webhookName, webhookUrl, isActive, template, authenticationType, apiKeyAuth);
    }

    public static /* synthetic */ GenericWebhookDataSourceConfigDTO copy$default(GenericWebhookDataSourceConfigDTO genericWebhookDataSourceConfigDTO, String string, String string2, String string3, Boolean bl, String string4, WebhookAuthenticationType webhookAuthenticationType, ApiKeyAuth apiKeyAuth, int n, Object object) {
        if ((n & 1) != 0) {
            string = genericWebhookDataSourceConfigDTO.dataSourceId;
        }
        if ((n & 2) != 0) {
            string2 = genericWebhookDataSourceConfigDTO.webhookName;
        }
        if ((n & 4) != 0) {
            string3 = genericWebhookDataSourceConfigDTO.webhookUrl;
        }
        if ((n & 8) != 0) {
            bl = genericWebhookDataSourceConfigDTO.isActive;
        }
        if ((n & 0x10) != 0) {
            string4 = genericWebhookDataSourceConfigDTO.template;
        }
        if ((n & 0x20) != 0) {
            webhookAuthenticationType = genericWebhookDataSourceConfigDTO.authenticationType;
        }
        if ((n & 0x40) != 0) {
            apiKeyAuth = genericWebhookDataSourceConfigDTO.apiKeyAuth;
        }
        return genericWebhookDataSourceConfigDTO.copy(string, string2, string3, bl, string4, webhookAuthenticationType, apiKeyAuth);
    }

    @NotNull
    public String toString() {
        return "GenericWebhookDataSourceConfigDTO(dataSourceId=" + this.dataSourceId + ", webhookName=" + this.webhookName + ", webhookUrl=" + this.webhookUrl + ", isActive=" + this.isActive + ", template=" + this.template + ", authenticationType=" + this.authenticationType + ", apiKeyAuth=" + this.apiKeyAuth + ")";
    }

    public int hashCode() {
        int result = this.dataSourceId.hashCode();
        result = result * 31 + (this.webhookName == null ? 0 : this.webhookName.hashCode());
        result = result * 31 + (this.webhookUrl == null ? 0 : this.webhookUrl.hashCode());
        result = result * 31 + (this.isActive == null ? 0 : ((Object)this.isActive).hashCode());
        result = result * 31 + (this.template == null ? 0 : this.template.hashCode());
        result = result * 31 + (this.authenticationType == null ? 0 : this.authenticationType.hashCode());
        result = result * 31 + (this.apiKeyAuth == null ? 0 : this.apiKeyAuth.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericWebhookDataSourceConfigDTO)) {
            return false;
        }
        GenericWebhookDataSourceConfigDTO genericWebhookDataSourceConfigDTO = (GenericWebhookDataSourceConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.dataSourceId, (Object)genericWebhookDataSourceConfigDTO.dataSourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.webhookName, (Object)genericWebhookDataSourceConfigDTO.webhookName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.webhookUrl, (Object)genericWebhookDataSourceConfigDTO.webhookUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isActive, (Object)genericWebhookDataSourceConfigDTO.isActive)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.template, (Object)genericWebhookDataSourceConfigDTO.template)) {
            return false;
        }
        if (this.authenticationType != genericWebhookDataSourceConfigDTO.authenticationType) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.apiKeyAuth, (Object)genericWebhookDataSourceConfigDTO.apiKeyAuth);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GenericWebhookDataSourceConfigDTO$Companion;", "", "()V", "fromVO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GenericWebhookDataSourceConfigDTO;", "configObject", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/vos/GenericWebhookConfigVO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final GenericWebhookDataSourceConfigDTO fromVO(@NotNull GenericWebhookConfigVO configObject) {
            Intrinsics.checkNotNullParameter((Object)configObject, (String)"configObject");
            return new GenericWebhookDataSourceConfigDTO(configObject.getDataSourceId(), configObject.getWebhookName(), configObject.getWebhookUrl(), configObject.isActive(), configObject.getTemplate(), configObject.getAuthenticationType(), configObject.getApiKeyAuth());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

