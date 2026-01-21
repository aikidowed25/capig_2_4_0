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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\f\u001a\u00020\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jj\u0010$\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0003\u0010\f\u001a\u00020\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookieSettings;", "", "name", "", "enabled", "", "previousNames", "", "maxAge", "", "domain", "httpOnly", "sameSite", "path", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getDomain", "()Ljava/lang/String;", "getEnabled", "()Z", "getHttpOnly", "getMaxAge", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "getPath", "getPreviousNames", "()Ljava/util/List;", "getSameSite", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookieSettings;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.cookie-settings.jar-java17"})
public final class CookieSettings {
    @NotNull
    private final String name;
    private final boolean enabled;
    @NotNull
    private final List<String> previousNames;
    @Nullable
    private final Long maxAge;
    @Nullable
    private final String domain;
    private final boolean httpOnly;
    @NotNull
    private final String sameSite;
    @Nullable
    private final String path;

    public CookieSettings(@JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="PREVIOUS_NAMES") @NotNull List<String> previousNames, @JsonProperty(value="MAX_AGE") @Nullable Long maxAge, @JsonProperty(value="DOMAIN") @Nullable String domain, @JsonProperty(value="HTTP_ONLY") boolean httpOnly, @JsonProperty(value="SAME_SITE") @NotNull String sameSite, @JsonProperty(value="PATH") @Nullable String path) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(previousNames, (String)"previousNames");
        Intrinsics.checkNotNullParameter((Object)sameSite, (String)"sameSite");
        this.name = name;
        this.enabled = enabled;
        this.previousNames = previousNames;
        this.maxAge = maxAge;
        this.domain = domain;
        this.httpOnly = httpOnly;
        this.sameSite = sameSite;
        this.path = path;
    }

    public /* synthetic */ CookieSettings(String string, boolean bl, List list, Long l, String string2, boolean bl2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            bl = true;
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            l = null;
        }
        if ((n & 0x10) != 0) {
            string2 = null;
        }
        if ((n & 0x20) != 0) {
            bl2 = true;
        }
        if ((n & 0x40) != 0) {
            string3 = "Strict";
        }
        if ((n & 0x80) != 0) {
            string4 = null;
        }
        this(string, bl, list, l, string2, bl2, string3, string4);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final List<String> getPreviousNames() {
        return this.previousNames;
    }

    @Nullable
    public final Long getMaxAge() {
        return this.maxAge;
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    public final boolean getHttpOnly() {
        return this.httpOnly;
    }

    @NotNull
    public final String getSameSite() {
        return this.sameSite;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final List<String> component3() {
        return this.previousNames;
    }

    @Nullable
    public final Long component4() {
        return this.maxAge;
    }

    @Nullable
    public final String component5() {
        return this.domain;
    }

    public final boolean component6() {
        return this.httpOnly;
    }

    @NotNull
    public final String component7() {
        return this.sameSite;
    }

    @Nullable
    public final String component8() {
        return this.path;
    }

    @NotNull
    public final CookieSettings copy(@JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="PREVIOUS_NAMES") @NotNull List<String> previousNames, @JsonProperty(value="MAX_AGE") @Nullable Long maxAge, @JsonProperty(value="DOMAIN") @Nullable String domain, @JsonProperty(value="HTTP_ONLY") boolean httpOnly, @JsonProperty(value="SAME_SITE") @NotNull String sameSite, @JsonProperty(value="PATH") @Nullable String path) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(previousNames, (String)"previousNames");
        Intrinsics.checkNotNullParameter((Object)sameSite, (String)"sameSite");
        return new CookieSettings(name, enabled, previousNames, maxAge, domain, httpOnly, sameSite, path);
    }

    public static /* synthetic */ CookieSettings copy$default(CookieSettings cookieSettings, String string, boolean bl, List list, Long l, String string2, boolean bl2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = cookieSettings.name;
        }
        if ((n & 2) != 0) {
            bl = cookieSettings.enabled;
        }
        if ((n & 4) != 0) {
            list = cookieSettings.previousNames;
        }
        if ((n & 8) != 0) {
            l = cookieSettings.maxAge;
        }
        if ((n & 0x10) != 0) {
            string2 = cookieSettings.domain;
        }
        if ((n & 0x20) != 0) {
            bl2 = cookieSettings.httpOnly;
        }
        if ((n & 0x40) != 0) {
            string3 = cookieSettings.sameSite;
        }
        if ((n & 0x80) != 0) {
            string4 = cookieSettings.path;
        }
        return cookieSettings.copy(string, bl, list, l, string2, bl2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "CookieSettings(name=" + this.name + ", enabled=" + this.enabled + ", previousNames=" + this.previousNames + ", maxAge=" + this.maxAge + ", domain=" + this.domain + ", httpOnly=" + this.httpOnly + ", sameSite=" + this.sameSite + ", path=" + this.path + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + Boolean.hashCode(this.enabled);
        result = result * 31 + ((Object)this.previousNames).hashCode();
        result = result * 31 + (this.maxAge == null ? 0 : ((Object)this.maxAge).hashCode());
        result = result * 31 + (this.domain == null ? 0 : this.domain.hashCode());
        result = result * 31 + Boolean.hashCode(this.httpOnly);
        result = result * 31 + this.sameSite.hashCode();
        result = result * 31 + (this.path == null ? 0 : this.path.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CookieSettings)) {
            return false;
        }
        CookieSettings cookieSettings = (CookieSettings)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)cookieSettings.name)) {
            return false;
        }
        if (this.enabled != cookieSettings.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual(this.previousNames, cookieSettings.previousNames)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maxAge, (Object)cookieSettings.maxAge)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)cookieSettings.domain)) {
            return false;
        }
        if (this.httpOnly != cookieSettings.httpOnly) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sameSite, (Object)cookieSettings.sameSite)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.path, (Object)cookieSettings.path);
    }

    public CookieSettings() {
        this(null, false, null, null, null, false, null, null, 255, null);
    }
}

