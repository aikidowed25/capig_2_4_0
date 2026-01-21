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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\b\u0010\u0011\u001a\u00020\u0005H\u0017J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/SystemAdminCreationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "invitationValid", "", "invitationCode", "", "(ZLjava/lang/String;)V", "getInvitationCode", "()Ljava/lang/String;", "getInvitationValid", "()Z", "component1", "component2", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.system-admin-creation-config.jar-java17"})
public final class SystemAdminCreationConfig
extends ConfigObject {
    private final boolean invitationValid;
    @NotNull
    private final String invitationCode;

    public SystemAdminCreationConfig(@JsonProperty(value="INVITATION_VALID") boolean invitationValid, @JsonProperty(value="INVITATION_CODE") @NotNull String invitationCode) {
        Intrinsics.checkNotNullParameter((Object)invitationCode, (String)"invitationCode");
        this.invitationValid = invitationValid;
        this.invitationCode = invitationCode;
    }

    public /* synthetic */ SystemAdminCreationConfig(boolean bl, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        this(bl, string);
    }

    public final boolean getInvitationValid() {
        return this.invitationValid;
    }

    @NotNull
    public final String getInvitationCode() {
        return this.invitationCode;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "ADMIN_CONFIG";
    }

    public final boolean component1() {
        return this.invitationValid;
    }

    @NotNull
    public final String component2() {
        return this.invitationCode;
    }

    @NotNull
    public final SystemAdminCreationConfig copy(@JsonProperty(value="INVITATION_VALID") boolean invitationValid, @JsonProperty(value="INVITATION_CODE") @NotNull String invitationCode) {
        Intrinsics.checkNotNullParameter((Object)invitationCode, (String)"invitationCode");
        return new SystemAdminCreationConfig(invitationValid, invitationCode);
    }

    public static /* synthetic */ SystemAdminCreationConfig copy$default(SystemAdminCreationConfig systemAdminCreationConfig, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = systemAdminCreationConfig.invitationValid;
        }
        if ((n & 2) != 0) {
            string = systemAdminCreationConfig.invitationCode;
        }
        return systemAdminCreationConfig.copy(bl, string);
    }

    @NotNull
    public String toString() {
        return "SystemAdminCreationConfig(invitationValid=" + this.invitationValid + ", invitationCode=" + this.invitationCode + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.invitationValid);
        result = result * 31 + this.invitationCode.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemAdminCreationConfig)) {
            return false;
        }
        SystemAdminCreationConfig systemAdminCreationConfig = (SystemAdminCreationConfig)((Object)other);
        if (this.invitationValid != systemAdminCreationConfig.invitationValid) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.invitationCode, (Object)systemAdminCreationConfig.invitationCode);
    }

    public SystemAdminCreationConfig() {
        this(false, null, 3, null);
    }
}

