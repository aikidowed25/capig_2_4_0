/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.SMTPStatusDTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\b\b\u0003\u0010\u000b\u001a\u00020\t\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u000fH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\tH\u00c6\u0003J\t\u0010)\u001a\u00020\tH\u00c6\u0003J\t\u0010*\u001a\u00020\tH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0083\u0001\u0010,\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010-\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u000200H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;", "", "id", "", "host", "port", "fromDisplayName", "fromEmail", "enableSSL", "", "enableStartTLS", "enableAuthentication", "username", "password", "smtpStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;)V", "getEnableAuthentication", "()Z", "getEnableSSL", "getEnableStartTLS", "getFromDisplayName", "()Ljava/lang/String;", "getFromEmail", "getHost", "getId", "setId", "(Ljava/lang/String;)V", "getPassword", "getPort", "getSmtpStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "getUsername", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerSMTPDTO {
    @NotNull
    private String id;
    @Nullable
    private final String host;
    @Nullable
    private final String port;
    @Nullable
    private final String fromDisplayName;
    @Nullable
    private final String fromEmail;
    private final boolean enableSSL;
    private final boolean enableStartTLS;
    private final boolean enableAuthentication;
    @Nullable
    private final String username;
    @Nullable
    private final String password;
    @NotNull
    private final SMTPStatusDTO smtpStatus;

    public PartnerSMTPDTO(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="host") @Nullable String host, @JsonProperty(value="port") @Nullable String port, @JsonProperty(value="fromDisplayName") @Nullable String fromDisplayName, @JsonProperty(value="fromEmail") @Nullable String fromEmail, @JsonProperty(value="enableSSL") boolean enableSSL, @JsonProperty(value="enableStartTLS") boolean enableStartTLS, @JsonProperty(value="enableAuthentication") boolean enableAuthentication, @JsonProperty(value="username") @Nullable String username, @JsonProperty(value="password") @Nullable String password, @JsonProperty(value="smtpStatus") @NotNull SMTPStatusDTO smtpStatus) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)smtpStatus, (String)"smtpStatus");
        this.id = id;
        this.host = host;
        this.port = port;
        this.fromDisplayName = fromDisplayName;
        this.fromEmail = fromEmail;
        this.enableSSL = enableSSL;
        this.enableStartTLS = enableStartTLS;
        this.enableAuthentication = enableAuthentication;
        this.username = username;
        this.password = password;
        this.smtpStatus = smtpStatus;
    }

    public /* synthetic */ PartnerSMTPDTO(String string, String string2, String string3, String string4, String string5, boolean bl, boolean bl2, boolean bl3, String string6, String string7, SMTPStatusDTO sMTPStatusDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            bl = false;
        }
        if ((n & 0x40) != 0) {
            bl2 = false;
        }
        if ((n & 0x80) != 0) {
            bl3 = false;
        }
        if ((n & 0x100) != 0) {
            string6 = null;
        }
        if ((n & 0x200) != 0) {
            string7 = null;
        }
        this(string, string2, string3, string4, string5, bl, bl2, bl3, string6, string7, sMTPStatusDTO);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.id = string;
    }

    @Nullable
    public final String getHost() {
        return this.host;
    }

    @Nullable
    public final String getPort() {
        return this.port;
    }

    @Nullable
    public final String getFromDisplayName() {
        return this.fromDisplayName;
    }

    @Nullable
    public final String getFromEmail() {
        return this.fromEmail;
    }

    public final boolean getEnableSSL() {
        return this.enableSSL;
    }

    public final boolean getEnableStartTLS() {
        return this.enableStartTLS;
    }

    public final boolean getEnableAuthentication() {
        return this.enableAuthentication;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final SMTPStatusDTO getSmtpStatus() {
        return this.smtpStatus;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.host;
    }

    @Nullable
    public final String component3() {
        return this.port;
    }

    @Nullable
    public final String component4() {
        return this.fromDisplayName;
    }

    @Nullable
    public final String component5() {
        return this.fromEmail;
    }

    public final boolean component6() {
        return this.enableSSL;
    }

    public final boolean component7() {
        return this.enableStartTLS;
    }

    public final boolean component8() {
        return this.enableAuthentication;
    }

    @Nullable
    public final String component9() {
        return this.username;
    }

    @Nullable
    public final String component10() {
        return this.password;
    }

    @NotNull
    public final SMTPStatusDTO component11() {
        return this.smtpStatus;
    }

    @NotNull
    public final PartnerSMTPDTO copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="host") @Nullable String host, @JsonProperty(value="port") @Nullable String port, @JsonProperty(value="fromDisplayName") @Nullable String fromDisplayName, @JsonProperty(value="fromEmail") @Nullable String fromEmail, @JsonProperty(value="enableSSL") boolean enableSSL, @JsonProperty(value="enableStartTLS") boolean enableStartTLS, @JsonProperty(value="enableAuthentication") boolean enableAuthentication, @JsonProperty(value="username") @Nullable String username, @JsonProperty(value="password") @Nullable String password, @JsonProperty(value="smtpStatus") @NotNull SMTPStatusDTO smtpStatus) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)smtpStatus, (String)"smtpStatus");
        return new PartnerSMTPDTO(id, host, port, fromDisplayName, fromEmail, enableSSL, enableStartTLS, enableAuthentication, username, password, smtpStatus);
    }

    public static /* synthetic */ PartnerSMTPDTO copy$default(PartnerSMTPDTO partnerSMTPDTO, String string, String string2, String string3, String string4, String string5, boolean bl, boolean bl2, boolean bl3, String string6, String string7, SMTPStatusDTO sMTPStatusDTO, int n, Object object) {
        if ((n & 1) != 0) {
            string = partnerSMTPDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = partnerSMTPDTO.host;
        }
        if ((n & 4) != 0) {
            string3 = partnerSMTPDTO.port;
        }
        if ((n & 8) != 0) {
            string4 = partnerSMTPDTO.fromDisplayName;
        }
        if ((n & 0x10) != 0) {
            string5 = partnerSMTPDTO.fromEmail;
        }
        if ((n & 0x20) != 0) {
            bl = partnerSMTPDTO.enableSSL;
        }
        if ((n & 0x40) != 0) {
            bl2 = partnerSMTPDTO.enableStartTLS;
        }
        if ((n & 0x80) != 0) {
            bl3 = partnerSMTPDTO.enableAuthentication;
        }
        if ((n & 0x100) != 0) {
            string6 = partnerSMTPDTO.username;
        }
        if ((n & 0x200) != 0) {
            string7 = partnerSMTPDTO.password;
        }
        if ((n & 0x400) != 0) {
            sMTPStatusDTO = partnerSMTPDTO.smtpStatus;
        }
        return partnerSMTPDTO.copy(string, string2, string3, string4, string5, bl, bl2, bl3, string6, string7, sMTPStatusDTO);
    }

    @NotNull
    public String toString() {
        return "PartnerSMTPDTO(id=" + this.id + ", host=" + this.host + ", port=" + this.port + ", fromDisplayName=" + this.fromDisplayName + ", fromEmail=" + this.fromEmail + ", enableSSL=" + this.enableSSL + ", enableStartTLS=" + this.enableStartTLS + ", enableAuthentication=" + this.enableAuthentication + ", username=" + this.username + ", password=" + this.password + ", smtpStatus=" + this.smtpStatus + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + (this.host == null ? 0 : this.host.hashCode());
        result2 = result2 * 31 + (this.port == null ? 0 : this.port.hashCode());
        result2 = result2 * 31 + (this.fromDisplayName == null ? 0 : this.fromDisplayName.hashCode());
        result2 = result2 * 31 + (this.fromEmail == null ? 0 : this.fromEmail.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.enableSSL);
        result2 = result2 * 31 + Boolean.hashCode(this.enableStartTLS);
        result2 = result2 * 31 + Boolean.hashCode(this.enableAuthentication);
        result2 = result2 * 31 + (this.username == null ? 0 : this.username.hashCode());
        result2 = result2 * 31 + (this.password == null ? 0 : this.password.hashCode());
        result2 = result2 * 31 + this.smtpStatus.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerSMTPDTO)) {
            return false;
        }
        PartnerSMTPDTO partnerSMTPDTO = (PartnerSMTPDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)partnerSMTPDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.host, (Object)partnerSMTPDTO.host)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.port, (Object)partnerSMTPDTO.port)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fromDisplayName, (Object)partnerSMTPDTO.fromDisplayName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fromEmail, (Object)partnerSMTPDTO.fromEmail)) {
            return false;
        }
        if (this.enableSSL != partnerSMTPDTO.enableSSL) {
            return false;
        }
        if (this.enableStartTLS != partnerSMTPDTO.enableStartTLS) {
            return false;
        }
        if (this.enableAuthentication != partnerSMTPDTO.enableAuthentication) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.username, (Object)partnerSMTPDTO.username)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.password, (Object)partnerSMTPDTO.password)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.smtpStatus, (Object)partnerSMTPDTO.smtpStatus);
    }
}

