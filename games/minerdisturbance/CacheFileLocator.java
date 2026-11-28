/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static String field_d;
    private static boolean field_a;
    private static Hashtable field_c;
    private static int field_b;
    private static String field_e;

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static File resolveCacheFile(int param0, String param1) {
        if (param0 == 0) {
          return CacheFileLocator.resolveLauncherCacheFile(field_e, param1, false, field_b);
        }
        String var3 = (String) null;
        CacheFileLocator.resolveCacheFile(-100, (String) null);
        return CacheFileLocator.resolveLauncherCacheFile(field_e, param1, false, field_b);
    }

    public static File resolveLauncherCacheFile(String param0, String param1, boolean param2, int param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param0, param1);
    }

    public static void initializeCachePath(boolean param0, String param1, int param2) {
        Exception var3 = null;
        Throwable decompiledCaughtException = null;
        field_b = param2;
        field_e = param1;
        try {
          field_d = System.getProperty("user.home");
          if (null == field_d) {
            field_a = param0;
            if (null != field_d) {
              return;
            }
            field_d = "~/";
            return;
          }
          field_d = field_d + "/";
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (Exception) (Object) decompiledCaughtException;
          field_a = param0;
          if (null != field_d) {
            return;
          }
          field_d = "~/";
          return;
        }
        field_a = param0;
        if (null != field_d) {
          return;
        }
        field_d = "~/";
    }

    static {
        field_a = false;
        field_c = new Hashtable(16);
    }
}
