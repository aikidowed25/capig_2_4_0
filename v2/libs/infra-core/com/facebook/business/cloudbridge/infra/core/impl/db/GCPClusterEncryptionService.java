/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.google.api.resourcenames.ResourceName
 *  com.google.cloud.kms.v1.CryptoKeyName
 *  com.google.cloud.kms.v1.DecryptResponse
 *  com.google.cloud.kms.v1.EncryptResponse
 *  com.google.cloud.kms.v1.KeyManagementServiceClient
 *  com.google.protobuf.ByteString
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService;
import com.google.api.resourcenames.ResourceName;
import com.google.cloud.kms.v1.CryptoKeyName;
import com.google.cloud.kms.v1.DecryptResponse;
import com.google.cloud.kms.v1.EncryptResponse;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import com.google.protobuf.ByteString;
import java.util.Base64;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/GCPClusterEncryptionService;", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "keyName", "Lcom/google/cloud/kms/v1/CryptoKeyName;", "kotlin.jvm.PlatformType", "decrypt", "", "ciphertext", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encrypt", "plaintext", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class GCPClusterEncryptionService
implements ClusterEncryptionService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final CryptoKeyName keyName;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GCPClusterEncryptionService(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.keyName = CryptoKeyName.newBuilder().setProject(clusterMetadata.getProjectID()).setLocation(clusterMetadata.getClusterRegion()).setKeyRing("keyring-" + clusterMetadata.getInstanceId()).setCryptoKey(clusterMetadata.getClusterKeyId()).build();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @Nullable
    public Object encrypt(@NotNull String plaintext, @NotNull Continuation<? super String> $completion) {
        String string;
        try {
            String string2;
            AutoCloseable autoCloseable = (AutoCloseable)KeyManagementServiceClient.create();
            Throwable throwable = null;
            try {
                KeyManagementServiceClient client = (KeyManagementServiceClient)autoCloseable;
                boolean bl = false;
                EncryptResponse response = client.encrypt((ResourceName)this.keyName, ByteString.copyFromUtf8((String)plaintext));
                byte[] ciphertextBytes = response.getCiphertext().toByteArray();
                string2 = Base64.getEncoder().encodeToString(ciphertextBytes);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
            }
            string = string2;
            Intrinsics.checkNotNull((Object)string);
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)encrypt.3.INSTANCE);
            string = plaintext;
        }
        return string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @Nullable
    public Object decrypt(@NotNull String ciphertext, @NotNull Continuation<? super String> $completion) {
        String string;
        try {
            String string2;
            ByteString ciphertextBytes = ByteString.copyFrom((byte[])Base64.getDecoder().decode(ciphertext));
            AutoCloseable autoCloseable = (AutoCloseable)KeyManagementServiceClient.create();
            Throwable throwable = null;
            try {
                KeyManagementServiceClient client = (KeyManagementServiceClient)autoCloseable;
                boolean bl = false;
                DecryptResponse response = client.decrypt(this.keyName, ciphertextBytes);
                string2 = response.getPlaintext().toStringUtf8();
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
            }
            string = string2;
            Intrinsics.checkNotNull((Object)string);
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)decrypt.3.INSTANCE);
            string = ciphertext;
        }
        return string;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/GCPClusterEncryptionService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

