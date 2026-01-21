/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.aws.ALBManager
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.acm.model.CertificateDetail
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.aws.ALBManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.acm.model.CertificateDetail;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSNativelySupportedDomainsService;", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NativelySupportedDomainsService;", "albManager", "Lcom/facebook/business/cloudbridge/aws/ALBManager;", "acmManager", "Lcom/facebook/business/cloudbridge/aws/ACMManager;", "(Lcom/facebook/business/cloudbridge/aws/ALBManager;Lcom/facebook/business/cloudbridge/aws/ACMManager;)V", "getAddedDomains", "", "", "getDefaultDomain", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEKSNativelySupportedDomainsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EKSNativelySupportedDomainsService.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSNativelySupportedDomainsService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1557#2:36\n1628#2,3:37\n*S KotlinDebug\n*F\n+ 1 EKSNativelySupportedDomainsService.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/EKSNativelySupportedDomainsService\n*L\n29#1:36\n29#1:37,3\n*E\n"})
public final class EKSNativelySupportedDomainsService
implements NativelySupportedDomainsService {
    @NotNull
    private final ALBManager albManager;
    @NotNull
    private final ACMManager acmManager;

    @Inject
    public EKSNativelySupportedDomainsService(@NotNull ALBManager albManager, @NotNull ACMManager acmManager) {
        Intrinsics.checkNotNullParameter((Object)albManager, (String)"albManager");
        Intrinsics.checkNotNullParameter((Object)acmManager, (String)"acmManager");
        this.albManager = albManager;
        this.acmManager = acmManager;
    }

    @Override
    @NotNull
    public String getDefaultDomain() {
        String commaSeparatedCertARNs = this.albManager.getCommaSeparatedCertArns();
        String[] stringArray = new String[]{","};
        String defaultCertARN = (String)StringsKt.split$default((CharSequence)commaSeparatedCertARNs, (String[])stringArray, (boolean)false, (int)0, (int)6, null).get(0);
        CertificateDetail certificateDetail = this.acmManager.getCertDetail(defaultCertARN);
        String string = certificateDetail.domainName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"domainName(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<String> getAddedDomains() {
        void $this$mapTo$iv$iv;
        String commaSeparatedCertARNs = this.albManager.getCommaSeparatedCertArns();
        String[] stringArray = new String[]{","};
        List certARNs = StringsKt.split$default((CharSequence)commaSeparatedCertARNs, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        certARNs = CollectionsKt.drop((Iterable)certARNs, (int)1);
        Iterable $this$map$iv = certARNs;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            CertificateDetail certificateDetail = this.acmManager.getCertDetail((String)it);
            collection.add(certificateDetail.domainName());
        }
        return (List)destination$iv$iv;
    }
}

