public class Course {

	private int uniqueNumber;
	private String name;
	private int weeklyDuration;

    public void setUniqueNumber(int i) {
		uniqueNumber = i;
    }

	public void setName(String str) {
		name = str;
	}

	public void setWeeklyDuration(int i) {
		weeklyDuration = i;
	}

	public String getName() {
		return name;
	}

	public int getWeeklyDuration() {
		return weeklyDuration;
	}

	public int getUniqueNumber() {
		return uniqueNumber;
	}
}