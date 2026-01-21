/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.facebook.business.cloudbridge.pipeline.source.model.ApiKeyAuth;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003JV\u0010'\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\b\u0010-\u001a\u00020\u0003H\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001c\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookConfig;", "", "webhookName", "", "webhookUrl", "isActive", "", "template", "authenticationType", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "apiKeyAuth", "Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)V", "getApiKeyAuth", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "setApiKeyAuth", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)V", "getAuthenticationType", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "setAuthenticationType", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;)V", "()Ljava/lang/Boolean;", "setActive", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getTemplate", "()Ljava/lang/String;", "setTemplate", "(Ljava/lang/String;)V", "getWebhookName", "setWebhookName", "getWebhookUrl", "setWebhookUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;)Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookConfig;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class WebhookConfig {
    @Nullable
    private String webhookName;
    @Nullable
    private String webhookUrl;
    @Nullable
    private Boolean isActive;
    @Nullable
    private String template;
    @Nullable
    private WebhookAuthenticationType authenticationType;
    @Nullable
    private ApiKeyAuth apiKeyAuth;

    public WebhookConfig(@JsonProperty(value="webhook_name") @Nullable String webhookName, @JsonProperty(value="webhook_url") @Nullable String webhookUrl, @JsonProperty(value="is_active") @Nullable Boolean isActive, @JsonProperty(value="template") @Nullable String template, @JsonProperty(value="authentication_type") @Nullable WebhookAuthenticationType authenticationType, @JsonProperty(value="api_key_auth") @Nullable ApiKeyAuth apiKeyAuth) {
        this.webhookName = webhookName;
        this.webhookUrl = webhookUrl;
        this.isActive = isActive;
        this.template = template;
        this.authenticationType = authenticationType;
        this.apiKeyAuth = apiKeyAuth;
    }

    public /* synthetic */ WebhookConfig(String string, String string2, Boolean bl, String string3, WebhookAuthenticationType webhookAuthenticationType, ApiKeyAuth apiKeyAuth, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            bl = true;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            webhookAuthenticationType = WebhookAuthenticationType.NO_AUTH;
        }
        if ((n & 0x20) != 0) {
            apiKeyAuth = null;
        }
        this(string, string2, bl, string3, webhookAuthenticationType, apiKeyAuth);
    }

    @Nullable
    public final String getWebhookName() {
        return this.webhookName;
    }

    public final void setWebhookName(@Nullable String string) {
        this.webhookName = string;
    }

    @Nullable
    public final String getWebhookUrl() {
        return this.webhookUrl;
    }

    public final void setWebhookUrl(@Nullable String string) {
        this.webhookUrl = string;
    }

    @Nullable
    public final Boolean isActive() {
        return this.isActive;
    }

    public final void setActive(@Nullable Boolean bl) {
        this.isActive = bl;
    }

    @Nullable
    public final String getTemplate() {
        return this.template;
    }

    public final void setTemplate(@Nullable String string) {
        this.template = string;
    }

    @Nullable
    public final WebhookAuthenticationType getAuthenticationType() {
        return this.authenticationType;
    }

    public final void setAuthenticationType(@Nullable WebhookAuthenticationType webhookAuthenticationType) {
        this.authenticationType = webhookAuthenticationType;
    }

    @Nullable
    public final ApiKeyAuth getApiKeyAuth() {
        return this.apiKeyAuth;
    }

    public final void setApiKeyAuth(@Nullable ApiKeyAuth apiKeyAuth) {
        this.apiKeyAuth = apiKeyAuth;
    }

    @NotNull
    public String toString() {
        ObjectMapper objectMapper = new ObjectMapper();
        String string = objectMapper.writeValueAsString((Object)this);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"writeValueAsString(...)");
        return string;
    }

    @Nullable
    public final String component1() {
        return this.webhookName;
    }

    @Nullable
    public final String component2() {
        return this.webhookUrl;
    }

    @Nullable
    public final Boolean component3() {
        return this.isActive;
    }

    @Nullable
    public final String component4() {
        return this.template;
    }

    @Nullable
    public final WebhookAuthenticationType component5() {
        return this.authenticationType;
    }

    @Nullable
    public final ApiKeyAuth component6() {
        return this.apiKeyAuth;
    }

    @NotNull
    public final WebhookConfig copy(@JsonProperty(value="webhook_name") @Nullable String webhookName, @JsonProperty(value="webhook_url") @Nullable String webhookUrl, @JsonProperty(value="is_active") @Nullable Boolean isActive, @JsonProperty(value="template") @Nullable String template, @JsonProperty(value="authentication_type") @Nullable WebhookAuthenticationType authenticationType, @JsonProperty(value="api_key_auth") @Nullable ApiKeyAuth apiKeyAuth) {
        return new WebhookConfig(webhookName, webhookUrl, isActive, template, authenticationType, apiKeyAuth);
    }

    public static /* synthetic */ WebhookConfig copy$default(WebhookConfig webhookConfig2, String string, String string2, Boolean bl, String string3, WebhookAuthenticationType webhookAuthenticationType, ApiKeyAuth apiKeyAuth, int n, Object object) {
        if ((n & 1) != 0) {
            string = webhookConfig2.webhookName;
        }
        if ((n & 2) != 0) {
            string2 = webhookConfig2.webhookUrl;
        }
        if ((n & 4) != 0) {
            bl = webhookConfig2.isActive;
        }
        if ((n & 8) != 0) {
            string3 = webhookConfig2.template;
        }
        if ((n & 0x10) != 0) {
            webhookAuthenticationType = webhookConfig2.authenticationType;
        }
        if ((n & 0x20) != 0) {
            apiKeyAuth = webhookConfig2.apiKeyAuth;
        }
        return webhookConfig2.copy(string, string2, bl, string3, webhookAuthenticationType, apiKeyAuth);
    }

    public int hashCode() {
        int result = this.webhookName == null ? 0 : this.webhookName.hashCode();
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
        if (!(other instanceof WebhookConfig)) {
            return false;
        }
        WebhookConfig webhookConfig2 = (WebhookConfig)other;
        if (!Intrinsics.areEqual((Object)this.webhookName, (Object)webhookConfig2.webhookName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.webhookUrl, (Object)webhookConfig2.webhookUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isActive, (Object)webhookConfig2.isActive)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.template, (Object)webhookConfig2.template)) {
            return false;
        }
        if (this.authenticationType != webhookConfig2.authenticationType) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.apiKeyAuth, (Object)webhookConfig2.apiKeyAuth);
    }

    public WebhookConfig() {
        this(null, null, null, null, null, null, 63, null);
    }
}

