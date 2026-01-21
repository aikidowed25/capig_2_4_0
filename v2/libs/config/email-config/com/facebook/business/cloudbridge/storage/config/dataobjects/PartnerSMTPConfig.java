/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jk\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%H\u00d6\u0003J\b\u0010&\u001a\u00020\u0003H\u0017J\t\u0010'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerSMTPConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "host", "", "port", "from", "fromDisplayName", "ssl", "", "starttls", "auth", "user", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;)V", "getAuth", "()Z", "getFrom", "()Ljava/lang/String;", "getFromDisplayName", "getHost", "getPassword", "getPort", "getSsl", "getStarttls", "getUser", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.email-config.jar-java17"})
public final class PartnerSMTPConfig
extends ConfigObject {
    @NotNull
    private final String host;
    @Nullable
    private final String port;
    @NotNull
    private final String from;
    @Nullable
    private final String fromDisplayName;
    private final boolean ssl;
    private final boolean starttls;
    private final boolean auth;
    @Nullable
    private final String user;
    @Nullable
    private final String password;

    public PartnerSMTPConfig(@JsonProperty(value="host") @NotNull String host, @JsonProperty(value="port") @Nullable String port, @JsonProperty(value="from") @NotNull String from, @JsonProperty(value="fromDisplayName") @Nullable String fromDisplayName, @JsonProperty(value="ssl") boolean ssl, @JsonProperty(value="starttls") boolean starttls, @JsonProperty(value="auth") boolean auth, @JsonProperty(value="user") @Nullable String user, @JsonProperty(value="password") @Nullable String password) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        this.host = host;
        this.port = port;
        this.from = from;
        this.fromDisplayName = fromDisplayName;
        this.ssl = ssl;
        this.starttls = starttls;
        this.auth = auth;
        this.user = user;
        this.password = password;
    }

    public /* synthetic */ PartnerSMTPConfig(String string, String string2, String string3, String string4, boolean bl, boolean bl2, boolean bl3, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = "";
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        if ((n & 0x20) != 0) {
            bl2 = false;
        }
        if ((n & 0x40) != 0) {
            bl3 = false;
        }
        if ((n & 0x80) != 0) {
            string5 = null;
        }
        if ((n & 0x100) != 0) {
            string6 = null;
        }
        this(string, string2, string3, string4, bl, bl2, bl3, string5, string6);
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @Nullable
    public final String getPort() {
        return this.port;
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    @Nullable
    public final String getFromDisplayName() {
        return this.fromDisplayName;
    }

    public final boolean getSsl() {
        return this.ssl;
    }

    public final boolean getStarttls() {
        return this.starttls;
    }

    public final boolean getAuth() {
        return this.auth;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "PARTNER_SMTP_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.host;
    }

    @Nullable
    public final String component2() {
        return this.port;
    }

    @NotNull
    public final String component3() {
        return this.from;
    }

    @Nullable
    public final String component4() {
        return this.fromDisplayName;
    }

    public final boolean component5() {
        return this.ssl;
    }

    public final boolean component6() {
        return this.starttls;
    }

    public final boolean component7() {
        return this.auth;
    }

    @Nullable
    public final String component8() {
        return this.user;
    }

    @Nullable
    public final String component9() {
        return this.password;
    }

    @NotNull
    public final PartnerSMTPConfig copy(@JsonProperty(value="host") @NotNull String host, @JsonProperty(value="port") @Nullable String port, @JsonProperty(value="from") @NotNull String from, @JsonProperty(value="fromDisplayName") @Nullable String fromDisplayName, @JsonProperty(value="ssl") boolean ssl, @JsonProperty(value="starttls") boolean starttls, @JsonProperty(value="auth") boolean auth, @JsonProperty(value="user") @Nullable String user, @JsonProperty(value="password") @Nullable String password) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        return new PartnerSMTPConfig(host, port, from, fromDisplayName, ssl, starttls, auth, user, password);
    }

    public static /* synthetic */ PartnerSMTPConfig copy$default(PartnerSMTPConfig partnerSMTPConfig, String string, String string2, String string3, String string4, boolean bl, boolean bl2, boolean bl3, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = partnerSMTPConfig.host;
        }
        if ((n & 2) != 0) {
            string2 = partnerSMTPConfig.port;
        }
        if ((n & 4) != 0) {
            string3 = partnerSMTPConfig.from;
        }
        if ((n & 8) != 0) {
            string4 = partnerSMTPConfig.fromDisplayName;
        }
        if ((n & 0x10) != 0) {
            bl = partnerSMTPConfig.ssl;
        }
        if ((n & 0x20) != 0) {
            bl2 = partnerSMTPConfig.starttls;
        }
        if ((n & 0x40) != 0) {
            bl3 = partnerSMTPConfig.auth;
        }
        if ((n & 0x80) != 0) {
            string5 = partnerSMTPConfig.user;
        }
        if ((n & 0x100) != 0) {
            string6 = partnerSMTPConfig.password;
        }
        return partnerSMTPConfig.copy(string, string2, string3, string4, bl, bl2, bl3, string5, string6);
    }

    @NotNull
    public String toString() {
        return "PartnerSMTPConfig(host=" + this.host + ", port=" + this.port + ", from=" + this.from + ", fromDisplayName=" + this.fromDisplayName + ", ssl=" + this.ssl + ", starttls=" + this.starttls + ", auth=" + this.auth + ", user=" + this.user + ", password=" + this.password + ")";
    }

    public int hashCode() {
        int result = this.host.hashCode();
        result = result * 31 + (this.port == null ? 0 : this.port.hashCode());
        result = result * 31 + this.from.hashCode();
        result = result * 31 + (this.fromDisplayName == null ? 0 : this.fromDisplayName.hashCode());
        result = result * 31 + Boolean.hashCode(this.ssl);
        result = result * 31 + Boolean.hashCode(this.starttls);
        result = result * 31 + Boolean.hashCode(this.auth);
        result = result * 31 + (this.user == null ? 0 : this.user.hashCode());
        result = result * 31 + (this.password == null ? 0 : this.password.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerSMTPConfig)) {
            return false;
        }
        PartnerSMTPConfig partnerSMTPConfig = (PartnerSMTPConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.host, (Object)partnerSMTPConfig.host)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.port, (Object)partnerSMTPConfig.port)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.from, (Object)partnerSMTPConfig.from)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fromDisplayName, (Object)partnerSMTPConfig.fromDisplayName)) {
            return false;
        }
        if (this.ssl != partnerSMTPConfig.ssl) {
            return false;
        }
        if (this.starttls != partnerSMTPConfig.starttls) {
            return false;
        }
        if (this.auth != partnerSMTPConfig.auth) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)partnerSMTPConfig.user)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.password, (Object)partnerSMTPConfig.password);
    }

    public PartnerSMTPConfig() {
        this(null, null, null, null, false, false, false, null, null, 511, null);
    }
}

