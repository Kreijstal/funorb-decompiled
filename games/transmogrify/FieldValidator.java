/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface FieldValidator {
    public abstract void recordInputChange(boolean param0);

    public abstract boolean hasMissingInput(int param0);

    public abstract InputValidationIssue getValidationStatus(int param0);

    public abstract String getValidationMessage(int param0);
}
