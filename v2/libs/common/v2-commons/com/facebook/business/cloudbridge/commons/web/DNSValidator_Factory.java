/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 *  org.xbill.DNS.SimpleResolver
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;
import org.xbill.DNS.SimpleResolver;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DNSValidator_Factory
implements Factory<DNSValidator> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<SimpleResolver> simpleResolverProvider;

    public DNSValidator_Factory(Provider<Vertx> vertxProvider, Provider<SimpleResolver> simpleResolverProvider) {
        this.vertxProvider = vertxProvider;
        this.simpleResolverProvider = simpleResolverProvider;
    }

    public DNSValidator get() {
        return DNSValidator_Factory.newInstance((Vertx)this.vertxProvider.get(), (SimpleResolver)this.simpleResolverProvider.get());
    }

    public static DNSValidator_Factory create(Provider<Vertx> vertxProvider, Provider<SimpleResolver> simpleResolverProvider) {
        return new DNSValidator_Factory(vertxProvider, simpleResolverProvider);
    }

    public static DNSValidator newInstance(Vertx vertx, SimpleResolver simpleResolver) {
        return new DNSValidator(vertx, simpleResolver);
    }
}

