/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "", "configureCertificate", "", "domain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivateCertificateStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "certificateId", "getCertificateId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreateDNSRecordsStep", "performCertificateActivationCheck", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface ExternalCertificateHandler {
    @Nullable
    public Object configureCertificate(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object performCertificateActivationCheck(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object getCertificateId(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object getCreateDNSRecordsStep(@Nullable String var1, @NotNull Continuation<? super SetupDomainStepStatus> var2);

    @Nullable
    public Object getActivateCertificateStep(@Nullable String var1, @NotNull Continuation<? super SetupDomainStepStatus> var2);
}

