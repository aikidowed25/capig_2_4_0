/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClientImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationServiceImpl;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@CoverageIgnore(reason="Ignoring test coverage as it is a module file and separate tests are added for modules")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H\u0007J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006H\u0007J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006H\u0007J\u0016\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006H\u0007J\u0016\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0006H\u0007J\u0016\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006H\u0007J\u0016\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0006H\u0007J\u0016\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0006H\u0007J\u0016\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u0002030\u0006H\u0007J\u0016\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u0006H\u0007J\u0016\u00108\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u0006H\u0007J\u0016\u0010<\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0006H\u0007\u00a8\u0006@"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationModule;", "", "()V", "provideAutomaticInfraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationService;", "automaticInfraMigrationService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationServiceImpl;", "provideCapigDataBackupAndRestoreService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;", "capigDataBackupAndRestoreServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreServiceImpl;", "provideDataMigrationAuthService", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;", "dataMigrationAuthService", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "provideDataMigrationService", "Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;", "dataMigrationServiceImpl", "Lcom/facebook/business/capig/data/portability/CapigDataMigrationServiceImpl;", "provideDomainMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationService;", "domainMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationServiceImpl;", "provideHubDataBackupAndRestoreService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;", "hubDataBackupAndRestoreServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreServiceImpl;", "provideInfraMigrationBackupService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "infraMigrationBackupService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupServiceImpl;", "provideInfraMigrationCredentialService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialService;", "infraMigrationCredentialServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialServiceImpl;", "provideInfraMigrationJobDetailsService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;", "infraMigrationJobDetailsServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsServiceImpl;", "provideInfraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "infraMigrationServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationServiceImpl;", "provideInfraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "infraTenantPreMigrationServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationServiceImpl;", "providePartnerFeaturesMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/PartnerFeaturesMigrationService;", "partnerFeaturesMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/PartnerFeaturesMigrationServiceImpl;", "provideRemoteInstanceClientServiceProvider", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClientImpl;", "provideSmtpMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationService;", "smtpMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationServiceImpl;", "provideTenantDomainMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/TenantDomainMigrationService;", "tenantDomainMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/TenantDomainMigrationServiceImpl;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class InfraMigrationModule {
    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationService provideInfraMigrationService(@NotNull Provider<InfraMigrationServiceImpl> infraMigrationServiceImpl) {
        Intrinsics.checkNotNullParameter(infraMigrationServiceImpl, (String)"infraMigrationServiceImpl");
        Object object = infraMigrationServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (InfraMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationCredentialService provideInfraMigrationCredentialService(@NotNull Provider<InfraMigrationCredentialServiceImpl> infraMigrationCredentialServiceImpl) {
        Intrinsics.checkNotNullParameter(infraMigrationCredentialServiceImpl, (String)"infraMigrationCredentialServiceImpl");
        Object object = infraMigrationCredentialServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (InfraMigrationCredentialService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraTenantPreMigrationService provideInfraTenantPreMigrationService(@NotNull Provider<InfraTenantPreMigrationServiceImpl> infraTenantPreMigrationServiceImpl) {
        Intrinsics.checkNotNullParameter(infraTenantPreMigrationServiceImpl, (String)"infraTenantPreMigrationServiceImpl");
        Object object = infraTenantPreMigrationServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (InfraTenantPreMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationJobDetailsService provideInfraMigrationJobDetailsService(@NotNull Provider<InfraMigrationJobDetailsServiceImpl> infraMigrationJobDetailsServiceImpl) {
        Intrinsics.checkNotNullParameter(infraMigrationJobDetailsServiceImpl, (String)"infraMigrationJobDetailsServiceImpl");
        Object object = infraMigrationJobDetailsServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (InfraMigrationJobDetailsService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final CapigDataMigrationService provideDataMigrationService(@NotNull Provider<CapigDataMigrationServiceImpl> dataMigrationServiceImpl) {
        Intrinsics.checkNotNullParameter(dataMigrationServiceImpl, (String)"dataMigrationServiceImpl");
        Object object = dataMigrationServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CapigDataMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final CapigDataBackupAndRestoreService provideCapigDataBackupAndRestoreService(@NotNull Provider<CapigDataBackupAndRestoreServiceImpl> capigDataBackupAndRestoreServiceImpl) {
        Intrinsics.checkNotNullParameter(capigDataBackupAndRestoreServiceImpl, (String)"capigDataBackupAndRestoreServiceImpl");
        Object object = capigDataBackupAndRestoreServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CapigDataBackupAndRestoreService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final HubDataBackupAndRestoreService provideHubDataBackupAndRestoreService(@NotNull Provider<HubDataBackupAndRestoreServiceImpl> hubDataBackupAndRestoreServiceImpl) {
        Intrinsics.checkNotNullParameter(hubDataBackupAndRestoreServiceImpl, (String)"hubDataBackupAndRestoreServiceImpl");
        Object object = hubDataBackupAndRestoreServiceImpl.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (HubDataBackupAndRestoreService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationBackupService provideInfraMigrationBackupService(@NotNull Provider<InfraMigrationBackupServiceImpl> infraMigrationBackupService) {
        Intrinsics.checkNotNullParameter(infraMigrationBackupService, (String)"infraMigrationBackupService");
        Object object = infraMigrationBackupService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (InfraMigrationBackupService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final DataMigrationAuthService provideDataMigrationAuthService(@NotNull Provider<DataMigrationAuthManager> dataMigrationAuthService) {
        Intrinsics.checkNotNullParameter(dataMigrationAuthService, (String)"dataMigrationAuthService");
        Object object = dataMigrationAuthService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (DataMigrationAuthService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final AutomaticInfraMigrationService provideAutomaticInfraMigrationService(@NotNull Provider<AutomaticInfraMigrationServiceImpl> automaticInfraMigrationService) {
        Intrinsics.checkNotNullParameter(automaticInfraMigrationService, (String)"automaticInfraMigrationService");
        Object object = automaticInfraMigrationService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (AutomaticInfraMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final RemoteInstanceClient provideRemoteInstanceClientServiceProvider(@NotNull Provider<RemoteInstanceClientImpl> remoteInstanceClient) {
        Intrinsics.checkNotNullParameter(remoteInstanceClient, (String)"remoteInstanceClient");
        Object object = remoteInstanceClient.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (RemoteInstanceClient)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final SmtpMigrationService provideSmtpMigrationService(@NotNull Provider<SmtpMigrationServiceImpl> smtpMigrationService) {
        Intrinsics.checkNotNullParameter(smtpMigrationService, (String)"smtpMigrationService");
        Object object = smtpMigrationService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (SmtpMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final DomainMigrationService provideDomainMigrationService(@NotNull Provider<DomainMigrationServiceImpl> domainMigrationService) {
        Intrinsics.checkNotNullParameter(domainMigrationService, (String)"domainMigrationService");
        Object object = domainMigrationService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (DomainMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final TenantDomainMigrationService provideTenantDomainMigrationService(@NotNull Provider<TenantDomainMigrationServiceImpl> tenantDomainMigrationService) {
        Intrinsics.checkNotNullParameter(tenantDomainMigrationService, (String)"tenantDomainMigrationService");
        Object object = tenantDomainMigrationService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (TenantDomainMigrationService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final PartnerFeaturesMigrationService providePartnerFeaturesMigrationService(@NotNull Provider<PartnerFeaturesMigrationServiceImpl> partnerFeaturesMigrationService) {
        Intrinsics.checkNotNullParameter(partnerFeaturesMigrationService, (String)"partnerFeaturesMigrationService");
        Object object = partnerFeaturesMigrationService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (PartnerFeaturesMigrationService)object;
    }
}

