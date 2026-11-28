/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

public class CacheFileLocator {
    private static boolean field_b;
    private static Hashtable field_a;
    private static String field_e;
    private static int field_c;
    private static String field_d;

    public static File resolveLauncherCacheFile(String param0, int param1, byte param2, String param3) {
        return net.alterorb.launcher.Hook.cacheRedirect(param0, param3);
    }

    private CacheFileLocator() throws Throwable {
        throw new Error();
    }

    public static File resolveCacheFile(boolean param0, String param1) {
        if (!param0) {
          return CacheFileLocator.resolveLauncherCacheFile(field_d, field_c, (byte) 117, param1);
        }
        String var3 = (String) null;
        CacheFileLocator.initializeCachePath((String) null, -87, (byte) -32);
        return CacheFileLocator.resolveLauncherCacheFile(field_d, field_c, (byte) 117, param1);
    }

    public static void initializeCachePath(String param0, int param1, byte param2) {
        Exception var3 = null;
        String var4 = null;
        Throwable decompiledCaughtException = null;
        field_c = param1;
        field_d = param0;
        try {
          if (param2 < 28) {
            var4 = (String) null;
            CacheFileLocator.initializeCachePath((String) null, -40, (byte) 13);
          }
          field_e = System.getProperty("user.home");
          if (field_e == null) {
            if (field_e != null) {
              field_b = true;
              return;
            }
            field_e = "~/";
            field_b = true;
            return;
          }
          field_e = field_e + "/";
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (Exception) (Object) decompiledCaughtException;
          if (field_e != null) {
            field_b = true;
            return;
          }
          field_e = "~/";
          field_b = true;
          return;
        }
        if (field_e == null) {
          field_e = "~/";
        }
        field_b = true;
    }

    static {
        field_b = false;
        field_a = new Hashtable(16);
    }
}
