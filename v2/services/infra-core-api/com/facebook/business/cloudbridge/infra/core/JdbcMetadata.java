/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003Ji\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\bH\u00d6\u0001J\u0006\u0010'\u001a\u00020$J\b\u0010(\u001a\u00020\u0003H\u0016R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;", "", "url", "", "driver", "username", "password", "minPoolSize", "", "maxPoolSize", "maxIdleTime", "dialect", "hbm2ddl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V", "getDialect", "()Ljava/lang/String;", "getDriver", "getHbm2ddl", "getMaxIdleTime", "()I", "getMaxPoolSize", "getMinPoolSize", "getPassword", "getUrl", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "isPresent", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class JdbcMetadata {
    @Nullable
    private final String url;
    @NotNull
    private final String driver;
    @Nullable
    private final String username;
    @Nullable
    private final String password;
    private final int minPoolSize;
    private final int maxPoolSize;
    private final int maxIdleTime;
    @NotNull
    private final String dialect;
    @NotNull
    private final String hbm2ddl;

    public JdbcMetadata(@Nullable String url, @NotNull String driver, @Nullable String username, @Nullable String password, int minPoolSize, int maxPoolSize, int maxIdleTime, @NotNull String dialect, @NotNull String hbm2ddl) {
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)dialect, (String)"dialect");
        Intrinsics.checkNotNullParameter((Object)hbm2ddl, (String)"hbm2ddl");
        this.url = url;
        this.driver = driver;
        this.username = username;
        this.password = password;
        this.minPoolSize = minPoolSize;
        this.maxPoolSize = maxPoolSize;
        this.maxIdleTime = maxIdleTime;
        this.dialect = dialect;
        this.hbm2ddl = hbm2ddl;
    }

    public /* synthetic */ JdbcMetadata(String string, String string2, String string3, String string4, int n, int n2, int n3, String string5, String string6, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 0x10) != 0) {
            n = 10;
        }
        if ((n4 & 0x20) != 0) {
            n2 = 10;
        }
        if ((n4 & 0x40) != 0) {
            n3 = 180;
        }
        if ((n4 & 0x80) != 0) {
            string5 = "org.hibernate.dialect.MariaDBDialect";
        }
        if ((n4 & 0x100) != 0) {
            string6 = "update";
        }
        this(string, string2, string3, string4, n, n2, n3, string5, string6);
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getDriver() {
        return this.driver;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    public final int getMinPoolSize() {
        return this.minPoolSize;
    }

    public final int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    public final int getMaxIdleTime() {
        return this.maxIdleTime;
    }

    @NotNull
    public final String getDialect() {
        return this.dialect;
    }

    @NotNull
    public final String getHbm2ddl() {
        return this.hbm2ddl;
    }

    @NotNull
    public String toString() {
        return "JdbcMetadata(url=" + this.url + ", driver='" + this.driver + "', minPoolSize=" + this.minPoolSize + ", maxPoolSize=" + this.maxPoolSize + ", maxIdleTime=" + this.maxIdleTime + ", dialect='" + this.dialect + "', hbm2ddl='" + this.hbm2ddl + "')";
    }

    public final boolean isPresent() {
        return this.url != null && this.username != null && this.password != null;
    }

    @Nullable
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.driver;
    }

    @Nullable
    public final String component3() {
        return this.username;
    }

    @Nullable
    public final String component4() {
        return this.password;
    }

    public final int component5() {
        return this.minPoolSize;
    }

    public final int component6() {
        return this.maxPoolSize;
    }

    public final int component7() {
        return this.maxIdleTime;
    }

    @NotNull
    public final String component8() {
        return this.dialect;
    }

    @NotNull
    public final String component9() {
        return this.hbm2ddl;
    }

    @NotNull
    public final JdbcMetadata copy(@Nullable String url, @NotNull String driver, @Nullable String username, @Nullable String password, int minPoolSize, int maxPoolSize, int maxIdleTime, @NotNull String dialect, @NotNull String hbm2ddl) {
        Intrinsics.checkNotNullParameter((Object)driver, (String)"driver");
        Intrinsics.checkNotNullParameter((Object)dialect, (String)"dialect");
        Intrinsics.checkNotNullParameter((Object)hbm2ddl, (String)"hbm2ddl");
        return new JdbcMetadata(url, driver, username, password, minPoolSize, maxPoolSize, maxIdleTime, dialect, hbm2ddl);
    }

    public static /* synthetic */ JdbcMetadata copy$default(JdbcMetadata jdbcMetadata, String string, String string2, String string3, String string4, int n, int n2, int n3, String string5, String string6, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = jdbcMetadata.url;
        }
        if ((n4 & 2) != 0) {
            string2 = jdbcMetadata.driver;
        }
        if ((n4 & 4) != 0) {
            string3 = jdbcMetadata.username;
        }
        if ((n4 & 8) != 0) {
            string4 = jdbcMetadata.password;
        }
        if ((n4 & 0x10) != 0) {
            n = jdbcMetadata.minPoolSize;
        }
        if ((n4 & 0x20) != 0) {
            n2 = jdbcMetadata.maxPoolSize;
        }
        if ((n4 & 0x40) != 0) {
            n3 = jdbcMetadata.maxIdleTime;
        }
        if ((n4 & 0x80) != 0) {
            string5 = jdbcMetadata.dialect;
        }
        if ((n4 & 0x100) != 0) {
            string6 = jdbcMetadata.hbm2ddl;
        }
        return jdbcMetadata.copy(string, string2, string3, string4, n, n2, n3, string5, string6);
    }

    public int hashCode() {
        int result = this.url == null ? 0 : this.url.hashCode();
        result = result * 31 + this.driver.hashCode();
        result = result * 31 + (this.username == null ? 0 : this.username.hashCode());
        result = result * 31 + (this.password == null ? 0 : this.password.hashCode());
        result = result * 31 + Integer.hashCode(this.minPoolSize);
        result = result * 31 + Integer.hashCode(this.maxPoolSize);
        result = result * 31 + Integer.hashCode(this.maxIdleTime);
        result = result * 31 + this.dialect.hashCode();
        result = result * 31 + this.hbm2ddl.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JdbcMetadata)) {
            return false;
        }
        JdbcMetadata jdbcMetadata = (JdbcMetadata)other;
        if (!Intrinsics.areEqual((Object)this.url, (Object)jdbcMetadata.url)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.driver, (Object)jdbcMetadata.driver)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.username, (Object)jdbcMetadata.username)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.password, (Object)jdbcMetadata.password)) {
            return false;
        }
        if (this.minPoolSize != jdbcMetadata.minPoolSize) {
            return false;
        }
        if (this.maxPoolSize != jdbcMetadata.maxPoolSize) {
            return false;
        }
        if (this.maxIdleTime != jdbcMetadata.maxIdleTime) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dialect, (Object)jdbcMetadata.dialect)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.hbm2ddl, (Object)jdbcMetadata.hbm2ddl);
    }
}

