/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra.db;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u001f\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b\u00a2\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'\u00a8\u0006("}, d2={"Lcom/facebook/business/audience/infra/db/SqlDataType;", "", "sqlName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSqlName", "()Ljava/lang/String;", "toString", "withParams", "params", "", "", "([Ljava/lang/Object;)Ljava/lang/String;", "INT", "BIGINT", "SMALLINT", "TINYINT", "DECIMAL", "NUMERIC", "FLOAT", "DOUBLE", "REAL", "CHAR", "STRING", "VARCHAR", "TEXT", "CLOB", "DATE", "TIME", "TIMESTAMP", "DATETIME", "BOOLEAN", "BINARY", "VARBINARY", "BLOB", "UUID", "JSON", "ARRAY", "MAP", "STRUCT", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class SqlDataType
extends Enum<SqlDataType> {
    @NotNull
    private final String sqlName;
    public static final /* enum */ SqlDataType INT = new SqlDataType("INT");
    public static final /* enum */ SqlDataType BIGINT = new SqlDataType("BIGINT");
    public static final /* enum */ SqlDataType SMALLINT = new SqlDataType("SMALLINT");
    public static final /* enum */ SqlDataType TINYINT = new SqlDataType("TINYINT");
    public static final /* enum */ SqlDataType DECIMAL = new SqlDataType("DECIMAL");
    public static final /* enum */ SqlDataType NUMERIC = new SqlDataType("NUMERIC");
    public static final /* enum */ SqlDataType FLOAT = new SqlDataType("FLOAT");
    public static final /* enum */ SqlDataType DOUBLE = new SqlDataType("DOUBLE");
    public static final /* enum */ SqlDataType REAL = new SqlDataType("REAL");
    public static final /* enum */ SqlDataType CHAR = new SqlDataType("CHAR");
    public static final /* enum */ SqlDataType STRING = new SqlDataType("STRING");
    public static final /* enum */ SqlDataType VARCHAR = new SqlDataType("VARCHAR");
    public static final /* enum */ SqlDataType TEXT = new SqlDataType("TEXT");
    public static final /* enum */ SqlDataType CLOB = new SqlDataType("CLOB");
    public static final /* enum */ SqlDataType DATE = new SqlDataType("DATE");
    public static final /* enum */ SqlDataType TIME = new SqlDataType("TIME");
    public static final /* enum */ SqlDataType TIMESTAMP = new SqlDataType("TIMESTAMP");
    public static final /* enum */ SqlDataType DATETIME = new SqlDataType("DATETIME");
    public static final /* enum */ SqlDataType BOOLEAN = new SqlDataType("BOOLEAN");
    public static final /* enum */ SqlDataType BINARY = new SqlDataType("BINARY");
    public static final /* enum */ SqlDataType VARBINARY = new SqlDataType("VARBINARY");
    public static final /* enum */ SqlDataType BLOB = new SqlDataType("BLOB");
    public static final /* enum */ SqlDataType UUID = new SqlDataType("UUID");
    public static final /* enum */ SqlDataType JSON = new SqlDataType("JSON");
    public static final /* enum */ SqlDataType ARRAY = new SqlDataType("ARRAY");
    public static final /* enum */ SqlDataType MAP = new SqlDataType("MAP");
    public static final /* enum */ SqlDataType STRUCT = new SqlDataType("STRUCT");
    private static final /* synthetic */ SqlDataType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private SqlDataType(String sqlName) {
        this.sqlName = sqlName;
    }

    @NotNull
    public final String getSqlName() {
        return this.sqlName;
    }

    @NotNull
    public final String withParams(Object ... params) {
        Intrinsics.checkNotNullParameter((Object)params, (String)"params");
        return params.length == 0 ? this.sqlName : this.sqlName + "(" + ArraysKt.joinToString$default((Object[])params, (CharSequence)", ", null, null, (int)0, null, null, (int)62, null) + ")";
    }

    @NotNull
    public String toString() {
        return this.sqlName;
    }

    public static SqlDataType[] values() {
        return (SqlDataType[])$VALUES.clone();
    }

    public static SqlDataType valueOf(String value) {
        return Enum.valueOf(SqlDataType.class, value);
    }

    @NotNull
    public static EnumEntries<SqlDataType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = sqlDataTypeArray = new SqlDataType[]{SqlDataType.INT, SqlDataType.BIGINT, SqlDataType.SMALLINT, SqlDataType.TINYINT, SqlDataType.DECIMAL, SqlDataType.NUMERIC, SqlDataType.FLOAT, SqlDataType.DOUBLE, SqlDataType.REAL, SqlDataType.CHAR, SqlDataType.STRING, SqlDataType.VARCHAR, SqlDataType.TEXT, SqlDataType.CLOB, SqlDataType.DATE, SqlDataType.TIME, SqlDataType.TIMESTAMP, SqlDataType.DATETIME, SqlDataType.BOOLEAN, SqlDataType.BINARY, SqlDataType.VARBINARY, SqlDataType.BLOB, SqlDataType.UUID, SqlDataType.JSON, SqlDataType.ARRAY, SqlDataType.MAP, SqlDataType.STRUCT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

