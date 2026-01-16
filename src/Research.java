import java.util.*;

public class Research extends Employee {
	// Атрибут из задания
	private String researchArea;

	// Связь: прикреплён к кафедрам (Institute)
	private List<Institute> institutes = new ArrayList<>();

	// Связь: участвует в проектах
	private List<Project> projects = new ArrayList<>();

	// Часы, проведённые в каждом проекте (параллельный список projects)
	private List<Integer> hours = new ArrayList<>();

	// Конструктор по умолчанию
	public Research() {
	}

	// Геттер и сеттер для researchArea
	public String getResearchArea() {
		return researchArea;
	}

	public void setResearchArea(String researchArea) {
		this.researchArea = researchArea;
	}

	// Геттер и сеттер для institutes
	public List<Institute> getInstitutes() {
		return institutes;
	}

	public void setInstitutes(List<Institute> institutes) {
		this.institutes = institutes;
	}

	// Геттер и сеттер для projects
	public List<Project> getProjects() {
		return projects;
	}

	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}

	// Геттер и сеттер для hours
	public List<Integer> getHours() {
		return hours;
	}

	public void setHours(List<Integer> hours) {
		this.hours = hours;
	}

	// Удобный метод для добавления проекта с часами
	public void addProject(Project project, int hours) {
		this.projects.add(project);
		this.hours.add(hours);
	}
}