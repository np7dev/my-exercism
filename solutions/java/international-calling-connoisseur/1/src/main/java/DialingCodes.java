import java.util.Map;
import java.util.HashMap;
public class DialingCodes {
    private Map<Integer, String> codeAndCountry = new HashMap<>();

    public Map<Integer, String> getCodes() {
        return codeAndCountry;
    }

    public void setDialingCode(Integer code, String country) {
        codeAndCountry.put(code, country);
    }

    public String getCountry(Integer code) {
        return codeAndCountry.get(code);
    }

    public void addNewDialingCode(Integer code, String country) {
        if (!codeAndCountry.containsKey(code) && !codeAndCountry.containsValue(country))
            setDialingCode(code, country);
    }

    public Integer findDialingCode(String country) {
        for (Map.Entry<Integer, String> entry : codeAndCountry.entrySet()) {
            if (entry.getValue().equals(country)) {
                return entry.getKey();
            }
        }

        return null;
    }

    public void updateCountryDialingCode(Integer code, String country) {
        if (codeAndCountry.containsValue(country) && !codeAndCountry.containsKey(code)) {
            codeAndCountry.values().remove(country);
            codeAndCountry.put(code, country);
        }
    }
}
