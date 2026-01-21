/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.SMTPMetricsProvider;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SMTPMetricsProvider_Factory
implements Factory<SMTPMetricsProvider> {
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;

    public SMTPMetricsProvider_Factory(Provider<SMTPEmailService> smtpEmailServiceProvider) {
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
    }

    public SMTPMetricsProvider get() {
        return SMTPMetricsProvider_Factory.newInstance((SMTPEmailService)this.smtpEmailServiceProvider.get());
    }

    public static SMTPMetricsProvider_Factory create(Provider<SMTPEmailService> smtpEmailServiceProvider) {
        return new SMTPMetricsProvider_Factory(smtpEmailServiceProvider);
    }

    public static SMTPMetricsProvider newInstance(SMTPEmailService smtpEmailService) {
        return new SMTPMetricsProvider(smtpEmailService);
    }
}

