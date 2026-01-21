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
package com.facebook.business.cloudbridge.infra.core.ingress;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H&J\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0005H&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\b\u0010\u0014\u001a\u00020\u0005H&J\u000e\u0010\u0015\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0010H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "", "addIngressDomain", "", "domainName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateCertificateWithIngress", "ingressName", "certificateNames", "", "createCertificate", "certName", "domain", "deleteIngressDomain", "existsIngressDomain", "", "getALBUrl", "getAssociatedCertificates", "getIngressLoadBalancerIP", "getIngressLoadBalancerIPv6", "getPartnerIngressDomain", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isALBInUse", "removeCertificate", "certificateName", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public interface IngressDomainService {
    @Nullable
    public Object getPartnerIngressDomain(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object existsIngressDomain(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object addIngressDomain(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object deleteIngressDomain(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    public void createCertificate(@NotNull String var1, @NotNull String var2);

    public void associateCertificateWithIngress(@NotNull String var1, @NotNull List<String> var2);

    @NotNull
    public String getIngressLoadBalancerIP(@NotNull String var1);

    @NotNull
    public String getIngressLoadBalancerIPv6();

    @NotNull
    public List<String> getAssociatedCertificates(@NotNull String var1);

    @NotNull
    public String getALBUrl();

    public boolean isALBInUse();

    public void removeCertificate(@NotNull String var1, @NotNull String var2);
}

