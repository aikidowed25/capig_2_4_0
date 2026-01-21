/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\nH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!H\u00d6\u0003J\b\u0010\"\u001a\u00020\u0005H\u0017J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OneTrustConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "enabled", "", "apiKey", "", "accountUrl", "dataSubjectProfilePath", "dropIfNoMatch", "appPurposeConfig", "", "cookieConsentCategoryId", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/lang/String;)V", "getAccountUrl", "()Ljava/lang/String;", "getApiKey", "getAppPurposeConfig", "()Ljava/util/Map;", "getCookieConsentCategoryId", "getDataSubjectProfilePath", "getDropIfNoMatch", "()Z", "getEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.onetrust-config.jar-java17"})
public final class OneTrustConfig
extends ConfigObject {
    private final boolean enabled;
    @NotNull
    private final String apiKey;
    @NotNull
    private final String accountUrl;
    @NotNull
    private final String dataSubjectProfilePath;
    private final boolean dropIfNoMatch;
    @NotNull
    private final Map<String, String> appPurposeConfig;
    @NotNull
    private final String cookieConsentCategoryId;

    public OneTrustConfig(boolean enabled, @NotNull String apiKey, @NotNull String accountUrl, @NotNull String dataSubjectProfilePath, boolean dropIfNoMatch, @NotNull Map<String, String> appPurposeConfig, @NotNull String cookieConsentCategoryId) {
        Intrinsics.checkNotNullParameter((Object)apiKey, (String)"apiKey");
        Intrinsics.checkNotNullParameter((Object)accountUrl, (String)"accountUrl");
        Intrinsics.checkNotNullParameter((Object)dataSubjectProfilePath, (String)"dataSubjectProfilePath");
        Intrinsics.checkNotNullParameter(appPurposeConfig, (String)"appPurposeConfig");
        Intrinsics.checkNotNullParameter((Object)cookieConsentCategoryId, (String)"cookieConsentCategoryId");
        this.enabled = enabled;
        this.apiKey = apiKey;
        this.accountUrl = accountUrl;
        this.dataSubjectProfilePath = dataSubjectProfilePath;
        this.dropIfNoMatch = dropIfNoMatch;
        this.appPurposeConfig = appPurposeConfig;
        this.cookieConsentCategoryId = cookieConsentCategoryId;
    }

    public /* synthetic */ OneTrustConfig(boolean bl, String string, String string2, String string3, boolean bl2, Map map, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            string3 = "/api/consentmanager/v1/datasubjects/profiles";
        }
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        if ((n & 0x20) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 0x40) != 0) {
            string4 = "";
        }
        this(bl, string, string2, string3, bl2, map, string4);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    @NotNull
    public final String getAccountUrl() {
        return this.accountUrl;
    }

    @NotNull
    public final String getDataSubjectProfilePath() {
        return this.dataSubjectProfilePath;
    }

    public final boolean getDropIfNoMatch() {
        return this.dropIfNoMatch;
    }

    @NotNull
    public final Map<String, String> getAppPurposeConfig() {
        return this.appPurposeConfig;
    }

    @NotNull
    public final String getCookieConsentCategoryId() {
        return this.cookieConsentCategoryId;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "ONE_TRUST_CONFIG";
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final String component2() {
        return this.apiKey;
    }

    @NotNull
    public final String component3() {
        return this.accountUrl;
    }

    @NotNull
    public final String component4() {
        return this.dataSubjectProfilePath;
    }

    public final boolean component5() {
        return this.dropIfNoMatch;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.appPurposeConfig;
    }

    @NotNull
    public final String component7() {
        return this.cookieConsentCategoryId;
    }

    @NotNull
    public final OneTrustConfig copy(boolean enabled, @NotNull String apiKey, @NotNull String accountUrl, @NotNull String dataSubjectProfilePath, boolean dropIfNoMatch, @NotNull Map<String, String> appPurposeConfig, @NotNull String cookieConsentCategoryId) {
        Intrinsics.checkNotNullParameter((Object)apiKey, (String)"apiKey");
        Intrinsics.checkNotNullParameter((Object)accountUrl, (String)"accountUrl");
        Intrinsics.checkNotNullParameter((Object)dataSubjectProfilePath, (String)"dataSubjectProfilePath");
        Intrinsics.checkNotNullParameter(appPurposeConfig, (String)"appPurposeConfig");
        Intrinsics.checkNotNullParameter((Object)cookieConsentCategoryId, (String)"cookieConsentCategoryId");
        return new OneTrustConfig(enabled, apiKey, accountUrl, dataSubjectProfilePath, dropIfNoMatch, appPurposeConfig, cookieConsentCategoryId);
    }

    public static /* synthetic */ OneTrustConfig copy$default(OneTrustConfig oneTrustConfig, boolean bl, String string, String string2, String string3, boolean bl2, Map map, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            bl = oneTrustConfig.enabled;
        }
        if ((n & 2) != 0) {
            string = oneTrustConfig.apiKey;
        }
        if ((n & 4) != 0) {
            string2 = oneTrustConfig.accountUrl;
        }
        if ((n & 8) != 0) {
            string3 = oneTrustConfig.dataSubjectProfilePath;
        }
        if ((n & 0x10) != 0) {
            bl2 = oneTrustConfig.dropIfNoMatch;
        }
        if ((n & 0x20) != 0) {
            map = oneTrustConfig.appPurposeConfig;
        }
        if ((n & 0x40) != 0) {
            string4 = oneTrustConfig.cookieConsentCategoryId;
        }
        return oneTrustConfig.copy(bl, string, string2, string3, bl2, map, string4);
    }

    @NotNull
    public String toString() {
        return "OneTrustConfig(enabled=" + this.enabled + ", apiKey=" + this.apiKey + ", accountUrl=" + this.accountUrl + ", dataSubjectProfilePath=" + this.dataSubjectProfilePath + ", dropIfNoMatch=" + this.dropIfNoMatch + ", appPurposeConfig=" + this.appPurposeConfig + ", cookieConsentCategoryId=" + this.cookieConsentCategoryId + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.apiKey.hashCode();
        result = result * 31 + this.accountUrl.hashCode();
        result = result * 31 + this.dataSubjectProfilePath.hashCode();
        result = result * 31 + Boolean.hashCode(this.dropIfNoMatch);
        result = result * 31 + ((Object)this.appPurposeConfig).hashCode();
        result = result * 31 + this.cookieConsentCategoryId.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneTrustConfig)) {
            return false;
        }
        OneTrustConfig oneTrustConfig = (OneTrustConfig)((Object)other);
        if (this.enabled != oneTrustConfig.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiKey, (Object)oneTrustConfig.apiKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accountUrl, (Object)oneTrustConfig.accountUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataSubjectProfilePath, (Object)oneTrustConfig.dataSubjectProfilePath)) {
            return false;
        }
        if (this.dropIfNoMatch != oneTrustConfig.dropIfNoMatch) {
            return false;
        }
        if (!Intrinsics.areEqual(this.appPurposeConfig, oneTrustConfig.appPurposeConfig)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.cookieConsentCategoryId, (Object)oneTrustConfig.cookieConsentCategoryId);
    }

    public OneTrustConfig() {
        this(false, null, null, null, false, null, null, 127, null);
    }
}

