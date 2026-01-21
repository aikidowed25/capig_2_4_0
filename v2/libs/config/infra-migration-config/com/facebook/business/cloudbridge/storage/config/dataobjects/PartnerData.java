/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "", "userData", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;", "(Ljava/util/List;)V", "getUserData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class PartnerData {
    @NotNull
    private final List<UserData> userData;

    public PartnerData(@JsonProperty(value="USER_DATA") @NotNull List<UserData> userData) {
        Intrinsics.checkNotNullParameter(userData, (String)"userData");
        this.userData = userData;
    }

    @NotNull
    public final List<UserData> getUserData() {
        return this.userData;
    }

    @NotNull
    public final List<UserData> component1() {
        return this.userData;
    }

    @NotNull
    public final PartnerData copy(@JsonProperty(value="USER_DATA") @NotNull List<UserData> userData) {
        Intrinsics.checkNotNullParameter(userData, (String)"userData");
        return new PartnerData(userData);
    }

    public static /* synthetic */ PartnerData copy$default(PartnerData partnerData, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = partnerData.userData;
        }
        return partnerData.copy(list);
    }

    @NotNull
    public String toString() {
        return "PartnerData(userData=" + this.userData + ")";
    }

    public int hashCode() {
        return ((Object)this.userData).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerData)) {
            return false;
        }
        PartnerData partnerData = (PartnerData)other;
        return Intrinsics.areEqual(this.userData, partnerData.userData);
    }
}

