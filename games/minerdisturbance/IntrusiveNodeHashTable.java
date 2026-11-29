/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    static int field_f;
    private int field_h;
    private IntrusiveNode field_e;
    private IntrusiveNode field_c;
    static int field_g;
    static int field_i;
    static int field_d;
    private int field_a;
    private IntrusiveNode[] field_b;

    final IntrusiveNode first(int param0) {
        this.field_h = 0;
        if (param0 != -16545) {
          this.first(77);
          return this.next(true);
        }
        return this.next(true);
    }

    final IntrusiveNode findByKey(long param0, int param1) {
        IntrusiveNode var5 = null;
        int var6 = MinerDisturbance.field_ab;
        IntrusiveNode var4 = this.field_b[(int)(param0 & (long)(this.field_a - 1))];
        this.field_c = var4.field_f;
        while (this.field_c != var4) {
          if (this.field_c.field_d == param0) {
            var5 = this.field_c;
            this.field_c = this.field_c.field_f;
            return var5;
          }
          this.field_c = this.field_c.field_f;
        }
        this.field_c = null;
        if (param1 != -27109) {
          this.field_e = (IntrusiveNode) null;
          return null;
        }
        return null;
    }

    final static void updateTooltipState(int param0, String param1) {
        int stackIn_20_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = MinerDisturbance.field_ab;
        try {
          if (param0 > -89) {
            field_d = -5;
          }
          ContactListEntry.field_pb = ContactListEntry.field_pb + 1;
          if (ClientTextAndRasterSupport.field_b == -1 &&
            CrossfadingMidiPcmStream.field_y == -1) {
            ClientTextAndRasterSupport.field_b = RasterTargetSnapshot.field_w;
            CrossfadingMidiPcmStream.field_y = NodeHashTableIterator.field_e;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(SessionTransitionSupport.field_c));
          } else {
            decompiledFrameRemainder0 = (null == SessionTransitionSupport.field_c);
          }
          if (decompiledFrameRemainder0) {
            if (!ProgressRecordSubmission.field_n) {
              if (ContactListEntry.field_pb >= ArchiveNetworkClient.field_f) {
                stackIn_20_0 = (ConfirmedEmailAvailabilityValidator.field_o + ArchiveNetworkClient.field_f > ContactListEntry.field_pb) ? 1 : 0;
              } else {
                stackIn_20_0 = 0;
              }
            } else {
              stackIn_20_0 = 0;
            }
            var2_int = stackIn_20_0;
            if (param1 == null) {
              ContactListEntry.field_pb = 0;
            } else {
              if (ProgressRecordSubmission.field_n) {
                ContactListEntry.field_pb = ArchiveNetworkClient.field_f;
              } else {
                if (var2_int == 0) {
                  ContactListEntry.field_pb = 0;
                } else {
                  ContactListEntry.field_pb = ArchiveNetworkClient.field_f;
                }
              }
            }
            DelimitedTextField.field_q = CrossfadingMidiPcmStream.field_y;
            MusicPatchEnvelope.field_l = ClientTextAndRasterSupport.field_b;
            if (param1 != null) {
              ProgressRecordSubmission.field_n = false;
            } else {
              if (var2_int != 0) {
                ProgressRecordSubmission.field_n = true;
              }
            }
          }
          if (!ProgressRecordSubmission.field_n &&
            ArchiveNetworkClient.field_f > ContactListEntry.field_pb &&
            EmailFormatValidator.field_i) {
            DelimitedTextField.field_q = CrossfadingMidiPcmStream.field_y;
            ContactListEntry.field_pb = 0;
            MusicPatchEnvelope.field_l = ClientTextAndRasterSupport.field_b;
          }
          SessionTransitionSupport.field_c = param1;
          CrossfadingMidiPcmStream.field_y = -1;
          ClientTextAndRasterSupport.field_b = -1;
          if (ProgressRecordSubmission.field_n) {
            if (StrongCacheValueEntry.field_E != ContactListEntry.field_pb) {
              return;
            }
            ProgressRecordSubmission.field_n = false;
            ContactListEntry.field_pb = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("tg.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
    }

    final static int recordArchiveSocketFailureAndRotatePort(int param0, int param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = MinerDisturbance.field_ab;
        AlternateEncodedNameLoginCredentials.field_m = 0;
        AccountDialogHostState.field_c = null;
        if (param1 >= -44) {
          field_f = 31;
          ArchiveRequest.field_B = null;
          var2 = AccountFormState.field_a;
          AccountFormState.field_a = BeveledFrameFactory.field_c;
          BeveledFrameFactory.field_c = var2;
          if (param0 == 51) {
            CenterCameraOnMinerAction.field_c.field_j = 2;
          } else {
            if (param0 == 50) {
              CenterCameraOnMinerAction.field_c.field_j = 5;
            } else {
              CenterCameraOnMinerAction.field_c.field_j = 1;
            }
          }
          CenterCameraOnMinerAction.field_c.field_o = CenterCameraOnMinerAction.field_c.field_o + 1;
          if (2 <= CenterCameraOnMinerAction.field_c.field_o &&
            51 == param0) {
            return 2;
          }
          if (CenterCameraOnMinerAction.field_c.field_o >= 2 &&
            50 == param0) {
            return 5;
          }
          if (CenterCameraOnMinerAction.field_c.field_o >= 4) {
            return 1;
          }
          return -1;
        }
        ArchiveRequest.field_B = null;
        var2Lifetime1 = AccountFormState.field_a;
        AccountFormState.field_a = BeveledFrameFactory.field_c;
        BeveledFrameFactory.field_c = var2Lifetime1;
        if (param0 == 51) {
          CenterCameraOnMinerAction.field_c.field_j = 2;
          CenterCameraOnMinerAction.field_c.field_o = CenterCameraOnMinerAction.field_c.field_o + 1;
          if (2 <= CenterCameraOnMinerAction.field_c.field_o &&
            51 == param0) {
            return 2;
          }
          if (CenterCameraOnMinerAction.field_c.field_o >= 2 &&
            50 == param0) {
            return 5;
          }
          if (CenterCameraOnMinerAction.field_c.field_o < 4) {
            return -1;
          }
          return 1;
        }
        if (param0 != 50) {
          CenterCameraOnMinerAction.field_c.field_j = 1;
          CenterCameraOnMinerAction.field_c.field_o = CenterCameraOnMinerAction.field_c.field_o + 1;
          if (2 <= CenterCameraOnMinerAction.field_c.field_o &&
            51 == param0) {
            return 2;
          }
        } else {
          CenterCameraOnMinerAction.field_c.field_j = 5;
          CenterCameraOnMinerAction.field_c.field_o = CenterCameraOnMinerAction.field_c.field_o + 1;
          if (2 > CenterCameraOnMinerAction.field_c.field_o) {
            if (CenterCameraOnMinerAction.field_c.field_o >= 2 &&
              50 == param0) {
              return 5;
            }
            if (CenterCameraOnMinerAction.field_c.field_o < 4) {
              return -1;
            }
            return 1;
          }
          if (51 == param0) {
            return 2;
          }
        }
        if (CenterCameraOnMinerAction.field_c.field_o >= 2 &&
          50 == param0) {
          return 5;
        }
        if (CenterCameraOnMinerAction.field_c.field_o >= 4) {
          return 1;
        }
        return -1;
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_h = 0;
        this.field_b = new IntrusiveNode[param0];
        this.field_a = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_b[var2] = dupTemp$1;
          var3.field_f = var3;
          var3.field_c = var3;
        }
    }

    final IntrusiveNode next(boolean param0) {
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var5;
        IntrusiveNode var6;
        IntrusiveNode var18;
        IntrusiveNode var19;
        IntrusiveNode var23;
        IntrusiveNode var32;
        var3 = MinerDisturbance.field_ab;
        if (this.field_h <= 0) {
          if (param0) {
            do {
              if (this.field_a <= this.field_h) {
                return null;
              }
              fieldTemp$2 = this.field_h;
              this.field_h = this.field_h + 1;
              var5 = this.field_b[fieldTemp$2].field_f;
              var18 = var5;
            } while (var5 == this.field_b[this.field_h - 1]);
            this.field_e = var18.field_f;
            return var18;
          }
          var4 = (IntrusiveNode) null;
          this.put(-99, -121L, (IntrusiveNode) null);
          do {
            if (this.field_a <= this.field_h) {
              return null;
            }
            fieldTemp$3 = this.field_h;
            this.field_h = this.field_h + 1;
            var5 = this.field_b[fieldTemp$3].field_f;
            var6 = var5;
          } while (var5 == this.field_b[this.field_h - 1]);
          this.field_e = var6.field_f;
          return var6;
        }
        if (this.field_b[-1 + this.field_h] != this.field_e) {
          var32 = this.field_e;
          this.field_e = var32.field_f;
          return var32;
        }
        if (param0) {
          do {
            if (this.field_a <= this.field_h) {
              return null;
            }
            fieldTemp$1 = this.field_h;
            this.field_h = this.field_h + 1;
            var5 = this.field_b[fieldTemp$1].field_f;
            var19 = var5;
          } while (var5 == this.field_b[this.field_h - 1]);
          this.field_e = var19.field_f;
          return var19;
        }
        var4 = (IntrusiveNode) null;
        this.put(-99, -121L, (IntrusiveNode) null);
        do {
          if (this.field_a <= this.field_h) {
            return null;
          }
          fieldTemp$0 = this.field_h;
          this.field_h = this.field_h + 1;
          var5 = this.field_b[fieldTemp$0].field_f;
          var23 = var5;
        } while (var5 == this.field_b[this.field_h - 1]);
        this.field_e = var23.field_f;
        return var23;
    }

    final void put(int param0, long param1, IntrusiveNode param2) {
        IntrusiveNode var5 = null;
        try {
          if (param2.field_c != null) {
            param2.unlink(34);
          }
          var5 = this.field_b[(int)(param1 & (long)(this.field_a - 1))];
          param2.field_c = var5.field_c;
          param2.field_f = var5;
          param2.field_c.field_f = param2;
          if (param0 != 0) {
            this.next(true);
          }
          param2.field_f.field_c = param2;
          param2.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "tg.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void openServerListPage(byte param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            if (param0 > -108) {
              return;
            }
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "toserverlist.ws");
              param1.getAppletContext().showDocument(MenuSelectionInput.buildAppletNavigationUrl(118, param1, var2), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("tg.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_f = 0;
        SecondaryNodeDequeIterator.configureAnimationTimingScale(50, -20451);
    }
}
