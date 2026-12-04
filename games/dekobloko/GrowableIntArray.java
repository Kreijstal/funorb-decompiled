/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class GrowableIntArray {
    private boolean booleanState0112;
    static String stringState0339;
    private int[] integerArrayState0151;
    private int integerState0498;
    static int integerState0499;
    static int[] integerArrayState0152;
    private int integerState0500;

    final static boolean pollGameSocketConnection(boolean booleanArgument1, int integerArgument2) {
        try {
          long cachedLongLocal1 = 0L;
          int integerLocal2 = 0;
          CipherPacketBuffer cipherPacketBufferLocal3 = null;
          IOException iOExceptionLocal4 = null;
          int stackIntegerLocal5 = 0;
          Throwable caughtExceptionLocal6 = null;
          if (LocalIdentityAndFriendsPanel.asyncTaskState0004 == null) {
            LocalIdentityAndFriendsPanel.asyncTaskState0004 = GzipDecompressor.platformServiceState0002.requestSocketConnection(114, LobbyGameAndFriendState.stringState0340, StartupScreenshotAndLobbySupport.integerState0270);
          }
          if (LocalIdentityAndFriendsPanel.asyncTaskState0004.integerState0510 == 0) {
            return false;
          }
          cachedLongLocal1 = ClientInputAndArtworkState.correctedCurrentTimeMillis(4);
          ArchiveRequestManager.longState0011 = cachedLongLocal1;
          AppletResizeAndConnectionState.longState0040 = cachedLongLocal1;
          if (LocalIdentityAndFriendsPanel.asyncTaskState0004.integerState0510 != 1) {
            StandardContentDialog.mixedSupport132State0009 = ReflectionCheckRequest.mixedSupport132State0005;
          } else {
            try {
              GameSession.bufferedSocketState0002 = new BufferedSocket((java.net.Socket) (LocalIdentityAndFriendsPanel.asyncTaskState0004.objectState0004), GzipDecompressor.platformServiceState0002);
              cipherPacketBufferLocal3 = LabeledWidgetContainer.cipherPacketBufferState0001;
              SocketFactory.cipherPacketBufferState0002.position = 0;
              StandardContentDialog.mixedSupport132State0009 = DebouncedFieldValidator.mixedSupport132State0001;
              stackIntegerLocal5 = (!booleanArgument1) ? -1 : -2;
              GuestPlayConfirmationForm.integerState0438 = stackIntegerLocal5;
              LobbyAssetsAndLogoEffects.integerState0051 = stackIntegerLocal5;
              ComponentContainer.integerState0378 = stackIntegerLocal5;
              cipherPacketBufferLocal3.position = 0;
              InterfaceGeometryAndChatSupport.writeServerHandshakeHeader(GameTextResources.integerState0356, MatchSeedAndInterfaceState.integerState0415, 17, SocketFactory.cipherPacketBufferState0002, BufferedSocket.integerState0662);
              AccountCreationResultPanel.flushOutgoingClientPackets(4792, -1);
            } catch (java.io.IOException caughtParameterLocal7) {
              caughtExceptionLocal6 = caughtParameterLocal7;
              iOExceptionLocal4 = (IOException) (Object) caughtExceptionLocal6;
              StandardContentDialog.mixedSupport132State0009 = ReflectionCheckRequest.mixedSupport132State0005;
              LocalIdentityAndFriendsPanel.asyncTaskState0004 = null;
              integerLocal2 = 79 / ((integerArgument2 - 21) / 48);
              return true;
            }
          }
          LocalIdentityAndFriendsPanel.asyncTaskState0004 = null;
          integerLocal2 = 79 / ((integerArgument2 - 21) / 48);
          return true;
        } catch (RuntimeException | Error uncheckedExceptionLocal8) {
          throw uncheckedExceptionLocal8;
        } catch (Throwable checkedExceptionLocal9) {
          throw new RuntimeException(checkedExceptionLocal9);
        }
    }

    final int size(int integerArgument1) {
        int integerLocal1 = 97 % ((integerArgument1 - 37) / 50);
        return this.integerState0498 + 1;
    }

    final static String formatChatMessageLine(int integerArgument1, ChatMessage mixedSupport056Argument2) {
        String stackStringLocal1 = null;
        Object stackObjectLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException caughtExceptionLocal5 = null;
        Object objectLocal6 = null;
        String stringLocal7 = null;
        Object objectLocal8 = null;
        int integerLocal9 = 0;
        String stringLocal10 = null;
        String stringLocal11;
        Object objectLocal12;
        String stringLocal13;
        integerLocal9 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          objectLocal6 = null;
          if (mixedSupport056Argument2.stringState0243 != null) {
            stringLocal10 = mixedSupport056Argument2.stringState0243;
            stringLocal7 = stringLocal10;
            stringLocal13 = stringLocal10;
            objectLocal6 = stringLocal10;
            if (mixedSupport056Argument2.integerState0288 == 1) {
              objectLocal6 = "<img=0>" + stringLocal10;
            }
            if (mixedSupport056Argument2.integerState0288 == 2) {
              objectLocal6 = "<img=1>" + (String) (objectLocal6);
              objectLocal8 = objectLocal6;
              objectLocal12 = objectLocal6;
            }
          }
          if (integerArgument1 <= 96) {
            integerState0499 = -12;
          }
          stringLocal11 = "";
          if (2 == mixedSupport056Argument2.integerState0290) {
            if (!mixedSupport056Argument2.booleanState0070) {
              if (0 == mixedSupport056Argument2.integerState0291 &&
                mixedSupport056Argument2.integerState0286 == 0) {
                stringLocal11 = NodeHashTableIterator.substituteIndexedPlaceholders(90, ArchiveHandshakeAndRasterSupport.stringState0388, new String[]{(String) (objectLocal6)});
              } else {
                stringLocal11 = NodeHashTableIterator.substituteIndexedPlaceholders(110, CacheWorkQueue.stringState0266, new String[]{(String) (objectLocal6)});
              }
            }
          } else {
            if (0 == mixedSupport056Argument2.integerState0290 &&
              EmailFormatValidator.booleanState0077) {
              stringLocal11 = "[" + LobbyOptionAndOverlaySupport.stringState0554 + "] ";
            }
            if (mixedSupport056Argument2.integerState0290 == 1) {
              stringLocal11 = "[" + NodeHashTableIterator.substituteIndexedPlaceholders(125, BoundedRandomAccessFile.stringState0232, new String[]{mixedSupport056Argument2.stringState0244}) + "] ";
            }
            if (4 == mixedSupport056Argument2.integerState0290 &&
              GameMenuAndAccountSupport.stringState0158 != null) {
              stringLocal11 = "[" + GameMenuAndAccountSupport.stringState0158 + "] ";
            }
            if (mixedSupport056Argument2.integerState0290 == 3) {
              stringLocal11 = "[#" + mixedSupport056Argument2.stringState0244 + "] ";
            }
            if (!mixedSupport056Argument2.booleanState0070) {
              stringLocal11 = stringLocal11 + (String) (objectLocal6) + ": ";
            }
          }
          stackStringLocal1 = stringLocal11;
          return stackStringLocal1;
        } catch (java.lang.RuntimeException caughtParameterLocal14) {
          caughtExceptionLocal5 = caughtParameterLocal14;
          objectLocal6 = caughtExceptionLocal5;
          stackObjectLocal2 = objectLocal6;
          stackStringBuilderLocal3 = new StringBuilder().append("mb.D(").append(integerArgument1).append(',');
          if (mixedSupport056Argument2 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) (stackObjectLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(')').toString());
        }
    }

    final int get(int integerArgument1, int integerArgument2) {
        if (integerArgument1 > this.integerState0498) {
          throw new ArrayIndexOutOfBoundsException(integerArgument1);
        }
        if (integerArgument2 == 0) {
          return this.integerArrayState0151[integerArgument1];
        }
        this.integerState0500 = -5;
        return this.integerArrayState0151[integerArgument1];
    }

    private final void grow(int integerArgument1, int integerArgument2) {
        int[] integerArrayLocal1 = new int[this.computeCapacity((byte) -63, integerArgument1)];
        int[] integerArrayLocal2 = integerArrayLocal1;
        if (integerArgument2 < -4) {
          ArrayBlockSupport.copyIntRange(this.integerArrayState0151, 0, integerArrayLocal1, 0, this.integerArrayState0151.length);
          this.integerArrayState0151 = integerArrayLocal1;
          return;
        }
        this.get(9, -101);
        ArrayBlockSupport.copyIntRange(this.integerArrayState0151, 0, integerArrayLocal1, 0, this.integerArrayState0151.length);
        this.integerArrayState0151 = integerArrayLocal1;
    }

    private final int computeCapacity(byte byteArgument1, int integerArgument2) {
        int integerLocal1;
        int integerLocal2;
        int integerLocal3;
        integerLocal2 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        if (byteArgument1 == -63) {
          integerLocal1 = this.integerArrayState0151.length;
          while (integerArgument2 >= integerLocal1) {
            if (!this.booleanState0112) {
              integerLocal1 = integerLocal1 + this.integerState0500;
              continue;
            }
            if (integerLocal1 == 0) {
              integerLocal1 = 1;
              continue;
            }
            integerLocal1 = integerLocal1 * this.integerState0500;
          }
          return integerLocal1;
        }
        this.integerState0500 = -94;
        integerLocal3 = this.integerArrayState0151.length;
        while (integerArgument2 >= integerLocal3) {
          if (!this.booleanState0112) {
            integerLocal3 = integerLocal3 + this.integerState0500;
            continue;
          }
          if (integerLocal3 == 0) {
            integerLocal3 = 1;
            continue;
          }
          integerLocal3 = integerLocal3 * this.integerState0500;
        }
        return integerLocal3;
    }

    private final void set(byte byteArgument1, int integerArgument2, int integerArgument3) {
        if (this.integerState0498 < integerArgument2) {
          this.integerState0498 = integerArgument2;
          if (byteArgument1 < 38) {
            return;
          }
          if (integerArgument2 >= this.integerArrayState0151.length) {
            this.grow(integerArgument2, -23);
            this.integerArrayState0151[integerArgument2] = integerArgument3;
            return;
          }
          this.integerArrayState0151[integerArgument2] = integerArgument3;
          return;
        }
        if (byteArgument1 < 38) {
          return;
        }
        if (integerArgument2 < this.integerArrayState0151.length) {
          this.integerArrayState0151[integerArgument2] = integerArgument3;
          return;
        }
        this.grow(integerArgument2, -23);
        this.integerArrayState0151[integerArgument2] = integerArgument3;
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    final static int computeMusicVariantCode(boolean booleanArgument1, int integerArgument2, byte byteArgument3, int integerArgument4, int integerArgument5) {
        int integerLocal1 = 256 + integerArgument2 * (-integerArgument5 + integerArgument4);
        if (booleanArgument1) {
          integerLocal1 += 64;
        }
        if (byteArgument3 == -122) {
          return integerLocal1;
        }
        stringState0339 = (String) null;
        return integerLocal1;
    }

    final void append(int integerArgument1, boolean booleanArgument2) {
        if (!booleanArgument2) {
          this.set((byte) 114, this.integerState0498 + 1, integerArgument1);
          return;
        }
        stringState0339 = (String) null;
        this.set((byte) 114, this.integerState0498 + 1, integerArgument1);
    }

    public static void clearStaticReferences(boolean booleanArgument1) {
        stringState0339 = null;
        integerArrayState0152 = null;
        if (booleanArgument1) {
          stringState0339 = (String) null;
        }
    }

    final void removeAt(int integerArgument1, int integerArgument2) {
        if (integerArgument2 < 0) {
          throw new ArrayIndexOutOfBoundsException(integerArgument2);
        }
        if (this.integerState0498 < integerArgument2) {
          throw new ArrayIndexOutOfBoundsException(integerArgument2);
        }
        if (integerArgument1 <= -25) {
          if (this.integerState0498 != integerArgument2) {
            ArrayBlockSupport.copyIntRange(this.integerArrayState0151, integerArgument2 + 1, this.integerArrayState0151, integerArgument2, this.integerState0498 - integerArgument2);
          }
          this.integerState0498 = this.integerState0498 - 1;
          return;
        }
        this.integerState0500 = 15;
        if (this.integerState0498 != integerArgument2) {
          ArrayBlockSupport.copyIntRange(this.integerArrayState0151, integerArgument2 + 1, this.integerArrayState0151, integerArgument2, this.integerState0498 - integerArgument2);
        }
        this.integerState0498 = this.integerState0498 - 1;
    }

    static {
        stringState0339 = "Special Items";
    }
}
