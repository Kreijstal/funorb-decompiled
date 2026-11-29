/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PlatformTaskDispatcher implements Runnable {
    static java.lang.reflect.Method field_j;
    private PlatformTask queueHead;
    private static volatile long field_s;
    private Object field_x;
    private boolean shutdownRequested;
    private static String field_h;
    RandomAccessCacheFile field_t;
    private DirectDrawFullscreenManager field_a;
    RandomAccessCacheFile field_n;
    static String field_i;
    RandomAccessCacheFile field_c;
    private static int field_f;
    RandomAccessCacheFile[] field_w;
    boolean privilegedTasksEnabled;
    private boolean microsoftJvm;
    private PlatformTask queueTail;
    private Win32CursorManager field_b;
    private Object field_e;
    private Thread workerThread;
    private static String field_r;
    static String field_v;
    java.awt.EventQueue field_p;
    private static String field_q;
    static String field_u;

    final PlatformTask requestFullscreenEnter(boolean param0, int param1, int param2, int param3, int param4) {
        if (!param0) {
          String var7 = (String) null;
          this.requestDeclaredField((Class) null, false, (String) null);
        }
        return this.enqueueTask((param1 << 16) + param2, 6, (Object) null, param3 + (param4 << 16), (byte) -116);
    }

    final PlatformTask requestUrlStream(int param0, java.net.URL param1) {
        if (param0 != 0) {
          field_i = (String) null;
        }
        return this.enqueueTask(0, 4, param1, 0, (byte) -101);
    }

    final boolean isFullscreenAvailable(byte param0) {
        if (param0 != 13) {
          this.shutdownRequested = false;
        }
        if (!this.privilegedTasksEnabled) {
          return false;
        }
        if (this.microsoftJvm) {
          return null != this.field_a ? true : false;
        }
        return this.field_x != null ? true : false;
    }

    final PlatformTask requestDeclaredMethod(Class[] param0, int param1, String param2, Class param3) {
        if (param1 != -30475) {
          String var6 = (String) null;
          this.requestDirectSocket((String) null, -80, 20);
        }
        return this.enqueueTask(0, 8, new Object[]{param3, param2, param0}, 0, (byte) -119);
    }

    final void shutdown(int param0) {
        try {
          int var2_int = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          InterruptedException var2_ref = null;
          IOException var2_ref2 = null;
          int var3_int = 0;
          IOException var3 = null;
          var2 = this;
          synchronized (var2) {
            this.shutdownRequested = true;
            this.notifyAll();
            var3_int = -46 % ((param0 + 47) / 50);
          }
          try {
            this.workerThread.join();
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (InterruptedException) (Object) decompiledCaughtException;
          }
          if (this.field_t != null) {
            try {
              this.field_t.close((byte) 92);
            } catch (java.io.IOException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
          if (null != this.field_n) {
            try {
              this.field_n.close((byte) 126);
            } catch (java.io.IOException decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
          if (this.field_w != null) {
            for (var2_int = 0; this.field_w.length > var2_int; var2_int++) {
              if (this.field_w[var2_int] != null) {
                try {
                  this.field_w[var2_int].close((byte) 127);
                } catch (java.io.IOException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var3 = (IOException) (Object) decompiledCaughtException;
                }
              }
            }
          }
          if (this.field_c != null) {
            try {
              this.field_c.close((byte) 94);
            } catch (java.io.IOException decompiledCaughtParameter4) {
              decompiledCaughtException = decompiledCaughtParameter4;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final PlatformTask requestThreadStart(byte param0, int param1, Runnable param2) {
        if (param0 > -51) {
          return (PlatformTask) null;
        }
        return this.enqueueTask(param1, 2, param2, 0, (byte) -123);
    }

    private final PlatformTask requestSocketConnection(boolean param0, String param1, int param2, byte param3) {
        if (param3 != -96) {
          return (PlatformTask) null;
        }
        return this.enqueueTask(param2, param0 ? 22 : 1, param1, 0, (byte) -128);
    }

    public final void run() {
        try {
          int var5 = 0;
          int stackIn_79_0 = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          int var2_int = 0;
          ThreadDeath var2_ref = null;
          Throwable var2_ref2 = null;
          InterruptedException var3 = null;
          ProxyAuthenticationRequiredException var3_ref = null;
          RandomAccessCacheFile var3_ref2 = null;
          int var3_int = 0;
          Exception var3_ref3 = null;
          int var4 = 0;
          String var4_ref_String = null;
          java.awt.datatransfer.Transferable var7 = null;
          PlatformTask var8 = null;
          Thread var9 = null;
          Object[] var10 = null;
          java.awt.datatransfer.Clipboard var11 = null;
          java.awt.Frame var12 = null;
          Object[] var13 = null;
          String var14 = null;
          java.awt.Component var15 = null;
          String var16 = null;
          java.awt.datatransfer.Clipboard var17 = null;
          Object[] var18 = null;
          while (true) {
            var2 = this;
            synchronized (var2) {
              boolean decompiledFrameCompleted0 = true;
              while (!this.shutdownRequested) {
                if (this.queueHead != null) {
                  var8 = this.queueHead;
                  this.queueHead = this.queueHead.next;
                  if (this.queueHead == null) {
                    this.queueTail = null;
                  }
                  decompiledFrameCompleted0 = false;
                  break;
                }
                try {
                  this.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var3 = (InterruptedException) (Object) decompiledCaughtException;
                }
              }
              if (decompiledFrameCompleted0) {
                return;
              }
            }
            try {
              {
                var2_int = var8.requestType;
                switch (var2_int) {
                  case 22:
                    if (field_s > ClientClock.correctedCurrentTimeMillis(-1)) {
                      throw new IOException();
                    }
                    try {
                      if (false) throw (ProxyAuthenticationRequiredException) null;
                      var8.result = UiWidget.createProxySocketConnector(true, var8.intArgument, (String) (var8.objectArgument)).openSocket(-2049);
                    } catch (ProxyAuthenticationRequiredException decompiledCaughtParameter1) {
                      decompiledCaughtException = decompiledCaughtParameter1;
                      var3_ref = (ProxyAuthenticationRequiredException) (Object) decompiledCaughtException;
                      var8.result = var3_ref.getMessage();
                      throw var3_ref;
                    }
                    break;
                  case 4:
                    if (ClientClock.correctedCurrentTimeMillis(-1) < field_s) {
                      throw new IOException();
                    }
                    var8.result = new DataInputStream(((java.net.URL) (var8.objectArgument)).openStream());
                    break;
                  case 9:
                    var18 = (Object[]) (var8.objectArgument);
                    if (this.privilegedTasksEnabled &&
                      null == ((Class) (var18[0])).getClassLoader()) {
                      throw new SecurityException();
                    }
                    var8.result = ((Class) (var18[0])).getDeclaredField((String) (var18[1]));
                    break;
                  case 19:
                    var7 = (java.awt.datatransfer.Transferable) (var8.objectArgument);
                    var17 = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                    var17.setContents(var7, (java.awt.datatransfer.ClipboardOwner) null);
                    break;
                  case 16:
                  default:
                    if (!this.privilegedTasksEnabled) {
                      throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception(""));
                    }
                    switch (var2_int) {
                      case 3:
                        if (ClientClock.correctedCurrentTimeMillis(-1) < field_s) {
                          throw new IOException();
                        }
                        var16 = (255 & var8.intArgument >> 24) + "." + (var8.intArgument >> 16 & 255) + "." + ((65334 & var8.intArgument) >> 8) + "." + (255 & var8.intArgument);
                        var8.result = java.net.InetAddress.getByName(var16).getHostName();
                        break;
                      case 21:
                        if (ClientClock.correctedCurrentTimeMillis(-1) < field_s) {
                          throw new IOException();
                        }
                        var8.result = java.net.InetAddress.getByName((String) (var8.objectArgument)).getAddress();
                        break;
                      case 7:
                        if (this.microsoftJvm) {
                          this.field_a.restoreDisplayMode((byte) -102, (java.awt.Frame) (var8.objectArgument));
                        } else {
                          Class.forName("AwtFullscreenDisplay").getMethod("exit", new Class[]{}).invoke(this.field_x, new Object[]{});
                        }
                        break;
                      case 12:
                        var3_ref2 = PlatformTaskDispatcher.openPreferencesFile(field_r, (String) (var8.objectArgument), field_f, (byte) 95);
                        var8.result = var3_ref2;
                        break;
                      case 16:
                      default:
                        if (this.privilegedTasksEnabled &&
                          var2_int == 14) {
                          var3_int = var8.intArgument;
                          var4 = var8.secondaryIntArgument;
                          if (!this.microsoftJvm) {
                            Class.forName("AwtCursorController").getDeclaredMethod("movemouse", new Class[]{Integer.TYPE, Integer.TYPE}).invoke(this.field_e, new Object[]{new Integer(var3_int), new Integer(var4)});
                          } else {
                            this.field_b.setCursorPosition(var4, var3_int, -85);
                          }
                          break;
                        }
                        if (this.privilegedTasksEnabled &&
                          var2_int == 15) {
                          stackIn_79_0 = (0 == var8.intArgument) ? 0 : 1;
                          var3_int = stackIn_79_0;
                          var15 = (java.awt.Component) (var8.objectArgument);
                          if (this.microsoftJvm) {
                            this.field_b.setCursorVisible(var3_int != 0, (byte) 84, var15);
                          } else {
                            Class.forName("AwtCursorController").getDeclaredMethod("showcursor", new Class[]{java.awt.Component.class, Boolean.TYPE}).invoke(this.field_e, new Object[]{var15, new Boolean(var3_int != 0)});
                          }
                          break;
                        }
                        if (!this.microsoftJvm &&
                          var2_int == 17) {
                          var13 = (Object[]) (var8.objectArgument);
                          Class.forName("AwtCursorController").getDeclaredMethod("setcustomcursor", new Class[]{java.awt.Component.class, int[].class, Integer.TYPE, Integer.TYPE, java.awt.Point.class}).invoke(this.field_e, new Object[]{var13[0], var13[1], new Integer(var8.intArgument), new Integer(var8.secondaryIntArgument), var13[2]});
                        } else {
                          if (var2_int != 16) {
                            throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception(""));
                          }
                          try {
                            if (!field_i.startsWith("win")) {
                              throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                            }
                            var14 = (String) (var8.objectArgument);
                            if (!var14.startsWith("http://") &&
                              !var14.startsWith("https://")) {
                              throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                            }
                            var4_ref_String = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
                            for (var5 = 0; var14.length() > var5; var5++) {
                              if (var4_ref_String.indexOf((int) var14.charAt(var5)) == -1) {
                                throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                              }
                            }
                            Runtime.getRuntime().exec("cmd /c start \"j\" \"" + var14 + "\"");
                            var8.result = null;
                          } catch (java.lang.Exception decompiledCaughtParameter2) {
                            decompiledCaughtException = decompiledCaughtParameter2;
                            var3_ref3 = (Exception) (Object) decompiledCaughtException;
                            var8.result = var3_ref3;
                            throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(var3_ref3);
                          }
                        }
                        break;
                      case 13:
                        var3_ref2 = PlatformTaskDispatcher.openPreferencesFile("", (String) (var8.objectArgument), field_f, (byte) 101);
                        var8.result = var3_ref2;
                        break;
                      case 6:
                        var12 = new java.awt.Frame("Jagex Full Screen");
                        var8.result = var12;
                        var12.setResizable(false);
                        if (this.microsoftJvm) {
                          this.field_a.enterFullscreen(var8.secondaryIntArgument & 65535, var8.intArgument >>> 16, var12, var8.intArgument & 65535, -4013, var8.secondaryIntArgument >> 16);
                        } else {
                          Class.forName("AwtFullscreenDisplay").getMethod("enter", new Class[]{java.awt.Frame.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}).invoke(this.field_x, new Object[]{var12, new Integer(var8.intArgument >>> 16), new Integer(var8.intArgument & 65535), new Integer(var8.secondaryIntArgument >> 16), new Integer(65535 & var8.secondaryIntArgument)});
                        }
                        break;
                      case 5:
                        if (!this.microsoftJvm) {
                          var8.result = Class.forName("AwtFullscreenDisplay").getMethod("listmodes", new Class[]{}).invoke(this.field_x, new Object[]{});
                        } else {
                          var8.result = this.field_a.listDisplayModes(3152);
                        }
                        break;
                    }
                    break;
                  case 18:
                    var11 = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                    var8.result = var11.getContents((Object) null);
                    break;
                  case 8:
                    var10 = (Object[]) (var8.objectArgument);
                    if (this.privilegedTasksEnabled &&
                      ((Class) (var10[0])).getClassLoader() == null) {
                      throw new SecurityException();
                    }
                    var8.result = ((Class) (var10[0])).getDeclaredMethod((String) (var10[1]), (Class[]) (var10[2]));
                    break;
                  case 2:
                    var9 = new Thread((Runnable) (var8.objectArgument));
                    var9.setDaemon(true);
                    var9.start();
                    var9.setPriority(var8.intArgument);
                    var8.result = var9;
                    break;
                  case 1:
                    if (field_s > ClientClock.correctedCurrentTimeMillis(-1)) {
                      throw new IOException();
                    }
                    var8.result = new java.net.Socket(java.net.InetAddress.getByName((String) (var8.objectArgument)), var8.intArgument);
                    break;
                }
              }
              var8.status = 1;
            } catch (java.lang.ThreadDeath decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              var2_ref = (ThreadDeath) (Object) decompiledCaughtException;
              throw var2_ref;
            } catch (java.lang.Throwable decompiledCaughtParameter4) {
              decompiledCaughtException = decompiledCaughtParameter4;
              var2_ref2 = decompiledCaughtException;
              var8.status = 2;
            }
            var2 = var8;
            synchronized (var2) {
              var8.notify();
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final PlatformTask enqueueTask(int param0, int param1, Object param2, int param3, byte param4) {
        PlatformTask var6 = null;
        Object var7 = null;
        Object var7_ref = null;
        PlatformTask stackIn_6_0 = null;
        Throwable decompiledCaughtException = null;
        var6 = new PlatformTask();
        var6.secondaryIntArgument = param3;
        var6.intArgument = param0;
        var6.requestType = param1;
        var6.objectArgument = param2;
        var7_ref = this;
        synchronized (var7_ref) {
          if (null != this.queueTail) {
            this.queueTail.next = var6;
            this.queueTail = var6;
          } else {
            this.queueHead = var6;
            this.queueTail = var6;
          }
          if (param4 > -99) {
            stackIn_6_0 = (PlatformTask) null;
            return stackIn_6_0;
          }
          this.notify();
        }
        return var6;
    }

    private final static RandomAccessCacheFile openPreferencesFile(String param0, String param1, int param2, byte param3) {
        try {
          int var6 = 0;
          RandomAccessCacheFile stackIn_15_0 = null;
          Throwable decompiledCaughtException = null;
          String var4 = null;
          String[] var5 = null;
          String var7 = null;
          RandomAccessCacheFile var8 = null;
          Exception var8_ref = null;
          if (param3 < 77) {
            return (RandomAccessCacheFile) null;
          }
          if (param2 != 33) {
            if (param2 != 34) {
              var4 = "jagex_" + param0 + "_preferences" + param1 + ".dat";
            } else {
              var4 = "jagex_" + param0 + "_preferences" + param1 + "_wip.dat";
            }
          } else {
            var4 = "jagex_" + param0 + "_preferences" + param1 + "_rc.dat";
          }
          var5 = new String[]{"c:/rscache/", "/rscache/", field_q, "c:/windows/", "c:/winnt/", "c:/", "/tmp/", ""};
          for (var6 = 0; var6 < var5.length; var6++) {
            var7 = var5[var6];
            if (!(var7.length() > 0) ||
              new File(var7).exists()) {
              try {
                var8 = new RandomAccessCacheFile(new File(var7, var4), "rw", 10000L);
                stackIn_15_0 = var8;
                return stackIn_15_0;
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var8_ref = (Exception) (Object) decompiledCaughtException;
              }
            }
          }
          return null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final PlatformTask requestDeclaredField(Class param0, boolean param1, String param2) {
        if (!param1) {
          this.run();
        }
        return this.enqueueTask(0, 9, new Object[]{param0, param2}, 0, (byte) -108);
    }

    final PlatformTask requestDirectSocket(String param0, int param1, int param2) {
        if (param2 >= -58) {
          field_q = (String) null;
        }
        return this.requestSocketConnection(false, param0, param1, (byte) -96);
    }

    final PlatformTask requestFullscreenExit(boolean param0, java.awt.Frame param1) {
        if (param0) {
          java.net.URL var4 = (java.net.URL) null;
          this.requestUrlStream(3, (java.net.URL) null);
        }
        return this.enqueueTask(0, 7, param1, 0, (byte) -110);
    }

    final PlatformTask requestDisplayModes(int param0) {
        int var2 = 13 / ((param0 + 26) / 60);
        return this.enqueueTask(0, 5, (Object) null, 0, (byte) -125);
    }

    PlatformTaskDispatcher(int param0, String param1, int param2, boolean param3) throws Exception {
        int var5_int = 0;
        Exception exception = null;
        Throwable throwable = null;
        boolean stackIn_3_1 = false;
        Throwable decompiledCaughtException = null;
        DirectDrawFullscreenManager var7 = null;
        this.field_n = null;
        this.microsoftJvm = false;
        this.queueTail = null;
        this.queueHead = null;
        this.field_c = null;
        this.field_t = null;
        this.shutdownRequested = false;
        this.privilegedTasksEnabled = false;
        field_f = param0;
        stackIn_3_1 = (param3);
        this.privilegedTasksEnabled = stackIn_3_1;
        field_r = param1;
        field_v = "1.1";
        field_u = "Unknown";
        try {
          field_u = System.getProperty("java.vendor");
          field_v = System.getProperty("java.version");
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        if (-1 != field_u.toLowerCase().indexOf("microsoft")) {
          this.microsoftJvm = true;
        }
        try {
          field_h = System.getProperty("os.name");
        } catch (java.lang.Exception decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          exception = (Exception) (Object) decompiledCaughtException;
          field_h = "Unknown";
        }
        field_i = field_h.toLowerCase();
        try {
          System.getProperty("os.arch").toLowerCase();
        } catch (java.lang.Exception decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        try {
          System.getProperty("os.version").toLowerCase();
        } catch (java.lang.Exception decompiledCaughtParameter3) {
          decompiledCaughtException = decompiledCaughtParameter3;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        try {
          field_q = System.getProperty("user.home");
          if (null != field_q) {
            field_q = field_q + "/";
          }
        } catch (java.lang.Exception decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        if (null == field_q) {
          field_q = "~/";
        }
        try {
          this.field_p = java.awt.Toolkit.getDefaultToolkit().getSystemEventQueue();
        } catch (java.lang.Throwable decompiledCaughtParameter5) {
          decompiledCaughtException = decompiledCaughtParameter5;
          throwable = decompiledCaughtException;
        }
        if (!this.microsoftJvm) {
          try {
            Class.forName("java.awt.Component").getDeclaredMethod("setFocusTraversalKeysEnabled", new Class[]{Boolean.TYPE});
          } catch (java.lang.Exception decompiledCaughtParameter6) {
            decompiledCaughtException = decompiledCaughtParameter6;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          try {
            field_j = Class.forName("java.awt.Container").getDeclaredMethod("setFocusCycleRoot", new Class[]{Boolean.TYPE});
          } catch (java.lang.Exception decompiledCaughtParameter7) {
            decompiledCaughtException = decompiledCaughtParameter7;
            exception = (Exception) (Object) decompiledCaughtException;
          }
        }
        CacheFileLocator.initializeCachePath((byte) 32, field_r, field_f);
        if (this.privilegedTasksEnabled) {
          this.field_c = new RandomAccessCacheFile(CacheFileLocator.resolveLauncherCacheFile(-31192, "random.dat", (String) null, field_f), "rw", 25L);
          this.field_t = new RandomAccessCacheFile(CacheFileLocator.resolveCacheFile(-3455, "main_file_cache.dat2"), "rw", 314572800L);
          this.field_n = new RandomAccessCacheFile(CacheFileLocator.resolveCacheFile(-3455, "main_file_cache.idx255"), "rw", 1048576L);
          this.field_w = new RandomAccessCacheFile[param2];
          for (var5_int = 0; param2 > var5_int; var5_int++) {
            this.field_w[var5_int] = new RandomAccessCacheFile(CacheFileLocator.resolveCacheFile(-3455, "main_file_cache.idx" + var5_int), "rw", 1048576L);
          }
          if (this.microsoftJvm) {
            try {
              Class.forName("MicrosoftDirectSoundBackend").newInstance();
            } catch (java.lang.Throwable decompiledCaughtParameter8) {
              decompiledCaughtException = decompiledCaughtParameter8;
              throwable = decompiledCaughtException;
            }
          }
          try {
            if (this.microsoftJvm) {
              var7 = new DirectDrawFullscreenManager();
              this.field_a = var7;
            } else {
              this.field_x = Class.forName("AwtFullscreenDisplay").newInstance();
            }
          } catch (java.lang.Throwable decompiledCaughtParameter9) {
            decompiledCaughtException = decompiledCaughtParameter9;
            throwable = decompiledCaughtException;
          }
          try {
            if (this.microsoftJvm) {
              this.field_b = new Win32CursorManager();
            } else {
              this.field_e = Class.forName("AwtCursorController").newInstance();
            }
          } catch (java.lang.Throwable decompiledCaughtParameter10) {
            decompiledCaughtException = decompiledCaughtParameter10;
            throwable = decompiledCaughtException;
          }
        }
        this.shutdownRequested = false;
        this.workerThread = new Thread((Runnable) (this));
        this.workerThread.setPriority(10);
        this.workerThread.setDaemon(true);
        this.workerThread.start();
    }

    static {
        field_s = 0L;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
