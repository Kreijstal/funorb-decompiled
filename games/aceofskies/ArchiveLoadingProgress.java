/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadingProgress {
    private int field_a;
    static int field_h;
    private MenuLabelAndSoundRandomState[] field_c;
    static String field_g;
    static ConnectionStage field_f;
    float field_d;
    private int field_e;
    String field_j;
    static IntrusiveNodeHashTable field_i;
    private int field_b;

    final boolean pollArchiveRequirements(int param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 != -18738) {
          this.field_e = 91;
        }
        while (this.field_e < this.field_a) {
          MenuLabelAndSoundRandomState var4 = this.field_c[this.field_e];
          MenuLabelAndSoundRandomState var2 = var4;
          if (!var4.field_d.ensureIndexLoaded((byte) -95)) {
            this.updateArchiveLoadingProgress(param0 + 18737, var4, 0);
            return false;
          }
          if (var4.field_f >= 0 &&
            !var4.field_d.tryLoadGroup(var4.field_f, 0)) {
            this.updateArchiveLoadingProgress(-1, var2, var4.field_d.getGroupLoadPercent(var4.field_f, 100));
            return false;
          }
          if (var4.field_b != null &&
            !var4.field_d.tryLoadGroupByName(var4.field_b, -14012)) {
            this.updateArchiveLoadingProgress(-1, var2, var4.field_d.getGroupLoadPercentByName(var4.field_b, (byte) -79));
            return false;
          }
          if (0 > var4.field_f &&
            null == var4.field_b &&
            null != var4.field_c &&
            !var4.field_d.tryLoadAllGroups(0)) {
            this.updateArchiveLoadingProgress(-1, var2, var4.field_d.getArchiveLoadPercent(-83));
            return false;
          }
          this.field_e = this.field_e + 1;
        }
        return true;
    }

    private final void updateArchiveLoadingProgress(int param0, MenuLabelAndSoundRandomState param1, int param2) {
        String stackIn_7_2 = null;
        try {
          float var4_float = (float)param2 / 100.0f + (float)(1 + this.field_e);
          this.field_d = var4_float * (float)this.field_b / (float)(this.field_a - param0);
          if (param2 == 0) {
            this.field_j = param1.field_a;
          } else {
            this.field_j = param1.field_c + " - " + param2 + "%";
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var4;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ca.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final static int findSubmittedScoreRow(HighscoreQuery query, byte obfuscationGuard, int viewIndex, ScoreSubmission submission) {
        String stackIn_28_2 = null;
        String stackIn_31_2 = null;
        int obfuscationControl = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (query != null &&
            query.valuesByView != null &&
            submission != null &&
            submission.firstShortValue == query.queryId) {
            int valuesPerEntry = submission.scores.length;
            int rowCount = query.valuesByView[viewIndex].length / valuesPerEntry;
            if (obfuscationGuard <= 101) {
              int stackIn_10_0 = 94;
              return stackIn_10_0;
            }
            for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
              boolean allValuesMatch = true;
              if (~submission.submissionToken == ~query.submissionTokensByView[viewIndex][rowIndex] &&
                OpenGlVolumeTextureData.isCurrentPlayerName(query.namesByView[viewIndex][rowIndex], (byte) -6)) {
                for (int valueIndex = 0; valueIndex < valuesPerEntry; valueIndex++) {
                  if (submission.scores[valueIndex] != query.valuesByView[viewIndex][valueIndex + rowIndex * valuesPerEntry]) {
                    allValuesMatch = false;
                    break;
                  }
                }
                if (allValuesMatch) {
                  int stackIn_21_0 = rowIndex;
                  return stackIn_21_0;
                }
              }
            }
            int stackIn_24_0 = -1;
            return stackIn_24_0;
          }
          int stackIn_7_0 = -1;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_27_0 = var4;
          StringBuilder stackIn_27_1 = new StringBuilder().append("ca.A(");
          if (query == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          StringBuilder stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(obfuscationGuard).append(',').append(viewIndex).append(',');
          if (submission == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          ArchiveLoadingProgress.clearStaticReferences(76);
        }
        field_g = null;
        field_f = null;
        field_i = null;
    }

    private ArchiveLoadingProgress() throws Throwable {
        throw new Error();
    }

    static {
        field_i = new IntrusiveNodeHashTable(8);
    }
}
