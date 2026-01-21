/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  io.fabric8.kubernetes.api.model.Service
 *  io.fabric8.kubernetes.api.model.ServiceList
 *  io.fabric8.kubernetes.api.model.networking.v1.Ingress
 *  io.fabric8.kubernetes.api.model.networking.v1.IngressLoadBalancerIngress
 *  io.fabric8.kubernetes.api.model.networking.v1.IngressTLS
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.MixedOperation
 *  io.fabric8.kubernetes.client.dsl.NonNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s;

import com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import io.fabric8.kubernetes.api.model.Service;
import io.fabric8.kubernetes.api.model.ServiceList;
import io.fabric8.kubernetes.api.model.networking.v1.Ingress;
import io.fabric8.kubernetes.api.model.networking.v1.IngressLoadBalancerIngress;
import io.fabric8.kubernetes.api.model.networking.v1.IngressTLS;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u0006H\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\u000e\u0010\u001d\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0018H\u0016J\u0018\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/K8sIngressDomainService;", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "kubeClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "(Lio/fabric8/kubernetes/client/KubernetesClient;)V", "ingressTemplate", "", "getIngressTemplate", "()Ljava/lang/String;", "ingressTemplate$delegate", "Lkotlin/Lazy;", "addIngressDomain", "", "domainName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateCertificateWithIngress", "ingressName", "certificateNames", "", "createCertificate", "certName", "domain", "deleteIngressDomain", "existsIngressDomain", "", "getALBUrl", "getAssociatedCertificates", "getIngressLoadBalancerIP", "getIngressLoadBalancerIPv6", "getPartnerIngressDomain", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isALBInUse", "removeCertificate", "certificateName", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nK8sIngressDomainService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 K8sIngressDomainService.kt\ncom/facebook/business/cloudbridge/infra/core/impl/k8s/K8sIngressDomainService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1755#2,3:182\n*S KotlinDebug\n*F\n+ 1 K8sIngressDomainService.kt\ncom/facebook/business/cloudbridge/infra/core/impl/k8s/K8sIngressDomainService\n*L\n164#1:182,3\n*E\n"})
public final class K8sIngressDomainService
implements IngressDomainService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubeClient;
    @NotNull
    private final Lazy ingressTemplate$delegate;
    @NotNull
    private static final String NAMESPACE = "default";
    @NotNull
    public static final String HUB_INGRESS = "hub-ingress";
    @NotNull
    public static final String ADVERTISER_DOMAIN_PLACEHOLDER = "advertiser-domain";
    @NotNull
    public static final String PARTNER_DOMAIN_PLACEHOLDER = "partner-domain";
    @NotNull
    public static final String INGRESS_TEMPLATE_RESOURCE = "/ingress/ingress-template.yaml";
    @NotNull
    public static final String ALB_INGRESS = "ingress-alb-https";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public K8sIngressDomainService(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubeClient) {
        Intrinsics.checkNotNullParameter((Object)kubeClient, (String)"kubeClient");
        this.kubeClient = kubeClient;
        this.ingressTemplate$delegate = LazyKt.lazy((Function0)((Function0)new Function0<String>(this){
            final /* synthetic */ K8sIngressDomainService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final String invoke() {
                InputStream inputStream = this.this$0.getClass().getResourceAsStream("/ingress/ingress-template.yaml");
                Intrinsics.checkNotNull((Object)inputStream);
                return new BufferedReader(new InputStreamReader(inputStream)).lines().collect(Collectors.joining(System.lineSeparator()));
            }
        }));
    }

    private final String getIngressTemplate() {
        Lazy lazy = this.ingressTemplate$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (String)object;
    }

    @Nullable
    public Object getPartnerIngressDomain(@NotNull Continuation<? super String> $completion) {
        Object object;
        Object $this$getPartnerIngressDomain_u24lambda_u240;
        Object object2 = this;
        try {
            $this$getPartnerIngressDomain_u24lambda_u240 = object2;
            boolean bl = false;
            Ingress ingress = (Ingress)((Resource)((K8sIngressDomainService)$this$getPartnerIngressDomain_u24lambda_u240).kubeClient.network().v1().ingresses().withName(HUB_INGRESS)).get();
            $this$getPartnerIngressDomain_u24lambda_u240 = Result.constructor-impl((Object)(ingress != null ? (String)((IngressTLS)ingress.getSpec().getTls().get(0)).getHosts().get(0) : ""));
        }
        catch (Throwable bl) {
            $this$getPartnerIngressDomain_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getPartnerIngressDomain_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            logger.info(it, (Function0)getPartnerIngressDomain.3.1.INSTANCE);
            object = "";
        }
        return object;
    }

    @Nullable
    public Object existsIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((((Resource)this.kubeClient.network().v1().ingresses().withName(domainName)).get() != null ? 1 : 0) != 0);
    }

    @Nullable
    public Object addIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Unit> $completion) {
        try {
            Ingress ingress;
            if (this.isALBInUse()) {
                return Unit.INSTANCE;
            }
            String partnerDomain = (String)((IngressTLS)((Ingress)((Resource)this.kubeClient.network().v1().ingresses().withName(HUB_INGRESS)).get()).getSpec().getTls().get(0)).getHosts().get(0);
            String string = StringsKt.replace$default((String)this.getIngressTemplate(), (String)ADVERTISER_DOMAIN_PLACEHOLDER, (String)domainName, (boolean)false, (int)4, null);
            Intrinsics.checkNotNull((Object)partnerDomain);
            String ingressContent = StringsKt.replace$default((String)string, (String)PARTNER_DOMAIN_PLACEHOLDER, (String)partnerDomain, (boolean)false, (int)4, null);
            Ingress existIngress = (Ingress)((Resource)this.kubeClient.network().v1().ingresses().withName(domainName)).get();
            MixedOperation mixedOperation = this.kubeClient.network().v1().ingresses();
            String string2 = ingressContent;
            Object object = Charsets.UTF_8;
            byte[] byArray = string2.getBytes((Charset)object);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            Ingress ingressYaml = (Ingress)((Resource)mixedOperation.load((InputStream)new ByteArrayInputStream(byArray))).item();
            Ingress ingress2 = ingress = existIngress == null ? (Ingress)((Resource)this.kubeClient.network().v1().ingresses().resource((Object)ingressYaml)).create() : (Ingress)((Resource)this.kubeClient.network().v1().ingresses().resource((Object)ingressYaml)).update();
            if (ingress == null || (object = (CharSequence)ingress.getMetadata().getName()) == null || StringsKt.isBlank((CharSequence)object)) {
                logger.error("Failed to add ingress for domain " + domainName);
            } else {
                logger.info("Added ingress " + ingress.getMetadata().getName());
            }
        }
        catch (Throwable e) {
            logger.error(e, (Function0)new Function0<Object>(domainName){
                final /* synthetic */ String $domainName;
                {
                    this.$domainName = $domainName;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to add ingress for domain " + this.$domainName;
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object deleteIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Unit> $completion) {
        try {
            boolean deleted;
            if (this.isALBInUse()) {
                return Unit.INSTANCE;
            }
            boolean bl = deleted = ((Resource)((NonNamespaceOperation)this.kubeClient.network().v1().ingresses().inNamespace(NAMESPACE)).withName(domainName)).delete().size() == 1;
            if (!deleted) {
                logger.error("Failed to remove ingress for domain " + domainName);
            } else {
                logger.info("Deleted ingress for domain " + domainName);
            }
        }
        catch (Exception e) {
            throw new Exception("Could not remove TLS for domain: " + domainName, e);
        }
        return Unit.INSTANCE;
    }

    public void createCertificate(@NotNull String certName, @NotNull String domain2) {
        Intrinsics.checkNotNullParameter((Object)certName, (String)"certName");
        Intrinsics.checkNotNullParameter((Object)domain2, (String)"domain");
    }

    public void associateCertificateWithIngress(@NotNull String ingressName, @NotNull List<String> certificateNames) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        Intrinsics.checkNotNullParameter(certificateNames, (String)"certificateNames");
    }

    @NotNull
    public String getIngressLoadBalancerIP(@NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        return "";
    }

    @NotNull
    public String getIngressLoadBalancerIPv6() {
        return "";
    }

    @NotNull
    public String getALBUrl() {
        Object object = ((Resource)((NonNamespaceOperation)this.kubeClient.network().v1().ingresses().inNamespace(NAMESPACE)).withName(ALB_INGRESS)).get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        Ingress ingress = (Ingress)object;
        String string = ((IngressLoadBalancerIngress)ingress.getStatus().getLoadBalancer().getIngress().get(0)).getHostname();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getHostname(...)");
        return string;
    }

    public boolean isALBInUse() {
        try {
            boolean bl;
            block5: {
                List list = ((ServiceList)((NonNamespaceOperation)this.kubeClient.services().inNamespace(NAMESPACE)).list()).getItems();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
                Iterable $this$any$iv = list;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        Service it = (Service)element$iv;
                        boolean bl2 = false;
                        if (!Intrinsics.areEqual((Object)it.getSpec().getType(), (Object)"LoadBalancer")) continue;
                        bl = true;
                        break block5;
                    }
                    bl = false;
                }
            }
            boolean hasLoadBalancer = bl;
            logger.info((Function0)new Function0<Object>(hasLoadBalancer){
                final /* synthetic */ boolean $hasLoadBalancer;
                {
                    this.$hasLoadBalancer = $hasLoadBalancer;
                    super(0);
                }

                public final Object invoke() {
                    return "Presence of kubernetes service of type LoadBalancer is " + this.$hasLoadBalancer;
                }
            });
            return !hasLoadBalancer;
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)isALBInUse.2.INSTANCE);
            return true;
        }
    }

    public void removeCertificate(@NotNull String certificateName, @NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)certificateName, (String)"certificateName");
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
    }

    @NotNull
    public List<String> getAssociatedCertificates(@NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        return CollectionsKt.emptyList();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/K8sIngressDomainService$Companion;", "", "()V", "ADVERTISER_DOMAIN_PLACEHOLDER", "", "ALB_INGRESS", "HUB_INGRESS", "INGRESS_TEMPLATE_RESOURCE", "NAMESPACE", "PARTNER_DOMAIN_PLACEHOLDER", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

