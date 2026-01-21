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
package com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos;

import com.facebook.business.cloudbridge.pipeline.source.model.ApiKeyAuth;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u00c6\u0003J`\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0006\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/vos/GenericWebhookConfigVO;", "", "dataSourceId", "", "webhookName", "webhookUrl", "isActive", "", "template", "authenticationType", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "apiKeyAuth", "Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)V", "getApiKeyAuth", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "getAuthenticationType", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "getDataSourceId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTemplate", "getWebhookName", "getWebhookUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/vos/GenericWebhookConfigVO;", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class GenericWebhookConfigVO {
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

    public GenericWebhookConfigVO(@JsonProperty(value="dataSourceId") @NotNull String dataSourceId, @JsonProperty(value="webhookName") @Nullable String webhookName, @JsonProperty(value="webhookUrl") @Nullable String webhookUrl, @JsonProperty(value="isActive") @Nullable Boolean isActive, @JsonProperty(value="template") @Nullable String template, @JsonProperty(value="authenticationType") @Nullable WebhookAuthenticationType authenticationType, @JsonProperty(value="apiKeyAuth") @Nullable ApiKeyAuth apiKeyAuth) {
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
    public final GenericWebhookConfigVO copy(@JsonProperty(value="dataSourceId") @NotNull String dataSourceId, @JsonProperty(value="webhookName") @Nullable String webhookName, @JsonProperty(value="webhookUrl") @Nullable String webhookUrl, @JsonProperty(value="isActive") @Nullable Boolean isActive, @JsonProperty(value="template") @Nullable String template, @JsonProperty(value="authenticationType") @Nullable WebhookAuthenticationType authenticationType, @JsonProperty(value="apiKeyAuth") @Nullable ApiKeyAuth apiKeyAuth) {
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        return new GenericWebhookConfigVO(dataSourceId, webhookName, webhookUrl, isActive, template, authenticationType, apiKeyAuth);
    }

    public static /* synthetic */ GenericWebhookConfigVO copy$default(GenericWebhookConfigVO genericWebhookConfigVO, String string, String string2, String string3, Boolean bl, String string4, WebhookAuthenticationType webhookAuthenticationType, ApiKeyAuth apiKeyAuth, int n, Object object) {
        if ((n & 1) != 0) {
            string = genericWebhookConfigVO.dataSourceId;
        }
        if ((n & 2) != 0) {
            string2 = genericWebhookConfigVO.webhookName;
        }
        if ((n & 4) != 0) {
            string3 = genericWebhookConfigVO.webhookUrl;
        }
        if ((n & 8) != 0) {
            bl = genericWebhookConfigVO.isActive;
        }
        if ((n & 0x10) != 0) {
            string4 = genericWebhookConfigVO.template;
        }
        if ((n & 0x20) != 0) {
            webhookAuthenticationType = genericWebhookConfigVO.authenticationType;
        }
        if ((n & 0x40) != 0) {
            apiKeyAuth = genericWebhookConfigVO.apiKeyAuth;
        }
        return genericWebhookConfigVO.copy(string, string2, string3, bl, string4, webhookAuthenticationType, apiKeyAuth);
    }

    @NotNull
    public String toString() {
        return "GenericWebhookConfigVO(dataSourceId=" + this.dataSourceId + ", webhookName=" + this.webhookName + ", webhookUrl=" + this.webhookUrl + ", isActive=" + this.isActive + ", template=" + this.template + ", authenticationType=" + this.authenticationType + ", apiKeyAuth=" + this.apiKeyAuth + ")";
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
        if (!(other instanceof GenericWebhookConfigVO)) {
            return false;
        }
        GenericWebhookConfigVO genericWebhookConfigVO = (GenericWebhookConfigVO)other;
        if (!Intrinsics.areEqual((Object)this.dataSourceId, (Object)genericWebhookConfigVO.dataSourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.webhookName, (Object)genericWebhookConfigVO.webhookName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.webhookUrl, (Object)genericWebhookConfigVO.webhookUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isActive, (Object)genericWebhookConfigVO.isActive)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.template, (Object)genericWebhookConfigVO.template)) {
            return false;
        }
        if (this.authenticationType != genericWebhookConfigVO.authenticationType) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.apiKeyAuth, (Object)genericWebhookConfigVO.apiKeyAuth);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/vos/GenericWebhookConfigVO$Companion;", "", "()V", "fromConfigObj", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/vos/GenericWebhookConfigVO;", "dataSourceId", "", "configObject", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookConfig;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final GenericWebhookConfigVO fromConfigObj(@NotNull String dataSourceId, @NotNull WebhookConfig configObject) {
            Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
            Intrinsics.checkNotNullParameter((Object)configObject, (String)"configObject");
            return new GenericWebhookConfigVO(dataSourceId, configObject.getWebhookName(), configObject.getWebhookUrl(), configObject.isActive(), configObject.getTemplate(), configObject.getAuthenticationType(), configObject.getApiKeyAuth());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

