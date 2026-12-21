// Goal of this class: define what is considered a "value", as it depends from language to language.
import java.util.Map;
import java.util.HashMap;
public class ValueProtocol {
    public String name;
    public Map<String, String> pairMap;
    public String[] valueNames;
    public ValueProtocol() {
        this.name = "Java";
        

    }    
    // Goal: determine what type of value this is and return it.
    public String getValueType(String value) {

    }
}
