/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface FieldValidator {
    public abstract boolean hasMissingInput(int param0);

    public abstract void recordInputChange(int param0);

    public abstract String getValidationMessage(int param0);

    public abstract OverlayAndLoadingStatus getValidationStatus(byte param0);
}
