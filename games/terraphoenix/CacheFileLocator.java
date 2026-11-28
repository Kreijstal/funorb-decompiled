/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static int field_d;
    private static String field_a;
    private static String field_b;
    private static boolean field_c;
    private static Hashtable field_e;

    public static void initializeCachePath(byte param0, int param1, String param2) {
        Exception exception = null;
        int var3 = 0;
        Throwable decompiledCaughtException = null;
        field_d = param1;
        field_a = param2;
        try {
          field_b = System.getProperty("user.home");
          if (null != field_b) {
            field_b = field_b + "/";
          }
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        var3 = 9 % ((param0 - 7) / 47);
        field_c = true;
        if (null != field_b) {
          return;
        }
        field_b = "~/";
    }

    public static File resolveCacheFile(String param0, int param1) {
        int var2 = 124 / ((param1 - 66) / 59);
        return CacheFileLocator.resolveLauncherCacheFile(param0, field_a, false, field_d);
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static File resolveLauncherCacheFile(String param0, String param1, boolean param2, int param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param1, param0);
    }

    static {
        field_c = false;
        field_e = new Hashtable(16);
    }
}
