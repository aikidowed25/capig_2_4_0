/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonGenerator
 *  com.fasterxml.jackson.databind.JsonSerializer
 *  com.fasterxml.jackson.databind.Module
 *  com.fasterxml.jackson.databind.SerializerProvider
 *  com.fasterxml.jackson.databind.module.SimpleModule
 *  com.fasterxml.jackson.databind.ser.std.StdSerializer
 *  io.vertx.core.AsyncResult
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.Promise
 *  io.vertx.core.Vertx
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.internal.ContextInternal
 *  io.vertx.core.internal.VertxInternal
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.impl.JsonUtil
 *  io.vertx.core.json.jackson.DatabindCodec
 *  io.vertx.ext.auth.prng.VertxContextPRNG
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.Session
 *  io.vertx.ext.web.handler.impl.UserHolder
 *  io.vertx.ext.web.sstore.SessionStore
 *  io.vertx.ext.web.sstore.cookie.impl.CookieSession
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.FixedCookieSessionStoreImpl;
import com.facebook.business.cloudbridge.controlplane.account.FixedCookieSessionStoreImplKt;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import io.vertx.core.AsyncResult;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.internal.ContextInternal;
import io.vertx.core.internal.VertxInternal;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.impl.JsonUtil;
import io.vertx.core.json.jackson.DatabindCodec;
import io.vertx.ext.auth.prng.VertxContextPRNG;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.Session;
import io.vertx.ext.web.handler.impl.UserHolder;
import io.vertx.ext.web.sstore.SessionStore;
import io.vertx.ext.web.sstore.cookie.impl.CookieSession;
import io.vertx.ext.web.sstore.cookie.impl.CookieSessionExtensionsKt;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001&B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0016J\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r2\u0006\u0010\u001a\u001a\u00020\u0005H\u0096\u0002J\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J&\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00052\u0014\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001e0\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020\u0014H\u0016J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/FixedCookieSessionStoreImpl;", "Lio/vertx/ext/web/sstore/SessionStore;", "vertx", "Lio/vertx/core/Vertx;", "secret", "", "(Lio/vertx/core/Vertx;Ljava/lang/String;)V", "random", "Lio/vertx/ext/auth/prng/VertxContextPRNG;", "secretKeySpec", "Ljavax/crypto/spec/SecretKeySpec;", "Lio/vertx/core/internal/VertxInternal;", "clear", "Lio/vertx/core/Future;", "Ljava/lang/Void;", "close", "", "createSession", "Lio/vertx/ext/web/Session;", "timeout", "", "length", "", "delete", "id", "get", "cookieValue", "getInternal", "handler", "Lio/vertx/core/Handler;", "Lio/vertx/core/AsyncResult;", "init", "options", "Lio/vertx/core/json/JsonObject;", "put", "session", "retryTimeout", "size", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class FixedCookieSessionStoreImpl
implements SessionStore {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private SecretKeySpec secretKeySpec;
    private VertxContextPRNG random;
    private VertxInternal vertx;
    @NotNull
    public static final String VALUE_KEY = "value";

    public FixedCookieSessionStoreImpl(@NotNull Vertx vertx, @NotNull String secret) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)secret, (String)"secret");
        JsonObject jsonObject = new JsonObject().put("secret", (Object)secret);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"put(...)");
        this.init(vertx, jsonObject);
    }

    @NotNull
    public SessionStore init(@NotNull Vertx vertx, @NotNull JsonObject options) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)options, (String)"options");
        VertxContextPRNG vertxContextPRNG = VertxContextPRNG.current((Vertx)vertx);
        Intrinsics.checkNotNullExpressionValue((Object)vertxContextPRNG, (String)"current(...)");
        this.random = vertxContextPRNG;
        this.vertx = (VertxInternal)vertx;
        try {
            String secret = options.getString("secret");
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            Intrinsics.checkNotNull((Object)secret);
            String string = secret;
            byte[] byArray = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            byte[] digest = sha.digest(byArray);
            this.secretKeySpec = new SecretKeySpec(digest, "AES");
        }
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        catch (InvalidKeyException e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public long retryTimeout() {
        return -1L;
    }

    @NotNull
    public Session createSession(long timeout) {
        VertxContextPRNG vertxContextPRNG;
        SecretKeySpec secretKeySpec = this.secretKeySpec;
        if (secretKeySpec == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"secretKeySpec");
            secretKeySpec = null;
        }
        if ((vertxContextPRNG = this.random) == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"random");
            vertxContextPRNG = null;
        }
        return (Session)new CookieSession(secretKeySpec, vertxContextPRNG, timeout, 16);
    }

    @NotNull
    public Session createSession(long timeout, int length) {
        VertxContextPRNG vertxContextPRNG;
        SecretKeySpec secretKeySpec = this.secretKeySpec;
        if (secretKeySpec == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"secretKeySpec");
            secretKeySpec = null;
        }
        if ((vertxContextPRNG = this.random) == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"random");
            vertxContextPRNG = null;
        }
        return (Session)new CookieSession(secretKeySpec, vertxContextPRNG, timeout, length);
    }

    @NotNull
    public Future<Session> get(@NotNull String cookieValue) {
        Intrinsics.checkNotNullParameter((Object)cookieValue, (String)"cookieValue");
        Promise promise = Promise.promise();
        this.getInternal(cookieValue, (Handler<AsyncResult<Session>>)((Handler)arg_0 -> FixedCookieSessionStoreImpl.get$lambda$0(promise, arg_0)));
        Future future = promise.future();
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"future(...)");
        return future;
    }

    private final FixedCookieSessionStoreImpl getInternal(String cookieValue, Handler<AsyncResult<Session>> handler) {
        this.getInternal(cookieValue).onComplete(handler);
        return this;
    }

    private final Future<Session> getInternal(String cookieValue) {
        Future future;
        VertxInternal vertxInternal = this.vertx;
        if (vertxInternal == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"vertx");
            vertxInternal = null;
        }
        ContextInternal ctx = vertxInternal.getOrCreateContext();
        try {
            VertxContextPRNG vertxContextPRNG;
            SecretKeySpec secretKeySpec = this.secretKeySpec;
            if (secretKeySpec == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"secretKeySpec");
                secretKeySpec = null;
            }
            if ((vertxContextPRNG = this.random) == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"random");
                vertxContextPRNG = null;
            }
            CookieSession session = CookieSessionExtensionsKt.setValueHackily(new CookieSession(secretKeySpec, vertxContextPRNG), cookieValue);
            long now = System.currentTimeMillis();
            future = now - session.lastAccessed() > session.timeout() ? ctx.succeededFuture() : ctx.succeededFuture((Object)session);
            Intrinsics.checkNotNull((Object)future);
        }
        catch (RuntimeException e) {
            Future future2 = Future.failedFuture((Throwable)e);
            Intrinsics.checkNotNull((Object)future2);
            future = future2;
        }
        return future;
    }

    @NotNull
    public Future<Void> delete(@Nullable String id) {
        VertxInternal vertxInternal = this.vertx;
        if (vertxInternal == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"vertx");
            vertxInternal = null;
        }
        ContextInternal ctx = vertxInternal.getOrCreateContext();
        Future future = ctx.succeededFuture();
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"succeededFuture(...)");
        return future;
    }

    @NotNull
    public Future<Void> put(@NotNull Session session) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        VertxInternal vertxInternal = this.vertx;
        if (vertxInternal == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"vertx");
            vertxInternal = null;
        }
        ContextInternal ctx = vertxInternal.getOrCreateContext();
        CookieSession cookieSession = (CookieSession)session;
        if (CookieSessionExtensionsKt.oldVersionHackily(cookieSession) != -1 && CookieSessionExtensionsKt.oldVersionHackily(cookieSession) != cookieSession.version()) {
            Future future = Future.failedFuture((String)"Session version mismatch");
            Intrinsics.checkNotNullExpressionValue((Object)future, (String)"failedFuture(...)");
            return future;
        }
        cookieSession.incrementVersion();
        Future future = ctx.succeededFuture();
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"succeededFuture(...)");
        return future;
    }

    @NotNull
    public Future<Void> clear() {
        VertxInternal vertxInternal = this.vertx;
        if (vertxInternal == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"vertx");
            vertxInternal = null;
        }
        ContextInternal ctx = vertxInternal.getOrCreateContext();
        Future future = ctx.succeededFuture();
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"succeededFuture(...)");
        return future;
    }

    @NotNull
    public Future<Integer> size() {
        VertxInternal vertxInternal = this.vertx;
        if (vertxInternal == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"vertx");
            vertxInternal = null;
        }
        ContextInternal ctx = vertxInternal.getOrCreateContext();
        Future future = ctx.succeededFuture((Object)0);
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"succeededFuture(...)");
        return future;
    }

    public void close() {
    }

    private static final void get$lambda$0(Promise $promise, AsyncResult it) {
        if (it.succeeded()) {
            Object holder;
            Session session = (Session)it.result();
            if (session != null && (holder = session.data().get("__vertx.userHolder")) != null && holder instanceof Map && ((Map)holder).containsKey(VALUE_KEY)) {
                Object v = ((Map)holder).get(VALUE_KEY);
                Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                UserHolder realHolder = Companion.deserialise((String)v);
                Map map = session.data();
                Intrinsics.checkNotNullExpressionValue((Object)map, (String)"data(...)");
                Map map2 = map;
                map2.put("__vertx.userHolder", realHolder);
            }
            $promise.complete((Object)session);
        } else {
            FixedCookieSessionStoreImplKt.access$getLogger$p().warn(it.cause(), (Function0)get.1.1.INSTANCE);
            $promise.complete();
        }
    }

    static {
        SimpleModule module = new SimpleModule();
        module.addSerializer(UserHolder.class, (JsonSerializer)new Companion.UserHolderSerialiser());
        DatabindCodec.mapper().registerModule((Module)module);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/FixedCookieSessionStoreImpl$Companion;", "", "()V", "VALUE_KEY", "", "deserialise", "Lio/vertx/ext/web/handler/impl/UserHolder;", "value", "fixSessionHandler", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "UserHolderSerialiser", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final UserHolder deserialise(@NotNull String value) {
            UserHolder userHolder;
            Intrinsics.checkNotNullParameter((Object)value, (String)FixedCookieSessionStoreImpl.VALUE_KEY);
            UserHolder userHolder2 = new UserHolder();
            try {
                Buffer buffer = Buffer.buffer((byte[])JsonUtil.BASE64_DECODER.decode(value));
                userHolder2.readFromBuffer(0, buffer);
                userHolder = userHolder2;
            }
            catch (IllegalArgumentException e) {
                throw new RuntimeException("Could not deserialize UserHolder from value: " + value, e);
            }
            return userHolder;
        }

        public final void fixSessionHandler(@NotNull RoutingContext ctx) {
            Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
            UserHolder userHolder = new UserHolder(ctx);
            userHolder.refresh(ctx);
            ctx.session().put("__vertx.userHolder", (Object)userHolder);
            ctx.put("__vertx.session-storeuser", (Object)false);
            ctx.next();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/FixedCookieSessionStoreImpl$Companion$UserHolderSerialiser;", "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "Lio/vertx/ext/web/handler/impl/UserHolder;", "()V", "serialize", "", "value", "gen", "Lcom/fasterxml/jackson/core/JsonGenerator;", "provider", "Lcom/fasterxml/jackson/databind/SerializerProvider;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
        public static final class UserHolderSerialiser
        extends StdSerializer<UserHolder> {
            public UserHolderSerialiser() {
                super(UserHolder.class);
            }

            public void serialize(@Nullable UserHolder value, @NotNull JsonGenerator gen, @NotNull SerializerProvider provider) {
                Intrinsics.checkNotNullParameter((Object)gen, (String)"gen");
                Intrinsics.checkNotNullParameter((Object)provider, (String)"provider");
                if (value == null) {
                    return;
                }
                Buffer buff = Buffer.buffer();
                value.writeToBuffer(buff);
                gen.writeStartObject();
                gen.writeStringField(FixedCookieSessionStoreImpl.VALUE_KEY, JsonUtil.BASE64_ENCODER.encodeToString(buff.getBytes()));
                gen.writeEndObject();
            }
        }
    }
}

