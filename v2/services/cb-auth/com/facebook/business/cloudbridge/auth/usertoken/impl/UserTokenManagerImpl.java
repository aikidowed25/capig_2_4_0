/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Vertx
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.auth.JWTOptions
 *  io.vertx.ext.auth.PubSecKeyOptions
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.TokenCredentials
 *  io.vertx.ext.auth.jwt.JWTAuth
 *  io.vertx.ext.auth.jwt.JWTAuthOptions
 *  io.vertx.kotlin.core.json.JsonKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.auth.usertoken.impl;

import com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.auth.JWTOptions;
import io.vertx.ext.auth.PubSecKeyOptions;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.TokenCredentials;
import io.vertx.ext.auth.jwt.JWTAuth;
import io.vertx.ext.auth.jwt.JWTAuthOptions;
import io.vertx.kotlin.core.json.JsonKt;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/auth/usertoken/impl/UserTokenManagerImpl;", "Lcom/facebook/business/cloudbridge/auth/usertoken/UserTokenManager;", "vertx", "Lio/vertx/core/Vertx;", "appSecret", "", "(Lio/vertx/core/Vertx;Ljava/lang/String;)V", "tokenProvider", "Lio/vertx/ext/auth/jwt/JWTAuth;", "getUserToken", "accessList", "", "expiryInSecs", "", "validateUserToken", "", "tokenStr", "Companion", "signals.cloudbridge.v2.services.cb-auth.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUserTokenManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserTokenManagerImpl.kt\ncom/facebook/business/cloudbridge/auth/usertoken/impl/UserTokenManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class UserTokenManagerImpl
implements UserTokenManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String appSecret;
    @NotNull
    private final JWTAuth tokenProvider;
    @NotNull
    private static final String ACCESS_KEY = "accesses";

    @Inject
    public UserTokenManagerImpl(@NotNull Vertx vertx, @Named(value="app secret") @NotNull String appSecret) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)appSecret, (String)"appSecret");
        this.appSecret = appSecret;
        JWTAuth jWTAuth = JWTAuth.create((Vertx)vertx, (JWTAuthOptions)new JWTAuthOptions().addPubSecKey(new PubSecKeyOptions().setAlgorithm("HS256").setBuffer(this.appSecret)));
        Intrinsics.checkNotNullExpressionValue((Object)jWTAuth, (String)"create(...)");
        this.tokenProvider = jWTAuth;
    }

    @Override
    @NotNull
    public String getUserToken(@NotNull List<String> accessList, int expiryInSecs) {
        Intrinsics.checkNotNullParameter(accessList, (String)"accessList");
        JWTOptions tokeOptions = new JWTOptions().setExpiresInSeconds(expiryInSecs);
        String string = this.tokenProvider.generateToken(JsonObject.of((String)ACCESS_KEY, accessList), tokeOptions);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"generateToken(...)");
        return string;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public boolean validateUserToken(@NotNull String tokenStr, @NotNull List<String> accessList) {
        Intrinsics.checkNotNullParameter((Object)tokenStr, (String)"tokenStr");
        Intrinsics.checkNotNullParameter(accessList, (String)"accessList");
        var3_3 = this;
        try {
            $this$validateUserToken_u24lambda_u240 = var3_3;
            $i$a$-runCatching-UserTokenManagerImpl$validateUserToken$1 = false;
            tokenJson = new JsonObject().put("token", (Object)tokenStr);
            user = (User)$this$validateUserToken_u24lambda_u240.tokenProvider.authenticate((Credentials)new TokenCredentials(tokenJson)).result();
            var8_11 = user.principal();
            v0 /* !! */  = var8_11;
            if (v0 /* !! */  == null) ** GOTO lbl-1000
            Intrinsics.checkNotNull((Object)v0 /* !! */ );
            v0 /* !! */  = (JsonArray)JsonKt.get((JsonObject)var8_11, (String)"accesses");
            if (v0 /* !! */  != null) {
                v1 = v0 /* !! */ .getList();
            } else lbl-1000:
            // 2 sources

            {
                v1 = null;
            }
            access = v1;
            var8_11 = access;
            if (var8_11 == null || var8_11.isEmpty() != false) {
                return false;
            }
            return access.containsAll((Collection)accessList);
        }
        catch (Throwable $i$a$-runCatching-UserTokenManagerImpl$validateUserToken$1) {
            var3_3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-UserTokenManagerImpl$validateUserToken$1));
            v2 = Result.exceptionOrNull-impl((Object)var3_3);
            if (v2 == null) {
                v3 = var3_3;
            } else {
                it = v2;
                $i$a$-getOrElse-UserTokenManagerImpl$validateUserToken$2 = false;
                v3 = false;
            }
            return (Boolean)v3;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/auth/usertoken/impl/UserTokenManagerImpl$Companion;", "", "()V", "ACCESS_KEY", "", "signals.cloudbridge.v2.services.cb-auth.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

