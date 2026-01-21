/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  io.vertx.core.http.HttpMethod
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.vos;

import com.facebook.business.audience.vos.AudienceConsumerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import io.vertx.core.http.HttpMethod;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u000bH\u00c6\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rH\u00c6\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rH\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\u00a8\u0006+"}, d2={"Lcom/facebook/business/audience/vos/CustomAudienceConsumerConfig;", "Lcom/facebook/business/audience/vos/AudienceConsumerConfig;", "addUserUrl", "", "addUserHttpMethod", "Lio/vertx/core/http/HttpMethod;", "deleteUserUrl", "deleteUserHttpMethod", "addUserSchema", "deleteUserSchema", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "authConfig", "", "(Ljava/lang/String;Lio/vertx/core/http/HttpMethod;Ljava/lang/String;Lio/vertx/core/http/HttpMethod;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Ljava/util/Map;)V", "getAddUserHttpMethod", "()Lio/vertx/core/http/HttpMethod;", "getAddUserSchema", "()Ljava/lang/String;", "getAddUserUrl", "getAuthConfig", "()Ljava/util/Map;", "getAuthType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "getDeleteUserHttpMethod", "getDeleteUserSchema", "getDeleteUserUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class CustomAudienceConsumerConfig
extends AudienceConsumerConfig {
    @NotNull
    private final String addUserUrl;
    @NotNull
    private final HttpMethod addUserHttpMethod;
    @NotNull
    private final String deleteUserUrl;
    @NotNull
    private final HttpMethod deleteUserHttpMethod;
    @NotNull
    private final String addUserSchema;
    @NotNull
    private final String deleteUserSchema;
    @NotNull
    private final AuthType authType;
    @NotNull
    private final Map<String, String> authConfig;

    public CustomAudienceConsumerConfig(@NotNull String addUserUrl, @NotNull HttpMethod addUserHttpMethod, @NotNull String deleteUserUrl, @NotNull HttpMethod deleteUserHttpMethod, @NotNull String addUserSchema, @NotNull String deleteUserSchema, @NotNull AuthType authType, @NotNull Map<String, String> authConfig) {
        Intrinsics.checkNotNullParameter((Object)addUserUrl, (String)"addUserUrl");
        Intrinsics.checkNotNullParameter((Object)addUserHttpMethod, (String)"addUserHttpMethod");
        Intrinsics.checkNotNullParameter((Object)deleteUserUrl, (String)"deleteUserUrl");
        Intrinsics.checkNotNullParameter((Object)deleteUserHttpMethod, (String)"deleteUserHttpMethod");
        Intrinsics.checkNotNullParameter((Object)addUserSchema, (String)"addUserSchema");
        Intrinsics.checkNotNullParameter((Object)deleteUserSchema, (String)"deleteUserSchema");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        Intrinsics.checkNotNullParameter(authConfig, (String)"authConfig");
        super(null);
        this.addUserUrl = addUserUrl;
        this.addUserHttpMethod = addUserHttpMethod;
        this.deleteUserUrl = deleteUserUrl;
        this.deleteUserHttpMethod = deleteUserHttpMethod;
        this.addUserSchema = addUserSchema;
        this.deleteUserSchema = deleteUserSchema;
        this.authType = authType;
        this.authConfig = authConfig;
    }

    @NotNull
    public final String getAddUserUrl() {
        return this.addUserUrl;
    }

    @NotNull
    public final HttpMethod getAddUserHttpMethod() {
        return this.addUserHttpMethod;
    }

    @NotNull
    public final String getDeleteUserUrl() {
        return this.deleteUserUrl;
    }

    @NotNull
    public final HttpMethod getDeleteUserHttpMethod() {
        return this.deleteUserHttpMethod;
    }

    @NotNull
    public final String getAddUserSchema() {
        return this.addUserSchema;
    }

    @NotNull
    public final String getDeleteUserSchema() {
        return this.deleteUserSchema;
    }

    @NotNull
    public final AuthType getAuthType() {
        return this.authType;
    }

    @NotNull
    public final Map<String, String> getAuthConfig() {
        return this.authConfig;
    }

    @NotNull
    public final String component1() {
        return this.addUserUrl;
    }

    @NotNull
    public final HttpMethod component2() {
        return this.addUserHttpMethod;
    }

    @NotNull
    public final String component3() {
        return this.deleteUserUrl;
    }

    @NotNull
    public final HttpMethod component4() {
        return this.deleteUserHttpMethod;
    }

    @NotNull
    public final String component5() {
        return this.addUserSchema;
    }

    @NotNull
    public final String component6() {
        return this.deleteUserSchema;
    }

    @NotNull
    public final AuthType component7() {
        return this.authType;
    }

    @NotNull
    public final Map<String, String> component8() {
        return this.authConfig;
    }

    @NotNull
    public final CustomAudienceConsumerConfig copy(@NotNull String addUserUrl, @NotNull HttpMethod addUserHttpMethod, @NotNull String deleteUserUrl, @NotNull HttpMethod deleteUserHttpMethod, @NotNull String addUserSchema, @NotNull String deleteUserSchema, @NotNull AuthType authType, @NotNull Map<String, String> authConfig) {
        Intrinsics.checkNotNullParameter((Object)addUserUrl, (String)"addUserUrl");
        Intrinsics.checkNotNullParameter((Object)addUserHttpMethod, (String)"addUserHttpMethod");
        Intrinsics.checkNotNullParameter((Object)deleteUserUrl, (String)"deleteUserUrl");
        Intrinsics.checkNotNullParameter((Object)deleteUserHttpMethod, (String)"deleteUserHttpMethod");
        Intrinsics.checkNotNullParameter((Object)addUserSchema, (String)"addUserSchema");
        Intrinsics.checkNotNullParameter((Object)deleteUserSchema, (String)"deleteUserSchema");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        Intrinsics.checkNotNullParameter(authConfig, (String)"authConfig");
        return new CustomAudienceConsumerConfig(addUserUrl, addUserHttpMethod, deleteUserUrl, deleteUserHttpMethod, addUserSchema, deleteUserSchema, authType, authConfig);
    }

    public static /* synthetic */ CustomAudienceConsumerConfig copy$default(CustomAudienceConsumerConfig customAudienceConsumerConfig, String string, HttpMethod httpMethod, String string2, HttpMethod httpMethod2, String string3, String string4, AuthType authType, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = customAudienceConsumerConfig.addUserUrl;
        }
        if ((n & 2) != 0) {
            httpMethod = customAudienceConsumerConfig.addUserHttpMethod;
        }
        if ((n & 4) != 0) {
            string2 = customAudienceConsumerConfig.deleteUserUrl;
        }
        if ((n & 8) != 0) {
            httpMethod2 = customAudienceConsumerConfig.deleteUserHttpMethod;
        }
        if ((n & 0x10) != 0) {
            string3 = customAudienceConsumerConfig.addUserSchema;
        }
        if ((n & 0x20) != 0) {
            string4 = customAudienceConsumerConfig.deleteUserSchema;
        }
        if ((n & 0x40) != 0) {
            authType = customAudienceConsumerConfig.authType;
        }
        if ((n & 0x80) != 0) {
            map = customAudienceConsumerConfig.authConfig;
        }
        return customAudienceConsumerConfig.copy(string, httpMethod, string2, httpMethod2, string3, string4, authType, map);
    }

    @NotNull
    public String toString() {
        return "CustomAudienceConsumerConfig(addUserUrl=" + this.addUserUrl + ", addUserHttpMethod=" + this.addUserHttpMethod + ", deleteUserUrl=" + this.deleteUserUrl + ", deleteUserHttpMethod=" + this.deleteUserHttpMethod + ", addUserSchema=" + this.addUserSchema + ", deleteUserSchema=" + this.deleteUserSchema + ", authType=" + this.authType + ", authConfig=" + this.authConfig + ")";
    }

    public int hashCode() {
        int result = this.addUserUrl.hashCode();
        result = result * 31 + this.addUserHttpMethod.hashCode();
        result = result * 31 + this.deleteUserUrl.hashCode();
        result = result * 31 + this.deleteUserHttpMethod.hashCode();
        result = result * 31 + this.addUserSchema.hashCode();
        result = result * 31 + this.deleteUserSchema.hashCode();
        result = result * 31 + this.authType.hashCode();
        result = result * 31 + ((Object)this.authConfig).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomAudienceConsumerConfig)) {
            return false;
        }
        CustomAudienceConsumerConfig customAudienceConsumerConfig = (CustomAudienceConsumerConfig)other;
        if (!Intrinsics.areEqual((Object)this.addUserUrl, (Object)customAudienceConsumerConfig.addUserUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addUserHttpMethod, (Object)customAudienceConsumerConfig.addUserHttpMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deleteUserUrl, (Object)customAudienceConsumerConfig.deleteUserUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deleteUserHttpMethod, (Object)customAudienceConsumerConfig.deleteUserHttpMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addUserSchema, (Object)customAudienceConsumerConfig.addUserSchema)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deleteUserSchema, (Object)customAudienceConsumerConfig.deleteUserSchema)) {
            return false;
        }
        if (this.authType != customAudienceConsumerConfig.authType) {
            return false;
        }
        return Intrinsics.areEqual(this.authConfig, customAudienceConsumerConfig.authConfig);
    }
}

