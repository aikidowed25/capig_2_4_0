/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.google.api.gax.core.CredentialsProvider
 *  com.google.api.gax.core.FixedCredentialsProvider
 *  com.google.auth.Credentials
 *  com.google.auth.oauth2.GoogleCredentials
 *  com.google.cloud.compute.v1.Address
 *  com.google.cloud.compute.v1.GlobalAddressesClient
 *  com.google.cloud.compute.v1.GlobalAddressesSettings
 *  com.google.cloud.compute.v1.GlobalAddressesSettings$Builder
 *  io.fabric8.kubernetes.api.model.HasMetadata
 *  io.fabric8.kubernetes.api.model.networking.v1.Ingress
 *  io.fabric8.kubernetes.api.model.networking.v1.IngressBuilder
 *  io.fabric8.kubernetes.api.model.networking.v1.IngressFluent$MetadataNested
 *  io.fabric8.kubernetes.api.model.networking.v1.IngressLoadBalancerIngress
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.KubernetesClientException
 *  io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.MixedOperation
 *  io.fabric8.kubernetes.client.dsl.NonNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.io.CloseableKt
 *  kotlin.jdk7.AutoCloseableKt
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

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateList;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateSpec;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.google.api.gax.core.CredentialsProvider;
import com.google.api.gax.core.FixedCredentialsProvider;
import com.google.auth.Credentials;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.compute.v1.Address;
import com.google.cloud.compute.v1.GlobalAddressesClient;
import com.google.cloud.compute.v1.GlobalAddressesSettings;
import io.fabric8.kubernetes.api.model.HasMetadata;
import io.fabric8.kubernetes.api.model.networking.v1.Ingress;
import io.fabric8.kubernetes.api.model.networking.v1.IngressBuilder;
import io.fabric8.kubernetes.api.model.networking.v1.IngressFluent;
import io.fabric8.kubernetes.api.model.networking.v1.IngressLoadBalancerIngress;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientException;
import io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 +2\u00020\u0001:\u0001+B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010#\u001a\u00020\u000fH\u0016J\u000e\u0010$\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u001cH\u0016J\u0018\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020 H\u0002R&\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/GKEIngressDomainService;", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "kubernetesClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lio/fabric8/kubernetes/client/KubernetesClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "certClient", "Lio/fabric8/kubernetes/client/dsl/MixedOperation;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificate;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificateList;", "Lio/fabric8/kubernetes/client/dsl/Resource;", "addIngressDomain", "", "domainName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "associateCertificateWithIngress", "ingressName", "certificateNames", "", "createCertificate", "certName", "domain", "createGlobalAddressesClient", "Lcom/google/cloud/compute/v1/GlobalAddressesClient;", "deleteIngressDomain", "existsIngressDomain", "", "getALBUrl", "getAssociatedCertificates", "getGCPIngress", "Lio/fabric8/kubernetes/api/model/networking/v1/Ingress;", "getGoogleManagedCertificates", "getIngressLoadBalancerIP", "getIngressLoadBalancerIPv6", "getPartnerIngressDomain", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isALBInUse", "removeCertificate", "certificateName", "updateGCPIngress", "ingress", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKEIngressDomainService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKEIngressDomainService.kt\ncom/facebook/business/cloudbridge/infra/core/impl/k8s/GKEIngressDomainService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n295#2,2:230\n*S KotlinDebug\n*F\n+ 1 GKEIngressDomainService.kt\ncom/facebook/business/cloudbridge/infra/core/impl/k8s/GKEIngressDomainService\n*L\n48#1:230,2\n*E\n"})
public final class GKEIngressDomainService
implements IngressDomainService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubernetesClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final MixedOperation<ManagedCertificate, ManagedCertificateList, Resource<ManagedCertificate>> certClient;
    @NotNull
    private static final String GKE_MANAGED_CERT_NAME = "default-managed-cert";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GKEIngressDomainService(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubernetesClient, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.kubernetesClient = kubernetesClient;
        this.clusterMetadata = clusterMetadata;
        MixedOperation mixedOperation = this.kubernetesClient.resources(ManagedCertificate.class, ManagedCertificateList.class);
        Intrinsics.checkNotNull((Object)mixedOperation, (String)"null cannot be cast to non-null type io.fabric8.kubernetes.client.dsl.MixedOperation<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate, com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateList, io.fabric8.kubernetes.client.dsl.Resource<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate>>");
        this.certClient = mixedOperation;
    }

    @Nullable
    public Object getPartnerIngressDomain(@NotNull Continuation<? super String> $completion) {
        Object object;
        Object object2;
        try {
            List<String> $i$f$firstOrNull2;
            Object v2;
            Object object3;
            ManagedCertificateSpec $this$firstOrNull$iv;
            block5: {
                boolean bl = false;
                List list = ((ManagedCertificateList)((Object)((AnyNamespaceOperation)this.certClient.inAnyNamespace()).list())).getItems();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
                Iterable iterable = list;
                boolean $i$f$firstOrNull2 = false;
                object3 = $this$firstOrNull$iv.iterator();
                while (object3.hasNext()) {
                    Object element$iv = object3.next();
                    ManagedCertificate it = (ManagedCertificate)((Object)element$iv);
                    boolean bl2 = false;
                    ManagedCertificate managedCertificate = it;
                    if (!Intrinsics.areEqual((Object)(managedCertificate != null && (managedCertificate = managedCertificate.getMetadata()) != null ? managedCertificate.getName() : null), (Object)GKE_MANAGED_CERT_NAME)) continue;
                    v2 = element$iv;
                    break block5;
                }
                v2 = null;
            }
            ManagedCertificate managedCertificate = v2;
            object2 = Result.constructor-impl((Object)(managedCertificate != null && ($this$firstOrNull$iv = (ManagedCertificateSpec)managedCertificate.getSpec()) != null && ($i$f$firstOrNull2 = $this$firstOrNull$iv.getDomains()) != null && (object3 = (String)CollectionsKt.firstOrNull($i$f$firstOrNull2)) != null ? object3 : ""));
        }
        catch (Throwable $this$firstOrNull$iv) {
            object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$firstOrNull$iv));
        }
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            logger.info(it, (Function0)getPartnerIngressDomain.domain.2.1.INSTANCE);
            object = "";
        }
        String domain2 = (String)object;
        return domain2;
    }

    @Nullable
    public Object existsIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Nullable
    public Object addIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object deleteIngressDomain(@NotNull String domainName, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void createCertificate(@NotNull String certName, @NotNull String domain2) {
        Intrinsics.checkNotNullParameter((Object)certName, (String)"certName");
        Intrinsics.checkNotNullParameter((Object)domain2, (String)"domain");
        String certificateAsString = StringsKt.trimIndent((String)("\n            {\n                \"apiVersion\": \"networking.gke.io/v1\",\n                \"kind\": \"ManagedCertificate\",\n                \"metadata\": {\n                    \"name\": \"" + certName + "\"\n                },\n                \"spec\": {\n                    \"domains\": [\"" + domain2 + "\"]\n                }\n            }\n        "));
        Object object = certificateAsString;
        Object object2 = Charsets.UTF_8;
        byte[] byArray = ((String)object).getBytes((Charset)object2);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        object = new ByteArrayInputStream(byArray);
        object2 = null;
        try {
            ByteArrayInputStream inputStream = (ByteArrayInputStream)object;
            boolean bl = false;
            HasMetadata hasMetadata = (HasMetadata)this.kubernetesClient.resource((InputStream)inputStream).inNamespace("default").create();
        }
        catch (Throwable throwable) {
            object2 = throwable;
            throw throwable;
        }
        finally {
            CloseableKt.closeFinally((Closeable)object, (Throwable)object2);
        }
    }

    public void removeCertificate(@NotNull String certificateName, @NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)certificateName, (String)"certificateName");
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        try {
            Ingress ingress = this.getGCPIngress(ingressName);
            List certList = CollectionsKt.toMutableList((Collection)this.getGoogleManagedCertificates(ingressName));
            if (!((Collection)certList).isEmpty()) {
                Map annotations;
                Ingress ingress2 = new IngressBuilder(ingress).build();
                Intrinsics.checkNotNullExpressionValue((Object)ingress2, (String)"build(...)");
                Ingress updatedIngress = ingress2;
                Map map = updatedIngress.getMetadata().getAnnotations();
                Map map2 = annotations = map == null ? (Map)new LinkedHashMap() : map;
                if (certList.remove(certificateName)) {
                    annotations.put("networking.gke.io/managed-certificates", CollectionsKt.joinToString$default((Iterable)certList, (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
                    updatedIngress.getMetadata().setAnnotations(annotations);
                    this.updateGCPIngress(updatedIngress);
                    logger.info((Function0)new Function0<Object>(certificateName, ingressName){
                        final /* synthetic */ String $certificateName;
                        final /* synthetic */ String $ingressName;
                        {
                            this.$certificateName = $certificateName;
                            this.$ingressName = $ingressName;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Disassociated certificate " + this.$certificateName + " from Ingress " + this.$ingressName;
                        }
                    });
                } else {
                    logger.info((Function0)new Function0<Object>(certificateName){
                        final /* synthetic */ String $certificateName;
                        {
                            this.$certificateName = $certificateName;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Certificate " + this.$certificateName + " not found in the list of associated certificates";
                        }
                    });
                }
            } else {
                logger.info((Function0)new Function0<Object>(certificateName, ingressName){
                    final /* synthetic */ String $certificateName;
                    final /* synthetic */ String $ingressName;
                    {
                        this.$certificateName = $certificateName;
                        this.$ingressName = $ingressName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Certificate " + this.$certificateName + " not associated with Ingress " + this.$ingressName;
                    }
                });
            }
            ((Resource)((NonNamespaceOperation)this.kubernetesClient.resources(ManagedCertificate.class).inNamespace("default")).withName(certificateName)).delete();
        }
        catch (KubernetesClientException e) {
            logger.error((Function0)new Function0<Object>(certificateName, ingressName){
                final /* synthetic */ String $certificateName;
                final /* synthetic */ String $ingressName;
                {
                    this.$certificateName = $certificateName;
                    this.$ingressName = $ingressName;
                    super(0);
                }

                public final Object invoke() {
                    return "Error while removing certificate " + this.$certificateName + " from Ingress " + this.$ingressName;
                }
            });
        }
    }

    public void associateCertificateWithIngress(@NotNull String ingressName, @NotNull List<String> certificateNames) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        Intrinsics.checkNotNullParameter(certificateNames, (String)"certificateNames");
        Ingress ingress = this.getGCPIngress(ingressName);
        HashSet existingCertificateNames = CollectionsKt.toHashSet((Iterable)this.getGoogleManagedCertificates(ingressName));
        existingCertificateNames.addAll((Collection)certificateNames);
        Ingress ingress2 = ((IngressBuilder)((IngressFluent.MetadataNested)new IngressBuilder(ingress).editOrNewMetadata().addToAnnotations(MapsKt.mapOf((Pair)TuplesKt.to((Object)"networking.gke.io/managed-certificates", (Object)CollectionsKt.joinToString$default((Iterable)existingCertificateNames, (CharSequence)",", null, null, (int)0, null, null, (int)62, null))))).endMetadata()).build();
        Intrinsics.checkNotNullExpressionValue((Object)ingress2, (String)"build(...)");
        Ingress updatedIngress = ingress2;
        this.updateGCPIngress(updatedIngress);
        logger.info((Function0)new Function0<Object>(certificateNames, ingressName){
            final /* synthetic */ List<String> $certificateNames;
            final /* synthetic */ String $ingressName;
            {
                this.$certificateNames = $certificateNames;
                this.$ingressName = $ingressName;
                super(0);
            }

            public final Object invoke() {
                return "Associating certificate " + CollectionsKt.joinToString$default((Iterable)this.$certificateNames, (CharSequence)",", null, null, (int)0, null, null, (int)62, null) + " to Ingress " + this.$ingressName;
            }
        });
    }

    @NotNull
    public String getIngressLoadBalancerIP(@NotNull String ingressName) {
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        Ingress ingress = this.getGCPIngress(ingressName);
        String string = ((IngressLoadBalancerIngress)ingress.getStatus().getLoadBalancer().getIngress().get(0)).getIp();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getIp(...)");
        return string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public String getIngressLoadBalancerIPv6() {
        GlobalAddressesClient globalAddressesClient = this.createGlobalAddressesClient();
        String ipV6 = null;
        String clusterName = this.clusterMetadata.getClusterName();
        String stackID = StringsKt.removeSuffix((String)clusterName, (CharSequence)"-cluster");
        AutoCloseable autoCloseable = (AutoCloseable)globalAddressesClient;
        Throwable throwable = null;
        try {
            GlobalAddressesClient it = (GlobalAddressesClient)autoCloseable;
            boolean bl = false;
            Address address = globalAddressesClient.get(this.clusterMetadata.getProjectID(), stackID + "-ipv6");
            String string = address.getAddress();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getAddress(...)");
            ipV6 = string;
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
        return ipV6;
    }

    private final GlobalAddressesClient createGlobalAddressesClient() {
        GoogleCredentials credentials = GoogleCredentials.getApplicationDefault();
        credentials.refreshIfExpired();
        GlobalAddressesSettings settings = ((GlobalAddressesSettings.Builder)GlobalAddressesSettings.newBuilder().setCredentialsProvider((CredentialsProvider)FixedCredentialsProvider.create((Credentials)((Credentials)credentials)))).build();
        GlobalAddressesClient globalAddressesClient = GlobalAddressesClient.create((GlobalAddressesSettings)settings);
        Intrinsics.checkNotNullExpressionValue((Object)globalAddressesClient, (String)"create(...)");
        return globalAddressesClient;
    }

    @NotNull
    public List<String> getAssociatedCertificates(@NotNull String ingressName) {
        String[] stringArray;
        Intrinsics.checkNotNullParameter((Object)ingressName, (String)"ingressName");
        Ingress ingress = this.getGCPIngress(ingressName);
        Map annotations = ingress.getMetadata().getAnnotations();
        String sslCertAnnotation = (String)annotations.get("ingress.kubernetes.io/ssl-cert");
        Object object = sslCertAnnotation;
        if (object == null || (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null) {
            object = CollectionsKt.emptyList();
        }
        return object;
    }

    @NotNull
    public String getALBUrl() {
        return "";
    }

    public boolean isALBInUse() {
        return false;
    }

    private final Ingress getGCPIngress(String ingressName) {
        Object object = ((Resource)((NonNamespaceOperation)this.kubernetesClient.network().v1().ingresses().inNamespace("default")).withName(ingressName)).get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (Ingress)object;
    }

    private final void updateGCPIngress(Ingress ingress) {
        ((Resource)((NonNamespaceOperation)this.kubernetesClient.network().v1().ingresses().inNamespace("default")).resource((Object)ingress)).update();
    }

    private final List<String> getGoogleManagedCertificates(String ingressName) {
        String[] stringArray;
        Ingress ingress = this.getGCPIngress(ingressName);
        Map annotations = ingress.getMetadata().getAnnotations();
        String sslCertAnnotation = (String)annotations.get("networking.gke.io/managed-certificates");
        Object object = sslCertAnnotation;
        if (object == null || (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null) {
            object = CollectionsKt.emptyList();
        }
        return object;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/GKEIngressDomainService$Companion;", "", "()V", "GKE_MANAGED_CERT_NAME", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

