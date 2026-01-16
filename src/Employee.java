public class Employee {

	private int socialSecurityNumber;
	private String name;
	private String email;

    public void setSocialSecurityNumber(int i) {
		socialSecurityNumber = i;
    }

	public void setName(String str) {
		name = str;
	}

	public void setEmail(String mail) {
		email=mail;
	}

	public int getSocialSecurityNumber() {
		return socialSecurityNumber;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}
}