/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Tested and covered in root")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB?\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;", "", "migratingInstance", "", "migratingClientId", "", "migratingClientSecret", "migratingUrl", "bootstrapMigratingCode", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBootstrapMigratingCode", "()Ljava/lang/String;", "getMigratingClientId", "getMigratingClientSecret", "getMigratingInstance", "()Z", "getMigratingUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class BootstrapMigrationInformation {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final boolean migratingInstance;
    @Nullable
    private final String migratingClientId;
    @Nullable
    private final String migratingClientSecret;
    @Nullable
    private final String migratingUrl;
    @Nullable
    private final String bootstrapMigratingCode;

    public BootstrapMigrationInformation(@JsonProperty(value="migrating_instance") boolean migratingInstance, @JsonProperty(value="migrating_client_id") @Nullable String migratingClientId, @JsonProperty(value="migrating_client_secret") @Nullable String migratingClientSecret, @JsonProperty(value="migrating_url") @Nullable String migratingUrl, @JsonProperty(value="migrating_code") @Nullable String bootstrapMigratingCode) {
        this.migratingInstance = migratingInstance;
        this.migratingClientId = migratingClientId;
        this.migratingClientSecret = migratingClientSecret;
        this.migratingUrl = migratingUrl;
        this.bootstrapMigratingCode = bootstrapMigratingCode;
    }

    public /* synthetic */ BootstrapMigrationInformation(boolean bl, String string, String string2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        this(bl, string, string2, string3, string4);
    }

    public final boolean getMigratingInstance() {
        return this.migratingInstance;
    }

    @Nullable
    public final String getMigratingClientId() {
        return this.migratingClientId;
    }

    @Nullable
    public final String getMigratingClientSecret() {
        return this.migratingClientSecret;
    }

    @Nullable
    public final String getMigratingUrl() {
        return this.migratingUrl;
    }

    @Nullable
    public final String getBootstrapMigratingCode() {
        return this.bootstrapMigratingCode;
    }

    public final boolean component1() {
        return this.migratingInstance;
    }

    @Nullable
    public final String component2() {
        return this.migratingClientId;
    }

    @Nullable
    public final String component3() {
        return this.migratingClientSecret;
    }

    @Nullable
    public final String component4() {
        return this.migratingUrl;
    }

    @Nullable
    public final String component5() {
        return this.bootstrapMigratingCode;
    }

    @NotNull
    public final BootstrapMigrationInformation copy(@JsonProperty(value="migrating_instance") boolean migratingInstance, @JsonProperty(value="migrating_client_id") @Nullable String migratingClientId, @JsonProperty(value="migrating_client_secret") @Nullable String migratingClientSecret, @JsonProperty(value="migrating_url") @Nullable String migratingUrl, @JsonProperty(value="migrating_code") @Nullable String bootstrapMigratingCode) {
        return new BootstrapMigrationInformation(migratingInstance, migratingClientId, migratingClientSecret, migratingUrl, bootstrapMigratingCode);
    }

    public static /* synthetic */ BootstrapMigrationInformation copy$default(BootstrapMigrationInformation bootstrapMigrationInformation, boolean bl, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            bl = bootstrapMigrationInformation.migratingInstance;
        }
        if ((n & 2) != 0) {
            string = bootstrapMigrationInformation.migratingClientId;
        }
        if ((n & 4) != 0) {
            string2 = bootstrapMigrationInformation.migratingClientSecret;
        }
        if ((n & 8) != 0) {
            string3 = bootstrapMigrationInformation.migratingUrl;
        }
        if ((n & 0x10) != 0) {
            string4 = bootstrapMigrationInformation.bootstrapMigratingCode;
        }
        return bootstrapMigrationInformation.copy(bl, string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "BootstrapMigrationInformation(migratingInstance=" + this.migratingInstance + ", migratingClientId=" + this.migratingClientId + ", migratingClientSecret=" + this.migratingClientSecret + ", migratingUrl=" + this.migratingUrl + ", bootstrapMigratingCode=" + this.bootstrapMigratingCode + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.migratingInstance);
        result = result * 31 + (this.migratingClientId == null ? 0 : this.migratingClientId.hashCode());
        result = result * 31 + (this.migratingClientSecret == null ? 0 : this.migratingClientSecret.hashCode());
        result = result * 31 + (this.migratingUrl == null ? 0 : this.migratingUrl.hashCode());
        result = result * 31 + (this.bootstrapMigratingCode == null ? 0 : this.bootstrapMigratingCode.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BootstrapMigrationInformation)) {
            return false;
        }
        BootstrapMigrationInformation bootstrapMigrationInformation = (BootstrapMigrationInformation)other;
        if (this.migratingInstance != bootstrapMigrationInformation.migratingInstance) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.migratingClientId, (Object)bootstrapMigrationInformation.migratingClientId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.migratingClientSecret, (Object)bootstrapMigrationInformation.migratingClientSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.migratingUrl, (Object)bootstrapMigrationInformation.migratingUrl)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.bootstrapMigratingCode, (Object)bootstrapMigrationInformation.bootstrapMigratingCode);
    }

    public BootstrapMigrationInformation() {
        this(false, null, null, null, null, 31, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation$Companion;", "", "()V", "bootstrapMigrationInformationValid", "", "bootstrapMigrationInformation", "Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public final boolean bootstrapMigrationInformationValid(@NotNull BootstrapMigrationInformation bootstrapMigrationInformation) {
            Intrinsics.checkNotNullParameter((Object)bootstrapMigrationInformation, (String)"bootstrapMigrationInformation");
            CharSequence charSequence = bootstrapMigrationInformation.getMigratingUrl();
            return !(charSequence == null || charSequence.length() == 0) && !((charSequence = (CharSequence)bootstrapMigrationInformation.getMigratingClientId()) == null || charSequence.length() == 0) && !((charSequence = (CharSequence)bootstrapMigrationInformation.getMigratingClientSecret()) == null || charSequence.length() == 0) && !((charSequence = (CharSequence)bootstrapMigrationInformation.getBootstrapMigratingCode()) == null || charSequence.length() == 0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

