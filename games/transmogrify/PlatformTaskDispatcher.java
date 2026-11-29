/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PlatformTaskDispatcher implements Runnable {
    private Thread workerThread;
    static String field_c;
    static String field_k;
    static java.lang.reflect.Method field_x;
    private boolean shutdownRequested;
    private static String field_u;
    java.awt.EventQueue field_m;
    private PlatformTask queueHead;
    private Win32CursorManager field_o;
    private Object field_t;
    private static int field_g;
    private static String field_n;
    private DirectDrawFullscreenController field_q;
    private static volatile long field_a;
    boolean privilegedTasksEnabled;
    static String field_w;
    BoundedRandomAccessFile field_h;
    BoundedRandomAccessFile field_v;
    BoundedRandomAccessFile field_b;
    BoundedRandomAccessFile[] field_s;
    private static String field_f;
    private Object field_d;
    private PlatformTask queueTail;
    private boolean microsoftJvm;

    final boolean isFullscreenAvailable(int param0) {
        if (!this.privilegedTasksEnabled) {
          return false;
        }
        if (param0 != 5) {
          return false;
        }
        if (this.microsoftJvm) {
          return null != this.field_q ? true : false;
        }
        return null != this.field_d ? true : false;
    }

    final void shutdown(byte param0) {
        try {
          int var2_int = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          InterruptedException var2_ref = null;
          IOException var2_ref2 = null;
          IOException var3 = null;
          var2 = this;
          synchronized (var2) {
            this.shutdownRequested = true;
            this.notifyAll();
          }
          try {
            if (param0 > -15) {
              this.requestFullscreenEnter(-108, -85, -43, -56, -118);
            }
            this.workerThread.join();
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (InterruptedException) (Object) decompiledCaughtException;
          }
          if (this.field_b != null) {
            try {
              this.field_b.close(false);
            } catch (java.io.IOException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
          if (null != this.field_h) {
            try {
              this.field_h.close(false);
            } catch (java.io.IOException decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var2_ref2 = (IOException) (Object) decompiledCaughtException;
            }
          }
          if (this.field_s != null) {
            for (var2_int = 0; var2_int < this.field_s.length; var2_int++) {
              if (this.field_s[var2_int] != null) {
                try {
                  this.field_s[var2_int].close(false);
                } catch (java.io.IOException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var3 = (IOException) (Object) decompiledCaughtException;
                }
              }
            }
          }
          if (this.field_v != null) {
            try {
              this.field_v.close(false);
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

    final PlatformTask requestDeclaredMethod(Class param0, byte param1, Class[] param2, String param3) {
        if (param1 <= 51) {
          java.net.URL var6 = (java.net.URL) null;
          this.requestUrlStream(-46, (java.net.URL) null);
        }
        return this.enqueueTask(8, 0, (byte) -75, 0, new Object[]{param0, param3, param2});
    }

    public final void run() {
        try {
          int var5 = 0;
          int stackIn_58_0 = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          int var2_int = 0;
          ThreadDeath var2_ref = null;
          Throwable var2_ref2 = null;
          InterruptedException var3 = null;
          ProxyAuthenticationRequiredException var3_ref = null;
          BoundedRandomAccessFile var3_ref2 = null;
          int var3_int = 0;
          Exception var3_ref3 = null;
          int var4 = 0;
          String var4_ref_String = null;
          java.awt.datatransfer.Transferable var7 = null;
          PlatformTask var8 = null;
          Thread var9 = null;
          Object[] var10 = null;
          java.awt.datatransfer.Clipboard var11 = null;
          java.awt.datatransfer.Clipboard var12 = null;
          java.awt.Frame var13 = null;
          java.awt.Component var14 = null;
          String var15 = null;
          Object[] var16 = null;
          String var17 = null;
          Object[] var18 = null;
          while (true) {
            var2 = this;
            synchronized (var2) {
              boolean decompiledFrameCompleted0 = true;
              while (!this.shutdownRequested) {
                if (null != this.queueHead) {
                  var8 = this.queueHead;
                  this.queueHead = this.queueHead.next;
                  if (null == this.queueHead) {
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
                    if (ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) < field_a) {
                      throw new IOException();
                    }
                    try {
                      if (false) throw (ProxyAuthenticationRequiredException) null;
                      var8.result = AccountNameAvailabilityValidator.createProxySocketConnector(false, (String) (var8.objectArgument), var8.intArgument).openSocket(-70);
                    } catch (ProxyAuthenticationRequiredException decompiledCaughtParameter1) {
                      decompiledCaughtException = decompiledCaughtParameter1;
                      var3_ref = (ProxyAuthenticationRequiredException) (Object) decompiledCaughtException;
                      var8.result = var3_ref.getMessage();
                      throw var3_ref;
                    }
                    break;
                  case 4:
                    if (ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) < field_a) {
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
                  case 16:
                  default:
                    if (!this.privilegedTasksEnabled) {
                      throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception(""));
                    }
                    switch (var2_int) {
                      case 3:
                        if (ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) < field_a) {
                          throw new IOException();
                        }
                        var17 = (255 & var8.intArgument >> 24) + "." + (255 & var8.intArgument >> 16) + "." + (var8.intArgument >> 8 & 255) + "." + (255 & var8.intArgument);
                        var8.result = java.net.InetAddress.getByName(var17).getHostName();
                        break;
                      case 21:
                        if (ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) < field_a) {
                          throw new IOException();
                        }
                        var8.result = java.net.InetAddress.getByName((String) (var8.objectArgument)).getAddress();
                        break;
                      case 5:
                        if (this.microsoftJvm) {
                          var8.result = this.field_q.listDisplayModes((byte) 106);
                        } else {
                          var8.result = Class.forName("AwtFullscreenBridge").getMethod("listmodes", new Class[]{}).invoke(this.field_d, new Object[]{});
                        }
                        break;
                      case 13:
                        var3_ref2 = PlatformTaskDispatcher.openPreferencesFile("", (String) (var8.objectArgument), field_g, -7);
                        var8.result = var3_ref2;
                        break;
                      case 16:
                      default:
                        if (this.privilegedTasksEnabled &&
                          var2_int == 14) {
                          var3_int = var8.intArgument;
                          var4 = var8.secondaryIntArgument;
                          if (!this.microsoftJvm) {
                            Class.forName("AwtCursorController").getDeclaredMethod("movemouse", new Class[]{Integer.TYPE, Integer.TYPE}).invoke(this.field_t, new Object[]{new Integer(var3_int), new Integer(var4)});
                          } else {
                            this.field_o.setCursorPosition(var3_int, 101024, var4);
                          }
                          break;
                        }
                        if (this.privilegedTasksEnabled &&
                          15 == var2_int) {
                          stackIn_58_0 = (var8.intArgument == 0) ? 0 : 1;
                          var3_int = stackIn_58_0;
                          var14 = (java.awt.Component) (var8.objectArgument);
                          if (!this.microsoftJvm) {
                            Class.forName("AwtCursorController").getDeclaredMethod("showcursor", new Class[]{java.awt.Component.class, Boolean.TYPE}).invoke(this.field_t, new Object[]{var14, new Boolean(var3_int != 0)});
                          } else {
                            this.field_o.setCursorVisible(var3_int != 0, 0, var14);
                          }
                          break;
                        }
                        if (!this.microsoftJvm &&
                          var2_int == 17) {
                          var16 = (Object[]) (var8.objectArgument);
                          Class.forName("AwtCursorController").getDeclaredMethod("setcustomcursor", new Class[]{java.awt.Component.class, int[].class, Integer.TYPE, Integer.TYPE, java.awt.Point.class}).invoke(this.field_t, new Object[]{var16[0], var16[1], new Integer(var8.intArgument), new Integer(var8.secondaryIntArgument), var16[2]});
                        } else {
                          if (var2_int != 16) {
                            throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception(""));
                          }
                          try {
                            if (!field_k.startsWith("win")) {
                              throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                            }
                            var15 = (String) (var8.objectArgument);
                            if (!var15.startsWith("http://") &&
                              !var15.startsWith("https://")) {
                              throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                            }
                            var4_ref_String = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
                            for (var5 = 0; var5 < var15.length(); var5++) {
                              if (var4_ref_String.indexOf((int) var15.charAt(var5)) == -1) {
                                throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(new Exception());
                              }
                            }
                            Runtime.getRuntime().exec("cmd /c start \"j\" \"" + var15 + "\"");
                            var8.result = null;
                          } catch (java.lang.Exception decompiledCaughtParameter2) {
                            decompiledCaughtException = decompiledCaughtParameter2;
                            var3_ref3 = (Exception) (Object) decompiledCaughtException;
                            var8.result = var3_ref3;
                            throw PlatformTaskDispatcher.<RuntimeException>throwUnchecked(var3_ref3);
                          }
                        }
                        break;
                      case 12:
                        var3_ref2 = PlatformTaskDispatcher.openPreferencesFile(field_u, (String) (var8.objectArgument), field_g, -7);
                        var8.result = var3_ref2;
                        break;
                      case 7:
                        if (this.microsoftJvm) {
                          this.field_q.restoreWindowedDisplayMode(-16986, (java.awt.Frame) (var8.objectArgument));
                        } else {
                          Class.forName("AwtFullscreenBridge").getMethod("exit", new Class[]{}).invoke(this.field_d, new Object[]{});
                        }
                        break;
                      case 6:
                        var13 = new java.awt.Frame("Jagex Full Screen");
                        var8.result = var13;
                        var13.setResizable(false);
                        if (this.microsoftJvm) {
                          this.field_q.enterExclusiveFullscreen(70, var8.secondaryIntArgument >> 16, var8.secondaryIntArgument & 65535, var13, 65535 & var8.intArgument, var8.intArgument >>> 16);
                        } else {
                          Class.forName("AwtFullscreenBridge").getMethod("enter", new Class[]{java.awt.Frame.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}).invoke(this.field_d, new Object[]{var13, new Integer(var8.intArgument >>> 16), new Integer(var8.intArgument & 65535), new Integer(var8.secondaryIntArgument >> 16), new Integer(65535 & var8.secondaryIntArgument)});
                        }
                        break;
                    }
                    break;
                  case 19:
                    var7 = (java.awt.datatransfer.Transferable) (var8.objectArgument);
                    var12 = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                    var12.setContents(var7, (java.awt.datatransfer.ClipboardOwner) null);
                    break;
                  case 18:
                    var11 = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                    var8.result = var11.getContents((Object) null);
                    break;
                  case 8:
                    var10 = (Object[]) (var8.objectArgument);
                    if (this.privilegedTasksEnabled &&
                      null == ((Class) (var10[0])).getClassLoader()) {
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
                    if (ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) < field_a) {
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

    final PlatformTask requestFullscreenExit(java.awt.Frame param0, int param1) {
        if (param1 < 44) {
          Class var4 = (Class) null;
          this.requestDeclaredField(57, (String) null, (Class) null);
        }
        return this.enqueueTask(7, 0, (byte) -92, 0, param0);
    }

    final PlatformTask requestUrlStream(int param0, java.net.URL param1) {
        if (param0 != -21377) {
          field_a = 73L;
        }
        return this.enqueueTask(4, 0, (byte) -110, 0, param1);
    }

    final PlatformTask requestFullscreenEnter(int param0, int param1, int param2, int param3, int param4) {
        if (param2 != -7573) {
          this.requestDisplayModes(127);
        }
        return this.enqueueTask(6, param4 + (param1 << 16), (byte) -65, (param3 << 16) + param0, (Object) null);
    }

    final PlatformTask requestThreadStart(Runnable param0, int param1, int param2) {
        if (param2 != 65535) {
          return (PlatformTask) null;
        }
        return this.enqueueTask(2, 0, (byte) -72, param1, param0);
    }

    final PlatformTask requestDisplayModes(int param0) {
        PlatformTask discarded$0 = null;
        if (param0 != -1) {
          String var3 = (String) null;
          discarded$0 = this.requestSocketConnection(115, true, 98, (String) null);
        }
        return this.enqueueTask(5, 0, (byte) -79, 0, (Object) null);
    }

    private final static BoundedRandomAccessFile openPreferencesFile(String param0, String param1, int param2, int param3) {
        try {
          int var6 = 0;
          BoundedRandomAccessFile stackIn_15_0 = null;
          Throwable decompiledCaughtException = null;
          String var4 = null;
          String[] var5 = null;
          String var7 = null;
          BoundedRandomAccessFile var8 = null;
          Exception var8_ref = null;
          if (param2 == 33) {
            var4 = "jagex_" + param0 + "_preferences" + param1 + "_rc.dat";
          } else {
            if (param2 == 34) {
              var4 = "jagex_" + param0 + "_preferences" + param1 + "_wip.dat";
            } else {
              var4 = "jagex_" + param0 + "_preferences" + param1 + ".dat";
            }
          }
          if (param3 != -7) {
            return (BoundedRandomAccessFile) null;
          }
          var5 = new String[]{"c:/rscache/", "/rscache/", field_n, "c:/windows/", "c:/winnt/", "c:/", "/tmp/", ""};
          for (var6 = 0; var5.length > var6; var6++) {
            var7 = var5[var6];
            if (!(var7.length() > 0) ||
              new File(var7).exists()) {
              try {
                var8 = new BoundedRandomAccessFile(new File(var7, var4), "rw", 10000L);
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

    final PlatformTask requestDeclaredField(int param0, String param1, Class param2) {
        if (param0 >= -107) {
          return (PlatformTask) null;
        }
        return this.enqueueTask(9, 0, (byte) -62, 0, new Object[]{param2, param1});
    }

    private final PlatformTask enqueueTask(int param0, int param1, byte param2, int param3, Object param4) {
        PlatformTask var6 = null;
        Throwable decompiledCaughtException = null;
        Object var7 = null;
        if (param2 > -48) {
          this.requestDisplayModes(-23);
        }
        var6 = new PlatformTask();
        var6.objectArgument = param4;
        var6.secondaryIntArgument = param1;
        var6.requestType = param0;
        var6.intArgument = param3;
        var7 = this;
        synchronized (var7) {
          if (null == this.queueTail) {
            this.queueHead = var6;
            this.queueTail = var6;
          } else {
            this.queueTail.next = var6;
            this.queueTail = var6;
          }
          this.notify();
        }
        return var6;
    }

    private final PlatformTask requestSocketConnection(int param0, boolean param1, int param2, String param3) {
        if (param2 != 18832) {
          field_f = (String) null;
        }
        return this.enqueueTask(param1 ? 22 : 1, 0, (byte) -118, param0, param3);
    }

    final PlatformTask requestDirectSocket(int param0, String param1, int param2) {
        if (param0 < 9) {
          Class var5 = (Class) null;
          this.requestDeclaredField(-86, (String) null, (Class) null);
        }
        return this.requestSocketConnection(param2, false, 18832, param1);
    }

    PlatformTaskDispatcher(int param0, String param1, int param2, boolean param3) throws Exception {
        int var5_int = 0;
        Exception exception = null;
        Throwable throwable = null;
        boolean stackIn_3_1 = false;
        Throwable decompiledCaughtException = null;
        DirectDrawFullscreenController var7 = null;
        this.shutdownRequested = false;
        this.queueHead = null;
        this.privilegedTasksEnabled = false;
        this.field_v = null;
        this.queueTail = null;
        this.field_h = null;
        this.microsoftJvm = false;
        this.field_b = null;
        field_g = param0;
        stackIn_3_1 = (param3);
        this.privilegedTasksEnabled = stackIn_3_1;
        field_c = "1.1";
        field_w = "Unknown";
        field_u = param1;
        try {
          field_w = System.getProperty("java.vendor");
          field_c = System.getProperty("java.version");
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        if (-1 != field_w.toLowerCase().indexOf("microsoft")) {
          this.microsoftJvm = true;
        }
        try {
          field_f = System.getProperty("os.name");
        } catch (java.lang.Exception decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          exception = (Exception) (Object) decompiledCaughtException;
          field_f = "Unknown";
        }
        field_k = field_f.toLowerCase();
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
          field_n = System.getProperty("user.home");
          if (field_n != null) {
            field_n = field_n + "/";
          }
        } catch (java.lang.Exception decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          exception = (Exception) (Object) decompiledCaughtException;
        }
        if (null == field_n) {
          field_n = "~/";
        }
        try {
          this.field_m = java.awt.Toolkit.getDefaultToolkit().getSystemEventQueue();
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
            field_x = Class.forName("java.awt.Container").getDeclaredMethod("setFocusCycleRoot", new Class[]{Boolean.TYPE});
          } catch (java.lang.Exception decompiledCaughtParameter7) {
            decompiledCaughtException = decompiledCaughtParameter7;
            exception = (Exception) (Object) decompiledCaughtException;
          }
        }
        CacheFileLocator.initializeCachePath((byte) -4, field_u, field_g);
        if (this.privilegedTasksEnabled) {
          this.field_v = new BoundedRandomAccessFile(CacheFileLocator.resolveLauncherCacheFile(83, field_g, "random.dat", (String) null), "rw", 25L);
          this.field_b = new BoundedRandomAccessFile(CacheFileLocator.resolveCacheFile("main_file_cache.dat2", 32718), "rw", 314572800L);
          this.field_h = new BoundedRandomAccessFile(CacheFileLocator.resolveCacheFile("main_file_cache.idx255", 32718), "rw", 1048576L);
          this.field_s = new BoundedRandomAccessFile[param2];
          for (var5_int = 0; var5_int < param2; var5_int++) {
            this.field_s[var5_int] = new BoundedRandomAccessFile(CacheFileLocator.resolveCacheFile("main_file_cache.idx" + var5_int, 32718), "rw", 1048576L);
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
              var7 = new DirectDrawFullscreenController();
              this.field_q = var7;
            } else {
              this.field_d = Class.forName("AwtFullscreenBridge").newInstance();
            }
          } catch (java.lang.Throwable decompiledCaughtParameter9) {
            decompiledCaughtException = decompiledCaughtParameter9;
            throwable = decompiledCaughtException;
          }
          try {
            if (this.microsoftJvm) {
              this.field_o = new Win32CursorManager();
            } else {
              this.field_t = Class.forName("AwtCursorController").newInstance();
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
        field_a = 0L;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
