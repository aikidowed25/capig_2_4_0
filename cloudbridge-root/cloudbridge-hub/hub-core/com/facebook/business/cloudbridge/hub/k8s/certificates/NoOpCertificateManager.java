/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NoOpCertificateManager;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateManager;", "()V", "process", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordCertificateDetail", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class NoOpCertificateManager
implements CertificateManager {
    @Inject
    public NoOpCertificateManager() {
    }

    @Override
    @Nullable
    public Object process(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object recordCertificateDetail(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }
}

