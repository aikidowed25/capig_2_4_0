/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.core.SdkBytes
 *  software.amazon.awssdk.services.kms.KmsClient
 *  software.amazon.awssdk.services.kms.model.DecryptRequest$Builder
 *  software.amazon.awssdk.services.kms.model.DecryptResponse
 *  software.amazon.awssdk.services.kms.model.EncryptRequest$Builder
 *  software.amazon.awssdk.services.kms.model.EncryptResponse
 */
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import java.util.Base64;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.kms.KmsClient;
import software.amazon.awssdk.services.kms.model.DecryptRequest;
import software.amazon.awssdk.services.kms.model.DecryptResponse;
import software.amazon.awssdk.services.kms.model.EncryptRequest;
import software.amazon.awssdk.services.kms.model.EncryptResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/AWSClusterEncryptionService;", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "keyId", "", "kmsClient", "Lsoftware/amazon/awssdk/services/kms/KmsClient;", "kotlin.jvm.PlatformType", "decrypt", "ciphertext", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encrypt", "plaintext", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class AWSClusterEncryptionService
implements ClusterEncryptionService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final KmsClient kmsClient;
    @NotNull
    private final String keyId;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AWSClusterEncryptionService(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.kmsClient = KmsClient.create();
        this.keyId = clusterMetadata.getClusterKeyId();
    }

    @Override
    @Nullable
    public Object encrypt(@NotNull String plaintext, @NotNull Continuation<? super String> $completion) {
        String string;
        try {
            SdkBytes plaintextBytes = SdkBytes.fromUtf8String((String)plaintext);
            EncryptResponse response = this.kmsClient.encrypt(arg_0 -> AWSClusterEncryptionService.encrypt$lambda$0(this, plaintextBytes, arg_0));
            string = Base64.getEncoder().encodeToString(response.ciphertextBlob().asByteArray());
            Intrinsics.checkNotNull((Object)string);
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)encrypt.2.INSTANCE);
            string = plaintext;
        }
        return string;
    }

    @Override
    @Nullable
    public Object decrypt(@NotNull String ciphertext, @NotNull Continuation<? super String> $completion) {
        String string;
        try {
            SdkBytes ciphertextBytes = SdkBytes.fromByteArray((byte[])Base64.getDecoder().decode(ciphertext));
            DecryptResponse response = this.kmsClient.decrypt(arg_0 -> AWSClusterEncryptionService.decrypt$lambda$1(this, ciphertextBytes, arg_0));
            string = response.plaintext().asUtf8String();
            Intrinsics.checkNotNull((Object)string);
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)decrypt.2.INSTANCE);
            string = ciphertext;
        }
        return string;
    }

    private static final void encrypt$lambda$0(AWSClusterEncryptionService this$0, SdkBytes $plaintextBytes, EncryptRequest.Builder it) {
        it.keyId(this$0.keyId).plaintext($plaintextBytes);
    }

    private static final void decrypt$lambda$1(AWSClusterEncryptionService this$0, SdkBytes $ciphertextBytes, DecryptRequest.Builder it) {
        it.keyId(this$0.keyId).ciphertextBlob($ciphertextBytes);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/AWSClusterEncryptionService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

