/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.auth;

import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import io.vertx.core.json.JsonObject;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ,\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ\u001e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/auth/UserAuthHelper;", "", "()V", "KDF_ITERATIONS", "", "KEY_LENGTH_BITS", "SALT_BYTES", "SUPPORTED_KEYCLOAK_HASH_ALGORITHM", "", "secureRandom", "Ljava/security/SecureRandom;", "checkPasswordAgainstAuthConfig", "", "password", "userAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "convertKeycloakCredentialsToUserAuth", "userId", "email", "secretData", "credentialData", "createAuthConfigFromPassword", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUserAuthHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserAuthHelper.kt\ncom/facebook/business/cloudbridge/controlplane/account/auth/UserAuthHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class UserAuthHelper {
    @NotNull
    public static final UserAuthHelper INSTANCE = new UserAuthHelper();
    private static final int KDF_ITERATIONS = 100000;
    private static final int SALT_BYTES = 16;
    private static final int KEY_LENGTH_BITS = 256;
    @NotNull
    private static final String SUPPORTED_KEYCLOAK_HASH_ALGORITHM = "pbkdf2-sha256";
    @NotNull
    private static final SecureRandom secureRandom = new SecureRandom();

    private UserAuthHelper() {
    }

    @NotNull
    public final UserAuth createAuthConfigFromPassword(@NotNull String userId, @NotNull String email, @NotNull String password) {
        Intrinsics.checkNotNullParameter((Object)userId, (String)"userId");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        byte[] saltBuffer = new byte[16];
        secureRandom.nextBytes(saltBuffer);
        char[] cArray = password.toCharArray();
        Intrinsics.checkNotNullExpressionValue((Object)cArray, (String)"toCharArray(...)");
        PBEKeySpec spec = new PBEKeySpec(cArray, saltBuffer, 100000, 256);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] passwordHash = skf.generateSecret(spec).getEncoded();
        Base64.Encoder encoder = Base64.getEncoder();
        int n = UserStatus.ACTIVATED.getType();
        String string = encoder.encodeToString(passwordHash);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodeToString(...)");
        String string2 = encoder.encodeToString(saltBuffer);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"encodeToString(...)");
        return new UserAuth(userId, email, n, string, string2, 100000);
    }

    public final boolean checkPasswordAgainstAuthConfig(@NotNull String password, @NotNull UserAuth userAuth) {
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)userAuth, (String)"userAuth");
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] storedPasswordHash = decoder.decode(userAuth.getHashedPassword());
        char[] cArray = password.toCharArray();
        Intrinsics.checkNotNullExpressionValue((Object)cArray, (String)"toCharArray(...)");
        PBEKeySpec spec = new PBEKeySpec(cArray, decoder.decode(userAuth.getSalt()), userAuth.getHashIterations(), storedPasswordHash.length * 8);
        SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] passwordHashToCompare = skf.generateSecret(spec).getEncoded();
        return Arrays.equals(passwordHashToCompare, storedPasswordHash);
    }

    @Nullable
    public final UserAuth convertKeycloakCredentialsToUserAuth(@NotNull String userId, @NotNull String email, @Nullable String secretData, @Nullable String credentialData) {
        Object $this$convertKeycloakCredentialsToUserAuth_u24lambda_u240;
        Intrinsics.checkNotNullParameter((Object)userId, (String)"userId");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        CharSequence charSequence = secretData;
        if (charSequence == null || charSequence.length() == 0 || (charSequence = (CharSequence)credentialData) == null || charSequence.length() == 0) {
            return null;
        }
        JsonObject secretDataJson = new JsonObject(secretData);
        JsonObject credentialDataJson = new JsonObject(credentialData);
        if (!Intrinsics.areEqual((Object)credentialDataJson.getString("algorithm"), (Object)SUPPORTED_KEYCLOAK_HASH_ALGORITHM)) {
            return null;
        }
        String hash = secretDataJson.getString("value");
        String salt = secretDataJson.getString("salt");
        CharSequence charSequence2 = hash;
        if (charSequence2 == null || charSequence2.length() == 0 || (charSequence2 = (CharSequence)salt) == null || charSequence2.length() == 0) {
            return null;
        }
        Object object = this;
        try {
            $this$convertKeycloakCredentialsToUserAuth_u24lambda_u240 = object;
            boolean bl = false;
            $this$convertKeycloakCredentialsToUserAuth_u24lambda_u240 = Result.constructor-impl((Object)credentialDataJson.getInteger("hashIterations"));
        }
        catch (Throwable bl) {
            $this$convertKeycloakCredentialsToUserAuth_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object = $this$convertKeycloakCredentialsToUserAuth_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable != null) {
            Throwable it = throwable;
            boolean bl = false;
            return null;
        }
        Integer hashIterations = (Integer)object;
        int n = UserStatus.ACTIVATED.getType();
        Intrinsics.checkNotNull((Object)hash);
        Intrinsics.checkNotNull((Object)salt);
        Intrinsics.checkNotNull((Object)hashIterations);
        return new UserAuth(userId, email, n, hash, salt, hashIterations.intValue());
    }
}

