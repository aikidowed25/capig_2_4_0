/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  com.github.ajalt.clikt.core.ParameterHolder
 *  com.github.ajalt.clikt.parameters.groups.OptionGroup
 *  com.github.ajalt.clikt.parameters.options.OptionWithValues
 *  com.github.ajalt.clikt.parameters.options.OptionWithValuesKt
 *  com.github.ajalt.clikt.parameters.types.IntKt
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.properties.ReadOnlyProperty
 *  kotlin.reflect.KProperty
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.github.ajalt.clikt.core.ParameterHolder;
import com.github.ajalt.clikt.parameters.groups.OptionGroup;
import com.github.ajalt.clikt.parameters.options.OptionWithValues;
import com.github.ajalt.clikt.parameters.options.OptionWithValuesKt;
import com.github.ajalt.clikt.parameters.types.IntKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u001d\u001a\u00020\u001eR\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0012\u0010\u0006R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0015\u0010\u0006R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u0018\u0010\u0006R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001b\u0010\u0006\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions;", "Lcom/github/ajalt/clikt/parameters/groups/OptionGroup;", "()V", "jdbcDriverClass", "", "getJdbcDriverClass", "()Ljava/lang/String;", "jdbcDriverClass$delegate", "Lkotlin/properties/ReadOnlyProperty;", "jdbcDriverClassPl", "getJdbcDriverClassPl", "jdbcDriverClassPl$delegate", "jdbcMaxPoolSize", "", "getJdbcMaxPoolSize", "()Ljava/lang/Integer;", "jdbcMaxPoolSize$delegate", "jdbcPassword", "getJdbcPassword", "jdbcPassword$delegate", "jdbcUrl", "getJdbcUrl", "jdbcUrl$delegate", "jdbcUrlPl", "getJdbcUrlPl", "jdbcUrlPl$delegate", "jdbcUsername", "getJdbcUsername", "jdbcUsername$delegate", "toJdbcMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CliktJdbcOptions
extends OptionGroup {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ReadOnlyProperty jdbcUrl$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc url", null, (boolean)false, (String)"CAPIG_JDBC_URL", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[0]);
    @NotNull
    private final ReadOnlyProperty jdbcUrlPl$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc url pl", null, (boolean)false, (String)"PL_JDBC_URL", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[1]);
    @NotNull
    private final ReadOnlyProperty jdbcDriverClass$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc driver class", null, (boolean)false, (String)"CAPIG_JDBC_DRIVER_CLASS", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[2]);
    @NotNull
    private final ReadOnlyProperty jdbcDriverClassPl$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc driver class pl", null, (boolean)false, (String)"PL_JDBC_DRIVER_CLASS", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[3]);
    @NotNull
    private final ReadOnlyProperty jdbcUsername$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc username", null, (boolean)false, (String)"JDBC_USERNAME", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[4]);
    @NotNull
    private final ReadOnlyProperty jdbcPassword$delegate = OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc password", null, (boolean)false, (String)"JDBC_PASSWORD", null, null, null, (int)236, null).provideDelegate((ParameterHolder)this, $$delegatedProperties[5]);
    @NotNull
    private final ReadOnlyProperty jdbcMaxPoolSize$delegate = IntKt.int((OptionWithValues)OptionWithValuesKt.option$default((ParameterHolder)((ParameterHolder)this), (String[])new String[0], (String)"jdbc max pool size", null, (boolean)false, (String)"CAPIG_JDDB_MAX_POOL_SIZE", null, null, null, (int)236, null)).provideDelegate((ParameterHolder)this, $$delegatedProperties[6]);
    @NotNull
    public static final String JDBC_DRIVER_DEFAULT = "org.mariadb.jdbc.Driver";
    public static final int JDBC_MAX_POOL_SIZE_DEFAULT = 10;

    public CliktJdbcOptions() {
        super(null, null, 3, null);
    }

    private final String getJdbcUrl() {
        return (String)this.jdbcUrl$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final String getJdbcUrlPl() {
        return (String)this.jdbcUrlPl$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    private final String getJdbcDriverClass() {
        return (String)this.jdbcDriverClass$delegate.getValue((Object)this, $$delegatedProperties[2]);
    }

    private final String getJdbcDriverClassPl() {
        return (String)this.jdbcDriverClassPl$delegate.getValue((Object)this, $$delegatedProperties[3]);
    }

    private final String getJdbcUsername() {
        return (String)this.jdbcUsername$delegate.getValue((Object)this, $$delegatedProperties[4]);
    }

    private final String getJdbcPassword() {
        return (String)this.jdbcPassword$delegate.getValue((Object)this, $$delegatedProperties[5]);
    }

    private final Integer getJdbcMaxPoolSize() {
        return (Integer)this.jdbcMaxPoolSize$delegate.getValue((Object)this, $$delegatedProperties[6]);
    }

    @NotNull
    public final JdbcMetadata toJdbcMetadata() {
        String string;
        String string2 = this.getJdbcUrl();
        if (string2 == null) {
            string2 = this.getJdbcUrlPl();
        }
        if ((string = this.getJdbcDriverClass()) == null && (string = this.getJdbcDriverClassPl()) == null) {
            string = JDBC_DRIVER_DEFAULT;
        }
        Integer n = this.getJdbcMaxPoolSize();
        return new JdbcMetadata(string2, string, this.getJdbcUsername(), this.getJdbcPassword(), 0, n != null ? n : 10, 0, null, null, 464, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcUrl", "getJdbcUrl()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcUrlPl", "getJdbcUrlPl()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcDriverClass", "getJdbcDriverClass()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcDriverClassPl", "getJdbcDriverClassPl()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcUsername", "getJdbcUsername()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcPassword", "getJdbcPassword()Ljava/lang/String;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CliktJdbcOptions.class, "jdbcMaxPoolSize", "getJdbcMaxPoolSize()Ljava/lang/Integer;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/commons/config/CliktJdbcOptions$Companion;", "", "()V", "JDBC_DRIVER_DEFAULT", "", "JDBC_MAX_POOL_SIZE_DEFAULT", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

