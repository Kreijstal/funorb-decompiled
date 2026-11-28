/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static boolean field_d;
    private static String field_c;
    private static String field_e;
    private static int field_a;
    private static Hashtable field_b;

    public static File resolveCacheFile(String param0, int param1) {
        if (param1 <= -77) {
          return CacheFileLocator.resolveLauncherCacheFile(field_c, 6234, param0, field_a);
        }
        String var3 = (String) null;
        CacheFileLocator.initializeCachePath(-79, (String) null, -22);
        return CacheFileLocator.resolveLauncherCacheFile(field_c, 6234, param0, field_a);
    }

    public static File resolveLauncherCacheFile(String param0, int param1, String param2, int param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param0, param2);
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static void initializeCachePath(int param0, String param1, int param2) {
        Exception var3 = null;
        String var4 = null;
        Throwable decompiledCaughtException = null;
        field_a = param2;
        field_c = param1;
        try {
          field_e = System.getProperty("user.home");
          if (field_e != null) {
            field_e = field_e + "/";
          }
          if (param0 >= -87) {
            var4 = (String) null;
            CacheFileLocator.initializeCachePath(-52, (String) null, -39);
            if (null != field_e) {
              field_d = true;
              return;
            }
            field_e = "~/";
            field_d = true;
            return;
          }
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (Exception) (Object) decompiledCaughtException;
        }
        if (null == field_e) {
          field_e = "~/";
        }
        field_d = true;
    }

    static {
        field_d = false;
        field_b = new Hashtable(16);
    }
}
