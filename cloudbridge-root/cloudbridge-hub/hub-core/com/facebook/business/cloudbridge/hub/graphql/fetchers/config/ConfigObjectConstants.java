/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantValue
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfigDevOverride
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmClassMappingKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.config.access.tenant.TenantValue;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfig;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.StorageComponentFeatureConfigDevOverride;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0005J'\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u0002H\u000e\u0018\u00010\u0006\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0005H\u0082\bR\"\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigObjectConstants;", "", "()V", "EXTRA_CONFIG_NAME_MAP", "", "", "Lkotlin/reflect/KClass;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "EXTRA_CONFIG_NAME_WITH_TENANT_MAP", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantSpecificConfigObject;", "getConfigClass", "key", "getTenantConfigClass", "tryLoadClass", "T", "name", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConfigObjectConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigObjectConstants.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigObjectConstants\n*L\n1#1,56:1\n44#1,9:57\n44#1,9:66\n44#1,9:75\n44#1,9:84\n44#1,9:93\n44#1,9:102\n*S KotlinDebug\n*F\n+ 1 ConfigObjectConstants.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigObjectConstants\n*L\n29#1:57,9\n30#1:66,9\n31#1:75,9\n36#1:84,9\n37#1:93,9\n38#1:102,9\n*E\n"})
public final class ConfigObjectConstants {
    @NotNull
    public static final ConfigObjectConstants INSTANCE = new ConfigObjectConstants();
    @NotNull
    private static final Map<String, KClass<? extends ConfigObject>> EXTRA_CONFIG_NAME_MAP;
    @NotNull
    private static final Map<String, KClass<? extends TenantSpecificConfigObject>> EXTRA_CONFIG_NAME_WITH_TENANT_MAP;

    private ConfigObjectConstants() {
    }

