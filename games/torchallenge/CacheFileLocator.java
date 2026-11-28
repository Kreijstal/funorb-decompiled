/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static boolean field_a;
    private static String field_d;
    private static int field_b;
    private static String field_e;
    private static Hashtable field_c;

    public static File resolveCacheFile(String param0, byte param1) {
        if (param1 != 40) {
          field_d = (String) null;
          return CacheFileLocator.resolveLauncherCacheFile(field_b, -29755, field_e, param0);
        }
        return CacheFileLocator.resolveLauncherCacheFile(field_b, -29755, field_e, param0);
    }

    public static File resolveLauncherCacheFile(int param0, int param1, String param2, String param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param2, param3);
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static void initializeCachePath(byte param0, int param1, String param2) {
        Exception var3 = null;
        Throwable decompiledCaughtException = null;
        field_b = param1;
        field_e = param2;
        try {
          field_d = System.getProperty("user.home");
          if (param0 > -87) {
            field_c = (Hashtable) null;
          }
          if (field_d != null) {
            field_d = field_d + "/";
            if (null != field_d) {
              field_a = true;
              return;
            }
            field_d = "~/";
            field_a = true;
            return;
          }
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (Exception) (Object) decompiledCaughtException;
        }
        if (null == field_d) {
          field_d = "~/";
        }
        field_a = true;
    }

    static {
        field_a = false;
        field_c = new Hashtable(16);
    }
}
