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
package com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsProduct;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u00c6\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DynamicProductAdsData;", "", "contentType", "", "contentName", "deliveryCategory", "contentCategory", "contentIds", "", "contents", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DynamicProductAdsProduct;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getContentCategory", "()Ljava/lang/String;", "getContentIds", "()Ljava/util/List;", "getContentName", "getContentType", "getContents", "getDeliveryCategory", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
public final class DynamicProductAdsData {
    @Nullable
    private final String contentType;
    @Nullable
    private final String contentName;
    @Nullable
    private final String deliveryCategory;
    @Nullable
    private final String contentCategory;
    @Nullable
    private final List<String> contentIds;
    @Nullable
    private final List<DynamicProductAdsProduct> contents;

    public DynamicProductAdsData(@JsonProperty(value="content_type") @Nullable String contentType, @JsonProperty(value="content_name") @Nullable String contentName, @JsonProperty(value="delivery_category") @Nullable String deliveryCategory, @JsonProperty(value="content_category") @Nullable String contentCategory, @JsonProperty(value="content_ids") @Nullable List<String> contentIds, @JsonProperty(value="contents") @Nullable List<DynamicProductAdsProduct> contents) {
        this.contentType = contentType;
        this.contentName = contentName;
        this.deliveryCategory = deliveryCategory;
        this.contentCategory = contentCategory;
        this.contentIds = contentIds;
        this.contents = contents;
    }

    public /* synthetic */ DynamicProductAdsData(String string, String string2, String string3, String string4, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            list = null;
        }
        if ((n & 0x20) != 0) {
            list2 = null;
        }
        this(string, string2, string3, string4, list, list2);
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final String getContentName() {
        return this.contentName;
    }

    @Nullable
    public final String getDeliveryCategory() {
        return this.deliveryCategory;
    }

    @Nullable
    public final String getContentCategory() {
        return this.contentCategory;
    }

    @Nullable
    public final List<String> getContentIds() {
        return this.contentIds;
    }

    @Nullable
    public final List<DynamicProductAdsProduct> getContents() {
        return this.contents;
    }

    @Nullable
    public final String component1() {
        return this.contentType;
    }

    @Nullable
    public final String component2() {
        return this.contentName;
    }

    @Nullable
    public final String component3() {
        return this.deliveryCategory;
    }

    @Nullable
    public final String component4() {
        return this.contentCategory;
    }

    @Nullable
    public final List<String> component5() {
        return this.contentIds;
    }

    @Nullable
    public final List<DynamicProductAdsProduct> component6() {
        return this.contents;
    }

    @NotNull
    public final DynamicProductAdsData copy(@JsonProperty(value="content_type") @Nullable String contentType, @JsonProperty(value="content_name") @Nullable String contentName, @JsonProperty(value="delivery_category") @Nullable String deliveryCategory, @JsonProperty(value="content_category") @Nullable String contentCategory, @JsonProperty(value="content_ids") @Nullable List<String> contentIds, @JsonProperty(value="contents") @Nullable List<DynamicProductAdsProduct> contents) {
        return new DynamicProductAdsData(contentType, contentName, deliveryCategory, contentCategory, contentIds, contents);
    }

    public static /* synthetic */ DynamicProductAdsData copy$default(DynamicProductAdsData dynamicProductAdsData, String string, String string2, String string3, String string4, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            string = dynamicProductAdsData.contentType;
        }
        if ((n & 2) != 0) {
            string2 = dynamicProductAdsData.contentName;
        }
        if ((n & 4) != 0) {
            string3 = dynamicProductAdsData.deliveryCategory;
        }
        if ((n & 8) != 0) {
            string4 = dynamicProductAdsData.contentCategory;
        }
        if ((n & 0x10) != 0) {
            list = dynamicProductAdsData.contentIds;
        }
        if ((n & 0x20) != 0) {
            list2 = dynamicProductAdsData.contents;
        }
        return dynamicProductAdsData.copy(string, string2, string3, string4, list, list2);
    }

    @NotNull
    public String toString() {
        return "DynamicProductAdsData(contentType=" + this.contentType + ", contentName=" + this.contentName + ", deliveryCategory=" + this.deliveryCategory + ", contentCategory=" + this.contentCategory + ", contentIds=" + this.contentIds + ", contents=" + this.contents + ")";
    }

    public int hashCode() {
        int result = this.contentType == null ? 0 : this.contentType.hashCode();
        result = result * 31 + (this.contentName == null ? 0 : this.contentName.hashCode());
        result = result * 31 + (this.deliveryCategory == null ? 0 : this.deliveryCategory.hashCode());
        result = result * 31 + (this.contentCategory == null ? 0 : this.contentCategory.hashCode());
        result = result * 31 + (this.contentIds == null ? 0 : ((Object)this.contentIds).hashCode());
        result = result * 31 + (this.contents == null ? 0 : ((Object)this.contents).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicProductAdsData)) {
            return false;
        }
        DynamicProductAdsData dynamicProductAdsData = (DynamicProductAdsData)other;
        if (!Intrinsics.areEqual((Object)this.contentType, (Object)dynamicProductAdsData.contentType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.contentName, (Object)dynamicProductAdsData.contentName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deliveryCategory, (Object)dynamicProductAdsData.deliveryCategory)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.contentCategory, (Object)dynamicProductAdsData.contentCategory)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.contentIds, dynamicProductAdsData.contentIds)) {
            return false;
        }
        return Intrinsics.areEqual(this.contents, dynamicProductAdsData.contents);
    }

    public DynamicProductAdsData() {
        this(null, null, null, null, null, null, 63, null);
    }
}

