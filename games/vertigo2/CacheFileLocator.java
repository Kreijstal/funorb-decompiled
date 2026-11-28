/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static String field_b;
    private static boolean field_c;
    private static Hashtable field_d;
    private static int field_a;
    private static String field_e;

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static File resolveCacheFile(String param0, int param1) {
        if (param1 >= -118) {
          field_d = (Hashtable) null;
          return CacheFileLocator.resolveLauncherCacheFile(0, field_a, param0, field_e);
        }
        return CacheFileLocator.resolveLauncherCacheFile(0, field_a, param0, field_e);
    }

    public static void initializeCachePath(byte param0, String param1, int param2) {
        Exception exception = null;
        Throwable decompiledCaughtException = null;
        if (param0 != -110) {
          return;
        }
        field_a = param2;
        field_e = param1;
        try {
          field_b = System.getProperty("user.home");
          if (field_b != null) {
            field_b = field_b + "/";
          }
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        field_c = true;
        if (field_b == null) {
          field_b = "~/";
        }
    }

    public static File resolveLauncherCacheFile(int param0, int param1, String param2, String param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param3, param2);
    }

    static {
        field_c = false;
        field_d = new Hashtable(16);
    }
}
