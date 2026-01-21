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
package com.facebook.business.cloudbridge.hub.graphql.data.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/model/CustomHostnameRecord;", "", "id", "", "hostname", "(Ljava/lang/String;Ljava/lang/String;)V", "getHostname", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CustomHostnameRecord {
    @NotNull
    private final String id;
    @NotNull
    private final String hostname;

    public CustomHostnameRecord(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="hostname") @NotNull String hostname) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)hostname, (String)"hostname");
        this.id = id;
        this.hostname = hostname;
    }

    public /* synthetic */ CustomHostnameRecord(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        this(string, string2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getHostname() {
        return this.hostname;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.hostname;
    }

    @NotNull
    public final CustomHostnameRecord copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="hostname") @NotNull String hostname) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)hostname, (String)"hostname");
        return new CustomHostnameRecord(id, hostname);
    }

    public static /* synthetic */ CustomHostnameRecord copy$default(CustomHostnameRecord customHostnameRecord, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = customHostnameRecord.id;
        }
        if ((n & 2) != 0) {
            string2 = customHostnameRecord.hostname;
        }
        return customHostnameRecord.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "CustomHostnameRecord(id=" + this.id + ", hostname=" + this.hostname + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.hostname.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomHostnameRecord)) {
            return false;
        }
        CustomHostnameRecord customHostnameRecord = (CustomHostnameRecord)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)customHostnameRecord.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.hostname, (Object)customHostnameRecord.hostname);
    }

    public CustomHostnameRecord() {
        this(null, null, 3, null);
    }
}

