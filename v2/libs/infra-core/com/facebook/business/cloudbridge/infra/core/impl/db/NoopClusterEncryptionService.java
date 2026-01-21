/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/db/NoopClusterEncryptionService;", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "()V", "decrypt", "", "ciphertext", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encrypt", "plaintext", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class NoopClusterEncryptionService
implements ClusterEncryptionService {
    @NotNull
    public static final NoopClusterEncryptionService INSTANCE = new NoopClusterEncryptionService();

    private NoopClusterEncryptionService() {
    }

    @Override
    @Nullable
    public Object encrypt(@NotNull String plaintext, @NotNull Continuation<? super String> $completion) {
        return plaintext;
    }

    @Override
    @Nullable
    public Object decrypt(@NotNull String ciphertext, @NotNull Continuation<? super String> $completion) {
        return ciphertext;
    }
}

