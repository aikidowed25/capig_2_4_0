/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/WhatsAppKeywordConfig;", "", "keyword", "", "eventName", "customData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomData", "()Ljava/lang/String;", "setCustomData", "(Ljava/lang/String;)V", "getEventName", "setEventName", "getKeyword", "setKeyword", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class WhatsAppKeywordConfig {
    @Nullable
    private String keyword;
    @Nullable
    private String eventName;
    @Nullable
    private String customData;

    public WhatsAppKeywordConfig(@JsonProperty(value="keyword") @Nullable String keyword, @JsonProperty(value="eventName") @Nullable String eventName, @JsonProperty(value="customData") @Nullable String customData) {
        this.keyword = keyword;
        this.eventName = eventName;
        this.customData = customData;
    }

    @Nullable
    public final String getKeyword() {
        return this.keyword;
    }

    public final void setKeyword(@Nullable String string) {
        this.keyword = string;
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    public final void setEventName(@Nullable String string) {
        this.eventName = string;
    }

    @Nullable
    public final String getCustomData() {
        return this.customData;
    }

    public final void setCustomData(@Nullable String string) {
        this.customData = string;
    }

    @Nullable
    public final String component1() {
        return this.keyword;
    }

    @Nullable
    public final String component2() {
        return this.eventName;
    }

    @Nullable
    public final String component3() {
        return this.customData;
    }

    @NotNull
    public final WhatsAppKeywordConfig copy(@JsonProperty(value="keyword") @Nullable String keyword, @JsonProperty(value="eventName") @Nullable String eventName, @JsonProperty(value="customData") @Nullable String customData) {
        return new WhatsAppKeywordConfig(keyword, eventName, customData);
    }

    public static /* synthetic */ WhatsAppKeywordConfig copy$default(WhatsAppKeywordConfig whatsAppKeywordConfig, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppKeywordConfig.keyword;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppKeywordConfig.eventName;
        }
        if ((n & 4) != 0) {
            string3 = whatsAppKeywordConfig.customData;
        }
        return whatsAppKeywordConfig.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "WhatsAppKeywordConfig(keyword=" + this.keyword + ", eventName=" + this.eventName + ", customData=" + this.customData + ")";
    }

    public int hashCode() {
        int result = this.keyword == null ? 0 : this.keyword.hashCode();
        result = result * 31 + (this.eventName == null ? 0 : this.eventName.hashCode());
        result = result * 31 + (this.customData == null ? 0 : this.customData.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppKeywordConfig)) {
            return false;
        }
        WhatsAppKeywordConfig whatsAppKeywordConfig = (WhatsAppKeywordConfig)other;
        if (!Intrinsics.areEqual((Object)this.keyword, (Object)whatsAppKeywordConfig.keyword)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)whatsAppKeywordConfig.eventName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.customData, (Object)whatsAppKeywordConfig.customData);
    }
}

