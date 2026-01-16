import java.util.ArrayList;
import java.util.List;

public class Faculty {

	private String name;
	Employee dean;

    public void setName(String str) {
        name = str;
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    private List<Institute> institutes = new ArrayList<>();
    public void setInstitutes(List<Institute> institutes) { this.institutes = institutes; }
    public List<Institute> getInstitutes() { return institutes; }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }
}