/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.fabric8.kubernetes.api.model.HasMetadata
 *  io.fabric8.kubernetes.api.model.networking.v1.Ingress
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.Certificate
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeListenersRequest
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeListenersResponse
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeLoadBalancersRequest
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeLoadBalancersResponse
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.Listener
 *  software.amazon.awssdk.services.elasticloadbalancingv2.model.LoadBalancer
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.ALBManager;
import io.fabric8.kubernetes.api.model.HasMetadata;
import io.fabric8.kubernetes.api.model.networking.v1.Ingress;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.Certificate;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeListenersRequest;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeListenersResponse;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeLoadBalancersRequest;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.DescribeLoadBalancersResponse;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.Listener;
import software.amazon.awssdk.services.elasticloadbalancingv2.model.LoadBalancer;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0006\u0010\u0011\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\nJ\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/aws/ALBManager;", "", "kubernetesClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "elbClient", "Lsoftware/amazon/awssdk/services/elasticloadbalancingv2/ElasticLoadBalancingV2Client;", "(Lio/fabric8/kubernetes/client/KubernetesClient;Lsoftware/amazon/awssdk/services/elasticloadbalancingv2/ElasticLoadBalancingV2Client;)V", "associateCertificate", "", "certArns", "", "getAlbArn", "albUrl", "getAssociatedCertArns", "", "listener", "Lsoftware/amazon/awssdk/services/elasticloadbalancingv2/model/Listener;", "getCommaSeparatedCertArns", "getHttpsListener", "albArn", "isAssociatedCert", "", "certArn", "removeCertificate", "updateIngress", "ingress", "Lio/fabric8/kubernetes/api/model/networking/v1/Ingress;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
@SourceDebugExtension(value={"SMAP\nALBManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ALBManager.kt\ncom/facebook/business/cloudbridge/aws/ALBManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1863#2,2:122\n1557#2:124\n1628#2,3:125\n774#2:128\n865#2,2:129\n1863#2,2:131\n1557#2:133\n1628#2,3:134\n*S KotlinDebug\n*F\n+ 1 ALBManager.kt\ncom/facebook/business/cloudbridge/aws/ALBManager\n*L\n39#1:122,2\n50#1:124\n50#1:125,3\n79#1:128\n79#1:129,2\n102#1:131,2\n112#1:133\n112#1:134,3\n*E\n"})
public final class ALBManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubernetesClient;
    @NotNull
    private final ElasticLoadBalancingV2Client elbClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final String LISTENER_PROTOCOL = "HTTPS";
    private static final int LISTENER_PORT = 443;
    @NotNull
    private static final String ALB_HTTPS_INGRESS = "ingress-alb-https";
    @NotNull
    public static final String CERT_ARN_ANNOTATION = "alb.ingress.kubernetes.io/certificate-arn";

    @Inject
    public ALBManager(@NotNull KubernetesClient kubernetesClient, @NotNull ElasticLoadBalancingV2Client elbClient) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        Intrinsics.checkNotNullParameter((Object)elbClient, (String)"elbClient");
        this.kubernetesClient = kubernetesClient;
        this.elbClient = elbClient;
    }

    @NotNull
    public final String getAlbArn(@NotNull String albUrl) {
        Intrinsics.checkNotNullParameter((Object)albUrl, (String)"albUrl");
        DescribeLoadBalancersRequest describeLoadBalancersRequest = (DescribeLoadBalancersRequest)DescribeLoadBalancersRequest.builder().build();
        DescribeLoadBalancersResponse describeLoadBalancersResult = this.elbClient.describeLoadBalancers(describeLoadBalancersRequest);
        List list = describeLoadBalancersResult.loadBalancers();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"loadBalancers(...)");
        List loadBalancers = list;
        Iterable $this$forEach$iv = loadBalancers;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            LoadBalancer it = (LoadBalancer)element$iv;
            boolean bl = false;
            if (!Intrinsics.areEqual((Object)it.dnsName(), (Object)albUrl)) continue;
            String string = it.loadBalancerArn();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"loadBalancerArn(...)");
            return string;
        }
        throw new IllegalStateException("No ALB found for the given DNS name " + albUrl);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isAssociatedCert(@NotNull String albUrl, @NotNull String certArn) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)albUrl, (String)"albUrl");
        Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
        Listener listener = this.getHttpsListener(this.getAlbArn(albUrl));
        List list = listener.certificates();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"certificates(...)");
        Iterable $this$map$iv = list;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Certificate certificate = (Certificate)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.certificateArn());
        }
        List associatedCertArns = (List)destination$iv$iv;
        return associatedCertArns.contains(certArn);
    }

    public final void associateCertificate(@NotNull String certArns) {
        Intrinsics.checkNotNullParameter((Object)certArns, (String)"certArns");
        Object object = ((Resource)this.kubernetesClient.network().v1().ingresses().withName(ALB_HTTPS_INGRESS)).get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        Ingress ingress = (Ingress)object;
        this.updateIngress(ingress, certArns);
    }

    /*
     * WARNING - void declaration
     */
    public final void removeCertificate(@NotNull String certArn) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
        Object object = ((Resource)this.kubernetesClient.network().v1().ingresses().withName(ALB_HTTPS_INGRESS)).get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        Ingress ingress = (Ingress)object;
        Object v = ingress.getMetadata().getAnnotations().get(CERT_ARN_ANNOTATION);
        Intrinsics.checkNotNull(v);
        String commaSeparatedCertArns = (String)v;
        if (!StringsKt.contains$default((CharSequence)commaSeparatedCertArns, (CharSequence)",", (boolean)false, (int)2, null)) {
            return;
        }
        char[] cArray = new char[]{','};
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence)commaSeparatedCertArns, (char[])cArray, (boolean)false, (int)0, (int)6, null);
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String it = (String)element$iv$iv;
            boolean bl = false;
            if (!(!Intrinsics.areEqual((Object)it, (Object)certArn))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List elements = (List)destination$iv$iv;
        String certArns = CollectionsKt.joinToString$default((Iterable)elements, (CharSequence)",", null, null, (int)0, null, null, (int)62, null);
        this.updateIngress(ingress, certArns);
    }

    private final void updateIngress(Ingress ingress, String certArns) {
        ingress.getMetadata().setAnnotations(MapsKt.mapOf((Pair)TuplesKt.to((Object)CERT_ARN_ANNOTATION, (Object)certArns)));
        ingress.getMetadata().setManagedFields(null);
        this.kubernetesClient.resource((HasMetadata)ingress).forceConflicts().serverSideApply();
        logger.info((Function0)new Function0<Object>(certArns){
            final /* synthetic */ String $certArns;
            {
                this.$certArns = $certArns;
                super(0);
            }

            public final Object invoke() {
                return "Updated alb.ingress.kubernetes.io/certificate-arn annotation to " + this.$certArns;
            }
        });
    }

    private final Listener getHttpsListener(String albArn) {
        DescribeListenersRequest describeListenersRequest = (DescribeListenersRequest)DescribeListenersRequest.builder().loadBalancerArn(albArn).build();
        DescribeListenersResponse describeListenersResult = this.elbClient.describeListeners(describeListenersRequest);
        List listeners = describeListenersResult.listeners();
        Intrinsics.checkNotNull((Object)listeners);
        Iterable $this$forEach$iv = listeners;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Listener it = (Listener)element$iv;
            boolean bl = false;
            if (!Intrinsics.areEqual((Object)it.protocol().toString(), (Object)LISTENER_PROTOCOL)) continue;
            Integer n = it.port();
            int n2 = 443;
            if (n == null || n != n2) continue;
            Intrinsics.checkNotNull((Object)it);
            return it;
        }
        throw new IllegalStateException("No HTTPS listener found for the given ALB ARN " + albArn);
    }

    /*
     * WARNING - void declaration
     */
    private final List<String> getAssociatedCertArns(Listener listener) {
        void $this$mapTo$iv$iv;
        List list = listener.certificates();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"certificates(...)");
        Iterable $this$map$iv = list;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Certificate certificate = (Certificate)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.certificateArn());
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public final String getCommaSeparatedCertArns() {
        Object object = ((Resource)this.kubernetesClient.network().v1().ingresses().withName(ALB_HTTPS_INGRESS)).get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        Ingress ingress = (Ingress)object;
        Object v = ingress.getMetadata().getAnnotations().get(CERT_ARN_ANNOTATION);
        Intrinsics.checkNotNull(v);
        return (String)v;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/aws/ALBManager$Companion;", "", "()V", "ALB_HTTPS_INGRESS", "", "CERT_ARN_ANNOTATION", "LISTENER_PORT", "", "LISTENER_PROTOCOL", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

