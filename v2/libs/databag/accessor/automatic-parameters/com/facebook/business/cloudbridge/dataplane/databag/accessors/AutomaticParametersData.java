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
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/AutomaticParametersData;", "", "contents", "", "currency", "(Ljava/lang/String;Ljava/lang/String;)V", "getContents", "()Ljava/lang/String;", "getCurrency", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.automatic-parameters.jar-java17"})
public final class AutomaticParametersData {
    @Nullable
    private final String contents;
    @Nullable
    private final String currency;

    public AutomaticParametersData(@JsonProperty(value="contents") @Nullable String contents, @JsonProperty(value="currency") @Nullable String currency) {
        this.contents = contents;
        this.currency = currency;
    }

    public /* synthetic */ AutomaticParametersData(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @Nullable
    public final String getContents() {
        return this.contents;
    }

    @Nullable
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final String component1() {
        return this.contents;
    }

    @Nullable
    public final String component2() {
        return this.currency;
    }

    @NotNull
    public final AutomaticParametersData copy(@JsonProperty(value="contents") @Nullable String contents, @JsonProperty(value="currency") @Nullable String currency) {
        return new AutomaticParametersData(contents, currency);
    }

    public static /* synthetic */ AutomaticParametersData copy$default(AutomaticParametersData automaticParametersData, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = automaticParametersData.contents;
        }
        if ((n & 2) != 0) {
            string2 = automaticParametersData.currency;
        }
        return automaticParametersData.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "AutomaticParametersData(contents=" + this.contents + ", currency=" + this.currency + ")";
    }

    public int hashCode() {
        int result = this.contents == null ? 0 : this.contents.hashCode();
        result = result * 31 + (this.currency == null ? 0 : this.currency.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticParametersData)) {
            return false;
        }
        AutomaticParametersData automaticParametersData = (AutomaticParametersData)other;
        if (!Intrinsics.areEqual((Object)this.contents, (Object)automaticParametersData.contents)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.currency, (Object)automaticParametersData.currency);
    }

    public AutomaticParametersData() {
        this(null, null, 3, null);
    }
}

