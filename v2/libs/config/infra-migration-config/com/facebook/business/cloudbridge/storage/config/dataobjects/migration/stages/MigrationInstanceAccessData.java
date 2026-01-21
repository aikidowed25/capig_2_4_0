/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;", "", "url", "", "clientId", "clientSecret", "useClientCredentials", "", "session", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getClientSecret", "getSession", "getUrl", "getUseClientCredentials", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class MigrationInstanceAccessData {
    @NotNull
    private final String url;
    @NotNull
    private final String clientId;
    @NotNull
    private final String clientSecret;
    private final boolean useClientCredentials;
    @Nullable
    private final String session;

    public MigrationInstanceAccessData(@JsonProperty(value="URL") @NotNull String url, @JsonProperty(value="CLIENT_ID") @NotNull String clientId, @JsonProperty(value="CLIENT_SECRET") @NotNull String clientSecret, @JsonProperty(value="USE_CLIENT_CREDENTIALS") boolean useClientCredentials, @JsonProperty(value="SESSION") @Nullable String session) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)clientSecret, (String)"clientSecret");
        this.url = url;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.useClientCredentials = useClientCredentials;
        this.session = session;
    }

    public /* synthetic */ MigrationInstanceAccessData(String string, String string2, String string3, boolean bl, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            bl = true;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        this(string, string2, string3, bl, string4);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final boolean getUseClientCredentials() {
        return this.useClientCredentials;
    }

    @Nullable
    public final String getSession() {
        return this.session;
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.clientId;
    }

    @NotNull
    public final String component3() {
        return this.clientSecret;
    }

    public final boolean component4() {
        return this.useClientCredentials;
    }

    @Nullable
    public final String component5() {
        return this.session;
    }

    @NotNull
    public final MigrationInstanceAccessData copy(@JsonProperty(value="URL") @NotNull String url, @JsonProperty(value="CLIENT_ID") @NotNull String clientId, @JsonProperty(value="CLIENT_SECRET") @NotNull String clientSecret, @JsonProperty(value="USE_CLIENT_CREDENTIALS") boolean useClientCredentials, @JsonProperty(value="SESSION") @Nullable String session) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)clientSecret, (String)"clientSecret");
        return new MigrationInstanceAccessData(url, clientId, clientSecret, useClientCredentials, session);
    }

    public static /* synthetic */ MigrationInstanceAccessData copy$default(MigrationInstanceAccessData migrationInstanceAccessData, String string, String string2, String string3, boolean bl, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = migrationInstanceAccessData.url;
        }
        if ((n & 2) != 0) {
            string2 = migrationInstanceAccessData.clientId;
        }
        if ((n & 4) != 0) {
            string3 = migrationInstanceAccessData.clientSecret;
        }
        if ((n & 8) != 0) {
            bl = migrationInstanceAccessData.useClientCredentials;
        }
        if ((n & 0x10) != 0) {
            string4 = migrationInstanceAccessData.session;
        }
        return migrationInstanceAccessData.copy(string, string2, string3, bl, string4);
    }

    @NotNull
    public String toString() {
        return "MigrationInstanceAccessData(url=" + this.url + ", clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ", useClientCredentials=" + this.useClientCredentials + ", session=" + this.session + ")";
    }

    public int hashCode() {
        int result = this.url.hashCode();
        result = result * 31 + this.clientId.hashCode();
        result = result * 31 + this.clientSecret.hashCode();
        result = result * 31 + Boolean.hashCode(this.useClientCredentials);
        result = result * 31 + (this.session == null ? 0 : this.session.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationInstanceAccessData)) {
            return false;
        }
        MigrationInstanceAccessData migrationInstanceAccessData = (MigrationInstanceAccessData)other;
        if (!Intrinsics.areEqual((Object)this.url, (Object)migrationInstanceAccessData.url)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientId, (Object)migrationInstanceAccessData.clientId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientSecret, (Object)migrationInstanceAccessData.clientSecret)) {
            return false;
        }
        if (this.useClientCredentials != migrationInstanceAccessData.useClientCredentials) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.session, (Object)migrationInstanceAccessData.session);
    }
}

