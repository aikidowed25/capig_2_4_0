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
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/ConversionValueData;", "", "value", "", "currency", "", "(Ljava/lang/Double;Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/ConversionValueData;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
public final class ConversionValueData {
    @Nullable
    private final Double value;
    @Nullable
    private final String currency;

    public ConversionValueData(@JsonProperty(value="value") @Nullable Double value, @JsonProperty(value="currency") @Nullable String currency) {
        this.value = value;
        this.currency = currency;
    }

    @Nullable
    public final Double getValue() {
        return this.value;
    }

    @Nullable
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final Double component1() {
        return this.value;
    }

    @Nullable
    public final String component2() {
        return this.currency;
    }

    @NotNull
    public final ConversionValueData copy(@JsonProperty(value="value") @Nullable Double value, @JsonProperty(value="currency") @Nullable String currency) {
        return new ConversionValueData(value, currency);
    }

    public static /* synthetic */ ConversionValueData copy$default(ConversionValueData conversionValueData, Double d, String string, int n, Object object) {
        if ((n & 1) != 0) {
            d = conversionValueData.value;
        }
        if ((n & 2) != 0) {
            string = conversionValueData.currency;
        }
        return conversionValueData.copy(d, string);
    }

    @NotNull
    public String toString() {
        return "ConversionValueData(value=" + this.value + ", currency=" + this.currency + ")";
    }

    public int hashCode() {
        int result = this.value == null ? 0 : ((Object)this.value).hashCode();
        result = result * 31 + (this.currency == null ? 0 : this.currency.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionValueData)) {
            return false;
        }
        ConversionValueData conversionValueData = (ConversionValueData)other;
        if (!Intrinsics.areEqual((Object)this.value, (Object)conversionValueData.value)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.currency, (Object)conversionValueData.currency);
    }
}

