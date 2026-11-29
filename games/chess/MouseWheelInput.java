/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static int field_b;
    static FieldValidationResult field_d;
    static IndexedSprite[] field_c;
    static int field_a;
    static String[] field_f;
    static String field_e;

    abstract int pollRotation(byte param0);

    final static void ensureRankingWorkspace(int param0, int param1, byte param2) {
        if (NetworkGameClient.field_A == null ||
          !(param1 <= NetworkGameClient.field_A.length)) {
          NetworkGameClient.field_A = new int[2 * param1];
        }
        if (null == QuickChatParameterType.field_d) {
          QuickChatParameterType.field_d = new int[param1 * 2];
          if (param2 < 52) {
            return;
          }
          if (BufferedSocket.field_e == null ||
            !(BufferedSocket.field_e.length >= param1)) {
            BufferedSocket.field_e = new int[param1 * 2];
          }
          if (null == FullscreenAndMenuSupport.field_j ||
            !(FullscreenAndMenuSupport.field_j.length >= param1)) {
            FullscreenAndMenuSupport.field_j = new int[param1 * 2];
          }
          if (MatchingFieldValidator.field_n == null ||
            !(MatchingFieldValidator.field_n.length >= param1)) {
            MatchingFieldValidator.field_n = new int[2 * param1];
          }
          if (null == TextDecodingAndLobbyAssets.field_a) {
            TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
            if (null == ProgressMessageDialog.field_Ab ||
              !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
              ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
            }
            if (ScrollableLobbyPane.field_Lb == null ||
              !(ScrollableLobbyPane.field_Lb.length >= param1)) {
              ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
            }
          } else {
            if (param1 <= TextDecodingAndLobbyAssets.field_a.length) {
              if (null == ProgressMessageDialog.field_Ab ||
                !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
              }
              if (ScrollableLobbyPane.field_Lb == null ||
                !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
              }
            } else {
              TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
              if (null == ProgressMessageDialog.field_Ab ||
                !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
              }
              if (ScrollableLobbyPane.field_Lb == null ||
                !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
              }
            }
          }
        } else {
          if (param1 > QuickChatParameterType.field_d.length) {
            QuickChatParameterType.field_d = new int[param1 * 2];
            if (param2 < 52) {
              return;
            }
            if (BufferedSocket.field_e == null ||
              !(BufferedSocket.field_e.length >= param1)) {
              BufferedSocket.field_e = new int[param1 * 2];
            }
            if (null == FullscreenAndMenuSupport.field_j ||
              !(FullscreenAndMenuSupport.field_j.length >= param1)) {
              FullscreenAndMenuSupport.field_j = new int[param1 * 2];
            }
            if (MatchingFieldValidator.field_n == null ||
              !(MatchingFieldValidator.field_n.length >= param1)) {
              MatchingFieldValidator.field_n = new int[2 * param1];
            }
            if (null == TextDecodingAndLobbyAssets.field_a ||
              !(param1 <= TextDecodingAndLobbyAssets.field_a.length)) {
              TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
            }
            if (null == ProgressMessageDialog.field_Ab ||
              !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
              ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
            }
            if (ScrollableLobbyPane.field_Lb == null) {
              ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
            } else {
              if (ScrollableLobbyPane.field_Lb.length < param1) {
                ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
              }
            }
          } else {
            if (param2 < 52) {
              return;
            }
            if (BufferedSocket.field_e == null) {
              BufferedSocket.field_e = new int[param1 * 2];
              if (null == FullscreenAndMenuSupport.field_j ||
                !(FullscreenAndMenuSupport.field_j.length >= param1)) {
                FullscreenAndMenuSupport.field_j = new int[param1 * 2];
              }
              if (MatchingFieldValidator.field_n == null ||
                !(MatchingFieldValidator.field_n.length >= param1)) {
                MatchingFieldValidator.field_n = new int[2 * param1];
              }
              if (null == TextDecodingAndLobbyAssets.field_a) {
                TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
                if (null == ProgressMessageDialog.field_Ab ||
                  !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                  ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                }
                if (ScrollableLobbyPane.field_Lb == null ||
                  !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                  ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                }
              } else {
                if (param1 <= TextDecodingAndLobbyAssets.field_a.length) {
                  if (null == ProgressMessageDialog.field_Ab ||
                    !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                    ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                  }
                  if (ScrollableLobbyPane.field_Lb == null ||
                    !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                    ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                  }
                } else {
                  TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
                  if (null == ProgressMessageDialog.field_Ab ||
                    !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                    ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                  }
                  if (ScrollableLobbyPane.field_Lb == null ||
                    !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                    ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                  }
                }
              }
            } else {
              if (BufferedSocket.field_e.length >= param1) {
                if (null == FullscreenAndMenuSupport.field_j ||
                  !(FullscreenAndMenuSupport.field_j.length >= param1)) {
                  FullscreenAndMenuSupport.field_j = new int[param1 * 2];
                }
                if (MatchingFieldValidator.field_n == null ||
                  !(MatchingFieldValidator.field_n.length >= param1)) {
                  MatchingFieldValidator.field_n = new int[2 * param1];
                }
                if (null == TextDecodingAndLobbyAssets.field_a) {
                  TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
                  if (null == ProgressMessageDialog.field_Ab ||
                    !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                    ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                  }
                  if (ScrollableLobbyPane.field_Lb == null ||
                    !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                    ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                  }
                } else {
                  if (param1 <= TextDecodingAndLobbyAssets.field_a.length) {
                    if (null == ProgressMessageDialog.field_Ab ||
                      !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                      ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                    }
                    if (ScrollableLobbyPane.field_Lb == null ||
                      !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                      ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                    }
                  } else {
                    TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
                    if (null == ProgressMessageDialog.field_Ab ||
                      !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                      ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                    }
                    if (ScrollableLobbyPane.field_Lb == null ||
                      !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                      ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                    }
                  }
                }
              } else {
                BufferedSocket.field_e = new int[param1 * 2];
                if (null == FullscreenAndMenuSupport.field_j ||
                  !(FullscreenAndMenuSupport.field_j.length >= param1)) {
                  FullscreenAndMenuSupport.field_j = new int[param1 * 2];
                }
                if (MatchingFieldValidator.field_n == null ||
                  !(MatchingFieldValidator.field_n.length >= param1)) {
                  MatchingFieldValidator.field_n = new int[2 * param1];
                }
                if (null == TextDecodingAndLobbyAssets.field_a) {
                  TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
                  if (null == ProgressMessageDialog.field_Ab ||
                    !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                    ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                  }
                  if (ScrollableLobbyPane.field_Lb == null ||
                    !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                    ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                  }
                } else {
                  if (param1 <= TextDecodingAndLobbyAssets.field_a.length) {
                    if (null == ProgressMessageDialog.field_Ab ||
                      !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                      ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                    }
                    if (ScrollableLobbyPane.field_Lb == null ||
                      !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                      ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                    }
                  } else {
                    TextDecodingAndLobbyAssets.field_a = new int[param1 * 2];
                    if (null == ProgressMessageDialog.field_Ab ||
                      !(param0 + param1 <= ProgressMessageDialog.field_Ab.length)) {
                      ProgressMessageDialog.field_Ab = new int[(param0 + param1) * 2];
                    }
                    if (ScrollableLobbyPane.field_Lb == null ||
                      !(ScrollableLobbyPane.field_Lb.length >= param1)) {
                      ScrollableLobbyPane.field_Lb = new boolean[2 * param1];
                    }
                  }
                }
              }
            }
          }
        }
        AccountRequestState.field_b = 0;
        ContentTransitionDialog.field_gb = -2147483648;
        ArrayWidgetContainer.field_F = 2147483647;
        StatefulWidgetRenderer.field_t = 2147483647;
        RoundedTextButton.field_y = -2147483648;
    }

    abstract void detach(java.awt.Component param0, int param1);

    final static boolean openHttpUrlOnWindows(String param0, boolean param1) {
        String var2 = null;
        Exception var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        Throwable decompiledCaughtException = null;
        var4 = Chess.field_G;
        try {
          try {
            if (!PlatformTaskDispatcher.field_c.startsWith("win")) {
              return false;
            }
            if (!param0.startsWith("http://") &&
              !param0.startsWith("https://")) {
              return false;
            }
            var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            if (param1) {
              return true;
            }
            var3 = 0;
            while (true) {
              if (param0.length() <= var3) {
                Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param0 + "\"");
                return true;
              }
              if (var2.indexOf((int) param0.charAt(var3)) != -1) {
                var3++;
                continue;
              }
              break;
            }
            return false;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var2_ref2;
          stackIn_25_1 = new StringBuilder().append("ek.E(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawPaddedRoundedRectangle(int param0, int param1, int param2, int param3, int param4, int param5, byte param6, int param7) {
        if (param6 == 63) {
          SoftwareRasterizer.fillRoundedRectangleAlpha(-param3 + param2, param1 - param3, param3 * 2 + param7 - param2, -param1 + param4 + param3 * 2, param3, param5, 170);
          SoftwareRasterizer.drawRoundedRectangleOutline(param2 - param3, -param3 + param1, param3 * 2 + param7 - param2, param4 - param1 + 2 * param3, param3, param0);
          return;
        }
        MouseWheelInput.ensureRankingWorkspace(90, -50, (byte) -48);
        SoftwareRasterizer.fillRoundedRectangleAlpha(-param3 + param2, param1 - param3, param3 * 2 + param7 - param2, -param1 + param4 + param3 * 2, param3, param5, 170);
        SoftwareRasterizer.drawRoundedRectangleOutline(param2 - param3, -param3 + param1, param3 * 2 + param7 - param2, param4 - param1 + 2 * param3, param3, param0);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 30) {
          return;
        }
        field_f = null;
        field_c = null;
        field_e = null;
        field_d = null;
    }

    abstract void attach(byte param0, java.awt.Component param1);

    static {
        field_d = new FieldValidationResult();
        field_f = new String[]{"Total player time (minutes)"};
        field_e = "This password contains your email address, and would be easy to guess";
    }
}
