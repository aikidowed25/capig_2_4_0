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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u00d6\u0003J\b\u0010\u0019\u001a\u00020\u0003H\u0017J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\b\u0010\u001c\u001a\u00020\u0005H\u0007J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HostMetaData;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "onboardEntryPoint", "", "isAgencySetupForReporting", "", "probablyAgencySetupForReporting", "overrideNotAnAgencyForReporting", "obCreateSkipForUpgrade", "(Ljava/lang/String;ZZZZ)V", "()Z", "getObCreateSkipForUpgrade", "getOnboardEntryPoint", "()Ljava/lang/String;", "getOverrideNotAnAgencyForReporting", "getProbablyAgencySetupForReporting", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "getKey", "hashCode", "", "isAgencySetup", "toString", "signals.cloudbridge.v2.libs.config.host-metadata.jar-java17"})
public final class HostMetaData
extends ConfigObject {
    @NotNull
    private final String onboardEntryPoint;
    private final boolean isAgencySetupForReporting;
    private final boolean probablyAgencySetupForReporting;
    private final boolean overrideNotAnAgencyForReporting;
    private final boolean obCreateSkipForUpgrade;

    public HostMetaData(@JsonProperty(value="ONBOARD_ENTRY_POINT") @NotNull String onboardEntryPoint, @JsonProperty(value="IS_AGENCY_SETUP") boolean isAgencySetupForReporting, @JsonProperty(value="PROBABLY_AGENCY_SETUP") boolean probablyAgencySetupForReporting, @JsonProperty(value="OVERRIDE_NOT_AN_AGENCY_SETUP") boolean overrideNotAnAgencyForReporting, @JsonProperty(value="OB_CREATE_SKIP_FOR_UPGRADE") boolean obCreateSkipForUpgrade) {
        Intrinsics.checkNotNullParameter((Object)onboardEntryPoint, (String)"onboardEntryPoint");
        this.onboardEntryPoint = onboardEntryPoint;
        this.isAgencySetupForReporting = isAgencySetupForReporting;
        this.probablyAgencySetupForReporting = probablyAgencySetupForReporting;
        this.overrideNotAnAgencyForReporting = overrideNotAnAgencyForReporting;
        this.obCreateSkipForUpgrade = obCreateSkipForUpgrade;
    }

    public /* synthetic */ HostMetaData(String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "NOT_SET";
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            bl2 = false;
        }
        if ((n & 8) != 0) {
            bl3 = false;
        }
        if ((n & 0x10) != 0) {
            bl4 = true;
        }
        this(string, bl, bl2, bl3, bl4);
    }

    @NotNull
    public final String getOnboardEntryPoint() {
        return this.onboardEntryPoint;
    }

    public final boolean isAgencySetupForReporting() {
        return this.isAgencySetupForReporting;
    }

    public final boolean getProbablyAgencySetupForReporting() {
        return this.probablyAgencySetupForReporting;
    }

    public final boolean getOverrideNotAnAgencyForReporting() {
        return this.overrideNotAnAgencyForReporting;
    }

    public final boolean getObCreateSkipForUpgrade() {
        return this.obCreateSkipForUpgrade;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "HOST_METADATA";
    }

    @JsonIgnore
    public final boolean isAgencySetup() {
        return !this.overrideNotAnAgencyForReporting && (this.probablyAgencySetupForReporting || this.isAgencySetupForReporting);
    }

    @NotNull
    public final String component1() {
        return this.onboardEntryPoint;
    }

    public final boolean component2() {
        return this.isAgencySetupForReporting;
    }

    public final boolean component3() {
        return this.probablyAgencySetupForReporting;
    }

    public final boolean component4() {
        return this.overrideNotAnAgencyForReporting;
    }

    public final boolean component5() {
        return this.obCreateSkipForUpgrade;
    }

    @NotNull
    public final HostMetaData copy(@JsonProperty(value="ONBOARD_ENTRY_POINT") @NotNull String onboardEntryPoint, @JsonProperty(value="IS_AGENCY_SETUP") boolean isAgencySetupForReporting, @JsonProperty(value="PROBABLY_AGENCY_SETUP") boolean probablyAgencySetupForReporting, @JsonProperty(value="OVERRIDE_NOT_AN_AGENCY_SETUP") boolean overrideNotAnAgencyForReporting, @JsonProperty(value="OB_CREATE_SKIP_FOR_UPGRADE") boolean obCreateSkipForUpgrade) {
        Intrinsics.checkNotNullParameter((Object)onboardEntryPoint, (String)"onboardEntryPoint");
        return new HostMetaData(onboardEntryPoint, isAgencySetupForReporting, probablyAgencySetupForReporting, overrideNotAnAgencyForReporting, obCreateSkipForUpgrade);
    }

    public static /* synthetic */ HostMetaData copy$default(HostMetaData hostMetaData, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, Object object) {
        if ((n & 1) != 0) {
            string = hostMetaData.onboardEntryPoint;
        }
        if ((n & 2) != 0) {
            bl = hostMetaData.isAgencySetupForReporting;
        }
        if ((n & 4) != 0) {
            bl2 = hostMetaData.probablyAgencySetupForReporting;
        }
        if ((n & 8) != 0) {
            bl3 = hostMetaData.overrideNotAnAgencyForReporting;
        }
        if ((n & 0x10) != 0) {
            bl4 = hostMetaData.obCreateSkipForUpgrade;
        }
        return hostMetaData.copy(string, bl, bl2, bl3, bl4);
    }

    @NotNull
    public String toString() {
        return "HostMetaData(onboardEntryPoint=" + this.onboardEntryPoint + ", isAgencySetupForReporting=" + this.isAgencySetupForReporting + ", probablyAgencySetupForReporting=" + this.probablyAgencySetupForReporting + ", overrideNotAnAgencyForReporting=" + this.overrideNotAnAgencyForReporting + ", obCreateSkipForUpgrade=" + this.obCreateSkipForUpgrade + ")";
    }

    public int hashCode() {
        int result = this.onboardEntryPoint.hashCode();
        result = result * 31 + Boolean.hashCode(this.isAgencySetupForReporting);
        result = result * 31 + Boolean.hashCode(this.probablyAgencySetupForReporting);
        result = result * 31 + Boolean.hashCode(this.overrideNotAnAgencyForReporting);
        result = result * 31 + Boolean.hashCode(this.obCreateSkipForUpgrade);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HostMetaData)) {
            return false;
        }
        HostMetaData hostMetaData = (HostMetaData)((Object)other);
        if (!Intrinsics.areEqual((Object)this.onboardEntryPoint, (Object)hostMetaData.onboardEntryPoint)) {
            return false;
        }
        if (this.isAgencySetupForReporting != hostMetaData.isAgencySetupForReporting) {
            return false;
        }
        if (this.probablyAgencySetupForReporting != hostMetaData.probablyAgencySetupForReporting) {
            return false;
        }
        if (this.overrideNotAnAgencyForReporting != hostMetaData.overrideNotAnAgencyForReporting) {
            return false;
        }
        return this.obCreateSkipForUpgrade == hostMetaData.obCreateSkipForUpgrade;
    }

    public HostMetaData() {
        this(null, false, false, false, false, 31, null);
    }
}

