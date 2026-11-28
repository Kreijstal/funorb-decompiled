/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static Hashtable field_c;
    private static int field_d;
    private static boolean field_a;
    private static String field_b;
    private static String field_e;

    public static File resolveLauncherCacheFile(int param0, int param1, String param2, String param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param2, param3);
    }

    public static void initializeCachePath(boolean param0, String param1, int param2) {
        Exception var3 = null;
        Throwable decompiledCaughtException = null;
        field_b = param1;
        field_d = param2;
        try {
          field_e = System.getProperty("user.home");
          if (field_e == null) {
            field_a = param0;
            if (null == field_e) {
              field_e = "~/";
            }
            return;
          }
          field_e = field_e + "/";
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (Exception) (Object) decompiledCaughtException;
          field_a = param0;
          if (null == field_e) {
            field_e = "~/";
          }
          return;
        }
        field_a = param0;
        if (null == field_e) {
          field_e = "~/";
        }
    }

    public static File resolveCacheFile(int param0, String param1) {
        if (param0 != 0) {
          return (File) null;
        }
        return CacheFileLocator.resolveLauncherCacheFile(field_d, 1387, field_b, param1);
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    static {
        field_a = false;
        field_c = new Hashtable(16);
    }
}
