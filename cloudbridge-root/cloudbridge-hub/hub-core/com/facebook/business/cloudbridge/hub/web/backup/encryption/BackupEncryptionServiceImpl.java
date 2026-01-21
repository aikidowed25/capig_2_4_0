/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData$Companion
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.encryption;

import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupDataEncrypted;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import java.io.InputStream;
import java.security.Key;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u0013J \u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\tH\u0002J\b\u0010\u001b\u001a\u00020\fH\u0002J\u000e\u0010\u001c\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;)V", "createEncryptionSecret", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decrypt", "", "iv", "key", "Ljava/security/Key;", "data", "decryptBackup", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "inputStream", "Ljava/io/InputStream;", "keyEncoded", "(Ljava/io/InputStream;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptBackupToByteArray", "encrypt", "encryptBackup", "", "backupData", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateIV", "generateKey", "getEncryptionKey", "isEncryptionSecretAvailable", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupEncryptionServiceImpl
implements BackupEncryptionService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterSecretService secretService;
    @NotNull
    private static final String ALGORITHM = "AES";
    private static final int IV_SIZE = 16;
    @NotNull
    private static final String ENCRYPTION_PRIVATE_KEY_SECRET_KEY = "encryption-key";
    @NotNull
    private static final String ENCRYPTION_PRIVATE_KEY_SECRET_NAME = "backup-encryption-secret";

    @Inject
    public BackupEncryptionServiceImpl(@NotNull ClusterSecretService secretService) {
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        this.secretService = secretService;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object encryptBackup(@NotNull BackupData var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof encryptBackup.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ BackupEncryptionServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.encryptBackup(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                iv = this.generateIV();
                $continuation.L$0 = this;
                $continuation.L$1 = backupData;
                $continuation.L$2 = iv;
                $continuation.label = 1;
                v0 = this.getEncryptionKey((Continuation<? super Key>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                iv = (byte[])$continuation.L$2;
                backupData = (BackupData)$continuation.L$1;
                this = (BackupEncryptionServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                key = (Key)v0;
                encryptedBackupData = this.encrypt(iv, key, BackupData.Companion.serialize(backupData));
                v1 = Base64.getEncoder().encodeToString(BackupDataEncrypted.Companion.serialize(new BackupDataEncrypted(iv, encryptedBackupData)));
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"encodeToString(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object decryptBackup(@NotNull InputStream var1_1, @NotNull byte[] var2_2, @NotNull Continuation<? super BackupData> $completion) {
        if (!($completion instanceof decryptBackup.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ BackupEncryptionServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.decryptBackup(null, null, (Continuation<? super BackupData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = BackupData.Companion;
                $continuation.L$0 = var4_7;
                $continuation.label = 1;
                v0 = this.decryptBackupToByteArray((InputStream)inputStream, (byte[])keyEncoded, (Continuation<? super byte[]>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                var4_7 = (BackupData.Companion)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                return var4_7.deserialize((byte[])v0);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object isEncryptionSecretAvailable(@NotNull Continuation<? super Boolean> $completion) {
        return this.secretService.isSecretAvailable(ENCRYPTION_PRIVATE_KEY_SECRET_NAME, $completion);
    }

    @Override
    @Nullable
    public Object createEncryptionSecret(@NotNull Continuation<? super Unit> $completion) {
        Object object = this.secretService.createOrReplaceSecret(ENCRYPTION_PRIVATE_KEY_SECRET_NAME, MapsKt.mapOf((Pair)TuplesKt.to((Object)ENCRYPTION_PRIVATE_KEY_SECRET_KEY, (Object)Base64.getEncoder().encodeToString(this.generateKey().getEncoded()))), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getEncryptionKey(@NotNull Continuation<? super Key> $completion) {
        if (!($completion instanceof getEncryptionKey.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BackupEncryptionServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getEncryptionKey((Continuation<? super Key>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.secretService.getSecret("backup-encryption-secret", (Continuation)$continuation);
                if (v0 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                it = secret = (Map)v0;
                $i$a$-let-BackupEncryptionServiceImpl$getEncryptionKey$2 = false;
                v1 = Base64.getDecoder();
                v2 = it.get("encryption-key");
                Intrinsics.checkNotNull(v2);
                encryptionKeyEncoded = v1.decode((String)v2);
                return new SecretKeySpec(encryptionKeyEncoded, 0, encryptionKeyEncoded.length, "AES");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object decryptBackupToByteArray(@NotNull InputStream inputStream, @NotNull byte[] keyEncoded, @NotNull Continuation<? super byte[]> $completion) {
        byte[] decode = Base64.getDecoder().decode(inputStream.readAllBytes());
        Intrinsics.checkNotNull((Object)decode);
        BackupDataEncrypted backupDataEncrypted = BackupDataEncrypted.Companion.deserialize(decode);
        SecretKeySpec key = new SecretKeySpec(keyEncoded, 0, keyEncoded.length, ALGORITHM);
        return this.decrypt(backupDataEncrypted.getIv(), key, backupDataEncrypted.getBackupData());
    }

    private final byte[] generateIV() {
        SecureRandom random = new SecureRandom();
        byte[] iv = new byte[16];
        random.nextBytes(iv);
        return iv;
    }

    private final Key generateKey() {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
        Intrinsics.checkNotNullExpressionValue((Object)keyGenerator, (String)"getInstance(...)");
        KeyGenerator generator = keyGenerator;
        SecretKey secretKey = generator.generateKey();
        Intrinsics.checkNotNullExpressionValue((Object)secretKey, (String)"generateKey(...)");
        return secretKey;
    }

    private final byte[] encrypt(byte[] iv, Key key, byte[] data2) {
        Cipher cipher = Cipher.getInstance(key.getAlgorithm() + "/CBC/PKCS5Padding");
        cipher.init(1, key, new IvParameterSpec(iv));
        byte[] byArray = cipher.doFinal(data2);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"doFinal(...)");
        return byArray;
    }

    private final byte[] decrypt(byte[] iv, Key key, byte[] data2) {
        Cipher cipher = Cipher.getInstance(key.getAlgorithm() + "/CBC/PKCS5Padding");
        cipher.init(2, key, new IvParameterSpec(iv));
        byte[] byArray = cipher.doFinal(data2);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"doFinal(...)");
        return byArray;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionServiceImpl$Companion;", "", "()V", "ALGORITHM", "", "ENCRYPTION_PRIVATE_KEY_SECRET_KEY", "ENCRYPTION_PRIVATE_KEY_SECRET_NAME", "IV_SIZE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

