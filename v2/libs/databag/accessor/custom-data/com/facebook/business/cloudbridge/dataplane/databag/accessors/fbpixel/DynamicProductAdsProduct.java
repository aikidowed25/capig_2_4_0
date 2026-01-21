/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010 J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jn\u0010.\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00103\u001a\u000204H\u00d6\u0001J\t\u00105\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u0011\u00a8\u00066"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DynamicProductAdsProduct;", "", "productId", "", "quantity", "", "itemPrice", "", "title", "description", "brand", "category", "deliveryCategory", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "getCategory", "setCategory", "getDeliveryCategory", "setDeliveryCategory", "getDescription", "setDescription", "getItemPrice", "()Ljava/lang/Float;", "setItemPrice", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getProductId", "setProductId", "getQuantity", "()Ljava/lang/Long;", "setQuantity", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DynamicProductAdsProduct;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
public final class DynamicProductAdsProduct {
    @Nullable
    private String productId;
    @Nullable
    private Long quantity;
    @Nullable
    private Float itemPrice;
    @Nullable
    private String title;
    @Nullable
    private String description;
    @Nullable
    private String brand;
    @Nullable
    private String category;
    @Nullable
    private String deliveryCategory;

    public DynamicProductAdsProduct(@JsonProperty(value="id") @Nullable String productId, @JsonProperty(value="quantity") @Nullable Long quantity, @JsonProperty(value="item_price") @Nullable Float itemPrice, @JsonProperty(value="title") @Nullable String title, @JsonProperty(value="description") @Nullable String description, @JsonProperty(value="brand") @Nullable String brand, @JsonProperty(value="category") @Nullable String category, @JsonProperty(value="delivery_category") @Nullable String deliveryCategory) {
        this.productId = productId;
        this.quantity = quantity;
        this.itemPrice = itemPrice;
        this.title = title;
        this.description = description;
        this.brand = brand;
        this.category = category;
        this.deliveryCategory = deliveryCategory;
    }

    public /* synthetic */ DynamicProductAdsProduct(String string, Long l, Float f, String string2, String string3, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            l = null;
        }
        if ((n & 4) != 0) {
            f = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        if ((n & 0x20) != 0) {
            string4 = null;
        }
        if ((n & 0x40) != 0) {
            string5 = null;
        }
        if ((n & 0x80) != 0) {
            string6 = null;
        }
        this(string, l, f, string2, string3, string4, string5, string6);
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public final void setProductId(@Nullable String string) {
        this.productId = string;
    }

    @Nullable
    public final Long getQuantity() {
        return this.quantity;
    }

    public final void setQuantity(@Nullable Long l) {
        this.quantity = l;
    }

    @Nullable
    public final Float getItemPrice() {
        return this.itemPrice;
    }

    public final void setItemPrice(@Nullable Float f) {
        this.itemPrice = f;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String string) {
        this.title = string;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(@Nullable String string) {
        this.description = string;
    }

    @Nullable
    public final String getBrand() {
        return this.brand;
    }

    public final void setBrand(@Nullable String string) {
        this.brand = string;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    public final void setCategory(@Nullable String string) {
        this.category = string;
    }

    @Nullable
    public final String getDeliveryCategory() {
        return this.deliveryCategory;
    }

    public final void setDeliveryCategory(@Nullable String string) {
        this.deliveryCategory = string;
    }

    @Nullable
    public final String component1() {
        return this.productId;
    }

    @Nullable
    public final Long component2() {
        return this.quantity;
    }

    @Nullable
    public final Float component3() {
        return this.itemPrice;
    }

    @Nullable
    public final String component4() {
        return this.title;
    }

    @Nullable
    public final String component5() {
        return this.description;
    }

    @Nullable
    public final String component6() {
        return this.brand;
    }

    @Nullable
    public final String component7() {
        return this.category;
    }

    @Nullable
    public final String component8() {
        return this.deliveryCategory;
    }

    @NotNull
    public final DynamicProductAdsProduct copy(@JsonProperty(value="id") @Nullable String productId, @JsonProperty(value="quantity") @Nullable Long quantity, @JsonProperty(value="item_price") @Nullable Float itemPrice, @JsonProperty(value="title") @Nullable String title, @JsonProperty(value="description") @Nullable String description, @JsonProperty(value="brand") @Nullable String brand, @JsonProperty(value="category") @Nullable String category, @JsonProperty(value="delivery_category") @Nullable String deliveryCategory) {
        return new DynamicProductAdsProduct(productId, quantity, itemPrice, title, description, brand, category, deliveryCategory);
    }

    public static /* synthetic */ DynamicProductAdsProduct copy$default(DynamicProductAdsProduct dynamicProductAdsProduct, String string, Long l, Float f, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = dynamicProductAdsProduct.productId;
        }
        if ((n & 2) != 0) {
            l = dynamicProductAdsProduct.quantity;
        }
        if ((n & 4) != 0) {
            f = dynamicProductAdsProduct.itemPrice;
        }
        if ((n & 8) != 0) {
            string2 = dynamicProductAdsProduct.title;
        }
        if ((n & 0x10) != 0) {
            string3 = dynamicProductAdsProduct.description;
        }
        if ((n & 0x20) != 0) {
            string4 = dynamicProductAdsProduct.brand;
        }
        if ((n & 0x40) != 0) {
            string5 = dynamicProductAdsProduct.category;
        }
        if ((n & 0x80) != 0) {
            string6 = dynamicProductAdsProduct.deliveryCategory;
        }
        return dynamicProductAdsProduct.copy(string, l, f, string2, string3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "DynamicProductAdsProduct(productId=" + this.productId + ", quantity=" + this.quantity + ", itemPrice=" + this.itemPrice + ", title=" + this.title + ", description=" + this.description + ", brand=" + this.brand + ", category=" + this.category + ", deliveryCategory=" + this.deliveryCategory + ")";
    }

    public int hashCode() {
        int result = this.productId == null ? 0 : this.productId.hashCode();
        result = result * 31 + (this.quantity == null ? 0 : ((Object)this.quantity).hashCode());
        result = result * 31 + (this.itemPrice == null ? 0 : ((Object)this.itemPrice).hashCode());
        result = result * 31 + (this.title == null ? 0 : this.title.hashCode());
        result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
        result = result * 31 + (this.brand == null ? 0 : this.brand.hashCode());
        result = result * 31 + (this.category == null ? 0 : this.category.hashCode());
        result = result * 31 + (this.deliveryCategory == null ? 0 : this.deliveryCategory.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicProductAdsProduct)) {
            return false;
        }
        DynamicProductAdsProduct dynamicProductAdsProduct = (DynamicProductAdsProduct)other;
        if (!Intrinsics.areEqual((Object)this.productId, (Object)dynamicProductAdsProduct.productId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.quantity, (Object)dynamicProductAdsProduct.quantity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.itemPrice, (Object)dynamicProductAdsProduct.itemPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)dynamicProductAdsProduct.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)dynamicProductAdsProduct.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.brand, (Object)dynamicProductAdsProduct.brand)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.category, (Object)dynamicProductAdsProduct.category)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.deliveryCategory, (Object)dynamicProductAdsProduct.deliveryCategory);
    }

    public DynamicProductAdsProduct() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}

