/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PlatformTaskDispatcher implements Runnable {
    private Thread workerThread;
    private Object field_v;
    static java.lang.reflect.Method field_o;
    private DirectDrawFullscreenManager field_l;
    private Win32CursorManager field_b;
    private static String field_s;
    RandomAccessCacheFile[] field_r;
    RandomAccessCacheFile field_i;
    private boolean shutdownRequested;
    private static String field_c;
    private static String field_e;
    private static volatile long field_f;
    RandomAccessCacheFile field_x;
    static String field_a;
    private PlatformTask queueHead;
    java.awt.EventQueue field_p;
    static String field_n;
    static String field_j;
    private Object field_u;
    RandomAccessCacheFile field_d;
    private boolean microsoftJvm;
    private PlatformTask queueTail;
    private static int field_h;
    boolean privilegedTasksEnabled;

    private final PlatformTask enqueueTask(int param0, int param1, int param2, Object param3, int param4) {
        PlatformTask var6 = null;
        Throwable decompiledCaughtException = null;
        Object var7 = null;
        var6 = new PlatformTask();
        var6.firstInt = param2;
        var6.argument = param3;
        var6.kind = param0;
        var6.secondInt = param1;
        var7 = this;
        synchronized (var7) {
          if (null != this.queueTail) {
            this.queueTail.next = var6;
            this.queueTail = var6;
          } else {
            this.queueHead = var6;
            this.queueTail = var6;
          }
          this.notify();
        }
        if (param4 != -27024) {
          field_n = (String) null;
        }
        return var6;
    }

    private final PlatformTask requestSocketConnection(int param0, byte param1, String param2, boolean param3) {
        int var5 = -33 % ((param1 + 33) / 34);
        return this.enqueueTask(param3 ? 22 : 1, 0, param0, param2, -27024);
    }

    final PlatformTask requestField(byte param0, String param1, Class param2) {
        if (param0 >= -121) {
          return (PlatformTask) null;
        }
        return this.enqueueTask(9, 0, 0, new Object[]{param2, param1}, -27024);
    }

    final boolean isFullscreenAvailable(byte param0) {
        if (param0 > -25) {
          this.field_b = (Win32CursorManager) null;
        }
        if (!this.privilegedTasksEnabled) {
          return false;
        }
        if (this.microsoftJvm) {
          return this.field_l != null ? true : false;
        }
        return this.field_v != null ? true : false;
    }

    final PlatformTask requestFullscreenExit(int param0, java.awt.Frame param1) {
        if (param0 != -3816) {
          java.net.URL var4 = (java.net.URL) null;
          this.requestUrl((java.net.URL) null, 122);
        }
        return this.enqueueTask(7, 0, 0, param1, -27024);
    }

    final PlatformTask requestUrl(java.net.URL param0, int param1) {
        if (param1 > -122) {
          field_f = 125L;
        }
        return this.enqueueTask(4, 0, 0, param0, -27024);
    }

    final PlatformTask requestThread(Runnable param0, boolean param1, int param2) {
        if (!param1) {
          this.queueTail = (PlatformTask) null;
        }
        return this.enqueueTask(2, 0, param2, param0, -27024);
    }

    public final void run() {
        try {
          int var5 = 0;
          int stackIn_68_0 = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          int var2_int = 0;
          ThreadDeath var2_ref = null;
          Throwable var2_ref2 = null;
          InterruptedException var3 = null;
          RandomAccessCacheFile var3_ref = null;
          int var3_int = 0;
          Exception var3_ref2 = null;
          ProxyAuthenticationRequiredException var3_ref3 = null;
          int var4 = 0;
          String var4_ref_String = null;
          java.awt.datatransfer.Transferable var7 = null;
          PlatformTask var8 = null;
          String var9 = null;
          java.awt.Component var10 = null;
          String var11 = null;
          Object[] var12 = null;
          java.awt.Frame var13 = null;
          java.awt.datatransfer.Clipboard var14 = null;
          java.awt.datatransfer.Clipboard var15 = null;
          Object[] var16 = null;
          Object[] var17 = null;
          Thread var18 = null;
          while (true) {
            var2 = this;
            synchronized (var2) {
              boolean decompiledFrameCompleted0 = true;
              while (!this.shutdownRequested) {
                if (null != this.queueHead) {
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
                var2_int = var8.kind;
                switch (var2_int) {
                  case 2:
                    var18 = new Thread((Runnable) (var8.argument));
                    var18.setDaemon(true);
                    var18.start();
                    var18.setPriority(var8.firstInt);
                    var8.result = var18;
                    break;
                  case 8:
                    var17 = (Object[]) (var8.argument);
                    if (this.privilegedTasksEnabled &&
                      null == ((Class) (var17[0])).getClassLoader()) {
                      throw new SecurityException();
                    }
                    var8.result = ((Class) (var17[0])).getDeclaredMethod((String) (var17[1]), (Class[]) (var17[2]));
                    break;
                  case 9:
                    var16 = (Object[]) (var8.argument);
                    if (this.privilegedTasksEnabled &&
                      null == ((Class) (var16[0])).getClassLoader()) {
                      throw new SecurityException();
                    }
                    var8.result = ((Class) (var16[0])).getDeclaredField((String) (var16[1]));
                    break;
                  case 18:
                    var15 = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                    var8.result = var15.getContents((Object) null);
                    break;
                  case 19:
                    var7 = (java.awt.datatransfer.Transferable) (var8.argument);
                    var14 = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                    var14.setContents(var7, (java.awt.datatransfer.ClipboardOwner) null);
                    break;
                  case 16:
                  default:
                    if (!this.privilegedTasksEnabled) {
                      throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception(""));
                    }
                    switch (var2_int) {
                      case 6:
                        var13 = new java.awt.Frame("Jagex Full Screen");
                        var8.result = var13;
                        var13.setResizable(false);
                        if (this.microsoftJvm) {
                          this.field_l.enterFullscreen(65535 & var8.secondInt, var8.secondInt >> 16, -16, var8.firstInt >>> 16, 65535 & var8.firstInt, var13);
                        } else {
                          Class.forName("AwtFullscreenDisplay").getMethod("enter", new Class[]{java.awt.Frame.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}).invoke(this.field_v, new Object[]{var13, new Integer(var8.firstInt >>> 16), new Integer(65535 & var8.firstInt), new Integer(var8.secondInt >> 16), new Integer(var8.secondInt & 65535)});
                        }
                        break;
                      case 12:
                        var3_ref = PlatformTaskDispatcher.openPreferencesFile((String) (var8.argument), field_c, field_h, (byte) 106);
                        var8.result = var3_ref;
                        break;
                      case 16:
                      default:
                        if (this.privilegedTasksEnabled &&
                          var2_int == 14) {
                          var3_int = var8.firstInt;
                          var4 = var8.secondInt;
                          if (this.microsoftJvm) {
                            this.field_b.setCursorPosition(var3_int, -86, var4);
                          } else {
                            Class.forName("AwtCursorController").getDeclaredMethod("movemouse", new Class[]{Integer.TYPE, Integer.TYPE}).invoke(this.field_u, new Object[]{new Integer(var3_int), new Integer(var4)});
                          }
                          break;
                        }
                        if (this.privilegedTasksEnabled &&
                          var2_int == 15) {
                          stackIn_68_0 = (var8.firstInt == 0) ? 0 : 1;
                          var3_int = stackIn_68_0;
                          var10 = (java.awt.Component) (var8.argument);
                          if (!this.microsoftJvm) {
                            Class.forName("AwtCursorController").getDeclaredMethod("showcursor", new Class[]{java.awt.Component.class, Boolean.TYPE}).invoke(this.field_u, new Object[]{var10, new Boolean(var3_int != 0)});
                          } else {
                            this.field_b.setCursorVisible(var10, var3_int != 0, 0);
                          }
                          break;
                        }
                        if (!this.microsoftJvm &&
                          var2_int == 17) {
                          var12 = (Object[]) (var8.argument);
                          Class.forName("AwtCursorController").getDeclaredMethod("setcustomcursor", new Class[]{java.awt.Component.class, int[].class, Integer.TYPE, Integer.TYPE, java.awt.Point.class}).invoke(this.field_u, new Object[]{var12[0], var12[1], new Integer(var8.firstInt), new Integer(var8.secondInt), var12[2]});
                        } else {
                          if (var2_int != 16) {
                            throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception(""));
                          }
                          try {
                            if (!field_a.startsWith("win")) {
                              throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                            }
                            var11 = (String) (var8.argument);
                            if (!var11.startsWith("http://") &&
                              !var11.startsWith("https://")) {
                              throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                            }
                            var4_ref_String = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
                            for (var5 = 0; var5 < var11.length(); var5++) {
                              if (var4_ref_String.indexOf((int) var11.charAt(var5)) == -1) {
                                throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                              }
                            }
                            Runtime.getRuntime().exec("cmd /c start \"j\" \"" + var11 + "\"");
                            var8.result = null;
                          } catch (java.lang.Exception decompiledCaughtParameter1) {
                            decompiledCaughtException = decompiledCaughtParameter1;
                            var3_ref2 = (Exception) (Object) decompiledCaughtException;
                            var8.result = var3_ref2;
                            throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(var3_ref2);
                          }
                        }
                        break;
                      case 13:
                        var3_ref = PlatformTaskDispatcher.openPreferencesFile((String) (var8.argument), "", field_h, (byte) -97);
                        var8.result = var3_ref;
                        break;
                      case 7:
                        if (this.microsoftJvm) {
                          this.field_l.restoreDisplayMode(false, (java.awt.Frame) (var8.argument));
                        } else {
                          Class.forName("AwtFullscreenDisplay").getMethod("exit", new Class[]{}).invoke(this.field_v, new Object[]{});
                        }
                        break;
                      case 5:
                        if (this.microsoftJvm) {
                          var8.result = this.field_l.listDisplayModes(-27469);
                        } else {
                          var8.result = Class.forName("AwtFullscreenDisplay").getMethod("listmodes", new Class[]{}).invoke(this.field_v, new Object[]{});
                        }
                        break;
                      case 21:
                        if (field_f > ClientTimingAndPlayback.correctedCurrentTimeMillis(256)) {
                          throw new IOException();
                        }
                        var8.result = java.net.InetAddress.getByName((String) (var8.argument)).getAddress();
                        break;
                      case 3:
                        if (field_f > ClientTimingAndPlayback.correctedCurrentTimeMillis(256)) {
                          throw new IOException();
                        }
                        var9 = (255 & var8.firstInt >> 24) + "." + ((var8.firstInt & 16725364) >> 16) + "." + ((var8.firstInt & 65373) >> 8) + "." + (var8.firstInt & 255);
                        var8.result = java.net.InetAddress.getByName(var9).getHostName();
                        break;
                    }
                    break;
                  case 4:
                    if (ClientTimingAndPlayback.correctedCurrentTimeMillis(256) < field_f) {
                      throw new IOException();
                    }
                    var8.result = new DataInputStream(((java.net.URL) (var8.argument)).openStream());
                    break;
                  case 22:
                    if (field_f > ClientTimingAndPlayback.correctedCurrentTimeMillis(256)) {
                      throw new IOException();
                    }
                    try {
                      if (false) throw (ProxyAuthenticationRequiredException) null;
                      var8.result = MusicPatchPcmStream.createProxySocketConnector(var8.firstInt, (String) (var8.argument), -111).openSocket((byte) 112);
                    } catch (ProxyAuthenticationRequiredException decompiledCaughtParameter2) {
                      decompiledCaughtException = decompiledCaughtParameter2;
                      var3_ref3 = (ProxyAuthenticationRequiredException) (Object) decompiledCaughtException;
                      var8.result = var3_ref3.getMessage();
                      throw var3_ref3;
                    }
                    break;
                  case 1:
                    if (field_f > ClientTimingAndPlayback.correctedCurrentTimeMillis(256)) {
                      throw new IOException();
                    }
                    var8.result = new java.net.Socket(java.net.InetAddress.getByName((String) (var8.argument)), var8.firstInt);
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

    final PlatformTask requestMethod(String param0, byte param1, Class[] param2, Class param3) {
        if (param1 <= 40) {
          return (PlatformTask) null;
        }
        return this.enqueueTask(8, 0, 0, new Object[]{param3, param0, param2}, -27024);
    }

    final PlatformTask requestFullscreenEnter(int param0, int param1, int param2, int param3, int param4) {
        if (param4 != -2) {
          field_h = 19;
        }
        return this.enqueueTask(6, param3 + (param2 << 16), (param0 << 16) + param1, (Object) null, -27024);
    }

    private final static RandomAccessCacheFile openPreferencesFile(String param0, String param1, int param2, byte param3) {
        try {
          int var7 = 0;
          RandomAccessCacheFile stackIn_13_0 = null;
          Throwable decompiledCaughtException = null;
          String var4 = null;
          int var5 = 0;
          String[] var6 = null;
          String var8 = null;
          RandomAccessCacheFile var9 = null;
          Exception var9_ref = null;
          var5 = -67 / ((param3 + 38) / 58);
          if (param2 == 33) {
            var4 = "jagex_" + param1 + "_preferences" + param0 + "_rc.dat";
          } else {
            if (param2 != 34) {
              var4 = "jagex_" + param1 + "_preferences" + param0 + ".dat";
            } else {
              var4 = "jagex_" + param1 + "_preferences" + param0 + "_wip.dat";
            }
          }
          var6 = new String[]{"c:/rscache/", "/rscache/", field_s, "c:/windows/", "c:/winnt/", "c:/", "/tmp/", ""};
          for (var7 = 0; var7 < var6.length; var7++) {
            var8 = var6[var7];
            if (!(var8.length() > 0) ||
              new File(var8).exists()) {
              try {
                var9 = new RandomAccessCacheFile(new File(var8, var4), "rw", 10000L);
                stackIn_13_0 = var9;
                return stackIn_13_0;
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var9_ref = (Exception) (Object) decompiledCaughtException;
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

    final void shutdown(boolean param0) {
        try {
          int var2_int = 0;
          boolean stackIn_4_1 = false;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          InterruptedException var2_ref = null;
          IOException var2_ref2 = null;
          IOException var3 = null;
          var2 = this;
          synchronized (var2) {
            stackIn_4_1 = (param0);
            this.shutdownRequested = stackIn_4_1;
            this.notifyAll();
          }
          try {
            this.workerThread.join();
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (InterruptedException) (Object) decompiledCaughtException;
          }
          if (null != this.field_x) {
            try {
              this.field_x.close((byte) 47);
            } catch (java.io.IOException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
          if (null != this.field_i) {
            try {
              this.field_i.close((byte) 47);
            } catch (java.io.IOException decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
          if (this.field_r != null) {
            for (var2_int = 0; var2_int < this.field_r.length; var2_int++) {
              if (this.field_r[var2_int] != null) {
                try {
                  this.field_r[var2_int].close((byte) 47);
                } catch (java.io.IOException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var3 = (IOException) (Object) decompiledCaughtException;
                }
              }
            }
          }
          if (null != this.field_d) {
            try {
              this.field_d.close((byte) 47);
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

    final PlatformTask requestSocket(int param0, String param1, int param2) {
        if (param2 != 431890200) {
          return (PlatformTask) null;
        }
        return this.requestSocketConnection(param0, (byte) 118, param1, false);
    }

    final PlatformTask requestDisplayModes(int param0) {
        if (param0 != 5) {
          this.microsoftJvm = true;
        }
        return this.enqueueTask(5, 0, 0, (Object) null, -27024);
    }

    PlatformTaskDispatcher(int param0, String param1, int param2, boolean param3) throws Exception {
        int var5_int = 0;
        Exception exception = null;
        Throwable throwable = null;
        boolean stackIn_3_1 = false;
        Throwable decompiledCaughtException = null;
        DirectDrawFullscreenManager var6 = null;
        this.field_x = null;
        this.field_i = null;
        this.field_d = null;
        this.shutdownRequested = false;
        this.microsoftJvm = false;
        this.queueTail = null;
        this.queueHead = null;
        this.privilegedTasksEnabled = false;
        stackIn_3_1 = (param3);
        this.privilegedTasksEnabled = stackIn_3_1;
        field_j = "Unknown";
        field_c = param1;
        field_n = "1.1";
        field_h = param0;
        try {
          field_j = System.getProperty("java.vendor");
          field_n = System.getProperty("java.version");
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        if (field_j.toLowerCase().indexOf("microsoft") != -1) {
          this.microsoftJvm = true;
        }
        try {
          field_e = System.getProperty("os.name");
        } catch (java.lang.Exception decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          exception = (Exception) (Object) decompiledCaughtException;
          field_e = "Unknown";
        }
        field_a = field_e.toLowerCase();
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
          field_s = System.getProperty("user.home");
          if (field_s != null) {
            field_s = field_s + "/";
          }
        } catch (java.lang.Exception decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        if (field_s == null) {
          field_s = "~/";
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
            field_o = Class.forName("java.awt.Container").getDeclaredMethod("setFocusCycleRoot", new Class[]{Boolean.TYPE});
          } catch (java.lang.Exception decompiledCaughtParameter7) {
            decompiledCaughtException = decompiledCaughtParameter7;
            exception = (Exception) (Object) decompiledCaughtException;
          }
        }
        CacheFileLocator.initializeCachePath((byte) -117, field_h, field_c);
        if (this.privilegedTasksEnabled) {
          this.field_d = new RandomAccessCacheFile(CacheFileLocator.resolveLauncherCacheFile(field_h, -29755, (String) null, "random.dat"), "rw", 25L);
          this.field_x = new RandomAccessCacheFile(CacheFileLocator.resolveCacheFile("main_file_cache.dat2", (byte) 40), "rw", 314572800L);
          this.field_i = new RandomAccessCacheFile(CacheFileLocator.resolveCacheFile("main_file_cache.idx255", (byte) 40), "rw", 1048576L);
          this.field_r = new RandomAccessCacheFile[param2];
          for (var5_int = 0; param2 > var5_int; var5_int++) {
            this.field_r[var5_int] = new RandomAccessCacheFile(CacheFileLocator.resolveCacheFile("main_file_cache.idx" + var5_int, (byte) 40), "rw", 1048576L);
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
              var6 = new DirectDrawFullscreenManager();
              this.field_l = var6;
            } else {
              this.field_v = Class.forName("AwtFullscreenDisplay").newInstance();
            }
          } catch (java.lang.Throwable decompiledCaughtParameter9) {
            decompiledCaughtException = decompiledCaughtParameter9;
            throwable = decompiledCaughtException;
          }
          try {
            if (!this.microsoftJvm) {
              this.field_u = Class.forName("AwtCursorController").newInstance();
            } else {
              this.field_b = new Win32CursorManager();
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
        field_f = 0L;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
