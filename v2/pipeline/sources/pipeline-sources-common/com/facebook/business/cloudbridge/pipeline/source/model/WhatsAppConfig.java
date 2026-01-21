/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppKeywordConfig;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J?\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\b\u0010 \u001a\u00020\u0003H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/WhatsAppConfig;", "", "verifyToken", "", "appSecret", "appId", "keywordList", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/WhatsAppKeywordConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "getAppSecret", "setAppSecret", "getKeywordList", "()Ljava/util/List;", "setKeywordList", "(Ljava/util/List;)V", "getVerifyToken", "setVerifyToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class WhatsAppConfig {
    @Nullable
    private String verifyToken;
    @Nullable
    private String appSecret;
    @Nullable
    private String appId;
    @Nullable
    private List<WhatsAppKeywordConfig> keywordList;

    public WhatsAppConfig(@JsonProperty(value="verify_token") @Nullable String verifyToken, @JsonProperty(value="app_secret") @Nullable String appSecret, @JsonProperty(value="app_id") @Nullable String appId, @JsonProperty(value="keyword_list") @Nullable List<WhatsAppKeywordConfig> keywordList) {
        this.verifyToken = verifyToken;
        this.appSecret = appSecret;
        this.appId = appId;
        this.keywordList = keywordList;
    }

    @Nullable
    public final String getVerifyToken() {
        return this.verifyToken;
    }

    public final void setVerifyToken(@Nullable String string) {
        this.verifyToken = string;
    }

    @Nullable
    public final String getAppSecret() {
        return this.appSecret;
    }

    public final void setAppSecret(@Nullable String string) {
        this.appSecret = string;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    public final void setAppId(@Nullable String string) {
        this.appId = string;
    }

    @Nullable
    public final List<WhatsAppKeywordConfig> getKeywordList() {
        return this.keywordList;
    }

    public final void setKeywordList(@Nullable List<WhatsAppKeywordConfig> list) {
        this.keywordList = list;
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
        return this.verifyToken;
    }

    @Nullable
    public final String component2() {
        return this.appSecret;
    }

    @Nullable
    public final String component3() {
        return this.appId;
    }

    @Nullable
    public final List<WhatsAppKeywordConfig> component4() {
        return this.keywordList;
    }

    @NotNull
    public final WhatsAppConfig copy(@JsonProperty(value="verify_token") @Nullable String verifyToken, @JsonProperty(value="app_secret") @Nullable String appSecret, @JsonProperty(value="app_id") @Nullable String appId, @JsonProperty(value="keyword_list") @Nullable List<WhatsAppKeywordConfig> keywordList) {
        return new WhatsAppConfig(verifyToken, appSecret, appId, keywordList);
    }

    public static /* synthetic */ WhatsAppConfig copy$default(WhatsAppConfig whatsAppConfig, String string, String string2, String string3, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppConfig.verifyToken;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppConfig.appSecret;
        }
        if ((n & 4) != 0) {
            string3 = whatsAppConfig.appId;
        }
        if ((n & 8) != 0) {
            list = whatsAppConfig.keywordList;
        }
        return whatsAppConfig.copy(string, string2, string3, list);
    }

    public int hashCode() {
        int result = this.verifyToken == null ? 0 : this.verifyToken.hashCode();
        result = result * 31 + (this.appSecret == null ? 0 : this.appSecret.hashCode());
        result = result * 31 + (this.appId == null ? 0 : this.appId.hashCode());
        result = result * 31 + (this.keywordList == null ? 0 : ((Object)this.keywordList).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppConfig)) {
            return false;
        }
        WhatsAppConfig whatsAppConfig = (WhatsAppConfig)other;
        if (!Intrinsics.areEqual((Object)this.verifyToken, (Object)whatsAppConfig.verifyToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appSecret, (Object)whatsAppConfig.appSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appId, (Object)whatsAppConfig.appId)) {
            return false;
        }
        return Intrinsics.areEqual(this.keywordList, whatsAppConfig.keywordList);
    }
}

