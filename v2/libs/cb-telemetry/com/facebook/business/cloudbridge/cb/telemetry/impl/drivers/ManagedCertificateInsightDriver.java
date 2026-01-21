/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateList
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateStatus
 *  io.fabric8.kubernetes.api.model.ObjectMeta
 *  io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.MixedOperation
 *  io.fabric8.kubernetes.client.dsl.NonNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateList;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateStatus;
import io.fabric8.kubernetes.api.model.ObjectMeta;
import io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.fabric8.openshift.client.OpenShiftClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016R&\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ManagedCertificateInsightDriver;", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CertificateInsightDriver;", "kubernetesClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "(Lio/fabric8/openshift/client/OpenShiftClient;)V", "certClient", "Lio/fabric8/kubernetes/client/dsl/MixedOperation;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificate;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificateList;", "Lio/fabric8/kubernetes/client/dsl/Resource;", "getActivationStatus", "", "", "", "getDaysBeforeExpiration", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nManagedCertificateInsightDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManagedCertificateInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ManagedCertificateInsightDriver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1557#2:59\n1628#2,3:60\n774#2:63\n865#2,2:64\n1187#2,2:66\n1261#2,4:68\n1557#2:72\n1628#2,3:73\n774#2:76\n865#2,2:77\n1187#2,2:79\n1261#2,4:81\n*S KotlinDebug\n*F\n+ 1 ManagedCertificateInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ManagedCertificateInsightDriver\n*L\n35#1:59\n35#1:60,3\n39#1:63\n39#1:64,2\n40#1:66,2\n40#1:68,4\n48#1:72\n48#1:73,3\n51#1:76\n51#1:77,2\n52#1:79,2\n52#1:81,4\n*E\n"})
public final class ManagedCertificateInsightDriver
implements CertificateInsightDriver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OpenShiftClient kubernetesClient;
    @NotNull
    private final MixedOperation<ManagedCertificate, ManagedCertificateList, Resource<ManagedCertificate>> certClient;
    @NotNull
    public static final String CERT_NAMESPACE = "default";
    @NotNull
    public static final String CERT_STATUS_ACTIVE = "Active";
    public static final int MS_TO_DAYS = 86400000;

    @Inject
    public ManagedCertificateInsightDriver(@Named(value="Infra Core OpenShiftClient") @NotNull OpenShiftClient kubernetesClient) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        this.kubernetesClient = kubernetesClient;
        MixedOperation mixedOperation = this.kubernetesClient.resources(ManagedCertificate.class, ManagedCertificateList.class);
        Intrinsics.checkNotNull((Object)mixedOperation, (String)"null cannot be cast to non-null type io.fabric8.kubernetes.client.dsl.MixedOperation<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate, com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificateList, io.fabric8.kubernetes.client.dsl.Resource<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.ManagedCertificate>>");
        this.certClient = mixedOperation;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, Boolean> getActivationStatus() {
        void $this$associateTo$iv$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$mapTo$iv$iv;
        List list = ((ManagedCertificateList)((NonNamespaceOperation)this.certClient.inNamespace(CERT_NAMESPACE)).list()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
        Iterable $this$map$iv = list;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ManagedCertificateStatus managedCertificateStatus;
            void certStatus;
            ManagedCertificate managedCertificate = (ManagedCertificate)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            ObjectMeta objectMeta = certStatus;
            collection.add(TuplesKt.to((Object)(objectMeta != null && (objectMeta = objectMeta.getMetadata()) != null ? objectMeta.getName() : null), (Object)Intrinsics.areEqual((managedCertificateStatus = certStatus) != null && (managedCertificateStatus = (ManagedCertificateStatus)managedCertificateStatus.getStatus()) != null ? managedCertificateStatus.getCertificateStatus() : null, (Object)CERT_STATUS_ACTIVE)));
        }
        Iterable $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$filter = false;
        $this$mapTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Pair it = (Pair)element$iv$iv;
            boolean bl = false;
            if (!(it.getFirst() != null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$associate$iv = (List)destination$iv$iv;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv2;
            Pair it = (Pair)element$iv$iv;
            boolean bl = false;
            Object object = it.getFirst();
            Intrinsics.checkNotNull((Object)object);
            Pair pair = TuplesKt.to((Object)object, (Object)it.getSecond());
            map.put(pair.getFirst(), pair.getSecond());
        }
        return destination$iv$iv2;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, Integer> getDaysBeforeExpiration() {
        void $this$associateTo$iv$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$mapTo$iv$iv;
        List list = ((ManagedCertificateList)((AnyNamespaceOperation)this.certClient.inAnyNamespace()).list()).getItems();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
        Iterable $this$map$iv = list;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Object object;
            void certExpiration;
            ManagedCertificate managedCertificate = (ManagedCertificate)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            ObjectMeta objectMeta = certExpiration;
            collection.add(TuplesKt.to((Object)(objectMeta != null && (objectMeta = objectMeta.getMetadata()) != null ? objectMeta.getName() : null), (object = certExpiration) != null && (object = (ManagedCertificateStatus)object.getStatus()) != null && (object = object.getExpireTime()) != null ? Long.valueOf(((Date)object).getTime()) : null));
        }
        Iterable $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$filter = false;
        $this$mapTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Pair it = (Pair)element$iv$iv;
            boolean bl = false;
            if (!(it.getFirst() != null && it.getSecond() != null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$associate$iv = (List)destination$iv$iv;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv2;
            Pair it = (Pair)element$iv$iv;
            boolean bl = false;
            Object object = it.getSecond();
            Intrinsics.checkNotNull((Object)object);
            long expireTime = ((Number)object).longValue() - System.currentTimeMillis();
            Object object2 = it.getFirst();
            Intrinsics.checkNotNull((Object)object2);
            Pair pair = TuplesKt.to((Object)object2, (Object)MathKt.roundToInt((double)(expireTime / (long)86400000)));
            map.put(pair.getFirst(), pair.getSecond());
        }
        return destination$iv$iv2;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ManagedCertificateInsightDriver$Companion;", "", "()V", "CERT_NAMESPACE", "", "CERT_STATUS_ACTIVE", "MS_TO_DAYS", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

