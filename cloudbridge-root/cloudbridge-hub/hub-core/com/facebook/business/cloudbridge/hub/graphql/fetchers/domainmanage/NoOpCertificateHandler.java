/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0096@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/NoOpCertificateHandler;", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "()V", "configureCertificate", "", "domain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivateCertificateStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "certificateId", "getCertificateId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreateDNSRecordsStep", "performCertificateActivationCheck", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class NoOpCertificateHandler
implements ExternalCertificateHandler {
    @Inject
    public NoOpCertificateHandler() {
    }

    @Override
    @Nullable
    public Object configureCertificate(@NotNull String domain, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object performCertificateActivationCheck(@NotNull String domain, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Override
    @Nullable
    public Object getCertificateId(@NotNull Continuation<? super String> $completion) {
        return null;
    }

    @Override
    @Nullable
    public Object getCreateDNSRecordsStep(@Nullable String certificateId, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        return new SetupDomainStepStatus(SetupDomainStep.CREATE_DNS_RECORDS, null, null, 6, null);
    }

    @Override
    @Nullable
    public Object getActivateCertificateStep(@Nullable String certificateId, @NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        return new SetupDomainStepStatus(SetupDomainStep.ACTIVATE_CERTIFICATE, null, null, 6, null);
    }
}

