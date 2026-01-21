/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.domainmanagement;

import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.gcp.GCPDomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J^\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/domainmanagement/DomainManagementModule;", "", "()V", "provideDomainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "albDomainServiceImpl", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/domainmanagement/eks/alb/ALBDomainServiceImpl;", "nlbDomainServiceImpl", "Lcom/facebook/business/cloudbridge/domainmanagement/eks/nlb/NLBDomainServiceImpl;", "gcpDomainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/gcp/GCPDomainHelper;", "lcsDomainServiceImpl", "Lcom/facebook/business/cloudbridge/domainmanagement/lcs/LCSDomainServiceImpl;", "noOpDomainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/noop/NoOpDomainHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "signals.cloudbridge.v2.libs.cb-domain-management.jar-java17"})
public final class DomainManagementModule {
    @Provides
    @Singleton
    @NotNull
    public final DomainHelper provideDomainHelper(@NotNull Provider<ALBDomainServiceImpl> albDomainServiceImpl, @NotNull Provider<NLBDomainServiceImpl> nlbDomainServiceImpl, @NotNull Provider<GCPDomainHelper> gcpDomainHelper, @NotNull Provider<LCSDomainServiceImpl> lcsDomainServiceImpl, @NotNull Provider<NoOpDomainHelper> noOpDomainHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull IngressDomainService ingressDomainService) {
        Intrinsics.checkNotNullParameter(albDomainServiceImpl, (String)"albDomainServiceImpl");
        Intrinsics.checkNotNullParameter(nlbDomainServiceImpl, (String)"nlbDomainServiceImpl");
        Intrinsics.checkNotNullParameter(gcpDomainHelper, (String)"gcpDomainHelper");
        Intrinsics.checkNotNullParameter(lcsDomainServiceImpl, (String)"lcsDomainServiceImpl");
        Intrinsics.checkNotNullParameter(noOpDomainHelper, (String)"noOpDomainHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                DomainHelper var8_8 = ingressDomainService.isALBInUse() ? (DomainHelper)albDomainServiceImpl.get() : (DomainHelper)nlbDomainServiceImpl.get();
                Intrinsics.checkNotNull((Object)var8_8);
                yield var8_8;
            }
            case 2 -> {
                Object v1 = gcpDomainHelper.get();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"get(...)");
                yield (DomainHelper)v1;
            }
            case 3 -> {
                Object v2 = lcsDomainServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (DomainHelper)v2;
            }
            default -> {
                Object v3 = noOpDomainHelper.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (DomainHelper)v3;
            }
        };
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

