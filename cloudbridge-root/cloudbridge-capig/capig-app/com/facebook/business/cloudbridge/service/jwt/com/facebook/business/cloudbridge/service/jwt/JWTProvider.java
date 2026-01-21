/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonParseException
 *  io.vertx.core.json.DecodeException
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.TokenCredentials
 *  io.vertx.ext.auth.jwt.JWTAuth
 *  io.vertx.ext.auth.jwt.JWTAuthOptions
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.Regex
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.jwt;

import com.facebook.business.cloudbridge.service.jwt.JWTProvider;
import com.facebook.business.cloudbridge.service.jwt.JWTToken;
import com.fasterxml.jackson.core.JsonParseException;
import io.vertx.core.json.DecodeException;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.TokenCredentials;
import io.vertx.ext.auth.jwt.JWTAuth;
import io.vertx.ext.auth.jwt.JWTAuthOptions;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0017\u00a2\u0006\u0002\u0010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/service/jwt/JWTProvider;", "", "()V", "authKeysUrl", "Ljava/net/URL;", "ignoreExpiry", "", "(Ljava/net/URL;Z)V", "extractToken", "Lcom/facebook/business/cloudbridge/service/jwt/JWTToken;", "metadataPayload", "", "isJWT", "token", "verifyToken", "authConfig", "Lio/vertx/ext/auth/jwt/JWTAuthOptions;", "jwt", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.jwt.jar-java17"})
@SourceDebugExtension(value={"SMAP\nJWTProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JWTProvider.kt\ncom/facebook/business/cloudbridge/service/jwt/JWTProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,89:1\n1557#2:90\n1628#2,3:91\n1#3:94\n37#4,2:95\n*S KotlinDebug\n*F\n+ 1 JWTProvider.kt\ncom/facebook/business/cloudbridge/service/jwt/JWTProvider\n*L\n36#1:90\n36#1:91,3\n73#1:95,2\n*E\n"})
public final class JWTProvider {
    @NotNull
    private final URL authKeysUrl;
    private final boolean ignoreExpiry;

    public JWTProvider(@NotNull URL authKeysUrl, boolean ignoreExpiry) {
        Intrinsics.checkNotNullParameter((Object)authKeysUrl, (String)"authKeysUrl");
        this.authKeysUrl = authKeysUrl;
        this.ignoreExpiry = ignoreExpiry;
    }

    @Inject
    public JWTProvider() {
        URL uRL = new URI("https://www.facebook.com/.well-known/capig/jwks").toURL();
        Intrinsics.checkNotNullExpressionValue((Object)uRL, (String)"toURL(...)");
        this(uRL, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @NotNull
    public final JWTToken extractToken(@NotNull String metadataPayload) {
        Intrinsics.checkNotNullParameter((Object)metadataPayload, (String)"metadataPayload");
        try {
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            JWTAuthOptions authConfig = new JWTAuthOptions();
            Object object = this.authKeysUrl;
            Charset charset = Charsets.UTF_8;
            Object object2 = TextStreamsKt.readBytes((URL)object);
            JsonObject jwks = new JsonObject(new String((byte[])object2, charset));
            JsonArray jsonArray = jwks.getJsonArray("keys");
            Intrinsics.checkNotNullExpressionValue((Object)jsonArray, (String)"getJsonArray(...)");
            object = (Iterable)jsonArray;
            JWTAuthOptions jWTAuthOptions = authConfig;
            boolean $i$f$map = false;
            object2 = $this$map$iv;
            Object destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            int $i$f$mapTo = 0;
            Iterator iterator = $this$mapTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                void it;
                Object item$iv$iv;
                Object t = item$iv$iv = iterator.next();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type io.vertx.core.json.JsonObject");
                collection.add((JsonObject)it);
            }
            jWTAuthOptions.setJwks((List)destination$iv$iv);
            authConfig.getJWTOptions().setIgnoreExpiration(this.ignoreExpiry);
            String jwt = metadataPayload;
            if (!this.isJWT(metadataPayload)) {
                String string;
                byte[] byArray = Base64.getDecoder().decode(metadataPayload);
                Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"decode(...)");
                Object object3 = byArray;
                object3 = new GZIPInputStream(new ByteArrayInputStream((byte[])object3));
                object2 = Charsets.UTF_8;
                destination$iv$iv = new InputStreamReader((InputStream)object3, (Charset)object2);
                $i$f$mapTo = 8192;
                object3 = destination$iv$iv instanceof BufferedReader ? (BufferedReader)destination$iv$iv : new BufferedReader((Reader)destination$iv$iv, $i$f$mapTo);
                object2 = null;
                try {
                    BufferedReader it = (BufferedReader)object3;
                    boolean bl = false;
                    string = TextStreamsKt.readText((Reader)it);
                }
                catch (Throwable throwable) {
                    object2 = throwable;
                    throw throwable;
                }
                finally {
                    CloseableKt.closeFinally((Closeable)object3, (Throwable)object2);
                }
                jwt = string;
            }
            return this.verifyToken(authConfig, jwt);
        }
        catch (Exception e) {
            throw new Exception("Could not extract jwt token payload", e);
        }
    }

    private final JWTToken verifyToken(JWTAuthOptions authConfig, String jwt) {
        JWTAuth provider = JWTAuth.create(null, (JWTAuthOptions)authConfig);
        TokenCredentials credentials = new TokenCredentials(new JsonObject().put("token", (Object)jwt));
        Object object = provider.authenticate((Credentials)credentials).onFailure(arg_0 -> JWTProvider.verifyToken$lambda$2(verifyToken.1.INSTANCE, arg_0)).map(arg_0 -> JWTProvider.verifyToken$lambda$3(verifyToken.2.INSTANCE, arg_0)).result();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"result(...)");
        return (JWTToken)object;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isJWT(String token) {
        boolean isVerifiedJsonWebToken = true;
        try {
            void $this$toTypedArray$iv;
            Object object = token;
            Regex regex = new Regex("\\.");
            int n = 0;
            object = regex.split((CharSequence)object, n);
            boolean $i$f$toTypedArray = false;
            void thisCollection$iv = $this$toTypedArray$iv;
            String[] jwt = thisCollection$iv.toArray(new String[0]);
            if (jwt.length != 3) {
                isVerifiedJsonWebToken = false;
            }
            byte[] byArray = Base64.getDecoder().decode(jwt[0]);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"decode(...)");
            byte[] byArray2 = byArray;
            JsonObject header = new JsonObject(new String(byArray2, Charsets.UTF_8));
            if (!header.containsKey("alg") || !Intrinsics.areEqual((Object)header.getString("alg"), (Object)"RS256")) {
                isVerifiedJsonWebToken = false;
            }
        }
        catch (JsonParseException err) {
            isVerifiedJsonWebToken = false;
        }
        catch (DecodeException err) {
            isVerifiedJsonWebToken = false;
        }
        return isVerifiedJsonWebToken;
    }

    private static final void verifyToken$lambda$2(Function1 $tmp0, Object p0) {
        $tmp0.invoke(p0);
    }

    private static final JWTToken verifyToken$lambda$3(Function1 $tmp0, Object p0) {
        return (JWTToken)$tmp0.invoke(p0);
    }
}

