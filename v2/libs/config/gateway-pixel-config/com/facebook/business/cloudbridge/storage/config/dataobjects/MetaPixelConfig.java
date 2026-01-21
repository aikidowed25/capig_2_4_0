/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u00c6\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaPixelConfig;", "", "firstPartyCookie", "", "aamEnabled", "aamFields", "", "", "(ZZLjava/util/List;)V", "getAamEnabled", "()Z", "getAamFields", "()Ljava/util/List;", "getFirstPartyCookie", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class MetaPixelConfig {
    private final boolean firstPartyCookie;
    private final boolean aamEnabled;
    @NotNull
    private final List<String> aamFields;

    public MetaPixelConfig(@JsonProperty(value="firstPartyCookie") boolean firstPartyCookie, @JsonProperty(value="aamEnabled") boolean aamEnabled, @JsonProperty(value="aamFields") @NotNull List<String> aamFields) {
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        this.firstPartyCookie = firstPartyCookie;
        this.aamEnabled = aamEnabled;
        this.aamFields = aamFields;
    }

    public /* synthetic */ MetaPixelConfig(boolean bl, boolean bl2, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(bl, bl2, list);
    }

    public final boolean getFirstPartyCookie() {
        return this.firstPartyCookie;
    }

    public final boolean getAamEnabled() {
        return this.aamEnabled;
    }

    @NotNull
    public final List<String> getAamFields() {
        return this.aamFields;
    }

    public final boolean component1() {
        return this.firstPartyCookie;
    }

    public final boolean component2() {
        return this.aamEnabled;
    }

    @NotNull
    public final List<String> component3() {
        return this.aamFields;
    }

    @NotNull
    public final MetaPixelConfig copy(@JsonProperty(value="firstPartyCookie") boolean firstPartyCookie, @JsonProperty(value="aamEnabled") boolean aamEnabled, @JsonProperty(value="aamFields") @NotNull List<String> aamFields) {
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        return new MetaPixelConfig(firstPartyCookie, aamEnabled, aamFields);
    }

    public static /* synthetic */ MetaPixelConfig copy$default(MetaPixelConfig metaPixelConfig, boolean bl, boolean bl2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            bl = metaPixelConfig.firstPartyCookie;
        }
        if ((n & 2) != 0) {
            bl2 = metaPixelConfig.aamEnabled;
        }
        if ((n & 4) != 0) {
            list = metaPixelConfig.aamFields;
        }
        return metaPixelConfig.copy(bl, bl2, list);
    }

    @NotNull
    public String toString() {
        return "MetaPixelConfig(firstPartyCookie=" + this.firstPartyCookie + ", aamEnabled=" + this.aamEnabled + ", aamFields=" + this.aamFields + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.firstPartyCookie);
        result = result * 31 + Boolean.hashCode(this.aamEnabled);
        result = result * 31 + ((Object)this.aamFields).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaPixelConfig)) {
            return false;
        }
        MetaPixelConfig metaPixelConfig = (MetaPixelConfig)other;
        if (this.firstPartyCookie != metaPixelConfig.firstPartyCookie) {
            return false;
        }
        if (this.aamEnabled != metaPixelConfig.aamEnabled) {
            return false;
        }
        return Intrinsics.areEqual(this.aamFields, metaPixelConfig.aamFields);
    }

    public MetaPixelConfig() {
        this(false, false, null, 7, null);
    }
}

