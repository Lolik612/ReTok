package app.retok;

/** Данные SIM-карты, которые будет подменять патч региона. */
public enum Region {
    US("310", "260", "T-Mobile"),
    JP("440", "10", "NTT DOCOMO"),
    DE("262", "01", "Telekom.de"),
    FI("244", "91", "Telia"),
    KZ("401", "01", "Beeline KZ");

    public final String mcc;
    public final String mnc;
    public final String operator;

    Region(String mcc, String mnc, String operator) {
        this.mcc = mcc;
        this.mnc = mnc;
        this.operator = operator;
    }
}
