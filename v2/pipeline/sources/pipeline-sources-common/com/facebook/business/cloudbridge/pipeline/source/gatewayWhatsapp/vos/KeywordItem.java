/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/KeywordItem;", "", "keyword", "", "eventName", "customData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomData", "()Ljava/lang/String;", "getEventName", "getKeyword", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class KeywordItem {
    @Nullable
    private final String keyword;
    @Nullable
    private final String eventName;
    @Nullable
    private final String customData;

    public KeywordItem(@JsonProperty(value="keyword") @Nullable String keyword, @JsonProperty(value="eventName") @Nullable String eventName, @JsonProperty(value="customData") @Nullable String customData) {
        this.keyword = keyword;
        this.eventName = eventName;
        this.customData = customData;
    }

    @Nullable
    public final String getKeyword() {
        return this.keyword;
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getCustomData() {
        return this.customData;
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
    public final KeywordItem copy(@JsonProperty(value="keyword") @Nullable String keyword, @JsonProperty(value="eventName") @Nullable String eventName, @JsonProperty(value="customData") @Nullable String customData) {
        return new KeywordItem(keyword, eventName, customData);
    }

    public static /* synthetic */ KeywordItem copy$default(KeywordItem keywordItem, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = keywordItem.keyword;
        }
        if ((n & 2) != 0) {
            string2 = keywordItem.eventName;
        }
        if ((n & 4) != 0) {
            string3 = keywordItem.customData;
        }
        return keywordItem.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "KeywordItem(keyword=" + this.keyword + ", eventName=" + this.eventName + ", customData=" + this.customData + ")";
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
        if (!(other instanceof KeywordItem)) {
            return false;
        }
        KeywordItem keywordItem = (KeywordItem)other;
        if (!Intrinsics.areEqual((Object)this.keyword, (Object)keywordItem.keyword)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)keywordItem.eventName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.customData, (Object)keywordItem.customData);
    }
}

