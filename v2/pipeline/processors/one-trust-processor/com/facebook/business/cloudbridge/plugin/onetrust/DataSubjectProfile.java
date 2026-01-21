/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperCamelCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.plugin.onetrust;

import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustPurpose;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonNaming(value=PropertyNamingStrategies.UpperCamelCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/DataSubjectProfile;", "", "identifier", "", "purposes", "", "Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustPurpose;", "(Ljava/lang/String;Ljava/util/List;)V", "getIdentifier", "()Ljava/lang/String;", "getPurposes", "()Ljava/util/List;", "setPurposes", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
public final class DataSubjectProfile {
    @NotNull
    private final String identifier;
    @NotNull
    private List<OneTrustPurpose> purposes;

    public DataSubjectProfile(@NotNull String identifier, @NotNull List<OneTrustPurpose> purposes) {
        Intrinsics.checkNotNullParameter((Object)identifier, (String)"identifier");
        Intrinsics.checkNotNullParameter(purposes, (String)"purposes");
        this.identifier = identifier;
        this.purposes = purposes;
    }

    public /* synthetic */ DataSubjectProfile(String string, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, list);
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final List<OneTrustPurpose> getPurposes() {
        return this.purposes;
    }

    public final void setPurposes(@NotNull List<OneTrustPurpose> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.purposes = list;
    }

    @NotNull
    public final String component1() {
        return this.identifier;
    }

    @NotNull
    public final List<OneTrustPurpose> component2() {
        return this.purposes;
    }

    @NotNull
    public final DataSubjectProfile copy(@NotNull String identifier, @NotNull List<OneTrustPurpose> purposes) {
        Intrinsics.checkNotNullParameter((Object)identifier, (String)"identifier");
        Intrinsics.checkNotNullParameter(purposes, (String)"purposes");
        return new DataSubjectProfile(identifier, purposes);
    }

    public static /* synthetic */ DataSubjectProfile copy$default(DataSubjectProfile dataSubjectProfile, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataSubjectProfile.identifier;
        }
        if ((n & 2) != 0) {
            list = dataSubjectProfile.purposes;
        }
        return dataSubjectProfile.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "DataSubjectProfile(identifier=" + this.identifier + ", purposes=" + this.purposes + ")";
    }

    public int hashCode() {
        int result = this.identifier.hashCode();
        result = result * 31 + ((Object)this.purposes).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSubjectProfile)) {
            return false;
        }
        DataSubjectProfile dataSubjectProfile = (DataSubjectProfile)other;
        if (!Intrinsics.areEqual((Object)this.identifier, (Object)dataSubjectProfile.identifier)) {
            return false;
        }
        return Intrinsics.areEqual(this.purposes, dataSubjectProfile.purposes);
    }
}

