/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiConnectorConfig;", "", "endpoint", "", "apiKey", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth;)V", "getApiKey", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth;", "getEndpoint", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.omni-ai-agent-config.jar-java17"})
public final class OmniAiConnectorConfig {
    @NotNull
    private final String endpoint;
    @NotNull
    private final ApiKeyAuth apiKey;

    public OmniAiConnectorConfig(@NotNull String endpoint, @NotNull ApiKeyAuth apiKey) {
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)apiKey, (String)"apiKey");
        this.endpoint = endpoint;
        this.apiKey = apiKey;
    }

    public /* synthetic */ OmniAiConnectorConfig(String string, ApiKeyAuth apiKeyAuth, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            apiKeyAuth = new ApiKeyAuth("", "", null, 4, null);
        }
        this(string, apiKeyAuth);
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final ApiKeyAuth getApiKey() {
        return this.apiKey;
    }

    @NotNull
    public final String component1() {
        return this.endpoint;
    }

    @NotNull
    public final ApiKeyAuth component2() {
        return this.apiKey;
    }

    @NotNull
    public final OmniAiConnectorConfig copy(@NotNull String endpoint, @NotNull ApiKeyAuth apiKey) {
        Intrinsics.checkNotNullParameter((Object)endpoint, (String)"endpoint");
        Intrinsics.checkNotNullParameter((Object)apiKey, (String)"apiKey");
        return new OmniAiConnectorConfig(endpoint, apiKey);
    }

    public static /* synthetic */ OmniAiConnectorConfig copy$default(OmniAiConnectorConfig omniAiConnectorConfig, String string, ApiKeyAuth apiKeyAuth, int n, Object object) {
        if ((n & 1) != 0) {
            string = omniAiConnectorConfig.endpoint;
        }
        if ((n & 2) != 0) {
            apiKeyAuth = omniAiConnectorConfig.apiKey;
        }
        return omniAiConnectorConfig.copy(string, apiKeyAuth);
    }

    @NotNull
    public String toString() {
        return "OmniAiConnectorConfig(endpoint=" + this.endpoint + ", apiKey=" + this.apiKey + ")";
    }

    public int hashCode() {
        int result = this.endpoint.hashCode();
        result = result * 31 + this.apiKey.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmniAiConnectorConfig)) {
            return false;
        }
        OmniAiConnectorConfig omniAiConnectorConfig = (OmniAiConnectorConfig)other;
        if (!Intrinsics.areEqual((Object)this.endpoint, (Object)omniAiConnectorConfig.endpoint)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.apiKey, (Object)omniAiConnectorConfig.apiKey);
    }

    public OmniAiConnectorConfig() {
        this(null, null, 3, null);
    }
}

