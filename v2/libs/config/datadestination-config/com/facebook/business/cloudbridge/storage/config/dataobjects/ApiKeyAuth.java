/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B#\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth;", "", "name", "", "value", "addTo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddTo", "()Ljava/lang/String;", "getName", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AddAuthTo", "Companion", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class ApiKeyAuth {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String name;
    @NotNull
    private final String value;
    @NotNull
    private final String addTo;

    public ApiKeyAuth(@JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="VALUE") @NotNull String value, @JsonProperty(value="ADD_TO") @NotNull String addTo) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)addTo, (String)"addTo");
        this.name = name;
        this.value = value;
        this.addTo = addTo;
    }

    public /* synthetic */ ApiKeyAuth(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string3 = "HEADER";
        }
        this(string, string2, string3);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final String getAddTo() {
        return this.addTo;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final String component3() {
        return this.addTo;
    }

    @NotNull
    public final ApiKeyAuth copy(@JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="VALUE") @NotNull String value, @JsonProperty(value="ADD_TO") @NotNull String addTo) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)addTo, (String)"addTo");
        return new ApiKeyAuth(name, value, addTo);
    }

    public static /* synthetic */ ApiKeyAuth copy$default(ApiKeyAuth apiKeyAuth, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = apiKeyAuth.name;
        }
        if ((n & 2) != 0) {
            string2 = apiKeyAuth.value;
        }
        if ((n & 4) != 0) {
            string3 = apiKeyAuth.addTo;
        }
        return apiKeyAuth.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "ApiKeyAuth(name=" + this.name + ", value=" + this.value + ", addTo=" + this.addTo + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.value.hashCode();
        result = result * 31 + this.addTo.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiKeyAuth)) {
            return false;
        }
        ApiKeyAuth apiKeyAuth = (ApiKeyAuth)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)apiKeyAuth.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.value, (Object)apiKeyAuth.value)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.addTo, (Object)apiKeyAuth.addTo);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth$AddAuthTo;", "", "(Ljava/lang/String;I)V", "HEADER", "QUERY_PARAM", "UNKNOWN", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class AddAuthTo
    extends Enum<AddAuthTo> {
        public static final /* enum */ AddAuthTo HEADER = new AddAuthTo();
        public static final /* enum */ AddAuthTo QUERY_PARAM = new AddAuthTo();
        public static final /* enum */ AddAuthTo UNKNOWN = new AddAuthTo();
        private static final /* synthetic */ AddAuthTo[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static AddAuthTo[] values() {
            return (AddAuthTo[])$VALUES.clone();
        }

        public static AddAuthTo valueOf(String value) {
            return Enum.valueOf(AddAuthTo.class, value);
        }

        @NotNull
        public static EnumEntries<AddAuthTo> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = addAuthToArray = new AddAuthTo[]{AddAuthTo.HEADER, AddAuthTo.QUERY_PARAM, AddAuthTo.UNKNOWN};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "API_KEY_AUTH_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

