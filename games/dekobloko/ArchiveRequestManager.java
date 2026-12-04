/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveRequestManager extends ArchiveRequest {
    byte[] byteArrayState0006;
    static char characterState0002;
    static String[] stringArrayState0013;
    static long longState0011;
    static String stringState0156;
    int integerState0207;
    SectorCacheStore mixedSupport069State0001;

    final byte[] getData(byte byteArgument1) {
        if (this.booleanState0173) {
          throw new RuntimeException();
        }
        if (byteArgument1 >= 65) {
          return this.byteArrayState0006;
        }
        this.getProgressPercent(true);
        return this.byteArrayState0006;
    }

    public static void clearInvitationAndTextScratchReferences(boolean booleanArgument1) {
        stringArrayState0013 = null;
        stringState0156 = null;
        if (!booleanArgument1) {
          java.awt.Component componentLocal1 = (java.awt.Component) null;
          ArchiveRequestManager.createComponentFramebuffer(-15, (byte) 51, -90, (java.awt.Component) null);
        }
    }

    final static Framebuffer createComponentFramebuffer(int integerArgument1, byte byteArgument2, int integerArgument3, java.awt.Component componentArgument4) {
        try {
          Class classLocal1 = null;
          Throwable throwableLocal2 = null;
          RuntimeException runtimeExceptionLocal3 = null;
          Framebuffer framebufferLocal4 = null;
          SoftwareFramebuffer softwareFramebufferLocal5 = null;
          Framebuffer stackFramebufferLocal6 = null;
          Framebuffer stackFramebufferLocal7 = null;
          SoftwareFramebuffer stackSoftwareFramebufferLocal8 = null;
          RuntimeException stackRuntimeExceptionLocal9 = null;
          StringBuilder stackStringBuilderLocal10 = null;
          String stackStringLocal11 = null;
          Throwable caughtExceptionLocal12 = null;
          try {
            try {
              if (byteArgument2 < 5) {
                stackFramebufferLocal6 = (Framebuffer) null;
                return stackFramebufferLocal6;
              }
              classLocal1 = Class.forName("BufferedImageRasterBuffer");
              framebufferLocal4 = (Framebuffer) (classLocal1.newInstance());
              framebufferLocal4.initializeFramebuffer(integerArgument3, (byte) 83, integerArgument1, componentArgument4);
              stackFramebufferLocal7 = framebufferLocal4;
              return stackFramebufferLocal7;
            } catch (java.lang.Throwable caughtParameterLocal13) {
              caughtExceptionLocal12 = caughtParameterLocal13;
              throwableLocal2 = caughtExceptionLocal12;
              softwareFramebufferLocal5 = new SoftwareFramebuffer();
              ((Framebuffer) ((Object) softwareFramebufferLocal5)).initializeFramebuffer(integerArgument3, (byte) 83, integerArgument1, componentArgument4);
              stackSoftwareFramebufferLocal8 = softwareFramebufferLocal5;
              return (Framebuffer) ((Object) stackSoftwareFramebufferLocal8);
            }
          } catch (java.lang.RuntimeException caughtParameterLocal14) {
            caughtExceptionLocal12 = caughtParameterLocal14;
            runtimeExceptionLocal3 = (RuntimeException) (Object) caughtExceptionLocal12;
            stackRuntimeExceptionLocal9 = runtimeExceptionLocal3;
            stackStringBuilderLocal10 = new StringBuilder().append("el.E(").append(integerArgument1).append(',').append(byteArgument2).append(',').append(integerArgument3).append(',');
            if (componentArgument4 == null) {
              stackStringLocal11 = "null";
            } else {
              stackStringLocal11 = "{...}";
            }
            throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal9), ((StringBuilder) (Object) stackStringBuilderLocal10).append(stackStringLocal11).append(')').toString());
          }
        } catch (RuntimeException | Error uncheckedExceptionLocal15) {
          throw uncheckedExceptionLocal15;
        } catch (Throwable checkedExceptionLocal16) {
          throw new RuntimeException(checkedExceptionLocal16);
        }
    }

    ArchiveRequestManager() {
    }

    final int getProgressPercent(boolean booleanArgument1) {
        if (this.booleanState0173) {
          return 0;
        }
        if (booleanArgument1) {
          stringState0156 = (String) null;
          return 100;
        }
        return 100;
    }

    static {
        stringState0156 = "The invitation has been withdrawn.";
    }
}
