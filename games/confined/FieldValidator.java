/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface FieldValidator {
    public abstract void recordInputChange(int param0);

    public abstract String getValidationMessage(byte param0);

    public abstract FieldValidationStatus getValidationStatus(int param0);

    public abstract boolean hasMissingInput(boolean param0);
}