    @Nullable
    public final KClass<? extends ConfigObject> getConfigClass(@NotNull String key) {
        KClass<? extends ConfigObject> kClass;
        KClass<? extends ConfigObject> kClass2;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        ConfigObjectConstants this_$iv = this;
        boolean $i$f$tryLoadClass2 = false;
        try {
            Class<?> klass$iv = Class.forName(key);
            if (ConfigObject.class.isAssignableFrom(klass$iv)) {
                Intrinsics.checkNotNull(klass$iv);
                KClass<? extends ConfigObject> kClass3 = JvmClassMappingKt.getKotlinClass(klass$iv);
                kClass2 = kClass3;
                Intrinsics.checkNotNull((Object)kClass3, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
            } else {
                kClass2 = null;
            }
        }
        catch (ClassNotFoundException e$iv) {
            kClass2 = kClass = null;
        }
        if (kClass2 == null) {
            KClass<? extends ConfigObject> kClass4;
            ConfigObjectConstants $i$f$tryLoadClass2 = this;
            Object name$iv = "com.facebook.business.cloudbridge.storage.config.dataobjects." + key;
            boolean $i$f$tryLoadClass3 = false;
            try {
                Class<?> klass$iv = Class.forName((String)name$iv);
                if (ConfigObject.class.isAssignableFrom(klass$iv)) {
                    Intrinsics.checkNotNull(klass$iv);
                    KClass<? extends ConfigObject> kClass5 = JvmClassMappingKt.getKotlinClass(klass$iv);
                    kClass4 = kClass5;
                    Intrinsics.checkNotNull((Object)kClass5, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
                } else {
                    kClass4 = null;
                }
            }
            catch (ClassNotFoundException e$iv) {
                kClass4 = kClass = null;
            }
            if (kClass4 == null) {
                KClass<? extends ConfigObject> kClass6;
                name$iv = this;
                String name$iv2 = "com.facebook.business.cloudbridge.storage.config.dataobjects." + key + "Config";
                boolean $i$f$tryLoadClass4 = false;
                try {
                    Class<?> klass$iv = Class.forName(name$iv2);
                    if (ConfigObject.class.isAssignableFrom(klass$iv)) {
                        Intrinsics.checkNotNull(klass$iv);
                        KClass<? extends ConfigObject> kClass7 = JvmClassMappingKt.getKotlinClass(klass$iv);
                        kClass6 = kClass7;
                        Intrinsics.checkNotNull((Object)kClass7, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
                    } else {
                        kClass6 = null;
                    }
                }
                catch (ClassNotFoundException e$iv) {
                    kClass6 = kClass = null;
                }
                if (kClass6 == null) {
                    kClass = EXTRA_CONFIG_NAME_MAP.get(key);
                }
            }
        }
        return kClass;
    }

    @Nullable
    public final KClass<? extends TenantSpecificConfigObject> getTenantConfigClass(@NotNull String key) {
        KClass<? extends TenantSpecificConfigObject> kClass;
        KClass<? extends TenantSpecificConfigObject> kClass2;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        ConfigObjectConstants this_$iv = this;
        boolean $i$f$tryLoadClass2 = false;
        try {
            Class<?> klass$iv = Class.forName(key);
            if (TenantSpecificConfigObject.class.isAssignableFrom(klass$iv)) {
                Intrinsics.checkNotNull(klass$iv);
                KClass<? extends TenantSpecificConfigObject> kClass3 = JvmClassMappingKt.getKotlinClass(klass$iv);
                kClass2 = kClass3;
                Intrinsics.checkNotNull((Object)kClass3, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
            } else {
                kClass2 = null;
            }
        }
        catch (ClassNotFoundException e$iv) {
            kClass2 = kClass = null;
        }
        if (kClass2 == null) {
            KClass<? extends TenantSpecificConfigObject> kClass4;
            ConfigObjectConstants $i$f$tryLoadClass2 = this;
            Object name$iv = "com.facebook.business.cloudbridge.storage.config.dataobjects." + key;
            boolean $i$f$tryLoadClass3 = false;
            try {
                Class<?> klass$iv = Class.forName((String)name$iv);
                if (TenantSpecificConfigObject.class.isAssignableFrom(klass$iv)) {
                    Intrinsics.checkNotNull(klass$iv);
                    KClass<? extends TenantSpecificConfigObject> kClass5 = JvmClassMappingKt.getKotlinClass(klass$iv);
                    kClass4 = kClass5;
                    Intrinsics.checkNotNull((Object)kClass5, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
                } else {
                    kClass4 = null;
                }
            }
            catch (ClassNotFoundException e$iv) {
                kClass4 = kClass = null;
            }
            if (kClass4 == null) {
                KClass<? extends TenantSpecificConfigObject> kClass6;
                name$iv = this;
                String name$iv2 = "com.facebook.business.cloudbridge.storage.config.dataobjects." + key + "Config";
                boolean $i$f$tryLoadClass4 = false;
                try {
                    Class<?> klass$iv = Class.forName(name$iv2);
                    if (TenantSpecificConfigObject.class.isAssignableFrom(klass$iv)) {
                        Intrinsics.checkNotNull(klass$iv);
                        KClass<? extends TenantSpecificConfigObject> kClass7 = JvmClassMappingKt.getKotlinClass(klass$iv);
                        kClass6 = kClass7;
                        Intrinsics.checkNotNull((Object)kClass7, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
                    } else {
                        kClass6 = null;
                    }
                }
                catch (ClassNotFoundException e$iv) {
                    kClass6 = kClass = null;
                }
                if (kClass6 == null) {
                    kClass = EXTRA_CONFIG_NAME_WITH_TENANT_MAP.get(key);
                }
            }
        }
        return kClass;
    }

    private final /* synthetic */ <T> KClass<? extends T> tryLoadClass(String name) {
        boolean $i$f$tryLoadClass = false;
        try {
            KClass kClass;
            Class<?> klass = Class.forName(name);
            Intrinsics.reifiedOperationMarker((int)4, (String)"T");
            if (Object.class.isAssignableFrom(klass)) {
                Intrinsics.checkNotNull(klass);
                KClass kClass2 = JvmClassMappingKt.getKotlinClass(klass);
                Intrinsics.checkNotNull((Object)kClass2, (String)"null cannot be cast to non-null type kotlin.reflect.KClass<out T of com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigObjectConstants.tryLoadClass>");
                kClass = kClass2;
            } else {
                kClass = null;
            }
            return kClass;
        }
        catch (ClassNotFoundException e) {
            return null;
        }
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"StorageComponentFeatureDevOverride", (Object)Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfigDevOverride.class)), TuplesKt.to((Object)"StorageComponentFeatureConfigDevOverride", (Object)Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfigDevOverride.class)), TuplesKt.to((Object)"StorageComponentFeature", (Object)Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfig.class)), TuplesKt.to((Object)"StorageComponentFeatureConfig", (Object)Reflection.getOrCreateKotlinClass(StorageComponentFeatureConfig.class))};
        EXTRA_CONFIG_NAME_MAP = MapsKt.mapOf((Pair[])pairArray);
        EXTRA_CONFIG_NAME_WITH_TENANT_MAP = MapsKt.mapOf((Pair)TuplesKt.to((Object)"TenantValue", (Object)Reflection.getOrCreateKotlinClass(TenantValue.class)));
    }
}

