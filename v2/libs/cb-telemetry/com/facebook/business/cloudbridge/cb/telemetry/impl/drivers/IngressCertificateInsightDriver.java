/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificate
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificateList
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificateStatus
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificateStatus$Condition
 *  io.fabric8.kubernetes.api.model.ObjectMeta
 *  io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.MixedOperation
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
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
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificate;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificateList;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificateStatus;
import io.fabric8.kubernetes.api.model.ObjectMeta;
import io.fabric8.kubernetes.client.dsl.AnyNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016R&\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/IngressCertificateInsightDriver;", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CertificateInsightDriver;", "kubernetesClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "(Lio/fabric8/openshift/client/OpenShiftClient;)V", "certClient", "Lio/fabric8/kubernetes/client/dsl/MixedOperation;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/IngressCertificate;", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/IngressCertificateList;", "Lio/fabric8/kubernetes/client/dsl/Resource;", "getActivationStatus", "", "", "", "getDaysBeforeExpiration", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nIngressCertificateInsightDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IngressCertificateInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/IngressCertificateInsightDriver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1557#2:69\n1628#2,2:70\n774#2:72\n865#2,2:73\n1971#2,14:75\n1630#2:89\n774#2:90\n865#2,2:91\n1187#2,2:93\n1261#2,4:95\n1557#2:99\n1628#2,2:100\n1630#2:103\n774#2:104\n865#2,2:105\n1187#2,2:107\n1261#2,4:109\n1#3:102\n*S KotlinDebug\n*F\n+ 1 IngressCertificateInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/IngressCertificateInsightDriver\n*L\n34#1:69\n34#1:70,2\n39#1:72\n39#1:73,2\n40#1:75,14\n34#1:89\n43#1:90\n43#1:91,2\n44#1:93,2\n44#1:95,4\n55#1:99\n55#1:100,2\n55#1:103\n59#1:104\n59#1:105,2\n60#1:107,2\n60#1:109,4\n*E\n"})
public final class IngressCertificateInsightDriver
implements CertificateInsightDriver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OpenShiftClient kubernetesClient;
    @NotNull
    private final MixedOperation<IngressCertificate, IngressCertificateList, Resource<IngressCertificate>> certClient;
    public static final int MS_TO_DAYS = 86400000;

    @Inject
    public IngressCertificateInsightDriver(@Named(value="Infra Core OpenShiftClient") @NotNull OpenShiftClient kubernetesClient) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        this.kubernetesClient = kubernetesClient;
        MixedOperation mixedOperation = this.kubernetesClient.resources(IngressCertificate.class, IngressCertificateList.class);
        Intrinsics.checkNotNull((Object)mixedOperation, (String)"null cannot be cast to non-null type io.fabric8.kubernetes.client.dsl.MixedOperation<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificate, com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificateList, io.fabric8.kubernetes.client.dsl.Resource<com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl.IngressCertificate>>");
        this.certClient = mixedOperation;
    }

    /*
     * Unable to fully structure code
     */
    @NotNull
    public Map<String, Boolean> getActivationStatus() {
        var1_1 = this;
        try {
            $this$getActivationStatus_u24lambda_u245 = var1_1;
            $i$a$-runCatching-IngressCertificateInsightDriver$getActivationStatus$1 = false;
            v0 = ((IngressCertificateList)((AnyNamespaceOperation)$this$getActivationStatus_u24lambda_u245.certClient.inAnyNamespace()).list()).getItems();
            Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getItems(...)");
            var4_5 = v0;
            $i$f$map = false;
            var6_7 = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                var11_15 = (IngressCertificate)item$iv$iv;
                var12_16 = destination$iv$iv;
                $i$a$-map-IngressCertificateInsightDriver$getActivationStatus$1$1 = false;
                v1 = certStatus;
                v2 = v1 != null && (v1 = v1.getMetadata()) != null ? v1.getName() : null;
                if (certStatus == null || (var14_19 = (IngressCertificateStatus)certStatus.getStatus()) == null || (var15_20 = var14_19.getConditions()) == null) ** GOTO lbl-1000
                var16_22 = var15_20;
                var17_23 = v2;
                $i$f$filter = false;
                var19_27 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (IngressCertificateStatus.Condition)element$iv$iv;
                    $i$a$-filter-IngressCertificateInsightDriver$getActivationStatus$1$1$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)"Ready")) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $i$f$filter = (List)destination$iv$iv;
                $i$f$maxByOrNull = false;
                iterator$iv = $this$maxByOrNull$iv.iterator();
                if (!iterator$iv.hasNext()) {
                    v3 = null;
                } else {
                    maxElem$iv = iterator$iv.next();
                    if (!iterator$iv.hasNext()) {
                        v3 = maxElem$iv;
                    } else {
                        it = (IngressCertificateStatus.Condition)maxElem$iv;
                        $i$a$-maxByOrNull-IngressCertificateInsightDriver$getActivationStatus$1$1$2 = false;
                        maxValue$iv = it.getLastTransitionTime();
                        do {
                            e$iv = iterator$iv.next();
                            it = (IngressCertificateStatus.Condition)e$iv;
                            $i$a$-maxByOrNull-IngressCertificateInsightDriver$getActivationStatus$1$1$2 = false;
                            v$iv = it.getLastTransitionTime();
                            if (maxValue$iv.compareTo(v$iv) >= 0) continue;
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        } while (iterator$iv.hasNext());
                        v3 = maxElem$iv;
                    }
                }
                v2 = var17_23;
                var16_22 = v3;
                if (var16_22 != null) {
                    v4 = var16_22.getStatus();
                } else lbl-1000:
                // 2 sources

                {
                    v4 = null;
                }
                var12_16.add(TuplesKt.to((Object)v2, v4));
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (Pair)element$iv$iv;
                $i$a$-filter-IngressCertificateInsightDriver$getActivationStatus$1$2 = false;
                if (!(it.getFirst() != null && it.getSecond() != null)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv = (List)destination$iv$iv;
            $i$f$associate = false;
            capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
            destination$iv$iv = $this$associate$iv;
            destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
            $i$f$associateTo = false;
            for (T element$iv$iv : $this$associateTo$iv$iv) {
                var13_18 = destination$iv$iv;
                it = (Pair)element$iv$iv;
                $i$a$-associate-IngressCertificateInsightDriver$getActivationStatus$1$3 = false;
                v5 = it.getFirst();
                Intrinsics.checkNotNull((Object)v5);
                v6 = it.getSecond();
                Intrinsics.checkNotNull((Object)v6);
                var14_19 = TuplesKt.to((Object)v5, (Object)v6);
                var13_18.put(var14_19.getFirst(), var14_19.getSecond());
            }
            var2_2 = Result.constructor-impl((Object)destination$iv$iv);
        }
        catch (Throwable var3_4) {
            var2_2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var3_4));
        }
        var1_1 = var2_2;
        var2_2 = MapsKt.emptyMap();
        return (Map)(Result.isFailure-impl((Object)var1_1) != false ? var2_2 : var1_1);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, Integer> getDaysBeforeExpiration() {
        Object object;
        Object object2 = this;
        try {
            void $this$associateTo$iv$iv;
            void $this$associate$iv;
            void $this$filterTo$iv$iv;
            Iterable $this$filter$iv;
            IngressCertificateStatus it;
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            IngressCertificateInsightDriver $this$getDaysBeforeExpiration_u24lambda_u2410 = object2;
            boolean bl = false;
            List list = ((IngressCertificateList)((AnyNamespaceOperation)$this$getDaysBeforeExpiration_u24lambda_u2410.certClient.inAnyNamespace()).list()).getItems();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getItems(...)");
            Iterable iterable = list;
            boolean $i$f$map = false;
            void var6_7 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                Long l;
                void certExpiration;
                IngressCertificate ingressCertificate = (IngressCertificate)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl2 = false;
                IngressCertificateStatus ingressCertificateStatus = certExpiration;
                if (ingressCertificateStatus != null && (ingressCertificateStatus = (IngressCertificateStatus)ingressCertificateStatus.getStatus()) != null) {
                    it = ingressCertificateStatus;
                    boolean bl3 = false;
                    Date date = it.getNotAfter();
                    l = date != null ? Long.valueOf(date.getTime()) : null;
                } else {
                    l = null;
                }
                Long time = l;
                ObjectMeta objectMeta = certExpiration;
                collection.add(TuplesKt.to((Object)(objectMeta != null && (objectMeta = objectMeta.getMetadata()) != null ? objectMeta.getName() : null), time));
            }
            $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Pair it2 = (Pair)element$iv$iv;
                boolean bl4 = false;
                if (!(it2.getFirst() != null && it2.getSecond() != null)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv = (List)destination$iv$iv;
            boolean $i$f$associate = false;
            int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
            destination$iv$iv = $this$associate$iv;
            Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            boolean $i$f$associateTo = false;
            for (Object element$iv$iv : $this$associateTo$iv$iv) {
                Map map = destination$iv$iv2;
                it = (Pair)element$iv$iv;
                boolean bl5 = false;
                Object object3 = it.getSecond();
                Intrinsics.checkNotNull((Object)object3);
                long expireTime = ((Number)object3).longValue() - System.currentTimeMillis();
                Object object4 = it.getFirst();
                Intrinsics.checkNotNull((Object)object4);
                Pair pair = TuplesKt.to((Object)object4, (Object)MathKt.roundToInt((double)(expireTime / (long)86400000)));
                map.put(pair.getFirst(), pair.getSecond());
            }
            object = Result.constructor-impl((Object)destination$iv$iv2);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        object = MapsKt.emptyMap();
        return (Map)(Result.isFailure-impl((Object)object2) ? object : object2);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/IngressCertificateInsightDriver$Companion;", "", "()V", "MS_TO_DAYS", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

